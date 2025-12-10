package com.example.notebook.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.notebook.data.local.Note
import com.example.notebook.data.local.NoteDatabase
import com.example.notebook.data.repository.NoteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * 笔记 ViewModel
 * 管理 UI 状态和业务逻辑
 */
class NoteViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository: NoteRepository
    
    // 所有笔记列表
    private val _notes = MutableStateFlow<List<Note>>(emptyList())
    val notes: StateFlow<List<Note>> = _notes.asStateFlow()
    
    // 当前选中的笔记
    private val _currentNote = MutableStateFlow<Note?>(null)
    val currentNote: StateFlow<Note?> = _currentNote.asStateFlow()
    
    // 加载状态
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    // 错误信息
    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()
    
    init {
        val noteDao = NoteDatabase.getDatabase(application).noteDao()
        repository = NoteRepository(noteDao)
        loadNotes()
    }
    
    /**
     * 加载所有笔记
     */
    private fun loadNotes() {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                repository.getAllNotes().collect { noteList ->
                    _notes.value = noteList
                }
            } catch (e: Exception) {
                _errorMessage.value = "加载笔记失败: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    /**
     * 根据ID获取笔记
     */
    fun getNoteById(id: Int) {
        viewModelScope.launch {
            try {
                val note = repository.getNoteById(id)
                _currentNote.value = note
            } catch (e: Exception) {
                _errorMessage.value = "获取笔记失败: ${e.message}"
            }
        }
    }
    
    /**
     * 保存笔记（新建或更新）
     */
    fun saveNote(note: Note, onSuccess: () -> Unit = {}) {
        viewModelScope.launch {
            try {
                if (note.id == 0) {
                    // 新建笔记
                    repository.insertNote(note)
                } else {
                    // 更新笔记
                    repository.updateNote(note)
                }
                onSuccess()
            } catch (e: Exception) {
                _errorMessage.value = "保存笔记失败: ${e.message}"
            }
        }
    }
    
    /**
     * 删除笔记
     */
    fun deleteNote(note: Note, onSuccess: () -> Unit = {}) {
        viewModelScope.launch {
            try {
                repository.deleteNote(note)
                onSuccess()
            } catch (e: Exception) {
                _errorMessage.value = "删除笔记失败: ${e.message}"
            }
        }
    }
    
    /**
     * 根据ID删除笔记
     */
    fun deleteNoteById(id: Int, onSuccess: () -> Unit = {}) {
        viewModelScope.launch {
            try {
                repository.deleteNoteById(id)
                onSuccess()
            } catch (e: Exception) {
                _errorMessage.value = "删除笔记失败: ${e.message}"
            }
        }
    }
    
    /**
     * 搜索笔记
     */
    fun searchNotes(query: String) {
        viewModelScope.launch {
            try {
                repository.searchNotes(query).collect { noteList ->
                    _notes.value = noteList
                }
            } catch (e: Exception) {
                _errorMessage.value = "搜索笔记失败: ${e.message}"
            }
        }
    }
    
    /**
     * 清除错误信息
     */
    fun clearError() {
        _errorMessage.value = null
    }
    
    /**
     * 清除当前笔记
     */
    fun clearCurrentNote() {
        _currentNote.value = null
    }
}