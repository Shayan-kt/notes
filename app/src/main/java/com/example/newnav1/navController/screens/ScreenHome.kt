package com.example.newnav1.navController.screens

import android.annotation.SuppressLint
import android.content.Context
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AlertDialogDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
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
import com.example.newnav1.navController.DeletedNote
import com.example.newnav1.navController.AddNote
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@SuppressLint("CoroutineCreationDuringComposition")
@Composable
fun HomeScreen(navController: NavController, context: Context) {
    val db = DbHandler.getDatabase(context = context)
    var notes by remember {
        mutableStateOf(listOf<Notes>())
    }
    MainActivity().lifecycleScope.launch {
        withContext(Dispatchers.IO) {
            val getNotes = db.noteDao().getAllNotes
            withContext(Dispatchers.Main) {
                getNotes.collect { items ->
                    notes = items
                }
            }

        }
    }
    Scaffold(
        topBar = { MainTopAppBar(navController) },
        floatingActionButton = { MyFloatingActionButton(navController) }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {

            notes.forEach {
                ContentNoteUI(
                    id = it.id,
                    title = it.title,
                    description = it.description,
                    db = db,
                    navController = navController
                )
            }

        }

    }

}

@Composable
fun MyFloatingActionButton(navController: NavController) {
    FloatingActionButton(
        onClick = {
            navController.navigate(AddNote())
        },
        containerColor = Color.Red,
        shape = RoundedCornerShape(topEnd = 20.dp, topStart = 20.dp, bottomStart = 20.dp)
    ) {
        Icon(
            imageVector = Icons.Default.Add,
            tint = Color.White,
            contentDescription = null,
            modifier = Modifier
                .size(30.dp)
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainTopAppBar(
    navController: NavController
) {
    TopAppBar(
        title = {
            Text(
                text = "MyNotes",
                color = Color.White,
                fontSize = 22.sp,
                fontFamily = FontFamily.Cursive,
                fontWeight = FontWeight.Bold
            )
        },
        actions = {
            IconButton(
                onClick = {
                    navController.navigate(DeletedNote())
                }
            ) {
                Icon(
                    imageVector = Icons.Filled.Delete,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier
                        .size(30.dp)
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.Red
        ),
        modifier = Modifier
            .padding(5.dp)
            .clip(RoundedCornerShape(20.dp))
    )
}


@Composable
fun ContentNoteUI(
    title: String,
    id: Int,
    description: String,
    db: DbHandler,
    navController: NavController
) {
    var showAlert by remember {
        mutableStateOf(false)
    }
    Card(
        elevation = CardDefaults.elevatedCardElevation(15.dp),
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp)
            .padding(8.dp)
            .clickable {
                navController.navigate(
                    AddNote(
                        id=id,
                        title = title,
                        description=description
                    )
                )
            },
        colors = CardDefaults.cardColors(
            containerColor = colorResource(R.color.Red_700)
        )
    ) {

        Row {
            Box(
                modifier = Modifier
                    .padding(8.dp)
                    .height(80.dp)
                    .weight(2f),
                contentAlignment = Alignment.CenterStart
            ) {
                Text(
                    text = title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                )
            }

            Box(
                modifier = Modifier
                    .padding(8.dp)
                    .height(80.dp)
                    .weight(1f),
                contentAlignment = Alignment.CenterEnd
            ) {
                IconButton(
                    onClick = {
                        showAlert = true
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

    if (showAlert) {
        AlertDialog(
            title = { Text(text = "Delete Note", fontSize = 24.sp) },
            text = { Text(text = "are you sure about deleting this note?!", fontSize = 16.sp) },
            icon = {
                Icon(
                    imageVector = Icons.Default.Warning,
                    tint = Color.Red,
                    modifier = Modifier.size(80.dp),
                    contentDescription = null
                )
            },
            onDismissRequest = { showAlert = false },
            dismissButton = {
                TextButton(
                    onClick = {
                        showAlert=false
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
                                db.noteDao().deleteNote(
                                    Notes(
                                        id = id,
                                        title = title,
                                        description = description
                                    )
                                )
                                db.deleteNoteDao().insertDeletedNote(
                                    DeletedNotes(
                                        id = id,
                                        title = title,
                                        description = description
                                    )
                                )
                            }
                        }
                        showAlert=false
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