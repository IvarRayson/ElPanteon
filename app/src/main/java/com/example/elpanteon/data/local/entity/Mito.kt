package com.example.elpanteon.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "mitos",
    foreignKeys = [
        ForeignKey(
            entity = Dios::class,
            parentColumns = ["id"],
            childColumns = ["diosId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("diosId")]
)
data class Mito(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val diosId: Int,
    val titulo: String,
    val historia: String
)