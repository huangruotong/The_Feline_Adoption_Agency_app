package uk.ac.aber.dcs.cs31620.faa.datasource

import android.content.Context
import androidx.core.view.WindowInsetsCompat
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import uk.ac.aber.dcs.cs31620.faa.datasource.util.GenderConverter
import uk.ac.aber.dcs.cs31620.faa.datasource.util.LocalDateTimeConverter
import uk.ac.aber.dcs.cs31620.faa.model.Cat
import uk.ac.aber.dcs.cs31620.faa.model.CatDao
import uk.ac.aber.dcs.cs31620.faa.model.Fosterer
import uk.ac.aber.dcs.cs31620.faa.model.FostererDao
import uk.ac.aber.dcs.cs31620.faa.model.Gender
import java.time.LocalDateTime

//@Database(entities = [Cat::class], version = 1)
//TypeConverters(LocalDateTimeConverter::class, GenderConverter::class)
//abstract class FaaRoomDatabase : RoomDatabase() {
//    abstract fun catDao(): CatDao

@Database(entities = [Cat::class, Fosterer::class], version = 2, exportSchema = false)
@TypeConverters(LocalDateTimeConverter::class, GenderConverter::class)
abstract class FaaRoomDatabase : RoomDatabase(){
    abstract fun catDao(): CatDao
    abstract fun fostererDao(): FostererDao



    companion object {
        private var instance: FaaRoomDatabase? = null
        private val coroutineScope = CoroutineScope(Dispatchers.IO)

        @Synchronized
        fun getDatabase(context: Context): FaaRoomDatabase? {
            if (instance == null) {
                instance =
                    Room.databaseBuilder<FaaRoomDatabase>(
                        context.applicationContext,
                        FaaRoomDatabase::class.java,
                        "faa_database"
                    )
                        //.allowMainThreadQueries()
                        .addCallback(roomDatabaseCallback(context))
                        //.addMigrations(MIGRATION_1_2, MIGRATION_2_3)
                        .build()
            }
            return instance
        }

        private fun roomDatabaseCallback(context: Context): Callback {
            return object : Callback() {
                override fun onCreate(db: SupportSQLiteDatabase) {
                    super.onCreate(db)

                    coroutineScope.launch {
                        populateDatabase(context, getDatabase(context)!!)
                    }
                }
            }
        }

        private suspend fun populateDatabase(context: Context, instance:
        FaaRoomDatabase) {
            val upToOneYear = LocalDateTime.now().minusDays(365 / 2)
            val from1to2Years = LocalDateTime.now().minusDays(365 + (36 / 2))
            val from2to5Years = LocalDateTime.now().minusDays(365 * 3)
            val over5Years = LocalDateTime.now().minusDays(365 * 10)
            val admissionsDate = LocalDateTime.now().minusDays(60)
            val veryRecentAdmission = LocalDateTime.now()

            val upToOneYearCat = Cat(
                0,  "Tibs",  Gender.MALE,
                "Moggie",
                "Lorem ipsum dolor...",
                upToOneYear,
                veryRecentAdmission,
                "file:///android_asset/images/cat1.png",
                fostererId = 1
            )

            val from1to2YearsCat = Cat(
                0,
                "Tibs",
                Gender.MALE,
                "Moggie",
                "Lorem ipsum dolor sit amet, consectetur...",
                from1to2Years,
                admissionsDate,
                "file:///android_asset/images/cat1.png",
                fostererId = 2
            )

            val from2to5YearsCat = Cat(
                0,
                "Tibs",
                Gender.MALE,
                "Moggie",
                "Lorem ipsum dolor sit amet, consectetur...",
                from2to5Years,
                admissionsDate,
                "file:///android_asset/images/cat1.png",
                fostererId = 3
            )

            val over5YearsCat = Cat(
                0,
                "Tibs",
                Gender.MALE,
                "Moggie",
                "Lorem ipsum dolor sit amet, consectetur...",
                over5Years,
                admissionsDate,
                "file:///android_asset/images/cat1.png",
                fostererId = 4
            )

            val catList = mutableListOf(
                upToOneYearCat,
                upToOneYearCat,
                from1to2YearsCat,
                from1to2YearsCat,
                from2to5YearsCat,
                from2to5YearsCat,
                over5YearsCat,
                over5YearsCat,
                over5YearsCat
            )

            val dao = instance.catDao()
            dao.insertMultipleCats(catList)

            val fostererList = listOf(
                Fosterer(
                    name = "Ruotong",
                    phoneNumber = "0123456789",
                    region = "Ceredigion",
                    latitude = 52.415,
                    longitude = -4.083,
                    imagePath = "file:///android_assets/images/kitten_small.jpeg"
                ),
                Fosterer(
                    name = "Jane Doe",
                    phoneNumber = "0987654321",
                    region = "Ceredigion",
                    latitude = 52.415,
                    longitude = -4.085,
                    imagePath = "file:///android_res/drawable/kitten_small.png"
                )
            )

            val fostererDao = instance.fostererDao()
            fostererList.forEach{ fostererDao.insert(it)}

        }

    }

}
