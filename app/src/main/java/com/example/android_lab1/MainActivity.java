package com.example.android_lab1;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private RadioGroup rgProductType;
    private RadioGroup rgCompany;
    private Button btnOk;
    private Button btnCancel;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rgProductType = findViewById(R.id.rgProductType);
        rgCompany = findViewById(R.id.rgCompany);
        btnOk = findViewById(R.id.btnOk);
        btnCancel = findViewById(R.id.btnCancel);
        tvResult = findViewById(R.id.tvResult);

        btnOk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int selectedProductTypeId = rgProductType.getCheckedRadioButtonId();
                int selectedCompanyId = rgCompany.getCheckedRadioButtonId();

                if (selectedProductTypeId == -1 || selectedCompanyId == -1) {
                    Toast.makeText(MainActivity.this, "Please complete all selections.", Toast.LENGTH_SHORT).show();
                } else {
                    RadioButton rbProductType = findViewById(selectedProductTypeId);
                    RadioButton rbCompany = findViewById(selectedCompanyId);

                    String resultText = "Product Type: " + rbProductType.getText() + "\n" +
                            "Company: " + rbCompany.getText();
                    tvResult.setText(resultText);
                }
            }
        });

        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rgProductType.clearCheck();
                rgCompany.clearCheck();
                tvResult.setText("");
            }
        });
    }
}