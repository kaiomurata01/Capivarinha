package com.example.tigrinho;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {
    Random random = new Random();

    int tentativa;
    double saldo = 500;

    EditText editTextAposta;
    EditText editTextchute;
    TextView saldoTextView;
    Button resetButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextAposta = findViewById(R.id.aposta);
        editTextchute = findViewById(R.id.tentativa);
        saldoTextView = findViewById(R.id.saldo);
        resetButton = findViewById(R.id.resetButton);
        resetButton.setVisibility(View.GONE);

        atualizarSaldo();
    }

    public void enviar(View view) {
        // Gerando o número secreto aleatório entre 1 e 100
        int numSecreto = random.nextInt(100) + 1;

        int valorApostado;
        int chute;

        try {
            valorApostado = Integer.parseInt(editTextAposta.getText().toString());
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Digite um valor válido para a aposta", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            chute = Integer.parseInt(editTextchute.getText().toString());
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Digite um número válido entre 1 e 100", Toast.LENGTH_SHORT).show();
            return;
        }


        if (valorApostado > saldo) {
            Toast.makeText(this, "Saldo insuficiente para essa aposta!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (valorApostado <= 0) {
            Toast.makeText(this, "Aposta impossível de fazer", Toast.LENGTH_SHORT).show();
            return;
        }

            if (valorApostado >= 1000) {
                while (numSecreto == chute) {
                    numSecreto = random.nextInt(100) + 1;
                }
                saldo = 0;
                saldo += valorApostado;
                Toast.makeText(this, "Errou! Número era " + numSecreto, Toast.LENGTH_SHORT).show();
            }

        if (chute == numSecreto) {
            saldo += 10000;
            saldo += valorApostado;
            tentativa++;
            Toast.makeText(this, "Você acertou! Ganhou 10.000!", Toast.LENGTH_SHORT).show();
        } else {
            saldo -= valorApostado;
            tentativa++;
            Toast.makeText(this, "Errou! Número era " + numSecreto, Toast.LENGTH_SHORT).show();
        }

        if (tentativa == 3) {
            numSecreto = chute;
            saldo += 10000;
            saldo += valorApostado;
            Toast.makeText(this, "Você acertou! Ganhou 10.000!", Toast.LENGTH_SHORT).show();
            tentativa = 0;
        }


        atualizarSaldo();
    }

    private void atualizarSaldo() {
        saldoTextView.setText("Saldo: " + String.format("%.2f", saldo));

        if (saldo <= 0) {
            resetButton.setVisibility(View.VISIBLE);
        } else {
            resetButton.setVisibility(View.GONE);
        }
    }

    public void resetarJogo(View view) {
        saldo = 500;
        tentativa = 0;
        atualizarSaldo();
        Toast.makeText(this, "Jogo reiniciado!", Toast.LENGTH_SHORT).show();
    }
}
