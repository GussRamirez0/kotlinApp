package com.example.clase7

import android.app.DatePickerDialog
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.clase7.data.ProfilesRepository
import com.example.clase7.data.ReportsRepository
import com.example.clase7.models.Report
import com.google.firebase.Timestamp
import java.util.Calendar
import java.util.Date

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportsFormScreen(
    onSaved: () -> Unit
) {
    val context = LocalContext.current
    val profiles = remember { ProfilesRepository() }
    val reports  = remember { ReportsRepository() }

    var canSubmit by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        profiles.isTeacherOrCoordinator { ok -> canSubmit = ok }
    }

    var course by remember { mutableStateOf("") }
    var year by remember { mutableStateOf("") }
    var semester by remember { mutableStateOf(1) }
    var comments by remember { mutableStateOf("") }

    val cal = remember { Calendar.getInstance() }
    var dateText by remember { mutableStateOf(Date().toString()) }
    var dateTs by remember { mutableStateOf(Timestamp(Date())) }

    val pickDate = {
        DatePickerDialog(
            context,
            { _, y, m, d ->
                cal.set(y, m, d, 0, 0, 0)
                val dt = Date(cal.timeInMillis)
                dateText = dt.toString()
                dateTs = Timestamp(dt)
            },
            cal.get(Calendar.YEAR),
            cal.get(Calendar.MONTH),
            cal.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    var uris by remember { mutableStateOf(listOf<Uri>()) }
    val picker = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenMultipleDocuments()
    ) { result -> uris = result ?: emptyList() }

    Scaffold(topBar = { TopAppBar(title = { Text("Nuevo Informe") }) }) { pad ->
        Column(
            Modifier.padding(pad).padding(16.dp).fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = course, onValueChange = { course = it },
                label = { Text("Curso") }, modifier = Modifier.fillMaxWidth(), singleLine = true
            )

            OutlinedTextField(
                value = year,
                onValueChange = { year = it.filter { ch -> ch.isDigit() }.take(4) },
                label = { Text("Año") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Semestre:", modifier = Modifier.padding(end = 8.dp))
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(end = 12.dp)) {
                    RadioButton(selected = semester == 1, onClick = { semester = 1 })
                    Text("1")
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(selected = semester == 2, onClick = { semester = 2 })
                    Text("2")
                }
            }

            Button(onClick = pickDate) { Text("Seleccionar fecha") }
            Text("Fecha: $dateText")

            OutlinedTextField(
                value = comments, onValueChange = { comments = it },
                label = { Text("Comentarios") }, modifier = Modifier.fillMaxWidth(), minLines = 3
            )

            Row(verticalAlignment = Alignment.CenterVertically) {
                Button(onClick = { picker.launch(arrayOf("image/*","application/pdf","text/*")) }) { Text("Adjuntar archivos") }
                Spacer(Modifier.width(8.dp))
                Text("${uris.size} archivo(s)")
            }

            LazyColumn(Modifier.weight(1f)) {
                items(uris) { u -> Text(u.lastPathSegment ?: u.toString(), style = MaterialTheme.typography.bodySmall) }
            }

            var isSaving by remember { mutableStateOf(false) }
            Button(
                onClick = {
                    if (isSaving) return@Button
                    if (!canSubmit) { Toast.makeText(context, "No autorizado", Toast.LENGTH_LONG).show(); return@Button }
                    if (course.isBlank() || year.length != 4 || (semester!=1 && semester!=2)) {
                        Toast.makeText(context, "Completa Curso, Año(4), Semestre", Toast.LENGTH_LONG).show(); return@Button
                    }

                    isSaving = true
                    val base = Report(course = course.trim(), year = year.toInt(), semester = semester, date = dateTs, comments = comments.trim())
                    reports.create(context.contentResolver, base, uris, object: ReportsRepository.Callback {
                        override fun onSuccess(id: String) {
                            isSaving = false
                            Toast.makeText(context, "Informe guardado #$id", Toast.LENGTH_LONG).show()
                            onSaved()
                        }
                        override fun onError(msg: String) {
                            isSaving = false
                            Toast.makeText(context, msg, Toast.LENGTH_LONG).show()
                        }
                    })
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = true
            ) { Text(if (isSaving) "Guardando…" else "Guardar informe") }
        }
    }
}
