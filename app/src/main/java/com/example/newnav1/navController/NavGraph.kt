package com.example.newnav1.navController

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.newnav1.navController.screens.AddNoteScreen
import com.example.newnav1.navController.screens.DeletedNotesScreen
import com.example.newnav1.navController.screens.HomeScreen
import kotlinx.serialization.Serializable

@Composable
fun MyNav(context: Context){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Home()
    ){
        composable<Home> {
            val args = it.toRoute<Home>()
            HomeScreen(navController, context = context)
        }

        composable<AddNote> {
            val  args = it.toRoute<AddNote>()
            AddNoteScreen(
                id = args.id,
                title = args.title,
                description = args.description,
                navController = navController,
                context = context
            )
        }
        composable<DeletedNote> {
            val args = it.toRoute<DeletedNote>()
            DeletedNotesScreen(
                navController = navController,
                context = context
            )
        }

    }
}

@Serializable
data class Home(
    val id : Int? = 0,
    val title :String? = "",
    val description : String? = ""
)

@Serializable
data class AddNote(
    val id : Int? = 0,
    val title :String?="" ,
    val description : String?=""
)

@Serializable
data class DeletedNote(
    val id : Int? = 0,
    val title :String? = "",
    val description : String? = ""
)