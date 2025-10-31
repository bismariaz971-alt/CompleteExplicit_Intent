package com.example.androidintent;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;




public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnNext;

        btnNext = findViewById(R.id.btnNext);

        Intent inext;
        inext = new Intent(getApplicationContext(),AndroidIntentTwo.class);
        inext.putExtra("title","Home");
        inext.putExtra("name","Bisma");
        inext.putExtra("rollNO",10);

        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                startActivity(inext);

            }
        });


    }
}