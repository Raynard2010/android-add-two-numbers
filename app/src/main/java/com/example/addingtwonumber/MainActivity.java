package com.example.addingtwonumber;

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

        Button addBtn = (Button) findViewById(R.id.addButton);
        addBtn.setOnClickListener(new View.OnClickListener(){
            public void onClick(View view){
                EditText f1 = (EditText) findViewById(R.id.number1Box);
                EditText f2 = (EditText) findViewById(R.id.number2Box);

                TextView res = (TextView) findViewById(R.id.result);

                int n1 = Integer.parseInt(f1.getText().toString());
                int n2 = Integer.parseInt(f2.getText().toString());

                int result = n1 + n2;

                res.setText(result + "");
            }

        });
    }
}