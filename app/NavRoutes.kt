package com.example.studee

sealed class Screen(val route: String) {
    data object PrivateRooms : Screen("private_rooms")
    data object Chat : Screen("chat/{roomId}") {
        fun createRoute(roomId: String) = "chat/$roomId"
    }
    data object NotesEditor : Screen("notes_editor/{roomId}") {
        fun createRoute(roomId: String) = "notes_editor/$roomId"
    }
}
