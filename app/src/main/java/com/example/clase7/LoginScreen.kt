package com.example.clase7

import android.app.Activity
import android.widget.Toast
import androidx.compose.foundation.Image
<<<<<<< HEAD
=======
<<<<<<< HEAD
>>>>>>> 0c90454 (Proyecto Completo)
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
<<<<<<< HEAD
=======
=======
import androidx.compose.foundation.layout.*
>>>>>>> 83d1632 (Proyecto Completo)
>>>>>>> 0c90454 (Proyecto Completo)
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
<<<<<<< HEAD
=======
<<<<<<< HEAD
>>>>>>> 0c90454 (Proyecto Completo)
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.navigation.NavController
import com.google.firebase.Firebase
import com.google.firebase.auth.auth

@Composable
fun LoginScreen(navController: NavController){
    val context = LocalContext.current
    val auth = Firebase.auth

    var stateEmail by remember {mutableStateOf("")}
    var statePassword by remember {mutableStateOf("")}

    var stateMessage by remember {mutableStateOf("")}

    var emailMessage by remember {mutableStateOf("")}
    var passwordMessage by remember {mutableStateOf("")}
<<<<<<< HEAD
=======
=======
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.clase7.data.ProfilesRepository
import com.google.firebase.auth.FirebaseAuth   // ← SIN KTX

@Composable
fun LoginScreen(navController: NavController) {
    val context = LocalContext.current
    val auth = FirebaseAuth.getInstance()     // ← SIN KTX

    var stateEmail by remember { mutableStateOf("") }
    var statePassword by remember { mutableStateOf("") }

    var stateMessage by remember { mutableStateOf("") }
    var emailMessage by remember { mutableStateOf("") }
    var passwordMessage by remember { mutableStateOf("") }
>>>>>>> 83d1632 (Proyecto Completo)
>>>>>>> 0c90454 (Proyecto Completo)

    val activity = LocalView.current.context as Activity

    Column(
        modifier = Modifier
            .padding(4.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
<<<<<<< HEAD
        verticalArrangement =Arrangement.Center
    ){

=======
<<<<<<< HEAD
        verticalArrangement =Arrangement.Center
    ){

=======
        verticalArrangement = Arrangement.Center
    ) {
>>>>>>> 83d1632 (Proyecto Completo)
>>>>>>> 0c90454 (Proyecto Completo)
        Image(
            imageVector = Icons.Filled.Person,
            contentDescription = stringResource(R.string.content_description_icon_person),
            modifier = Modifier.size(150.dp)
        )
        Text(
            text = stringResource(R.string.login_screen_text),
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0066B3)
        )
        Spacer(modifier = Modifier.height(10.dp))
<<<<<<< HEAD
=======
<<<<<<< HEAD
>>>>>>> 0c90454 (Proyecto Completo)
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
            supportingText = {
                if (emailMessage.isNotEmpty()){
                    Text(
                        text=emailMessage,
                        color=Color.Red
                    )
                }
            }
        )
        Spacer(modifier = Modifier.height(10.dp))
        OutlinedTextField(
            value = statePassword,
            leadingIcon = {
                Icon(
                    imageVector = Icons.Filled.Lock,
                    contentDescription = stringResource(R.string.content_description_icon_password)
                )
            },
            onValueChange = {statePassword = it},
            label = {Text(stringResource(R.string.fields_password))},
            supportingText = {
                if (passwordMessage.isNotEmpty()){
                    Text(
                        text=passwordMessage,
                        color = Color.Red
                    )
                }
<<<<<<< HEAD
=======
=======

        OutlinedTextField(
            value = stateEmail,
            leadingIcon = { Icon(imageVector = Icons.Filled.Email, contentDescription = null) },
            onValueChange = { stateEmail = it },
            label = { Text(stringResource(R.string.fields_email)) },
            supportingText = {
                if (emailMessage.isNotEmpty()) Text(text = emailMessage, color = Color.Red)
            }
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = statePassword,
            leadingIcon = { Icon(imageVector = Icons.Filled.Lock, contentDescription = null) },
            onValueChange = { statePassword = it },
            label = { Text(stringResource(R.string.fields_password)) },
            supportingText = {
                if (passwordMessage.isNotEmpty()) Text(text = passwordMessage, color = Color.Red)
>>>>>>> 83d1632 (Proyecto Completo)
>>>>>>> 0c90454 (Proyecto Completo)
            },
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.None,
                autoCorrect = false
            )
        )
<<<<<<< HEAD
        Spacer(modifier = Modifier.height(10.dp))
=======
<<<<<<< HEAD
        Spacer(modifier = Modifier.height(10.dp))
=======

        Spacer(modifier = Modifier.height(10.dp))

>>>>>>> 83d1632 (Proyecto Completo)
>>>>>>> 0c90454 (Proyecto Completo)
        Button(
            onClick = {
                val emailValidation = validateEmail(stateEmail, context)
                val passwordValidation = validatePassword(statePassword, context)
<<<<<<< HEAD
=======
<<<<<<< HEAD
>>>>>>> 0c90454 (Proyecto Completo)

                emailMessage = emailValidation.second
                passwordMessage = passwordValidation.second

                if (emailValidation.first && passwordValidation.first){
                    auth.signInWithEmailAndPassword(stateEmail, statePassword)
                        .addOnCompleteListener (activity) {
                                task ->
                            stateMessage = if (task.isSuccessful){
                                navController.navigate(context.getString(R.string.screen_log_success))
                                context.getString(R.string.placeholder_text)
                            } else {
                                context.getString(R.string.login_screen_fail)
                            }
                        }
                }else {
                    val combinedValidation = emailValidation.second + " " + passwordValidation.second
                    Toast.makeText(activity, combinedValidation, Toast.LENGTH_SHORT)
                        .show()
                }

<<<<<<< HEAD
=======
=======
                emailMessage = emailValidation.second
                passwordMessage = passwordValidation.second

                if (emailValidation.first && passwordValidation.first) {
                    auth.signInWithEmailAndPassword(stateEmail.trim(), statePassword)
                        .addOnSuccessListener {
                            // Asegura que exista /profiles/{UID}; si no, lo crea con roles desde allowlist
                            ProfilesRepository().ensureProfileForCurrentUser {
                                // Navega al Home (no importa el resultado de ensure, ya quedó intentado)
                                navController.navigate(SCREEN_HOME)
                            }
                        }
                        .addOnFailureListener { e ->
                            stateMessage = e.message ?: context.getString(R.string.login_screen_fail)
                            Toast.makeText(activity, stateMessage, Toast.LENGTH_LONG).show()
                        }
                } else {
                    val combined = (emailValidation.second + " " + passwordValidation.second).trim()
                    Toast.makeText(activity, combined, Toast.LENGTH_SHORT).show()
                }
>>>>>>> 83d1632 (Proyecto Completo)
>>>>>>> 0c90454 (Proyecto Completo)
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFC9252B),
                contentColor = Color.White
            )
<<<<<<< HEAD
=======
<<<<<<< HEAD
>>>>>>> 0c90454 (Proyecto Completo)
        ){
            Text(stringResource(R.string.login_screen_login_button) )
        }
        Text(
            text = stateMessage
        )
        Button(
            onClick = {navController.navigate(context.getString(R.string.screen_register))},
            colors =ButtonDefaults.buttonColors(
                containerColor = Color(0xFFEAB1A7),
                contentColor = Color.White
            )
        ){
            Text(stringResource(R.string.login_screen_register_button))
        }
    }
<<<<<<< HEAD
}
=======
}
=======
        ) {
            Text(stringResource(R.string.login_screen_login_button))
        }

        Text(text = stateMessage)

        Button(
            onClick = { navController.navigate(context.getString(R.string.screen_register)) },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFEAB1A7),
                contentColor = Color.White
            )
        ) {
            Text(stringResource(R.string.login_screen_register_button))
        }
    }
}
>>>>>>> 83d1632 (Proyecto Completo)
>>>>>>> 0c90454 (Proyecto Completo)
