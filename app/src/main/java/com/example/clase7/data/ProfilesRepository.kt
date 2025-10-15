package com.example.clase7.data

import com.example.clase7.models.UserProfile
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class ProfilesRepository {
    private val auth = FirebaseAuth.getInstance()
    private val db   = FirebaseFirestore.getInstance()

    companion object {
        const val PROFILES  = "profiles"
        const val ALLOWLIST = "allowlist"
    }

    private fun normalizeRoles(csv: String?): List<String> {
        if (csv.isNullOrEmpty()) return emptyList()
        val s = csv.replace("\"", "")
        return s.split(',', ';').map { it.trim().lowercase() }.filter { it.isNotEmpty() }
    }

    private fun cleanEmail(value: String?): String = value?.trim()?.lowercase().orEmpty()

    interface ProfileCallback { fun onResult(profile: UserProfile?) }

    /** Obtiene perfil del usuario actual por UID*/
    fun getCurrentUserProfile(cb: ProfileCallback) {
        val user  = auth.currentUser ?: return cb.onResult(null)
        val uid   = user.uid
        val email = user.email ?: return cb.onResult(null)
        val emailLower = cleanEmail(email)

        db.collection(PROFILES).document(uid).get()
            .addOnSuccessListener { snap ->
                if (snap.exists()) {
                    cb.onResult(snap.toObject(UserProfile::class.java))
                } else {
                    // 1) por email tal cual
                    db.collection(PROFILES).whereEqualTo("email", email).limit(1).get()
                        .addOnSuccessListener { qs ->
                            val d = qs.documents.firstOrNull()
                            if (d != null) {
                                cb.onResult(d.toObject(UserProfile::class.java))
                            } else {
                                // 2) por email en minúsculas
                                db.collection(PROFILES).whereEqualTo("email", emailLower).limit(1).get()
                                    .addOnSuccessListener { qs2 ->
                                        cb.onResult(qs2.documents.firstOrNull()?.toObject(UserProfile::class.java))
                                    }
                                    .addOnFailureListener { cb.onResult(null) }
                            }
                        }
                        .addOnFailureListener { cb.onResult(null) }
                }
            }
            .addOnFailureListener { cb.onResult(null) }
    }



    fun isCoordinator(cb: (Boolean) -> Unit) {
        val user = FirebaseAuth.getInstance().currentUser ?: return cb(false)
        FirebaseFirestore.getInstance().collection(PROFILES).document(user.uid).get()
            .addOnSuccessListener { d ->
                val roles = (d.getString("roles") ?: "").lowercase()
                cb(roles.contains("coordinator") || roles.contains("admin"))
            }
            .addOnFailureListener { cb(false) }
    }

    fun isTeacherOrCoordinator(cb: (Boolean) -> Unit) {
        val user = FirebaseAuth.getInstance().currentUser ?: return cb(false)
        FirebaseFirestore.getInstance().collection(PROFILES).document(user.uid).get()
            .addOnSuccessListener { d ->
                val roles = (d.getString("roles") ?: "").lowercase()
                cb(
                    roles.contains("teacher") ||
                            roles.contains("coordinator") ||
                            roles.contains("admin")
                )
            }
            .addOnFailureListener { cb(false) }
    }



    fun ensureProfileForCurrentUser(done: (Boolean) -> Unit) {
        val user  = auth.currentUser ?: return done(false)
        val uid   = user.uid
        val email = user.email ?: return done(false)
        val emailLower = cleanEmail(email)

        db.collection(PROFILES).document(uid).get()
            .addOnSuccessListener { snap ->
                if (snap.exists()) {
                    done(true)
                } else {
                    db.collection(ALLOWLIST).whereEqualTo("email", emailLower).limit(1).get()
                        .addOnSuccessListener { qs ->
                            val roles = qs.documents.firstOrNull()?.getString("roles") ?: ""
                            val profile = hashMapOf("email" to emailLower, "roles" to roles)
                            db.collection(PROFILES).document(uid).set(profile)
                                .addOnSuccessListener { done(true) }
                                .addOnFailureListener { done(false) }
                        }
                        .addOnFailureListener { done(false) }
                }
            }
            .addOnFailureListener { done(false) }
    }


    fun addToAllowlist(
        email: String,
        roles: String,
        enabled: Boolean = true,
        cb: (Boolean, String?) -> Unit
    ) {
        val e = cleanEmail(email)
        val r = roles.trim()
        if (e.isEmpty()) { cb(false, "Email vacío"); return }

        // Evita duplicados
        db.collection(ALLOWLIST).whereEqualTo("email", e).limit(1).get()
            .addOnSuccessListener { qs ->
                if (!qs.isEmpty) {
                    cb(false, "El correo ya existe en allowlist")
                    return@addOnSuccessListener
                }
                val data = hashMapOf(
                    "email" to e,
                    "roles" to r,
                    "enabled" to enabled
                )
                db.collection(ALLOWLIST).add(data)
                    .addOnSuccessListener { cb(true, null) }
                    .addOnFailureListener { err -> cb(false, err.message) }
            }
            .addOnFailureListener { err -> cb(false, err.message) }
    }


    fun isEmailAllowed(email: String, cb: (Boolean) -> Unit) {
        val e = cleanEmail(email)
        db.collection(ALLOWLIST).whereEqualTo("email", e).limit(1).get()
            .addOnSuccessListener { qs ->
                val doc = qs.documents.firstOrNull()
                val enabled = doc?.getBoolean("enabled")
                cb(doc != null && (enabled == null || enabled == true))
            }
            .addOnFailureListener { cb(false) }
    }


    fun getAllowlistRoles(email: String, cb: (String?) -> Unit) {
        val e = cleanEmail(email)
        db.collection(ALLOWLIST).whereEqualTo("email", e).limit(1).get()
            .addOnSuccessListener { qs ->
                cb(qs.documents.firstOrNull()?.getString("roles"))
            }
            .addOnFailureListener { cb(null) }
    }
}
