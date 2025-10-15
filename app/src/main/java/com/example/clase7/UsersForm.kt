package com.example.clase7

import android.widget.Toast
<<<<<<< HEAD
=======
<<<<<<< HEAD
>>>>>>> 0c90454 (Proyecto Completo)
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
<<<<<<< HEAD
=======
=======
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
>>>>>>> 83d1632 (Proyecto Completo)
>>>>>>> 0c90454 (Proyecto Completo)
import androidx.compose.foundation.selection.selectable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Email
<<<<<<< HEAD
=======
<<<<<<< HEAD
>>>>>>> 0c90454 (Proyecto Completo)
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import com.example.clase7.data.UsersRepository
import com.example.clase7.models.User
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore

@Composable
fun UsersFormScreen(navController: NavController){

    val roles = listOf("coordinator", "teacher")
    val auth = Firebase.auth

    val context = LocalContext.current

    var stateEmail by remember {mutableStateOf("")}
    var stateRoles by remember {mutableStateOf("")}

    var stateMessage by remember {mutableStateOf("")}

    var selectedOptions = remember {mutableStateListOf<String>()}

    val repository = UsersRepository(context.resources)


    Column(
        modifier = Modifier
            .padding(4.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement =Arrangement.Center
    ){


        Spacer(modifier = Modifier.height(10.dp))
        Text(stringResource(R.string.user_screen_new_user))
        OutlinedTextField(
            value = stateEmail,
            leadingIcon = {
                Icon(
                    imageVector = Icons.Filled.Email,
                    contentDescription = stringResource(R.string.content_description_icon_email)
                )
            },
            onValueChange = {stateEmail = it},
            label = {Text(stringResource(R.string.fields_email))},
//            supportingText = {
//                if (emailMessage.isNotEmpty()){
//                    Text(
//                        text=emailMessage,
//                        color=Color.Red
//                    )
//                }
//            }
        )
        Spacer(modifier = Modifier.height(10.dp))

        Column {
            roles.forEach{ option ->
                Row(
                   Modifier.fillMaxWidth()
                       .selectable(
                           selected = selectedOptions.contains(option),
                           onClick = {
                               if (selectedOptions.contains(option)) {
                                   selectedOptions.remove(option)
                               } else {
                                   selectedOptions.add(option)
                               }
                           }
                       ).padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Checkbox(
                        checked = selectedOptions.contains(option),
                        onCheckedChange = null // null recommended for accessibility with selectable modifier
                    )
                    Text(
                        text = option,
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(start = 16.dp)
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        Button(
            onClick = {
                val roles = selectedOptions.joinToString(",")
                val user = User("", stateEmail, roles)
                repository.saveUser(user, navController)

            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFC9252B),
                contentColor = Color.White
            )
        ){
            Text(stringResource(R.string.user_form_screen_save))
        }

        IconButton(onClick = {navController.popBackStack()}){
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ExitToApp,
                contentDescription= stringResource(R.string.content_description_icon_exit)
            )
        }

        Text(
            text = stateMessage
        )
    }
<<<<<<< HEAD
}
=======
}
=======
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.clase7.data.ProfilesRepository
import com.example.clase7.data.UsersRepository
import com.example.clase7.models.User
import com.google.firebase.firestore.FirebaseFirestore

@Composable
fun UsersFormScreen(navController: NavController, userId: String? = "") {

    val context = LocalContext.current
    val usersRepo = remember { UsersRepository(context.resources) }
    val profilesRepo = remember { ProfilesRepository() }
    val db = remember { FirebaseFirestore.getInstance() }

    val availableRoles = listOf("coordinator", "teacher")


    var editingId by remember { mutableStateOf(userId ?: "") }
    var stateEmail by remember { mutableStateOf("") }
    val selectedOptions = remember { mutableStateListOf<String>() }


    var isLoading by remember { mutableStateOf(false) }
    var isCoordinator by remember { mutableStateOf(false) }
    var saving by remember { mutableStateOf(false) }


    var users by remember { mutableStateOf(emptyList<User>()) }


    LaunchedEffect(Unit) { profilesRepo.isCoordinator { ok -> isCoordinator = ok } }


    LaunchedEffect(userId) {
        if (!userId.isNullOrBlank()) {
            isLoading = true
            usersRepo.getUserById(userId) { currentUser ->
                if (currentUser != null) {
                    editingId = currentUser.id
                    stateEmail = currentUser.email
                    selectedOptions.clear()
                    currentUser.roles.split(',')
                        .map { it.trim() }
                        .filter { it.isNotEmpty() }
                        .forEach { selectedOptions.add(it) }
                }
                isLoading = false
            }
        }
    }

    // Cargar lista inicial
    LaunchedEffect(Unit) { usersRepo.getUsers { list -> users = list } }
    fun refreshList() = usersRepo.getUsers { list -> users = list }

    fun fillFormFrom(u: User) {
        editingId = u.id
        stateEmail = u.email
        selectedOptions.clear()
        u.roles.split(',').map { it.trim() }.filter { it.isNotEmpty() }.forEach { selectedOptions.add(it) }
    }

    fun clearForm() {
        editingId = ""
        stateEmail = ""
        selectedOptions.clear()
    }

    Column(
        modifier = Modifier
            .padding(12.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        if (isLoading) {
            CircularProgressIndicator()
            return@Column
        }

        Text(stringResource(R.string.user_screen_new_user))
        if (editingId.isNotBlank()) {
            Text("Editando: $editingId", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
        }

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = stateEmail,
            leadingIcon = { Icon(imageVector = Icons.Filled.Email, contentDescription = stringResource(R.string.content_description_icon_email)) },
            onValueChange = { stateEmail = it },
            label = { Text(stringResource(R.string.fields_email)) },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(10.dp))

        // Roles
        Column(Modifier.fillMaxWidth()) {
            availableRoles.forEach { option ->
                Row(
                    Modifier
                        .fillMaxWidth()
                        .selectable(
                            selected = selectedOptions.contains(option),
                            onClick = {
                                if (selectedOptions.contains(option)) selectedOptions.remove(option)
                                else selectedOptions.add(option)
                            }
                        )
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(checked = selectedOptions.contains(option), onCheckedChange = null)
                    Text(text = option, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(start = 16.dp))
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {
                if (!isCoordinator) {
                    Toast.makeText(context, "Solo el coordinador puede guardar", Toast.LENGTH_LONG).show()
                    return@Button
                }

                val email = stateEmail.trim().lowercase()
                if (email.isEmpty()) {
                    Toast.makeText(context, "Ingresa un correo", Toast.LENGTH_LONG).show()
                    return@Button
                }

                val rolesCsv = selectedOptions.joinToString(",")
                if (rolesCsv.isEmpty()) {
                    Toast.makeText(context, "Selecciona al menos un rol", Toast.LENGTH_LONG).show()
                    return@Button
                }

                saving = true

                val data = mapOf("email" to email, "roles" to rolesCsv)
                if (editingId.isNotBlank()) {
                    db.collection("users").document(editingId).set(data)
                        .addOnSuccessListener {
                            refreshList()
                            Toast.makeText(context, "Usuario actualizado", Toast.LENGTH_LONG).show()
                            saving = false
                        }
                        .addOnFailureListener { e ->
                            saving = false
                            Toast.makeText(context, e.message ?: "Error guardando usuario", Toast.LENGTH_LONG).show()
                        }
                } else {
                    db.collection("users").add(data)
                        .addOnSuccessListener { doc ->
                            editingId = doc.id
                            refreshList()
                            Toast.makeText(context, "Usuario creado", Toast.LENGTH_LONG).show()
                            saving = false
                        }
                        .addOnFailureListener { e ->
                            saving = false
                            Toast.makeText(context, e.message ?: "Error creando usuario", Toast.LENGTH_LONG).show()
                        }
                }
            },
            enabled = !saving && isCoordinator,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFC9252B),
                contentColor = Color.White
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (saving) "Guardando..." else stringResource(R.string.user_form_screen_save))
        }

        IconButton(onClick = { navController.popBackStack() }) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ExitToApp,
                contentDescription = stringResource(R.string.content_description_icon_exit)
            )
        }

        Spacer(Modifier.height(12.dp))
        Divider()
        Spacer(Modifier.height(8.dp))

        // Lista de usuarios
        Text("Usuarios existentes", style = MaterialTheme.typography.titleMedium, modifier = Modifier.align(Alignment.Start))
        Spacer(Modifier.height(6.dp))

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f, fill = true)
        ) {
            items(items = users, key = { it.id }) { u ->
                Card(
                    modifier = Modifier
                        .padding(vertical = 6.dp)
                        .fillMaxWidth()
                        .clickable { fillFormFrom(u) },
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Email: ${u.email}", modifier = Modifier.weight(1f))
                        Spacer(Modifier.width(12.dp))
                        Text("Roles: ${u.roles}", modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

>>>>>>> 83d1632 (Proyecto Completo)
>>>>>>> 0c90454 (Proyecto Completo)
