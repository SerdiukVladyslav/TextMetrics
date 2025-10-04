package com.example.textmetrics;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import android.view.View;

public class MainActivity extends AppCompatActivity {

    private EditText txtInput;
    private Spinner spinnerMetrics;
    private Button btnCount;
    private TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtInput = findViewById(R.id.txtInput);
        spinnerMetrics = findViewById(R.id.spinnerMetrics);
        btnCount = findViewById(R.id.btnCount);
        txtResult = findViewById(R.id.txtResult);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.metrics_array, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerMetrics.setAdapter(adapter);

        btnCount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String inputText = txtInput.getText().toString().trim();

                if (inputText.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            getString(R.string.warning), Toast.LENGTH_SHORT).show();
                    return;
                }

                String selectedMetric = spinnerMetrics.getSelectedItem().toString();
                int result = 0;

                switch (selectedMetric) {
                    case "Sentences":
                        result = TextMetrics.countSentences(inputText);
                        break;
                    case "Words":
                        result = TextMetrics.countWords(inputText);
                        break;
                    case "Chars":
                        result = TextMetrics.countChars(inputText);
                        break;
                    case "Numbers":
                        result = TextMetrics.countNumbers(inputText);
                        break;
                }

                txtResult.setText(getString(R.string.result) + " " + result);
            }
        });
    }
}
