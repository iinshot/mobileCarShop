package com.example.carshopapp.data.local

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.carshopapp.data.model.Car
import com.example.carshopapp.data.model.FavoriteCar

class FavoritesDbHelper(context: Context) :
    SQLiteOpenHelper(context, DB_NAME, null, DB_VERSION) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE $TABLE (
                $COL_VIN TEXT PRIMARY KEY,
                $COL_MARK TEXT,
                $COL_MODEL TEXT,
                $COL_COLOR TEXT,
                $COL_YEAR INTEGER
            )
            """.trimIndent()
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE")
        onCreate(db)
    }

    fun add(car: Car) {
        val values = ContentValues().apply {
            put(COL_VIN, car.numberVin)
            put(COL_MARK, car.mark)
            put(COL_MODEL, car.model)
            put(COL_COLOR, car.color)
            put(COL_YEAR, car.yearCreate)
        }
        writableDatabase.insertWithOnConflict(TABLE, null, values, SQLiteDatabase.CONFLICT_REPLACE)
    }

    fun remove(vin: String) {
        writableDatabase.delete(TABLE, "$COL_VIN = ?", arrayOf(vin))
    }

    fun isFavorite(vin: String): Boolean {
        readableDatabase.rawQuery(
            "SELECT 1 FROM $TABLE WHERE $COL_VIN = ? LIMIT 1",
            arrayOf(vin)
        ).use { cursor ->
            return cursor.moveToFirst()
        }
    }

    fun getAll(): List<FavoriteCar> {
        val result = mutableListOf<FavoriteCar>()
        readableDatabase.rawQuery("SELECT * FROM $TABLE ORDER BY $COL_MARK", null).use { c ->
            val iVin = c.getColumnIndexOrThrow(COL_VIN)
            val iMark = c.getColumnIndexOrThrow(COL_MARK)
            val iModel = c.getColumnIndexOrThrow(COL_MODEL)
            val iColor = c.getColumnIndexOrThrow(COL_COLOR)
            val iYear = c.getColumnIndexOrThrow(COL_YEAR)
            while (c.moveToNext()) {
                result.add(
                    FavoriteCar(
                        numberVin = c.getString(iVin),
                        mark = c.getString(iMark),
                        model = c.getString(iModel),
                        color = c.getString(iColor),
                        yearCreate = c.getInt(iYear)
                    )
                )
            }
        }
        return result
    }

    companion object {
        private const val DB_NAME = "car_shop.db"
        private const val DB_VERSION = 1
        private const val TABLE = "favorite_cars"
        private const val COL_VIN = "number_vin"
        private const val COL_MARK = "mark"
        private const val COL_MODEL = "model"
        private const val COL_COLOR = "color"
        private const val COL_YEAR = "year_create"
    }
}
