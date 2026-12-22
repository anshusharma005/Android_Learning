package com.example.androidlearning.view_models

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidlearning.sealed_classes.NoteEventSQLite
import com.example.androidlearning.sqlite.NotesDbHelper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SQLiteDBViewModel(context: Context) : ViewModel() {
    private val notesDbHelper = NotesDbHelper(context)
    private val _notesState = MutableStateFlow<List<Pair<Long, String>>>(emptyList())
    val notesState: StateFlow<List<Pair<Long, String>>> = _notesState.asStateFlow()

    private val _events = MutableSharedFlow<NoteEventSQLite>()
    val events = _events.asSharedFlow()

    init {
        getNotes()
    }

    fun getNotes() {
        viewModelScope.launch(Dispatchers.IO) {
            _notesState.value = notesDbHelper.getAllNotes()
        }
    }

    fun insertNote(title: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val rowId = notesDbHelper.insertNote(title = title)
            if (rowId != -1L) {
                _notesState.value = notesDbHelper.getAllNotes()
                _events.emit(NoteEventSQLite.Inserted(rowId))
            } else {
                _events.emit(NoteEventSQLite.Error("Failed to save note"))
            }
        }
    }

    fun deleteNote(id: Long) {
        viewModelScope.launch(Dispatchers.IO) {
            val deletedRows = notesDbHelper.deleteNote(id = id)
            if (deletedRows > 0) {
                _notesState.value = notesDbHelper.getAllNotes()
                _events.emit(NoteEventSQLite.Deleted(deletedRows))
            } else {
                _events.emit(NoteEventSQLite.Error("Failed to delete note"))
            }
        }
    }
}