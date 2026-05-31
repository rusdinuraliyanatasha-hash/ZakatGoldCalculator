package com.example.zakatgoldcalculator;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.PopupMenu;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    EditText etWeight, etValue;
    Button btnCalculate;
    ImageButton btnMenu;
    TextView tvResult;

    RadioGroup radioGroupType;
    RadioButton rbKeep, rbWear;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etWeight = findViewById(R.id.etWeight);
        etValue = findViewById(R.id.etValue);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnMenu = findViewById(R.id.btnMenu);
        tvResult = findViewById(R.id.tvResult);

        radioGroupType = findViewById(R.id.radioGroupType);
        rbKeep = findViewById(R.id.rbKeep);
        rbWear = findViewById(R.id.rbWear);

        btnMenu.setOnClickListener(v -> {

            PopupMenu popupMenu =
                    new PopupMenu(MainActivity.this, btnMenu);

            popupMenu.getMenu().add("About");
            popupMenu.getMenu().add("Share");

            popupMenu.setOnMenuItemClickListener(item -> {

                String selected =
                        item.getTitle().toString();

                if (selected.equals("About")) {

                    Intent intent =
                            new Intent(
                                    MainActivity.this,
                                    AboutActivity.class);

                    startActivity(intent);

                } else if (selected.equals("Share")) {

                    Intent shareIntent =
                            new Intent(Intent.ACTION_SEND);

                    shareIntent.setType("text/plain");

                    shareIntent.putExtra(
                            Intent.EXTRA_TEXT,
                            "Zakat Gold Calculator\n\nGitHub Repository:\nhttps://github.com/rusdinuraliyanatasha-hash/ZakatGoldCalculator"
                    );

                    startActivity(
                            Intent.createChooser(
                                    shareIntent,
                                    "Share Using"
                            )
                    );
                }

                return true;
            });

            popupMenu.show();
        });

        btnCalculate.setOnClickListener(v -> {

            if (etWeight.getText().toString().isEmpty()
                    || etValue.getText().toString().isEmpty()) {

                Toast.makeText(
                        MainActivity.this,
                        "Please fill all fields",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            double weight =
                    Double.parseDouble(
                            etWeight.getText().toString());

            double value =
                    Double.parseDouble(
                            etValue.getText().toString());

            double uruf;

            if (rbKeep.isChecked()) {
                uruf = 85;
            } else {
                uruf = 200;
            }

            double zakatWeight = weight - uruf;

            if (zakatWeight < 0) {
                zakatWeight = 0;
            }

            double totalGoldValue =
                    weight * value;

            double zakatPayable =
                    zakatWeight * value;

            double totalZakat =
                    zakatPayable * 0.025;

            DecimalFormat df =
                    new DecimalFormat("#,##0.00");

            tvResult.setText(

                    "💰 Total Gold Value\n" +
                            "RM " + df.format(totalGoldValue)

                            + "\n\n⚖ Gold Weight After Uruf\n"
                            + df.format(zakatWeight) + " g"

                            + "\n\n📊 Zakat Payable Value\n"
                            + "RM " + df.format(zakatPayable)

                            + "\n\n🕌 Total Zakat\n"
                            + "RM " + df.format(totalZakat)

            );
        });
    }
}