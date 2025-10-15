package com.example.clase7.data

import android.content.res.Resources
import androidx.navigation.NavController
<<<<<<< HEAD
=======
<<<<<<< HEAD
>>>>>>> 0c90454 (Proyecto Completo)
import com.example.clase7.R
import com.example.clase7.SCREEN_USERS
import com.example.clase7.models.User
import com.google.firebase.Firebase
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import com.google.firebase.firestore.toObject
import kotlinx.coroutines.tasks.await

const val USERS_COLLECTION = "users"

class UsersRepository(private val resources: Resources) {

    private val db = Firebase.firestore

    fun saveUser(user: User, navController: NavController) {
        db.collection(USERS_COLLECTION)
            .add(user)
            .addOnSuccessListener { documentReference ->
                navController.navigate(SCREEN_USERS)
            }
    }

    suspend fun getUsers(): List<User> {
        val snapshot = db.collection(USERS_COLLECTION).get().await()
        return snapshot.documents.map { doc ->
            val base = doc.toObject<User>() ?: User()
            base.copy(
                id = doc.id,
                email = (doc.get("email") as? String).orEmpty(),
                roles = (doc.get("roles") as? String).orEmpty()
            )
        }
    }
<<<<<<< HEAD
}
=======
}
=======
import com.example.clase7.SCREEN_USERS
import com.example.clase7.models.User
import com.google.firebase.firestore.FirebaseFirestore

private const val USERS_COLLECTION = "users"

class UsersRepository(private val resources: Resources) {
    private val db = FirebaseFirestore.getInstance()

    fun getUsers(cb: (List<User>) -> Unit) {
        db.collection(USERS_COLLECTION).get()
            .addOnSuccessListener { qs ->
                val list = qs.documents.map { d ->
                    User(
                        id = d.id,
                        email = d.getString("email") ?: "",
                        roles = d.getString("roles") ?: ""
                    )
                }
                cb(list)
            }
            .addOnFailureListener { cb(emptyList()) }
    }

    fun getUserById(id: String, cb: (User?) -> Unit) {
        db.collection(USERS_COLLECTION).document(id).get()
            .addOnSuccessListener { d ->
                if (!d.exists()) cb(null) else cb(
                    User(
                        id = d.id,
                        email = d.getString("email") ?: "",
                        roles = d.getString("roles") ?: ""
                    )
                )
            }
            .addOnFailureListener { cb(null) }
    }

    fun saveUser(user: User, navController: NavController) {
        if (user.id.isNotBlank()) {
            db.collection(USERS_COLLECTION).document(user.id)
                .set(user)
                .addOnSuccessListener { navController.navigate(SCREEN_USERS) }
        } else {
            db.collection(USERS_COLLECTION).add(user)
                .addOnSuccessListener { navController.navigate(SCREEN_USERS) }
        }
    }
}
>>>>>>> 83d1632 (Proyecto Completo)
>>>>>>> 0c90454 (Proyecto Completo)
