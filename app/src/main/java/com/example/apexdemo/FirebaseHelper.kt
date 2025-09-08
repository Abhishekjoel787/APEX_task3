package com.example.apexdemo

import com.google.firebase.database.FirebaseDatabase

class FirebaseHelper {
    private val db = FirebaseDatabase.getInstance().getReference("messages")

    fun writeMessage(message: String) {
        db.setValue(message)
    }
}
