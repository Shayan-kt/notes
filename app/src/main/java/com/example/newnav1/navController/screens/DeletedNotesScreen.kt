package com.example.newnav1.navController.screens

import android.annotation.SuppressLint
import android.content.Context
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AlertDialogDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.lifecycleScope
import androidx.navigation.NavController
import com.example.newnav1.MainActivity
import com.example.newnav1.R
import com.example.newnav1.db.DbHandler
import com.example.newnav1.db.model.DeletedNotes
import com.example.newnav1.db.model.Notes
import com.example.newnav1.navController.Home
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@SuppressLint("CoroutineCreationDuringComposition")
@Composable
fun DeletedNotesScreen(navController: NavController, context: Context) {

    val db = DbHandler.getDatabase(context)
    var deletedNotes by remember {
        mutableStateOf(listOf<DeletedNotes>())
    }
    MainActivity().lifecycleScope.launch {
        withContext(Dispatchers.IO) {
            val notes = db.deleteNoteDao().getAllNotes
            withContext(Dispatchers.Main) {
                notes.collect { items ->
                    deletedNotes = items
                }
            }
        }
    }
    Scaffold(
        topBar = { DeletedNotesTopBar(navController) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        ) {
            deletedNotes.forEach {
                ContentDeletedNoteScreen(
                    db = db,
                    id = it.id,
                    title = it.title,
                    description = it.description
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeletedNotesTopBar(navController: NavController) {
    CenterAlignedTopAppBar(
        title = {
            Text(
                text = "Deleted Notes",
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Cursive,
                fontSize = 24.sp,
                color = Color.White
            )
        },
        actions = {
            IconButton(
                onClick = {

                }
            ) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(30.dp)
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.Red
        ),
        navigationIcon = {
            IconButton(
                onClick = {
                    navController.navigate(Home()) {
                        popUpTo<Home> {
                            inclusive = true
                        }
                    }
                }
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(30.dp)
                )
            }
        }
    )
}


@Composable
fun ContentDeletedNoteScreen(
    title: String,
    id: Int,
    description: String,
    db: DbHandler,
) {

    var showRestoreAlert by remember {
        mutableStateOf(false)
    }
    var showDeleteAlert by remember {
        mutableStateOf(false)
    }

    Card(
        modifier = Modifier
            .padding(8.dp)
            .height(70.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        elevation = CardDefaults.elevatedCardElevation(15.dp),
        colors = CardDefaults.cardColors(containerColor = colorResource(R.color.Red_700))
    ) {
        Row {
            Box(
                modifier = Modifier
                    .padding(5.dp)
                    .height(80.dp)
                    .weight(3f),
                contentAlignment = Alignment.CenterStart
            ) {
                Text(
                    text = title,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                )
            }

            Box(
                modifier = Modifier
                    .padding(5.dp)
                    .height(80.dp)
                    .weight(0.4f),
                contentAlignment = Alignment.CenterEnd
            ) {
                IconButton(
                    onClick = {
                        showRestoreAlert = true
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = null,
                        modifier = Modifier
                            .size(30.dp),
                        tint = Color.White
                    )
                }
            }

            Box(
                modifier = Modifier
                    .padding(5.dp)
                    .height(80.dp)
                    .weight(0.4f),
                contentAlignment = Alignment.CenterEnd
            ) {
                IconButton(
                    onClick = {
                        showDeleteAlert = true
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = null,
                        modifier = Modifier
                            .size(30.dp),
                        tint = Color.White
                    )
                }
            }
        }

    }


    if (showRestoreAlert) {
        AlertDialog(
            title = { Text(text = "restore Note", fontSize = 24.sp) },
            text = { Text(text = "are you sure about restoring this note?!", fontSize = 16.sp) },
            icon = {
                Icon(
                    imageVector = Icons.Default.Warning,
                    tint = Color.Red,
                    modifier = Modifier.size(80.dp),
                    contentDescription = null
                )
            },
            onDismissRequest = { showRestoreAlert = false },
            dismissButton = {
                TextButton(
                    onClick = {
                        showRestoreAlert = false
                    }
                ) {
                    Text(
                        text = "No"
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        MainActivity().lifecycleScope.launch {
                            withContext(Dispatchers.IO) {
                                db.noteDao().insertNote(
                                    Notes(
                                        id = id,
                                        title = title,
                                        description = description
                                    )
                                )
                                db.deleteNoteDao().deleteNote(
                                    DeletedNotes(
                                        id = id,
                                        title = title,
                                        description = description
                                    )
                                )
                            }
                        }
                        showRestoreAlert = false
                    }
                ) {
                    Text(
                        text = "Yes"
                    )
                }
            },
            tonalElevation = AlertDialogDefaults.TonalElevation,
        )
    }

    if (showDeleteAlert) {
        AlertDialog(
            title = { Text(text = "delete Note", fontSize = 24.sp) },
            text = {
                Text(
                    text = "are you sure about deleting this note forever?!",
                    fontSize = 16.sp
                )
            },
            icon = {
                Icon(
                    imageVector = Icons.Default.Warning,
                    tint = Color.Red,
                    modifier = Modifier.size(80.dp),
                    contentDescription = null
                )
            },
            onDismissRequest = { showRestoreAlert = false },
            dismissButton = {
                TextButton(
                    onClick = {
                        showDeleteAlert = false
                    }
                ) {
                    Text(
                        text = "No"
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        MainActivity().lifecycleScope.launch {
                            withContext(Dispatchers.IO) {
                                db.deleteNoteDao().deleteNote(
                                    DeletedNotes(
                                        id = id,
                                        title = title,
                                        description = description
                                    )
                                )
                            }
                        }
                        showDeleteAlert = false
                    }
                ) {
                    Text(
                        text = "Yes"
                    )
                }
            },
            tonalElevation = AlertDialogDefaults.TonalElevation,
        )
    }

}