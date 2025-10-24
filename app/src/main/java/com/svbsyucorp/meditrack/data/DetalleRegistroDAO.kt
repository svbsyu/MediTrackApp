package com.svbsyucorp.meditrack.data

import android.annotation.SuppressLint
import android.content.ContentValues
import android.content.Context
import com.svbsyucorp.meditrack.entity.DetalleRegistro

class DetalleRegistroDAO(context: Context) {
    private val dbHelper = AppDatabaseHelper(context)

    /**
     * Función: Insertar nuevo detalle de registro
     */
    fun insertar(registro: DetalleRegistro): Long {
        val db = dbHelper.writableDatabase
        val valores = ContentValues().apply {
            put("nombres_apellidos", registro.nomApe)
            put("edad", registro.edad)
            put("peso", registro.peso)
            put("altura", registro.altura)
            put("presion_arterial", registro.presion)
            put("comentario", registro.comentario)
            put("imc", registro.imc)
            put("fecha_hora_registro", registro.fecha)
        }
        // Inserta los valores en la tabla correcta y retorna el resultado
        return db.insert("detalle_registro", null, valores)
    }

    /**
     * Función: Listar todos los detalles de registro
     */
    @SuppressLint("Range")
    fun listar(): ArrayList<DetalleRegistro> {
        val lista = ArrayList<DetalleRegistro>()
        val db = dbHelper.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM detalle_registro ORDER BY id_detalle_registro DESC", null)
        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getInt(cursor.getColumnIndex("id_detalle_registro"))
                val nomApe = cursor.getString(cursor.getColumnIndex("nombres_apellidos"))
                val edad = cursor.getInt(cursor.getColumnIndex("edad"))
                val peso = cursor.getDouble(cursor.getColumnIndex("peso"))
                val altura = cursor.getDouble(cursor.getColumnIndex("altura"))
                val presion = cursor.getString(cursor.getColumnIndex("presion_arterial"))
                val comentario = cursor.getString(cursor.getColumnIndex("comentario"))
                val imc = cursor.getDouble(cursor.getColumnIndex("imc"))
                val fecha = cursor.getString(cursor.getColumnIndex("fecha_hora_registro"))

                val detalleRegistro = DetalleRegistro(id, nomApe, edad, peso, altura, presion, comentario, imc, fecha)
                lista.add(detalleRegistro)
            } while (cursor.moveToNext())
        }
        cursor.close()
        return lista
    }
    
    /**
     * Función: Eliminar un detalle de registro
     */
    fun eliminar(id: Int) {
        val db = dbHelper.writableDatabase
        db.delete("detalle_registro", "id_detalle_registro = ?", arrayOf(id.toString()))
    }
}