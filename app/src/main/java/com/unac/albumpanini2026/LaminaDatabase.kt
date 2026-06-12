package com.unac.albumpanini2026

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class LaminaDatabase(context: Context) :
    SQLiteOpenHelper(context, "panini.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {

        db.execSQL("""
            CREATE TABLE laminas(
                numero INTEGER PRIMARY KEY,
                nombre TEXT,
                obtenida INTEGER,
                repetidas INTEGER
            )
        """.trimIndent())

        val selecciones = arrayOf(
            "Argentina",
            "Australia",
            "Brasil",
            "Canadá",
            "Colombia",
            "Costa Rica",
            "Croacia",
            "Dinamarca",
            "Ecuador",
            "Egipto",
            "España",
            "Estados Unidos",
            "Francia",
            "Alemania",
            "Inglaterra",
            "Italia",
            "Japón",
            "Corea del Sur",
            "México",
            "Marruecos",
            "Nigeria",
            "Países Bajos",
            "Nueva Zelanda",
            "Panamá",
            "Perú",
            "Polonia",
            "Portugal",
            "Senegal",
            "Serbia",
            "Suiza",
            "Uruguay",
            "Bélgica"
        )

        var numero = 1

        for (seleccion in selecciones) {

            for (jugador in 1..18) {

                db.execSQL("""
                    INSERT INTO laminas
                    VALUES(
                        $numero,
                        '$seleccion $jugador',
                        0,
                        0
                    )
                """.trimIndent())

                numero++
            }
        }
    }

    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {
        db.execSQL("DROP TABLE IF EXISTS laminas")
        onCreate(db)
    }

    fun registrarLamina(numero: Int) {

        val cursor = readableDatabase.rawQuery(
            "SELECT obtenida,repetidas FROM laminas WHERE numero=?",
            arrayOf(numero.toString())
        )

        if (cursor.moveToFirst()) {

            val obtenida = cursor.getInt(0)
            val repetidas = cursor.getInt(1)

            val valores = ContentValues()

            if (obtenida == 0) {

                valores.put("obtenida", 1)

            } else {

                valores.put("repetidas", repetidas + 1)
            }

            writableDatabase.update(
                "laminas",
                valores,
                "numero=?",
                arrayOf(numero.toString())
            )
        }

        cursor.close()
    }

    fun obtenerPendientes(): MutableList<Lamina> {

        val lista = mutableListOf<Lamina>()

        val cursor = readableDatabase.rawQuery(
            "SELECT * FROM laminas WHERE obtenida = 0",
            null
        )

        while (cursor.moveToNext()) {

            lista.add(
                Lamina(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getInt(2),
                    cursor.getInt(3)
                )
            )
        }

        cursor.close()

        return lista
    }

    fun obtenerObtenidas(): MutableList<Lamina> {

        val lista = mutableListOf<Lamina>()

        val cursor = readableDatabase.rawQuery(
            "SELECT * FROM laminas WHERE obtenida = 1",
            null
        )

        while (cursor.moveToNext()) {

            lista.add(
                Lamina(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getInt(2),
                    cursor.getInt(3)
                )
            )
        }

        cursor.close()

        return lista
    }

    fun obtenerRepetidas(): MutableList<Lamina> {

        val lista = mutableListOf<Lamina>()

        val cursor = readableDatabase.rawQuery(
            "SELECT * FROM laminas WHERE repetidas > 0",
            null
        )

        while (cursor.moveToNext()) {

            lista.add(
                Lamina(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getInt(2),
                    cursor.getInt(3)
                )
            )
        }

        cursor.close()

        return lista
    }

    fun intercambiar(
        repetida: Int,
        nueva: Int
    ) {

        val cursor = readableDatabase.rawQuery(
            "SELECT repetidas FROM laminas WHERE numero=?",
            arrayOf(repetida.toString())
        )

        if (cursor.moveToFirst()) {

            val cantidad = cursor.getInt(0)

            if (cantidad > 0) {

                val valores = ContentValues()
                valores.put("repetidas", cantidad - 1)

                writableDatabase.update(
                    "laminas",
                    valores,
                    "numero=?",
                    arrayOf(repetida.toString())
                )

                registrarLamina(nueva)
            }
        }

        cursor.close()
    }
}