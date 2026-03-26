package com.example.projetop1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultadoActivity extends AppCompatActivity {

    private TextView textResumo, textIMC, textClassificacao, textMensagem;
    private Button btnVoltar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resultado);

        textResumo = findViewById(R.id.textResumo);
        textIMC = findViewById(R.id.textIMC);
        textClassificacao = findViewById(R.id.textClassificacao);
        textMensagem = findViewById(R.id.textMensagem);
        btnVoltar = findViewById(R.id.btnVoltar);

        // Recuperando os dados enviados pela MainActivity
        String nome = getIntent().getStringExtra("NOME");
        String peso = getIntent().getStringExtra("PESO");
        String altura = getIntent().getStringExtra("ALTURA");
        String imc = getIntent().getStringExtra("IMC");
        String classificacao = getIntent().getStringExtra("CLASSIFICACAO");
        String mensagem = getIntent().getStringExtra("MENSAGEM");

        // Preenchendo os componentes de texto com os dados
        textResumo.setText("Nome: " + nome + "\nPeso: " + peso + " kg\nAltura: " + altura + " m");
        textIMC.setText("IMC: " + imc);
        textClassificacao.setText(classificacao);
        textMensagem.setText(mensagem);

        // O botão voltar encerra a Activity atual
        btnVoltar.setOnClickListener(v -> finish());
    }
}