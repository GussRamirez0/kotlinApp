package com.example.clase7.models

import com.google.firebase.Timestamp

data class Report(
    val id: String = "",
    val course: String = "",
    val year: Int = 0,
    val semester: Int = 0,  // 1 o 2
    val date: Timestamp? = null,
    val comments: String = "",
    val attachments: List<Attachment> = emptyList(),
    val createdByUid: String = "",
    val createdByEmail: String = "",
    val createdAt: Timestamp? = null
)
