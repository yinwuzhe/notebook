package com.example.notebook.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * 笔记实体类
 * 使用 Room 数据库存储
 */
@Entity(tableName = "notes")
data class Note(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val content: String,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)