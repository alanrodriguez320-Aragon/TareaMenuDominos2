package fesa.alan.tareamenudominos2;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

public class PizzasActivity extends Activity {
    private final PizzaItem[] pizzas = {
            new PizzaItem("Pepperoni", "Pizza clasica con pepperoni y queso.", "peperoni.png", R.drawable.peperoni),
            new PizzaItem("Domino's Especial", "Pizza con combinacion de ingredientes estilo Domino's.", "dominos_especial.png", R.drawable.dominos_especial),
            new PizzaItem("Especial de la casa", "Opcion preparada con imagen local de la practica.", "especial_casa.jpeg", R.drawable.especial_casa),
            new PizzaItem("Pizza clasica", "Pizza familiar con salsa de tomate y queso.", "pizza.jpg", R.drawable.pizza)
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pizzas);

        LinearLayout list = findViewById(R.id.pizzasList);
        for (PizzaItem pizza : pizzas) {
            list.addView(createPizzaView(pizza));
        }
    }

    private LinearLayout createPizzaView(PizzaItem pizza) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setBackgroundResource(R.drawable.product_card_background);
        card.setPadding(16, 16, 16, 16);

        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        cardParams.setMargins(16, 12, 16, 12);
        card.setLayoutParams(cardParams);

        ImageView image = new ImageView(this);
        image.setImageResource(pizza.getLocalImageResId());
        image.setScaleType(ImageView.ScaleType.CENTER_CROP);
        card.addView(image, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                420
        ));

        TextView name = new TextView(this);
        name.setText(pizza.getName());
        name.setTextSize(22);
        name.setTextColor(getColor(R.color.dark_text));
        name.setTypeface(null, 1);
        name.setPadding(0, 14, 0, 4);
        card.addView(name);

        TextView description = new TextView(this);
        description.setText(pizza.getDescription());
        description.setTextSize(15);
        description.setTextColor(0xFF5F6368);
        card.addView(description);

        return card;
    }
}