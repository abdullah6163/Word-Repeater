package com.example.myapplication;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView ms;
    EditText word,number;
    Button button1,button2;



    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ms = findViewById(R.id.ms);
        word = findViewById(R.id.word);
        number = findViewById(R.id.number);
        button1 = findViewById(R.id.button1);
        button2 = findViewById(R.id.button2);



        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String txt = word.getText().toString();
                String num = number.getText().toString();

                if(txt.isEmpty() || num.isEmpty()){
                    ms.setText("Please enter both word and number");
                    return;
                }
                else {
                    int times = Integer.parseInt(num);
                    StringBuilder output = new StringBuilder();
                    for (int i = 0; i < times; i++) {
                        output.append(txt).append("\n");
                    }
                    ms.setText(output.toString());
                }




            }
        });

        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ms.setText("");
                number.setText("");
                word.setText("");
            }
        });








    }
}
