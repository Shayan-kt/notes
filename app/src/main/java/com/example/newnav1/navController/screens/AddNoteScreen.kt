package com.example.newnav1.navController.screens

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Done
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
import com.example.newnav1.db.model.Notes
import com.example.newnav1.navController.Home
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun AddNoteScreen(
    id: Int?,
    title: String?,
    description: String?,
    context: Context,
    navController: NavController
) {
    var titleValue by remember {
        mutableStateOf("$title")
    }
    var descriptionValue by remember {
        mutableStateOf("$description")
    }
    val db = DbHandler.getDatabase(context)
    Scaffold(
        topBar = {
            AddNoteTopAppBar(
                navController = navController,
                description = descriptionValue,
                title = titleValue,
                db = db,
                context = context,
                id = id
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {


            TextField(
                value = titleValue,
                onValueChange = { titleValue = it },
                modifier = Modifier
                    .padding(5.dp)
                    .fillMaxWidth()
                    .height(70.dp),
                shape = RoundedCornerShape(14.dp),
                colors = TextFieldDefaults.colors(
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    unfocusedContainerColor = colorResource(R.color.Kerem),
                    focusedContainerColor = colorResource(R.color.Red_700),
                    focusedTextColor = Color.White,
                    unfocusedLabelColor = Color.White,
                    focusedLabelColor = Color.White
                ),
                label = { Text(text = "Title") }
            )

            TextField(
                value = descriptionValue,
                onValueChange = { descriptionValue = it },
                modifier = Modifier
                    .padding(5.dp)
                    .fillMaxWidth()
                    .fillMaxHeight()
                    .height(70.dp),
                shape = RoundedCornerShape(14.dp),
                colors = TextFieldDefaults.colors(
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    unfocusedContainerColor = colorResource(R.color.Kerem),
                    focusedContainerColor = colorResource(R.color.Red_700),
                    focusedTextColor = Color.White,
                    unfocusedTextColor = colorResource(R.color.Red_700),
                    unfocusedLabelColor = Color.White,
                    focusedLabelColor = Color.White
                ),
                label = { Text(text = "Description") }
            )


        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddNoteTopAppBar(
    navController: NavController,
    id:Int?,
    title: String,
    description: String,
    db: DbHandler,
    context: Context
) {
    TopAppBar(
        title = {
            Text(
                text = "AddNote",
                color = Color.White,
                fontSize = 22.sp,
                fontFamily = FontFamily.Cursive,
                fontWeight = FontWeight.Bold
            )
        },
        actions = {
            IconButton(
                onClick = {

                    if (title.trim().isNotEmpty()) {
                        if (id==0){
                            MainActivity().lifecycleScope.launch {
                                withContext(Dispatchers.IO) {
                                    db.noteDao().insertNote(
                                        Notes(
                                            title = title,
                                            description = description
                                        )
                                    )
                                }
                            }
                            navController.navigate(Home())
                        }else{
                            MainActivity().lifecycleScope.launch {
                                withContext(Dispatchers.IO) {
                                    db.noteDao().updateNote(
                                        Notes(
                                            id = id!!,
                                            title = title,
                                            description = description
                                        )
                                    )
                                }
                            }
                            navController.navigate(Home())
                        }
                    } else {
                        Toast.makeText(context, "title must not be empty", Toast.LENGTH_SHORT)
                            .show()
                    }

                }
            ) {
                Icon(
                    imageVector = Icons.Filled.Done,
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
            .clip(RoundedCornerShape(20.dp)),
        navigationIcon = {
            IconButton(
                onClick = {
                    navController.navigate(Home()){
                        popUpTo<Home>{
                            inclusive=true
                        }
                    }
                }
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(30.dp).padding(end = 5.dp)
                )
            }
        }
    )
}