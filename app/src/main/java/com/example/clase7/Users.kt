package com.example.clase7

<<<<<<< HEAD
=======
<<<<<<< HEAD
>>>>>>> 0c90454 (Proyecto Completo)

import android.app.Activity
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
<<<<<<< HEAD
=======
=======
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items   // ← IMPORT NECESARIO
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext   // ← IMPORT NECESARIO
>>>>>>> 83d1632 (Proyecto Completo)
>>>>>>> 0c90454 (Proyecto Completo)
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.clase7.data.UsersRepository
<<<<<<< HEAD
=======
<<<<<<< HEAD
>>>>>>> 0c90454 (Proyecto Completo)
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import com.example.clase7.models.User
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import com.google.firebase.firestore.toObject
<<<<<<< HEAD
=======
=======
import com.example.clase7.models.User
>>>>>>> 83d1632 (Proyecto Completo)
>>>>>>> 0c90454 (Proyecto Completo)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserScreen(navController: NavController) {
    val context = LocalContext.current
<<<<<<< HEAD
=======
<<<<<<< HEAD
>>>>>>> 0c90454 (Proyecto Completo)
    val activity = LocalView.current.context as Activity
    val repository = UsersRepository(activity.resources)


    var users by remember { mutableStateOf(emptyList<User>()) }
    var isLoading by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        isLoading = true
        try {
            users = repository.getUsers()
        } catch (e: Exception) {
            Toast.makeText(
                context,
                "Error cargando usuarios: " + (e.message ?: ""),
                Toast.LENGTH_LONG
            ).show()
            users = emptyList()
        }
        isLoading = false
    }


    Scaffold(
        topBar = {
            TopAppBar(
                title = { stringResource(R.string.user_screen_tittle) },
<<<<<<< HEAD
=======
=======
    // ⚠️ NO uses LocalContext.current dentro del lambda de remember
    val usersRepository = remember(context) { UsersRepository(context.resources) }

    var users by remember { mutableStateOf(emptyList<User>()) }
    var isLoading by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        usersRepository.getUsers { list ->
            users = list
            isLoading = false
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.user_screen_tittle)) },
>>>>>>> 83d1632 (Proyecto Completo)
>>>>>>> 0c90454 (Proyecto Completo)
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ExitToApp,
                            contentDescription = stringResource(R.string.content_description_icon_exit)
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
<<<<<<< HEAD
=======
<<<<<<< HEAD
>>>>>>> 0c90454 (Proyecto Completo)
            horizontalAlignment = Alignment.CenterHorizontally,

            )
        {

            Spacer(modifier = Modifier.padding(8.dp))
            Text(stringResource(R.string.user_screen_tittle))
            if (isLoading) {
                CircularProgressIndicator()
            } else {
                LazyColumn {
                    for (user in users) {
                        item(user.id) {
                            Card(
                                modifier = Modifier
                                    .padding(8.dp)
                                    .fillMaxWidth()
                                    .clickable(onClick = {
                                        navController
                                            .navigate(context.getString(R.string.screen_users_form))
                                    }),
                                elevation = CardDefaults.cardElevation(4.dp)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .padding(8.dp),
                                    horizontalArrangement = Arrangement.Absolute.SpaceBetween
                                )
                                {
                                    Text("Email: " + user.email, modifier = Modifier.weight(1f))
                                    Spacer(modifier = Modifier.width(16.dp))
                                    Text("Roles: " + user.roles, modifier = Modifier.weight(1f))
                                }
<<<<<<< HEAD
=======
=======
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            if (isLoading) {
                CircularProgressIndicator()
            } else {
                LazyColumn(modifier = Modifier.fillMaxWidth()) {
                    items(items = users, key = { it.id }) { user ->
                        Card(
                            modifier = Modifier
                                .padding(8.dp)
                                .fillMaxWidth()
                                .clickable {
                                    navController.navigate("$SCREEN_USER_FORM/${user.id}")
                                },
                            elevation = CardDefaults.cardElevation(4.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(8.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Email: ${user.email}", modifier = Modifier.weight(1f))
                                Spacer(modifier = Modifier.width(16.dp))
                                Text("Roles: ${user.roles}", modifier = Modifier.weight(1f))
>>>>>>> 83d1632 (Proyecto Completo)
>>>>>>> 0c90454 (Proyecto Completo)
                            }
                        }
                    }
                }
            }
<<<<<<< HEAD
            Spacer(modifier = Modifier.weight(1f))
=======
<<<<<<< HEAD
            Spacer(modifier = Modifier.weight(1f))
=======

            Spacer(modifier = Modifier.weight(1f))

>>>>>>> 83d1632 (Proyecto Completo)
>>>>>>> 0c90454 (Proyecto Completo)
            Row(
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
<<<<<<< HEAD
=======
<<<<<<< HEAD
>>>>>>> 0c90454 (Proyecto Completo)
            )
            {
                IconButton(onClick = { navController.navigate(context.getString(R.string.screen_users_form)) })
                {
                    Icon(
                        imageVector = Icons.Filled.Add,
                        contentDescription = stringResource(R.string.content_description_icon_add),
                        modifier = Modifier.size(50.dp),

                        )
<<<<<<< HEAD
=======
=======
            ) {
                IconButton(onClick = { navController.navigate(SCREEN_USER_FORM) }) {
                    Icon(
                        imageVector = Icons.Filled.Add,
                        contentDescription = stringResource(R.string.content_description_icon_add),
                        modifier = Modifier.size(50.dp)
                    )
>>>>>>> 83d1632 (Proyecto Completo)
>>>>>>> 0c90454 (Proyecto Completo)
                }
            }
        }
    }
<<<<<<< HEAD
}
=======
<<<<<<< HEAD
}
=======
}
>>>>>>> 83d1632 (Proyecto Completo)
>>>>>>> 0c90454 (Proyecto Completo)
