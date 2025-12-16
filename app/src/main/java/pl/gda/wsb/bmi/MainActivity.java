package pl.gda.wsb.bmi;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText etHeight;
    private EditText etWeight;
    private Button btnCalculate;
    private TextView tvResultIndex;
    private TextView tvResultDescription;
    private RadioGroup rgGender;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etHeight = findViewById(R.id.etHeight);
        etWeight = findViewById(R.id.etWeight);
        btnCalculate = findViewById(R.id.btnCalculate);
        tvResultIndex = findViewById(R.id.tvResultIndex);
        tvResultDescription = findViewById(R.id.tvResultDescription);
        rgGender = findViewById(R.id.rgGender);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateBMI();
            }
        });
    }

    private void calculateBMI() {
        String heightStr = etHeight.getText().toString();
        String weightStr = etWeight.getText().toString();

        if (heightStr.isEmpty() || weightStr.isEmpty()) {
            Toast.makeText(this, "Uzupełnij wagę i wzrost", Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedGenderId = rgGender.getCheckedRadioButtonId();
        if (selectedGenderId == -1) {
            Toast.makeText(this, "Wybierz płeć", Toast.LENGTH_SHORT).show();
            return;
        }

        double heightCm = Double.parseDouble(heightStr);
        double weight = Double.parseDouble(weightStr);

        if (heightCm > 0 && weight > 0) {
            double heightM = heightCm / 100;
            double bmi = weight / (heightM * heightM);

            String bmiFormatted = String.format(Locale.getDefault(), "%.2f", bmi);
            tvResultIndex.setText(bmiFormatted);

            String genderLabel = "";
            if (selectedGenderId == R.id.rbMale) {
                genderLabel = " (Mężczyzna)";
            } else {
                genderLabel = " (Kobieta)";
            }

            updateDescription(bmi, genderLabel);
        } else {
            Toast.makeText(this, "Wpisz poprawne wartości", Toast.LENGTH_SHORT).show();
        }
    }

    private void updateDescription(double bmi, String genderLabel) {
        String resultText = "";
        int color = 0;

        if (bmi < 18.5) {
            resultText = "Niedowaga";
            color = Color.parseColor("#FFC107");
        } else if (bmi >= 18.5 && bmi < 25.0) {
            resultText = "Waga prawidłowa";
            color = Color.parseColor("#4CAF50");
        } else if (bmi >= 25.0 && bmi < 30.0) {
            resultText = "Nadwaga";
            color = Color.parseColor("#FF9800");
        } else {
            resultText = "Otyłość";
            color = Color.parseColor("#F44336");
        }

        tvResultDescription.setText(resultText + genderLabel);
        tvResultDescription.setTextColor(color);
    }
}