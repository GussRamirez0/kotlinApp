package com.example.clase7.data

import android.content.ContentResolver
import android.net.Uri
import android.provider.OpenableColumns
import com.example.clase7.models.Attachment
import com.example.clase7.models.Report
import com.google.firebase.Timestamp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage

class ReportsRepository {
    private val db = FirebaseFirestore.getInstance()
    private val storage = FirebaseStorage.getInstance()

    interface Callback { fun onSuccess(id: String); fun onError(msg: String) }

    fun create(resolver: ContentResolver, base: Report, files: List<Uri>, cb: Callback) {
        val user = FirebaseAuth.getInstance().currentUser
        if (user == null) { cb.onError("No autenticado"); return }

        val docRef = db.collection("reports").document()
        val initial = hashMapOf(
            "id" to docRef.id,
            "course" to base.course,
            "year" to base.year,
            "semester" to base.semester,
            "date" to (base.date ?: Timestamp.now()),
            "comments" to base.comments,
            "attachments" to emptyList<Map<String, Any>>(),
            "createdByUid" to user.uid,
            "createdByEmail" to (user.email ?: ""),
            "createdAt" to Timestamp.now()
        )

        docRef.set(initial).addOnSuccessListener {
            if (files.isEmpty()) {
                cb.onSuccess(docRef.id)
            } else {
                uploadAll(resolver, docRef.id, files, object : UploadDone {
                    override fun done(list: List<Attachment>?, err: String?) {
                        if (err != null) { cb.onError(err); return }
                        val maps = list!!.map { a ->
                            mapOf(
                                "name" to a.name,
                                "url" to a.url,
                                "mimeType" to a.mimeType,
                                "sizeBytes" to a.sizeBytes
                            )
                        }
                        docRef.update("attachments", maps)
                            .addOnSuccessListener { cb.onSuccess(docRef.id) }
                            .addOnFailureListener { e -> cb.onError(e.message ?: "Error al actualizar adjuntos") }
                    }
                })
            }
        }.addOnFailureListener { e -> cb.onError(e.message ?: "Error al crear informe") }
    }

    private interface UploadDone { fun done(list: List<Attachment>?, err: String?) }

    private fun getInfo(resolver: ContentResolver, uri: Uri): Triple<String, String, Long> {
        var name = uri.lastPathSegment ?: "file"
        var size = 0L
        val mime = resolver.getType(uri) ?: "application/octet-stream"
        val c = resolver.query(uri, null, null, null, null)
        c?.use {
            val nameIdx = it.getColumnIndex(OpenableColumns.DISPLAY_NAME)
            val sizeIdx = it.getColumnIndex(OpenableColumns.SIZE)
            if (it.moveToFirst()) {
                if (nameIdx >= 0) name = it.getString(nameIdx) ?: name
                if (sizeIdx >= 0) size = it.getLong(sizeIdx)
            }
        }
        return Triple(name, mime, size)
    }


    private fun uploadAll(resolver: ContentResolver, reportId: String, uris: List<Uri>, done: UploadDone) {
        val out = ArrayList<Attachment>()
        fun step(i: Int) {
            if (i >= uris.size) { done.done(out, null); return }
            val uri = uris[i]
            val (name, mime, size) = getInfo(resolver, uri)
            val ref = storage.reference.child("reports/$reportId/$name")
            ref.putFile(uri)
                .addOnSuccessListener {
                    ref.downloadUrl
                        .addOnSuccessListener { url ->
                            out.add(Attachment(name, url.toString(), mime, size))
                            step(i + 1)
                        }
                        .addOnFailureListener { e -> done.done(null, e.message ?: "Error URL") }
                }
                .addOnFailureListener { e -> done.done(null, e.message ?: "Error upload") }
        }
        step(0)
    }
}
