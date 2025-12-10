package com.example.notebook.data.repository

import com.example.notebook.data.local.Note
import com.example.notebook.data.local.NoteDao
import kotlinx.coroutines.flow.Flow

/**
 * 笔记数据仓库
 * 封装数据操作，提供统一的数据访问接口
 */
class NoteRepository(private val noteDao: NoteDao) {
    
    /**
     * 获取所有笔记
     */
    fun getAllNotes(): Flow<List<Note>> {
        return noteDao.getAllNotes()
    }
    
    /**
     * 根据ID获取笔记
     */
    suspend fun getNoteById(id: Int): Note? {
        return noteDao.getNoteById(id)
    }
    
    /**
     * 插入新笔记
     */
    suspend fun insertNote(note: Note): Long {
        return noteDao.insertNote(note)
    }
    
    /**
     * 更新笔记
     */
    suspend fun updateNote(note: Note) {
        noteDao.updateNote(note.copy(updatedAt = System.currentTimeMillis()))
    }
    
    /**
     * 删除笔记
     */
    suspend fun deleteNote(note: Note) {
        noteDao.deleteNote(note)
    }
    
    /**
     * 根据ID删除笔记
     */
    suspend fun deleteNoteById(id: Int) {
        noteDao.deleteNoteById(id)
    }
    
    /**
     * 搜索笔记
     */
    fun searchNotes(query: String): Flow<List<Note>> {
        return noteDao.searchNotes(query)
    }
}