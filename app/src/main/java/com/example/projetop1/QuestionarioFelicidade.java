package com.example.projetop1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class QuestionarioFelicidade extends AppCompatActivity {

    // Os Checkboxes continuam aqui para não dar erro com o XML,
    // mas não entrarão no cálculo ponderado atual.
    private CheckBox cbEstudando, cbTrabalhando, cbFolga;
    private RadioGroup rgHorasSono, rgStress;
    private Button btnSalvarFelicidade;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        // Certifique-se de que o nome do layout XML é este
        setContentView(R.layout.activity_main_questionariofelicidade);

        // 1. Ligando as variáveis aos IDs do XML
        cbEstudando = findViewById(R.id.cbEstudando);
        cbTrabalhando = findViewById(R.id.cbTrabalhando);
        cbFolga = findViewById(R.id.cbFolga);

        rgHorasSono = findViewById(R.id.rgHorasSono);
        rgStress = findViewById(R.id.rgStress);

        btnSalvarFelicidade = findViewById(R.id.btnSalvarFelicidade);

        // 2. Criando a ação do botão
        btnSalvarFelicidade.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcularNivelFelicidade();
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void calcularNivelFelicidade() {
        // Verifica se o usuário esqueceu de marcar algum RadioGroup
        if (rgHorasSono.getCheckedRadioButtonId() == -1 || rgStress.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, "Por favor, responda sobre o sono e o estresse!", Toast.LENGTH_SHORT).show();
            return;
        }

        double pesoSono = 0;
        double pesoEstresse = 0;

        // VALORAÇÃO DO SONO (S)
        int idSonoSelecionado = rgHorasSono.getCheckedRadioButtonId();
        if (idSonoSelecionado == R.id.rbSono1) {
            pesoSono = 1.0; // 0 a 3 horas
        } else if (idSonoSelecionado == R.id.rbSono2) {
            pesoSono = 3.0; // 4 a 8 horas
        } else if (idSonoSelecionado == R.id.rbSono3) {
            pesoSono = 2.0; // 9 a 12 horas (ou 8-10h no seu XML)
        }

        // VALORAÇÃO DO ESTRESSE (E)
        int idStressSelecionado = rgStress.getCheckedRadioButtonId();
        if (idStressSelecionado == R.id.rbStress1) {
            pesoEstresse = 3.0; // 0 a 3
        } else if (idStressSelecionado == R.id.rbStress2) {
            pesoEstresse = 2.0; // 4 a 7
        } else if (idStressSelecionado == R.id.rbStress3) {
            pesoEstresse = 1.0; // 8 a 10
        }

        // CÁLCULO DA FÓRMULA: Felicidade = [(S + E) / 6] * 10
        double felicidade = ((pesoSono + pesoEstresse) / 6.0) * 10.0;

        // TABELA DE CLASSIFICAÇÃO
        String classificacao;
        if (felicidade <= 2.0) {
            classificacao = "Muito Baixa (Alerta crítico) ";
        } else if (felicidade <= 4.0) {
            classificacao = "Baixa (Equilíbrio precário) ";
        } else if (felicidade <= 6.0) {
            classificacao = "Moderada (Estado neutro) ";
        } else if (felicidade <= 8.0) {
            classificacao = "Alta (Bom equilíbrio) ";
        } else {
            classificacao = "Plena (Estado ideal) ";
        }

        // Formata o número para ter apenas 1 casa decimal (Ex: 8.3)
        String notaFormatada = String.format("%.1f", felicidade);

        // Exibindo o resultado no Pop-up (AlertDialog)
        new AlertDialog.Builder(this)
                .setTitle("Seu Nível de Felicidade")
                .setMessage("Nota Final: " + notaFormatada + " / 10.0\n\nClassificação:\n" + classificacao)
                .setPositiveButton("Fechar", null)
                .show();
    }
}