package com.example.qrpresence;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private LinearLayout btnAluno;
    private LinearLayout btnProfessor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnAluno = findViewById(R.id.btnAluno);
        btnProfessor = findViewById(R.id.btnProfessor);

        // ÁREA DO ALUNO
        btnAluno.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    AlunoActivity.class
            );

            startActivity(intent);
        });

        // ÁREA DO PROFESSOR
        btnProfessor.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    ProfessorActivity.class
            );

            startActivity(intent);
        });
    }
}