package com.example.notebook.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

/**
 * 笔记数据访问对象
 * 定义数据库操作方法
 */
@Dao
interface NoteDao {
    
    /**
     * 获取所有笔记，按更新时间降序排列
     */
    @Query("SELECT * FROM notes ORDER BY updatedAt DESC")
    fun getAllNotes(): Flow<List<Note>>
    
    /**
     * 根据ID获取单个笔记
     */
    @Query("SELECT * FROM notes WHERE id = :id")
    suspend fun getNoteById(id: Int): Note?
    
    /**
     * 插入新笔记
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNote(note: Note): Long
    
    /**
     * 更新笔记
     */
    @Update
    suspend fun updateNote(note: Note)
    
    /**
     * 删除笔记
     */
    @Delete
    suspend fun deleteNote(note: Note)
    
    /**
     * 根据ID删除笔记
     */
    @Query("DELETE FROM notes WHERE id = :id")
    suspend fun deleteNoteById(id: Int)
    
    /**
     * 搜索笔记（标题或内容包含关键词）
     */
    @Query("SELECT * FROM notes WHERE title LIKE '%' || :query || '%' OR content LIKE '%' || :query || '%' ORDER BY updatedAt DESC")
    fun searchNotes(query: String): Flow<List<Note>>
}