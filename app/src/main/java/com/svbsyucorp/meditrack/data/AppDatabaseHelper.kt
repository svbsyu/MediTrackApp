package com.svbsyucorp.meditrack.data

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class AppDatabaseHelper(context : Context) : SQLiteOpenHelper(context, "registro.db", null, 1) {

    override fun onCreate(db : SQLiteDatabase) {
        // Tabla DETALLE_REGISTRO
        db.execSQL("""
            CREATE TABLE detalle_registro(
                id_detalle_registro INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                nombres_apellidos TEXT,
                edad INTEGER,
                peso REAL,
                altura REAL,
                presion_arterial TEXT,
                comentario TEXT,
                imc REAL,
                fecha_hora_registro TEXT DEFAULT CURRENT_TIMESTAMP
            )
        """.trimIndent())
    }

    /**
     * Se utiliza cuando se cambia la versión de la base de datos, para reiniciar todos los datos y la estructura
     */
    override fun onUpgrade(db : SQLiteDatabase, oldVersion : Int,newVersion : Int) {
        db.execSQL("DROP TABLE IF EXISTS detalle_registro")
        onCreate(db)

        // En entornos de producción
//        if (oldVersion < 2) {
//            db.execSQL("ALTER TABLE usuario ADD COLUMN direccion TEXT")
//        }
    }
}