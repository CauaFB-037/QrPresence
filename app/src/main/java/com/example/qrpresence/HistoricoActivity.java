package com.example.qrpresence;

import android.app.AlertDialog;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class HistoricoActivity extends AppCompatActivity {

    private ImageButton btnVoltarHistorico;
    private LinearLayout layoutHistorico;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historico);

        btnVoltarHistorico =
                findViewById(R.id.btnVoltarHistorico);

        layoutHistorico =
                findViewById(R.id.layoutHistorico);

        // VOLTAR
        btnVoltarHistorico.setOnClickListener(v -> {
            finish();
        });

        carregarHistorico();
    }

    private void carregarHistorico() {

        DatabaseHelper dbHelper =
                new DatabaseHelper(this);

        SQLiteDatabase db =
                dbHelper.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM presencas ORDER BY id DESC",
                null
        );

        if (cursor.moveToFirst()) {

            do {

                int id =
                        cursor.getInt(
                                cursor.getColumnIndexOrThrow("id")
                        );

                String nome =
                        cursor.getString(
                                cursor.getColumnIndexOrThrow("nome")
                        );

                String aula =
                        cursor.getString(
                                cursor.getColumnIndexOrThrow("aula")
                        );

                String data =
                        cursor.getString(
                                cursor.getColumnIndexOrThrow("data")
                        );

                String hora =
                        cursor.getString(
                                cursor.getColumnIndexOrThrow("hora")
                        );

                criarCard(
                        id,
                        nome,
                        aula,
                        data,
                        hora
                );

            } while (cursor.moveToNext());
        }

        cursor.close();
    }

    private void criarCard(
            int id,
            String nome,
            String aula,
            String data,
            String hora
    ) {

        // CARD
        CardView card = new CardView(this);

        LinearLayout.LayoutParams cardParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        cardParams.setMargins(0, 25, 0, 0);

        card.setLayoutParams(cardParams);

        card.setRadius(25);

        card.setCardBackgroundColor(
                Color.parseColor("#171717")
        );

        // CONTAINER PRINCIPAL
        LinearLayout container =
                new LinearLayout(this);

        container.setOrientation(
                LinearLayout.VERTICAL
        );

        container.setPadding(
                40,
                40,
                40,
                40
        );

        // TOPO
        LinearLayout topo =
                new LinearLayout(this);

        topo.setOrientation(
                LinearLayout.HORIZONTAL
        );

        topo.setLayoutParams(
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                )
        );

        // NOME
        TextView txtNome =
                new TextView(this);

        LinearLayout.LayoutParams nomeParams =
                new LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        1
                );

        txtNome.setLayoutParams(nomeParams);

        txtNome.setText(nome);

        txtNome.setTextColor(Color.WHITE);

        txtNome.setTextSize(24);

        txtNome.setTypeface(
                null,
                Typeface.BOLD
        );

        // BOTÃO LIXEIRA
        ImageButton btnExcluir =
                new ImageButton(this);

        btnExcluir.setImageResource(
                android.R.drawable.ic_menu_delete
        );

        btnExcluir.setBackgroundColor(
                Color.TRANSPARENT
        );

        btnExcluir.setColorFilter(
                Color.WHITE
        );

        btnExcluir.setOnClickListener(v -> {

            new AlertDialog.Builder(this)
                    .setTitle("Excluir presença")
                    .setMessage("Deseja apagar este registro?")
                    .setPositiveButton("Sim", (dialog, which) -> {

                        DatabaseHelper dbHelper =
                                new DatabaseHelper(this);

                        SQLiteDatabase db =
                                dbHelper.getWritableDatabase();

                        db.delete(
                                "presencas",
                                "id=?",
                                new String[]{
                                        String.valueOf(id)
                                }
                        );

                        layoutHistorico.removeView(card);

                        Toast.makeText(
                                this,
                                "Registro apagado",
                                Toast.LENGTH_SHORT
                        ).show();

                    })
                    .setNegativeButton("Cancelar", null)
                    .show();

        });

        // AULA
        TextView txtAula =
                new TextView(this);

        txtAula.setText(aula);

        txtAula.setTextColor(
                Color.parseColor("#A970FF")
        );

        txtAula.setTextSize(18);

        txtAula.setPadding(0, 15, 0, 0);

        // DATA E HORA
        TextView txtDataHora =
                new TextView(this);

        txtDataHora.setText(
                data + " • " + hora
        );

        txtDataHora.setTextColor(
                Color.WHITE
        );

        txtDataHora.setTextSize(14);

        txtDataHora.setPadding(0, 20, 0, 0);

        // STATUS
        TextView txtStatus =
                new TextView(this);

        txtStatus.setText("CONFIRMADA");

        txtStatus.setTextColor(
                Color.parseColor("#00FF88")
        );

        txtStatus.setTextSize(12);

        txtStatus.setTypeface(
                null,
                Typeface.BOLD
        );

        txtStatus.setPadding(0, 20, 0, 0);

        // ADICIONA TOPO
        topo.addView(txtNome);
        topo.addView(btnExcluir);

        // ADICIONA ELEMENTOS
        container.addView(topo);
        container.addView(txtAula);
        container.addView(txtDataHora);
        container.addView(txtStatus);

        card.addView(container);

        layoutHistorico.addView(card);
    }
}