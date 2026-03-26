package com.example.projetop1;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Button;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class Jokenpo extends AppCompatActivity {

    // Variáveis de controle do placar e estado do jogo
    private int pontosPedro = 0;
    private int pontosPC = 0;
    private boolean jogoFinalizado = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_jokenpo);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void selecPedra(View view){
        this.opcaoSelecionada("pedra");
    }

    public void selecPapel(View view){
        this.opcaoSelecionada("papel");
    }

    public void selecTesoura(View view){
        this.opcaoSelecionada("tesoura");
    }

    public void opcaoSelecionada(String opcaoSelecionada){
        // Trava o jogo se a MD5 já acabou
        if (jogoFinalizado) {
            return;
        }

        ImageView imgResultado = findViewById(R.id.imgResultado);
        TextView textResultado = findViewById(R.id.textResultado);

        // Lógica - Escolha do PC:
        int numero = new Random().nextInt(3);
        String[] opcoes = {"pedra", "papel", "tesoura"};
        String opcaoPC = opcoes[numero];

        // Muda a figura (escolha do PC):
        switch (opcaoPC){
            case "pedra":
                imgResultado.setImageResource(R.drawable.pedra);
                break;
            case "papel":
                imgResultado.setImageResource(R.drawable.papel);
                break;
            case "tesoura":
                imgResultado.setImageResource(R.drawable.tesoura);
                break;
        }

        // Lógica do Jogo - Analisa quem ganhou a rodada:
        if(
                (opcaoPC.equals("tesoura") && opcaoSelecionada.equals("papel")) ||
                        (opcaoPC.equals("papel") && opcaoSelecionada.equals("pedra")) ||
                        (opcaoPC.equals("pedra") && opcaoSelecionada.equals("tesoura"))
        ){
            textResultado.setText("PC pontuou!");
            pontosPC++;
        } else if(
                (opcaoSelecionada.equals("tesoura") && opcaoPC.equals("papel")) ||
                        (opcaoSelecionada.equals("papel") && opcaoPC.equals("pedra")) ||
                        (opcaoSelecionada.equals("pedra") && opcaoPC.equals("tesoura"))
        ){
            textResultado.setText("Você pontuou!");
            pontosPedro++;
        } else {
            textResultado.setText("Empatou a rodada!");
        }

        atualizarTextosPlacar();
        verificarFimDeJogo(textResultado);
    }

    // Atualiza os TextViews na tela
    private void atualizarTextosPlacar() {
        TextView textPlacarPedro = findViewById(R.id.textPlacarPedro);
        TextView textPlacarPC = findViewById(R.id.textPlacarPc);

        textPlacarPedro.setText("Pedro: " + pontosPedro);
        textPlacarPC.setText("PC: " + pontosPC);
    }

    // Verifica se alguém atingiu 3 vitórias (Melhor de 5)
    private void verificarFimDeJogo(TextView textResultado) {
        if (pontosPedro == 3) {
            textResultado.setText("FIM DE JOGO: Pedro Venceu a MD5! 🏆");
            jogoFinalizado = true;
        } else if (pontosPC == 3) {
            textResultado.setText("FIM DE JOGO: PC Venceu a MD5! 🤖");
            jogoFinalizado = true;
        }
    }

    // Método atrelado ao botão "Reiniciar MD5"
    public void reiniciarJogo(View view) {
        pontosPedro = 0;
        pontosPC = 0;
        jogoFinalizado = false;

        TextView textResultado = findViewById(R.id.textResultado);
        ImageView imgResultado = findViewById(R.id.imgResultado);

        textResultado.setText("Escolha sua opção:");
        imgResultado.setImageResource(R.drawable.padrao); // Volta para a imagem padrão

        atualizarTextosPlacar();
    }
}