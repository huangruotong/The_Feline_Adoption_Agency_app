package uk.ac.aber.dcs.cs31620.faa.model


import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query


@Dao

interface FostererDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(fosterer: Fosterer)

    @Query("SELECT * FROM fosterer")
    fun getAllFosterers(): LiveData<List<Fosterer>>

    @Query("SELECT * FROM fosterer WHERE id = :id")
    fun getFostererById(id: Int): LiveData<Fosterer>

}

