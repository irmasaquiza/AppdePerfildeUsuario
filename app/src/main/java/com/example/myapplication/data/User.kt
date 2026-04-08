package com.example.myapplication.data

data class User private constructor(
    val id: String,
    val email: String
) { // se pone en privado para que siempre que se cree un objeto tenga que pasar por la funcion fromEmail
    companion object {
        fun fromEmail(email: String): User {
            require(email.contains("@")) { "Email inválido" }
            val normalized = email.trim().lowercase()
            return User(
                id = "user_${System.currentTimeMillis()}",
                email = normalized
            )
        }
    }
}