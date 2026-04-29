package fesa.alan.tareamenudominos2;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.cardPizzas).setOnClickListener(v -> openPizzas());
        findViewById(R.id.buttonPizzas).setOnClickListener(v -> openPizzas());
        findViewById(R.id.cardPollo).setOnClickListener(v -> showPending("Pollo"));
        findViewById(R.id.buttonPollo).setOnClickListener(v -> showPending("Pollo"));
        findViewById(R.id.cardAdicionales).setOnClickListener(v -> showPending("Adicionales"));
        findViewById(R.id.buttonAdicionales).setOnClickListener(v -> showPending("Adicionales"));
        findViewById(R.id.cardBebidas).setOnClickListener(v -> showPending("Bebidas"));
        findViewById(R.id.buttonBebidas).setOnClickListener(v -> showPending("Bebidas"));
    }

    private void openPizzas() {
        startActivity(new Intent(this, PizzasActivity.class));
    }

    private void showPending(String category) {
        Toast.makeText(this, category + " se agregara en el paso 3", Toast.LENGTH_SHORT).show();
    }
}
