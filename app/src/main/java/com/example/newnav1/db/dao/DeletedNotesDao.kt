package com.example.newnav1.db.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.newnav1.db.DbHandler
import com.example.newnav1.db.model.DeletedNotes
import kotlinx.coroutines.flow.Flow

@Dao
interface DeletedNotesDao {

    @Insert
    fun insertDeletedNote(note : DeletedNotes)

    @Delete
    fun deleteNote(note: DeletedNotes)

    @get :Query("SELECT * FROM ${DbHandler.DELETED_NOTES_TABLE}")
    val getAllNotes : Flow<List<DeletedNotes>>

    @Update
    fun updateNote(note : DeletedNotes)


}