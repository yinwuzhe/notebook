package com.example.notebook.ui.navigation

import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.notebook.ui.screens.AddEditNoteScreen
import com.example.notebook.ui.screens.NoteDetailScreen
import com.example.notebook.ui.screens.NoteListScreen
import com.example.notebook.viewmodel.NoteViewModel

/**
 * 导航路由
 */
object Routes {
    const val NOTE_LIST = "note_list"
    const val NOTE_DETAIL = "note_detail/{noteId}"
    const val ADD_NOTE = "add_note"
    const val EDIT_NOTE = "edit_note/{noteId}"
    
    fun noteDetail(noteId: Int) = "note_detail/$noteId"
    fun editNote(noteId: Int) = "edit_note/$noteId"
}

/**
 * 导航图配置
 */
@Composable
fun NoteNavGraph(
    navController: NavHostController,
    viewModel: NoteViewModel = viewModel()
) {
    val notes by viewModel.notes.collectAsState()
    val currentNote by viewModel.currentNote.collectAsState()
    
    NavHost(
        navController = navController,
        startDestination = Routes.NOTE_LIST
    ) {
        // 笔记列表
        composable(Routes.NOTE_LIST) {
            NoteListScreen(
                notes = notes,
                onNoteClick = { note ->
                    navController.navigate(Routes.noteDetail(note.id))
                },
                onAddClick = {
                    viewModel.clearCurrentNote()
                    navController.navigate(Routes.ADD_NOTE)
                }
            )
        }
        
        // 笔记详情
        composable(
            route = Routes.NOTE_DETAIL,
            arguments = listOf(
                navArgument("noteId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val noteId = backStackEntry.arguments?.getInt("noteId") ?: return@composable
            
            LaunchedEffect(noteId) {
                viewModel.getNoteById(noteId)
            }
            
            currentNote?.let { note ->
                NoteDetailScreen(
                    note = note,
                    onEdit = {
                        navController.navigate(Routes.editNote(note.id))
                    },
                    onDelete = {
                        viewModel.deleteNote(note) {
                            navController.popBackStack()
                        }
                    },
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }
        }
        
        // 添加笔记
        composable(Routes.ADD_NOTE) {
            AddEditNoteScreen(
                note = null,
                onSave = { note ->
                    viewModel.saveNote(note) {
                        navController.popBackStack()
                    }
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }
        
        // 编辑笔记
        composable(
            route = Routes.EDIT_NOTE,
            arguments = listOf(
                navArgument("noteId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val noteId = backStackEntry.arguments?.getInt("noteId") ?: return@composable
            
            LaunchedEffect(noteId) {
                viewModel.getNoteById(noteId)
            }
            
            currentNote?.let { note ->
                AddEditNoteScreen(
                    note = note,
                    onSave = { updatedNote ->
                        viewModel.saveNote(updatedNote) {
                            navController.popBackStack()
                        }
                    },
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}