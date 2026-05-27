package com.example.qrpresence;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.zxing.integration.android.IntentIntegrator;
import com.google.zxing.integration.android.IntentResult;

public class ProfessorActivity extends AppCompatActivity {

    private ImageButton btnVoltarProfessor;

    private CardView cardHistorico;

    private TextInputEditText editAula;

    private MaterialButton btnIniciarChamada;

    private TextView txtNomeAula;

    private TextView txtQuantidade;

    private TextView txtUltimoAluno;

    private int quantidadePresencas = 0;

    private String nomeAulaAtual = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_professor);

        btnVoltarProfessor =
                findViewById(R.id.btnVoltarProfessor);

        cardHistorico =
                findViewById(R.id.cardHistorico);

        editAula =
                findViewById(R.id.editAula);

        btnIniciarChamada =
                findViewById(R.id.btnIniciarChamada);

        txtNomeAula =
                findViewById(R.id.txtNomeAula);

        txtQuantidade =
                findViewById(R.id.txtQuantidade);

        txtUltimoAluno =
                findViewById(R.id.txtUltimoAluno);

        // BOTÃO VOLTAR
        btnVoltarProfessor.setOnClickListener(v -> {
            finish();
        });

        // HISTÓRICO
        cardHistorico.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            ProfessorActivity.this,
                            HistoricoActivity.class
                    );

            startActivity(intent);
        });

        // INICIAR CHAMADA
        btnIniciarChamada.setOnClickListener(v -> {

            String aula =
                    editAula.getText()
                            .toString()
                            .trim();

            if (aula.isEmpty()) {

                editAula.setError(
                        "Digite o nome da aula"
                );

                return;
            }

            nomeAulaAtual = aula;

            txtNomeAula.setText(
                    "Aula: " + aula
            );

            abrirScanner();
        });
    }

    // ABRIR SCANNER
    private void abrirScanner() {

        IntentIntegrator integrator =
                new IntentIntegrator(this);

        integrator.setDesiredBarcodeFormats(
                IntentIntegrator.QR_CODE
        );

        integrator.setPrompt(
                "Escaneie o QR do aluno"
        );

        integrator.setBeepEnabled(true);

        integrator.setBarcodeImageEnabled(false);

        integrator.initiateScan();
    }

    // RESULTADO DO SCANNER
    @Override
    protected void onActivityResult(
            int requestCode,
            int resultCode,
            Intent data
    ) {

        super.onActivityResult(
                requestCode,
                resultCode,
                data
        );

        IntentResult result =
                IntentIntegrator.parseActivityResult(
                        requestCode,
                        resultCode,
                        data
                );

        if (result != null) {

            if (result.getContents() == null) {

                Toast.makeText(
                        this,
                        "Scanner cancelado",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                String nomeAluno =
                        result.getContents();

                quantidadePresencas++;

                txtQuantidade.setText(
                        quantidadePresencas
                                + " alunos presentes"
                );

                txtUltimoAluno.setText(
                        nomeAluno
                );

                // DATA
                java.text.SimpleDateFormat dataFormat =
                        new java.text.SimpleDateFormat(
                                "dd/MM/yyyy"
                        );

                java.text.SimpleDateFormat horaFormat =
                        new java.text.SimpleDateFormat(
                                "HH:mm"
                        );

                java.util.Date dataAtual =
                        new java.util.Date();

                String dataPresenca =
                        dataFormat.format(dataAtual);

                String horaPresenca =
                        horaFormat.format(dataAtual);

                // SQLITE
                DatabaseHelper db =
                        new DatabaseHelper(this);

                boolean salvou =
                        db.salvarPresenca(
                                nomeAluno,
                                nomeAulaAtual,
                                dataPresenca,
                                horaPresenca
                        );

                if (salvou) {

                    Toast.makeText(
                            this,
                            nomeAluno
                                    + " registrado com sucesso!",
                            Toast.LENGTH_LONG
                    ).show();

                } else {

                    Toast.makeText(
                            this,
                            "Erro ao salvar presença",
                            Toast.LENGTH_LONG
                    ).show();
                }

                // CONTINUAR ESCANEANDO
                abrirScanner();
            }
        }
    }
}