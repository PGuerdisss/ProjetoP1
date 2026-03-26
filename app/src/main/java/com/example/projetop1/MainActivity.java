package com.example.projetop1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Button btnMegasena, btnImc, btnJokenpo, btnQuestionario;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        btnImc = findViewById(R.id.btnImc);
        btnMegasena = findViewById(R.id.btnMegasena);
        btnJokenpo = findViewById(R.id.btnJokenpo);
        btnQuestionario = findViewById(R.id.btnQuestionario);

        btnImc.setOnClickListener(new View.OnClickListener(){

            @Override
                    public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, Imc.class);
                startActivity(intent);
            }
        });

        btnMegasena.setOnClickListener(new View.OnClickListener(){

            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, MegaSena.class);
                startActivity(intent);
            }
        });

        btnJokenpo.setOnClickListener(new View.OnClickListener(){

            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, Jokenpo.class);
                startActivity(intent);
            }
        });

        btnQuestionario.setOnClickListener(new View.OnClickListener(){

            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, QuestionarioFelicidade.class);
                startActivity(intent);
            }
        });




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}