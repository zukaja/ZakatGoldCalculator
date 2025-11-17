package com.example.zakatgoldcalculator;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    TextView tvOutput, tvOutput2, tvOutput3;
    EditText etWeight, etValue;
    RadioButton rbKeep, rbWear;
    Button button, button2, btnCalc, btnReset;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        tvOutput = findViewById(R.id.tvOutput);
        tvOutput2 = findViewById(R.id.tvOutput2);
        tvOutput3 = findViewById(R.id.tvOutput3); // removed duplicate

        etWeight = findViewById(R.id.etWeight);
        etValue = findViewById(R.id.etValue);
        rbKeep = findViewById(R.id.rbKeep);
        rbWear = findViewById(R.id.rbWear);
        btnCalc = findViewById((R.id.btnCalc));
        btnReset = findViewById((R.id.btnReset));

        button = findViewById(R.id.button);
        button2 = findViewById(R.id.button2);
        button.setOnClickListener(this);
        button2.setOnClickListener(this);

        btnCalc.setOnClickListener(view -> {

            String weightStr = etWeight.getText().toString();
            String valueStr = etValue.getText().toString();

            if (weightStr.isEmpty() || valueStr.isEmpty()) {
                tvOutput.setText("");
                tvOutput2.setText("");
                tvOutput3.setText("");
                return;
            }

            double weight = Double.parseDouble(weightStr);
            double value = Double.parseDouble(valueStr);

            double totalGoldValue = weight * value;
            tvOutput.setText("RM " + String.format("%.2f", totalGoldValue));

            double threshold;

            if (rbKeep.isChecked()) {
                threshold = 85;
            } else if (rbWear.isChecked()) {
                threshold = 200;
            } else {
                tvOutput2.setText("");
                tvOutput3.setText("");
                return;
            }

            double goldForZakat = weight - threshold;
            if (goldForZakat < 0) goldForZakat = 0;

            double zakatPayable = goldForZakat * value;
            tvOutput2.setText("RM " + String.format("%.2f", zakatPayable));

            double totalZakat = zakatPayable * 0.025;
            tvOutput3.setText("RM " + String.format("%.2f", totalZakat));

        });

        btnReset.setOnClickListener(view -> {
            etWeight.setText("");
            etValue.setText("");
            rbKeep.setChecked(false);
            rbWear.setChecked(false);
            tvOutput.setText("");
            tvOutput2.setText("");
            tvOutput3.setText("");
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Toolbar myToolbar = findViewById(R.id.my_toolbar);
        setSupportActionBar(myToolbar);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu, menu);
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();
        if (id == R.id.about) {

            Intent intent = new Intent(this, AboutActivity.class);
            startActivity(intent);

        } else if (id == R.id.settings) {
            Toast.makeText(this, "This is settings", Toast.LENGTH_SHORT).show();
        }

        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onClick(View v) {

        if (v == button) {
            Intent sendIntent = new Intent();
            sendIntent.setAction(Intent.ACTION_SEND);
            sendIntent.putExtra(Intent.EXTRA_TEXT, "Hi Salam.I would like to know you");
            sendIntent.setType("text/plain");

            Intent shareIntent = Intent.createChooser(sendIntent, null);
            startActivity(shareIntent);

        }else if(v == button2){
            Intent sendIntent = new Intent(Intent.ACTION_SEND);
            sendIntent.putExtra(Intent.EXTRA_TEXT,"https://github.com/zukaja/ZakatGoldCalculator.git");

            sendIntent.setType("text/plain");
            sendIntent.putExtra(Intent.EXTRA_TITLE,"My Repository to Github");

            Intent shareIntent = Intent.createChooser(sendIntent, null);
            startActivity(shareIntent);

        }

    }
}
