package com.example.androidlearning.sealed_classes

sealed interface NoteEventSQLite {
    data class Inserted(val rowId: Long) : NoteEventSQLite
    data class Deleted(val deletedRows: Int) : NoteEventSQLite
    data class Error(val message: String) : NoteEventSQLite
}