package com.example.elpanteon.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.elpanteon.data.local.dao.DiosDao
import com.example.elpanteon.data.local.dao.FavoritoDao
import com.example.elpanteon.data.local.dao.MitoDao
import com.example.elpanteon.data.local.entity.Dios
import com.example.elpanteon.data.local.entity.Favorito
import com.example.elpanteon.data.local.entity.Mito

@Database(
    entities = [Dios::class, Mito::class, Favorito::class],
    version = 3,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun diosDao(): DiosDao

    abstract fun mitoDao(): MitoDao

    abstract fun favoritoDao(): FavoritoDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        // Migración de la versión 1 a la versión 2
        // Añade la tabla favoritos
        private val MIGRATION_1_2 = object : Migration(1, 2) {

            override fun migrate(database: SupportSQLiteDatabase){
                database.execSQL(
                 """
                  CREATE TABLE IF NOT EXISTS favoritos (
                    tipo TEXT NOT NULL,
                    elementoId INTEGER NOT NULL,
                    PRIMARY KEY(tipo, elementoId)
                    )
                 """.trimIndent()
                )
            }
        }

        // Migración de la versión 2 a la versión 3
        // Identifica dioses creados por el usuario
        private val MIGRATION_2_3 = object : Migration(2, 3) {

            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL(
                    """
                    ALTER TABLE dioses
                    ADD COLUMN creadoPorUsuario INTEGER NOT NULL DEFAULT 0
                    """.trimIndent()
                )
            }
        }


        fun obtenerBaseDatos(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "glosario_database"
                ).addMigrations(MIGRATION_1_2, MIGRATION_2_3) //añadir migraciones version 2, 3
                    .build()
                    .also {
                    INSTANCE = it
                }
            }
        }
    }
}