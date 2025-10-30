package com.husna083.post4


import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "warga.db"
        private const val DATABASE_VERSION = 1
        private const val TABLE_NAME = "warga"
        private const val COL_ID = "id"
        private const val COL_NAMA = "nama"
        private const val COL_NIK = "nik"
        private const val COL_KAB = "kabupaten"
        private const val COL_KEC = "kecamatan"
        private const val COL_DESA = "desa"
        private const val COL_RT = "rt"
        private const val COL_RW = "rw"
        private const val COL_GENDER = "gender"
        private const val COL_STATUS = "status"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = """
            CREATE TABLE $TABLE_NAME (
                $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_NAMA TEXT,
                $COL_NIK TEXT,
                $COL_KAB TEXT,
                $COL_KEC TEXT,
                $COL_DESA TEXT,
                $COL_RT TEXT,
                $COL_RW TEXT,
                $COL_GENDER TEXT,
                $COL_STATUS TEXT
            )
        """.trimIndent()
        db.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    fun insertData(
        nama: String,
        nik: String,
        kab: String,
        kec: String,
        desa: String,
        rt: String,
        rw: String,
        gender: String,
        status: String
    ): Boolean {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COL_NAMA, nama)
            put(COL_NIK, nik)
            put(COL_KAB, kab)
            put(COL_KEC, kec)
            put(COL_DESA, desa)
            put(COL_RT, rt)
            put(COL_RW, rw)
            put(COL_GENDER, gender)
            put(COL_STATUS, status)
        }
        val result = db.insert(TABLE_NAME, null, values)
        return result != -1L
    }

    fun getAllData(): List<String> {
        val list = mutableListOf<String>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM $TABLE_NAME", null)
        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID))
                val nama = cursor.getString(cursor.getColumnIndexOrThrow(COL_NAMA))
                val nik = cursor.getString(cursor.getColumnIndexOrThrow(COL_NIK))
                val kab = cursor.getString(cursor.getColumnIndexOrThrow(COL_KAB))
                val kec = cursor.getString(cursor.getColumnIndexOrThrow(COL_KEC))
                val desa = cursor.getString(cursor.getColumnIndexOrThrow(COL_DESA))
                val rt = cursor.getString(cursor.getColumnIndexOrThrow(COL_RT))
                val rw = cursor.getString(cursor.getColumnIndexOrThrow(COL_RW))
                val gender = cursor.getString(cursor.getColumnIndexOrThrow(COL_GENDER))
                val status = cursor.getString(cursor.getColumnIndexOrThrow(COL_STATUS))

                val data = """
                    $id. $nama ($gender) - $status
                    NIK: $nik
                    Alamat: RT $rt/RW $rw, $desa, $kec, $kab
                    
                """.trimIndent()
                list.add(data)
            } while (cursor.moveToNext())
        }
        cursor.close()
        return list
    }

    fun deleteAllData() {
        val db = writableDatabase
        db.execSQL("DELETE FROM $TABLE_NAME")
    }
}