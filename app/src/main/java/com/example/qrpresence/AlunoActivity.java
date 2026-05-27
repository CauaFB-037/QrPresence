package com.example.qrpresence;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.Spanned;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.common.BitMatrix;

public class AlunoActivity extends AppCompatActivity {

    private ImageButton btnVoltar2;

    private MaterialButton btnGerarQrAluno;

    private CardView cardHistorico;

    private TextInputEditText editNome;

    private ImageView imgQrAluno;

    private TextView txtQrAluno;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_aluno);

        btnVoltar2 = findViewById(R.id.btnVoltar2);

        btnGerarQrAluno =
                findViewById(R.id.btnGerarQrAluno);

        cardHistorico =
                findViewById(R.id.cardHistorico);

        editNome =
                findViewById(R.id.editNome);

        imgQrAluno =
                findViewById(R.id.imgQrAluno);

        txtQrAluno =
                findViewById(R.id.txtQrAluno);

        // FILTRO SOMENTE LETRAS
        InputFilter filtroLetras = new InputFilter() {

            @Override
            public CharSequence filter(
                    CharSequence source,
                    int start,
                    int end,
                    Spanned dest,
                    int dstart,
                    int dend
            ) {

                for (int i = start; i < end; i++) {

                    if (!Character.isLetter(source.charAt(i))
                            && !Character.isSpaceChar(source.charAt(i))) {

                        return "";
                    }
                }

                return null;
            }
        };

        editNome.setFilters(
                new InputFilter[]{filtroLetras}
        );

        // BOTÃO VOLTAR
        btnVoltar2.setOnClickListener(v -> {
            finish();
        });

        // HISTÓRICO
        cardHistorico.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            AlunoActivity.this,
                            HistoricoActivity.class
                    );

            startActivity(intent);
        });

        // GERAR QR
        btnGerarQrAluno.setOnClickListener(v -> {

            String nome =
                    editNome.getText()
                            .toString()
                            .trim();

            if (nome.isEmpty()) {

                Toast.makeText(
                        this,
                        "Digite seu nome",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            // GERAR QR
            Bitmap qr =
                    gerarQRCode(nome);

            imgQrAluno.setImageBitmap(qr);

            txtQrAluno.setText(nome);

            // DATA E HORA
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

            // SALVAR HISTÓRICO DO ALUNO
            DatabaseHelper db =
                    new DatabaseHelper(this);

            boolean salvou =
                    db.salvarPresenca(
                            nome,
                            "QR Gerado",
                            dataPresenca,
                            horaPresenca
                    );

            if (salvou) {

                Toast.makeText(
                        this,
                        "QR Code gerado!",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                Toast.makeText(
                        this,
                        "Erro ao salvar histórico",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }

    // GERAR QR CODE
    private Bitmap gerarQRCode(String texto) {

        try {

            MultiFormatWriter writer =
                    new MultiFormatWriter();

            BitMatrix matrix =
                    writer.encode(
                            texto,
                            BarcodeFormat.QR_CODE,
                            500,
                            500
                    );

            Bitmap bitmap =
                    Bitmap.createBitmap(
                            500,
                            500,
                            Bitmap.Config.RGB_565
                    );

            for (int x = 0; x < 500; x++) {

                for (int y = 0; y < 500; y++) {

                    bitmap.setPixel(
                            x,
                            y,
                            matrix.get(x, y)
                                    ? 0xFF000000
                                    : 0xFFFFFFFF
                    );
                }
            }

            return bitmap;

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }
}