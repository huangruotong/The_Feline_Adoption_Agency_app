package uk.ac.aber.dcs.cs31620.faa.model

import android.graphics.Region
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "fosterer")
data class Fosterer(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val phoneNumber: String,
    val region: String,
    val latitude: Double,
    val longitude: Double,
    val distanceFromfosterer: Double = 0.0,
    val imagePath: String = ""
)