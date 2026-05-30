package com.example.mynotes

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

class NoteViewModel : ViewModel() {
    val notes = mutableStateListOf<Note>()

    init {
        val currentTime = System.currentTimeMillis()
        notes.addAll(
            listOf(
                Note(1, "Купить продукты", "Хлеб, молоко, яйца", currentTime - 60000),
                Note(2, "Домашка по Compose", "LazyColumn + навигация", currentTime - 30000),
                Note(3, "Позвонить другу", "В 19:00 обсудить проект", currentTime)
            ).sortedByDescending { it.timestamp }
        )
    }

    fun addNote(title: String, content: String) {
        val nextId = (notes.maxOfOrNull { it.id } ?: 0) + 1
        val newNote = Note(
            id = nextId,
            title = title,
            content = content,
            timestamp = System.currentTimeMillis()
        )
        notes.add(newNote)
        val sorted = notes.sortedByDescending { it.timestamp }
        notes.clear()
        notes.addAll(sorted)
    }

    fun deleteNote(noteId: Int) {
        notes.removeAll { it.id == noteId }
    }
}
