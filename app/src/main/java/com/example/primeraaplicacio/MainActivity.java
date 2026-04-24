package com.example.primeraaplicacio;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

/**
 * MainActivity - Aplicació APP1_2025_26 per realitzar operacions matemàtiques
 * L'aplicació permet fer operacions entre dos números: suma, resta, multiplicació, divisió, potència i mòdul
 */
public class MainActivity extends AppCompatActivity {

    // Declaració de variables de la interfície
    private EditText etNum1;
    private EditText etNum2;
    private TextView tvResultat;
    private Button btnSuma;
    private Button btnResta;
    private Button btnMultiplicacio;
    private Button btnDivisio;
    private Button btnPotencia;
    private Button btnModul;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inicialitzar els elements de la interfície
        inicialitzarElements();

        // Configurar els listeners dels botons
        configurarListeners();
    }

    /**
     * Inicialitza totes les variables de la interfície d'usuari
     * Assigna els IDs dels elements visuals a les variables
     */
    private void inicialitzarElements() {
        etNum1 = findViewById(R.id.etNum1);
        etNum2 = findViewById(R.id.etNum2);
        tvResultat = findViewById(R.id.tvResultat);
        btnSuma = findViewById(R.id.btnSuma);
        btnResta = findViewById(R.id.btnResta);
        btnMultiplicacio = findViewById(R.id.btnMultiplicacio);
        btnDivisio = findViewById(R.id.btnDivisio);
        btnPotencia = findViewById(R.id.btnPotencia);
        btnModul = findViewById(R.id.btnModul);
    }

    /**
     * Configura els listeners (accions) de cada botó d'operació
     * Quan l'usuari fa clic a un botó, s'executa l'operació corresponent
     */
    private void configurarListeners() {
        btnSuma.setOnClickListener(v -> realizarSuma());
        btnResta.setOnClickListener(v -> realizarResta());
        btnMultiplicacio.setOnClickListener(v -> realizarMultiplicacio());
        btnDivisio.setOnClickListener(v -> realizarDivisio());
        btnPotencia.setOnClickListener(v -> realizarPotencia());
        btnModul.setOnClickListener(v -> realizarModul());
    }

    /**
     * Obté els dos números del formulari
     * @return array de doubles amb els dos números si són vàlids, null si hi ha error
     */
    private double[] obtenirNumeros() {
        try {
            // Obtenim els valors dels camps de text
            String num1Text = etNum1.getText().toString().trim();
            String num2Text = etNum2.getText().toString().trim();

            // Validem que no estiguin buits
            if (num1Text.isEmpty() || num2Text.isEmpty()) {
                mostrarError("Si us plau, introduïx tots dos números");
                return null;
            }

            // Convertim a Double
            double num1 = Double.parseDouble(num1Text);
            double num2 = Double.parseDouble(num2Text);

            return new double[]{num1, num2};
        } catch (NumberFormatException e) {
            mostrarError("Els números no són vàlids. Introduïx números enters o decimals");
            return null;
        }
    }

    /**
     * Realitza l'operació de suma entre els dos números
     */
    private void realizarSuma() {
        double[] numeros = obtenirNumeros();
        if (numeros == null) return;

        double resultat = numeros[0] + numeros[1];
        mostrarResultat(resultat, "+");
    }

    /**
     * Realitza l'operació de resta entre els dos números
     */
    private void realizarResta() {
        double[] numeros = obtenirNumeros();
        if (numeros == null) return;

        double resultat = numeros[0] - numeros[1];
        mostrarResultat(resultat, "-");
    }

    /**
     * Realitza l'operació de multiplicació entre els dos números
     */
    private void realizarMultiplicacio() {
        double[] numeros = obtenirNumeros();
        if (numeros == null) return;

        double resultat = numeros[0] * numeros[1];
        mostrarResultat(resultat, "*");
    }

    /**
     * Realitza l'operació de divisió entre els dos números
     * Valida que el divisor no sigui zero
     */
    private void realizarDivisio() {
        double[] numeros = obtenirNumeros();
        if (numeros == null) return;

        // Validem que el divisor no sigui zero
        if (numeros[1] == 0.0) {
            mostrarError("No es pot dividir entre zero!");
            tvResultat.setText("Error: Divisió per zero");
            return;
        }

        double resultat = numeros[0] / numeros[1];
        mostrarResultat(resultat, "/");
    }

    /**
     * Realitza l'operació de potència (elevació)
     * Calcula el primer número elevat al segon número
     */
    private void realizarPotencia() {
        double[] numeros = obtenirNumeros();
        if (numeros == null) return;

        double resultat = Math.pow(numeros[0], numeros[1]);
        mostrarResultat(resultat, "^");
    }

    /**
     * Realitza l'operació de mòdul (residu de la divisió)
     * Calcula el residu de dividir el primer número entre el segon
     */
    private void realizarModul() {
        double[] numeros = obtenirNumeros();
        if (numeros == null) return;

        // Validem que el divisor no sigui zero
        if (numeros[1] == 0.0) {
            mostrarError("No es pot fer mòdul entre zero!");
            tvResultat.setText("Error: Mòdul per zero");
            return;
        }

        double resultat = numeros[0] % numeros[1];
        mostrarResultat(resultat, "%");
    }

    /**
     * Mostra el resultat de l'operació a la pantalla
     * @param resultat El valor del resultat
     * @param operacio El símbol de l'operació realitzada
     */
    private void mostrarResultat(double resultat, String operacio) {
        // Formatem el resultat per eliminar decimals si són .0
        String resultatFormateado;
        if (resultat == (long) resultat) {
            resultatFormateado = String.valueOf((long) resultat);
        } else {
            resultatFormateado = String.format("%.4f", resultat);
        }

        // Mostrem el resultat a la pantalla
        tvResultat.setText(resultatFormateado);

        // Mostrem un missatge emergent amb l'operació realitzada
        String toastMessage = "Operació: " + etNum1.getText() + " " + operacio + " " + etNum2.getText() + " = " + resultatFormateado;
        Toast.makeText(this, toastMessage, Toast.LENGTH_SHORT).show();
    }

    /**
     * Mostra un missatge d'error a l'usuari
     * @param missatge El text del missatge d'error
     */
    private void mostrarError(String missatge) {
        Toast.makeText(this, missatge, Toast.LENGTH_LONG).show();
    }
}

