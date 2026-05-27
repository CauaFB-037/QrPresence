package com.example.qrpresence;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    // NOME DO BANCO
    private static final String DATABASE_NAME = "qrpresence.db";

    // VERSÃO
    private static final int DATABASE_VERSION = 1;

    // TABELA
    private static final String TABLE_PRESENCAS = "presencas";

    // CAMPOS
    private static final String COL_ID = "id";
    private static final String COL_NOME = "nome";
    private static final String COL_AULA = "aula";
    private static final String COL_DATA = "data";
    private static final String COL_HORA = "hora";

    // CONSTRUTOR
    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    // CRIA TABELA
    @Override
    public void onCreate(SQLiteDatabase db) {

        String sql = "CREATE TABLE " + TABLE_PRESENCAS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NOME + " TEXT, " +
                COL_AULA + " TEXT, " +
                COL_DATA + " TEXT, " +
                COL_HORA + " TEXT)";

        db.execSQL(sql);
    }

    // ATUALIZA BANCO
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PRESENCAS);

        onCreate(db);
    }

    // SALVAR PRESENÇA
    public boolean salvarPresenca(
            String nome,
            String aula,
            String data,
            String hora
    ) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(COL_NOME, nome);
        values.put(COL_AULA, aula);
        values.put(COL_DATA, data);
        values.put(COL_HORA, hora);

        long resultado =
                db.insert(TABLE_PRESENCAS, null, values);

        return resultado != -1;
    }
}