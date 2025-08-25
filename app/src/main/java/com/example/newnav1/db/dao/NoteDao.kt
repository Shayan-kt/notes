package com.example.newnav1.db.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.newnav1.db.DbHandler
import com.example.newnav1.db.model.Notes
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao {

    @Insert
    fun insertNote(note:Notes)

    @Delete
    fun deleteNote(note: Notes)

    @get :Query("SELECT * FROM ${DbHandler.NOTE_TABLE}")
    val getAllNotes : Flow<List<Notes>>

    @Update
    fun updateNote(note : Notes)

}