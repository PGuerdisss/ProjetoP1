package com.example.projetop1;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Imc extends AppCompatActivity {

    private EditText editNome, editPeso, editAltura;
    private Button btnCalcular, btnLimpar;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_imc);

        editNome = findViewById(R.id.editNome);
        editPeso = findViewById(R.id.editPeso);
        editAltura = findViewById(R.id.editAltura);
        btnCalcular = findViewById(R.id.btnCalcular);
        btnLimpar = findViewById(R.id.btnLimpar);

        // Ação do botão limpar (reseta os campos)
        btnLimpar.setOnClickListener(v -> {
            editNome.setText("");
            editPeso.setText("");
            editAltura.setText("");
            editNome.requestFocus();
        });

        // Ação do botão calcular
        btnCalcular.setOnClickListener(v -> {
            String nome = editNome.getText().toString();
            String pesoStr = editPeso.getText().toString();
            String alturaStr = editAltura.getText().toString();

            // Validação simples para evitar crash
            if (nome.isEmpty() || pesoStr.isEmpty() || alturaStr.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
                return;
            }

            double peso = Double.parseDouble(pesoStr);
            double altura = Double.parseDouble(alturaStr);
            double imc = peso / (altura * altura);

            String classificacao = "";
            String mensagem = "";

            // Lógica de classificação do IMC
            if (imc < 18.5) {
                classificacao = "Abaixo do peso";
                mensagem = "Você está abaixo do peso. Procure um nutricionista para ganhar massa com saúde!";
            } else if (imc < 25) {
                classificacao = "Peso normal";
                mensagem = "Parabéns! Você está no seu peso ideal. Continue assim!";
            } else if (imc < 30) {
                classificacao = "Sobrepeso";
                mensagem = "Você está um pouco acima do peso. Que tal iniciar uma atividade física?";
            } else {
                classificacao = "Obesidade";
                mensagem = "Cuidado com a saúde! É importante buscar acompanhamento médico.";
            }

            // Passando os dados via Intent para a tela de Resultado
            Intent intent = new Intent(Imc.this, ResultadoActivity.class);
            intent.putExtra("NOME", nome);
            intent.putExtra("PESO", pesoStr);
            intent.putExtra("ALTURA", alturaStr);
            intent.putExtra("IMC", String.format("%.2f", imc));
            intent.putExtra("CLASSIFICACAO", classificacao);
            intent.putExtra("MENSAGEM", mensagem);
            startActivity(intent);
        });
    }
}