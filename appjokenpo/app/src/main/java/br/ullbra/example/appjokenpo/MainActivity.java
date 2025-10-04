package br.ullbra.example.appjokenpo;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;


public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Button btnReiniciar;


        btnReiniciar = findViewById(R.id.btnReiniciar);

        btnReiniciar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                reiniciarJogo();
            }
        });

    }

    public void selecionadoPedra(View view) {
        this.opcaoSelecionado("pedra");
    }

    public void selecionadoPapel(View view) {
        this.opcaoSelecionado("papel");
    }

    public void selecionadoTesoura(View view) {
        this.opcaoSelecionado("tesoura");
    }

    int pontuacaoJogador;
    int pontuacaoApp;

    public void atualizarPlacar() {
        TextView txtPlacar = findViewById(R.id.txtPlacar);

        txtPlacar.setText("Jogador: " + pontuacaoJogador + " - App: " + pontuacaoApp);
    }

    public void reiniciarJogo() {
        pontuacaoJogador = 0;
        pontuacaoApp = 0;
        atualizarPlacar();
        ImageView imageResultado = findViewById(R.id.imgApp);
        imageResultado.setImageResource(R.drawable.redondo);

    }




    public void opcaoSelecionado(String opcaoSelecionada) {
        ImageView imageResultado = findViewById(R.id.imgApp);
        TextView txtResult = findViewById(R.id.txtResultado);

        String opcoes[] = {"pedra", "papel", "tesoura"};
        String opcaoApp = opcoes[new Random().nextInt(3)];

        switch (opcaoApp) {
            case "pedra":
                imageResultado.setImageResource(R.drawable.pedra);
                break;
            case "papel":
                imageResultado.setImageResource(R.drawable.papel);
                break;
            case "tesoura":
                imageResultado.setImageResource(R.drawable.tesoura);
                break;
        }

        if ((opcaoSelecionada.equals("pedra") && opcaoApp.equals("papel")) || (opcaoSelecionada.equals("papel") && opcaoApp.equals("tesoura")) || (opcaoSelecionada.equals("tesoura") && opcaoApp.equals("pedra"))) {
             pontuacaoApp++;
            atualizarPlacar();
            txtResult.setText("Resultado: Você PERDEU... :(");
        } else if ((opcaoSelecionada.equals("pedra") && opcaoApp.equals("tesoura")) || (opcaoSelecionada.equals("papel") && opcaoApp.equals("pedra")) || (opcaoSelecionada.equals("tesoura") && opcaoApp.equals("papel"))) {
            pontuacaoJogador++;
            atualizarPlacar();
            txtResult.setText("Resultado: Você GANHOU... ;D");
        } else {
            txtResult.setText("Resultado: Vocês EMPATARAM... :|");
        }
    }
}
