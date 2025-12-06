package com.example.szyfrcezara;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    String alfabet;
    TextView szyfrLabel;
    EditText editTextWartosc, editTextKlucz;
    Button submite;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        alfabet = "aąbcćdeęfghijklłmnńoóprsśtuwyzźż";

        szyfrLabel = findViewById(R.id.textView);
        editTextKlucz = findViewById(R.id.editTextKlucz);
        editTextWartosc = findViewById(R.id.editTextWartosc);
        submite = findViewById(R.id.button);

        submite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String tempString = editTextWartosc.getText().toString().toLowerCase();
                StringBuilder wynik = new StringBuilder();
                int tempInt = Integer.parseInt(editTextKlucz.getText().toString());

                for (char c : tempString.toCharArray()) {
                    int index = alfabet.indexOf(c);
                    if (index != -1) {
                        int nowyIndex = (index + tempInt) % alfabet.length();
                        if (nowyIndex < 0){
                            nowyIndex += alfabet.length();
                        }
                        wynik.append(alfabet.charAt(nowyIndex));
                    } else {
                        wynik.append(c);
                    }
                }

                szyfrLabel.setText(wynik.toString());
            }
        });

    }
}