package uk.ac.aber.dcs.cs31620.faa.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.temporal.ChronoUnit

/**
 * Represents a Cat
 * @author Chris Loftus
 */
@Entity(tableName = "cats")
data class Cat(
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,
    var name: String = "",
    var gender: Gender = Gender.FEMALE,
    var breed: String = "",
    var description: String = "",
    var dob: LocalDateTime = LocalDateTime.now(),
    @ColumnInfo(name = "admission_date")
    var admissionDate: LocalDateTime = LocalDateTime.now(),
    @ColumnInfo(name = "main_image_path")
    var imagePath: String = "",
    var fostererId: Int = 0,
    var latitude: Double = 0.0,
    var longitude: Double = 0.0,
    val region: String = ""

) {

    fun isKitten(): Boolean {
        val today = LocalDateTime.now()
        val fromDays = dob.until(today, ChronoUnit.DAYS)

        return (fromDays < 365)
    }
}
