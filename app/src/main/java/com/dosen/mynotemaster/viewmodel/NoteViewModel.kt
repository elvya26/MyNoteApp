package com.dosen.mynotemaster.viewmodel

import android.app.Application
import androidx.core.content.edit
import androidx.lifecycle.AndroidViewModel
import com.dosen.mynotemaster.model.Note
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * NoteViewModel = "otak" aplikasi yang menyimpan dan mengelola semua catatan.
 */
class NoteViewModel(application: Application) : AndroidViewModel(application) {

    private val sharedPreferences = application.getSharedPreferences("notes_prefs", Application.MODE_PRIVATE)
    private val gson = Gson()

    // _notes bersifat PRIVATE dan MUTABLE — hanya ViewModel yang boleh mengubah.
    private val _notes = MutableStateFlow<List<Note>>(loadNotes())

    // notes bersifat PUBLIC dan READ-ONLY — UI hanya boleh MEMBACA.
    val notes: StateFlow<List<Note>> = _notes.asStateFlow()

    // Penghitung ID sederhana.
    private var nextId = (_notes.value.maxOfOrNull { it.id } ?: 0L) + 1

    private fun loadNotes(): List<Note> {
        val notesJson = sharedPreferences.getString("notes_list", null) ?: return emptyList()
        val type = object : TypeToken<List<Note>>() {}.type
        return gson.fromJson(notesJson, type)
    }

    private fun saveToStorage(notes: List<Note>) {
        val notesJson = gson.toJson(notes)
        sharedPreferences.edit {
            putString("notes_list", notesJson)
        }
    }

    /** Mencari catatan berdasarkan id — dipakai EditorScreen saat mode edit. */
    fun getNoteById(id: Long): Note? =
        _notes.value.find { it.id == id }

    /**
     * Satu fungsi untuk DUA skenario (prinsip DRY):
     * - id == null  → CREATE : buat catatan baru
     * - id != null  → UPDATE : perbarui catatan yang sudah ada
     */
    fun saveNote(id: Long?, content: String, isPinned: Boolean = false, color: Long = 0xFFFFFFFF) {
        // Validasi: catatan kosong tidak layak disimpan
        if (content.isBlank()) return

        _notes.update { currentList ->
            val newList = if (id == null) {
                // CREATE: catatan baru
                listOf(Note(id = nextId++, content = content.trim(), isPinned = isPinned, color = color)) + currentList
            } else {
                // UPDATE: gunakan copy()
                currentList.map { note ->
                    if (note.id == id) {
                        note.copy(
                            content = content.trim(),
                            isPinned = isPinned,
                            color = color,
                            updatedAt = System.currentTimeMillis()
                        )
                    } else {
                        note
                    }
                }
            }
            // Urutkan: Pinned di atas, lalu berdasarkan waktu update terbaru
            val sortedList = newList.sortedWith(compareByDescending<Note> { it.isPinned }.thenByDescending { it.updatedAt })
            saveToStorage(sortedList)
            sortedList
        }
    }

    /** Mengubah status pin catatan secara langsung dari Dashboard */
    fun togglePin(id: Long) {
        _notes.update { currentList ->
            val newList = currentList.map { note ->
                if (note.id == id) note.copy(isPinned = !note.isPinned) else note
            }.sortedWith(compareByDescending<Note> { it.isPinned }.thenByDescending { it.updatedAt })
            saveToStorage(newList)
            newList
        }
    }

    /** Bonus: hapus catatan (long-press di Dashboard bisa jadi latihan mandiri). */
    fun deleteNote(id: Long) {
        _notes.update { currentList -> 
            val newList = currentList.filterNot { it.id == id }
            saveToStorage(newList)
            newList
        }
    }
}
