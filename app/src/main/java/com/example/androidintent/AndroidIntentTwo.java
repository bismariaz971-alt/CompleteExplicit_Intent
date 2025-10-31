package com.example.androidintent;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;


public class AndroidIntentTwo extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_android_intent_two);

        Intent fromAct = getIntent();
        String title = fromAct.getStringExtra("title");
        String name = fromAct.getStringExtra("name");
        int rollNo = fromAct.getIntExtra("rollNO", 0);

        TextView txtStudentInfo = findViewById(R.id.txtStudentInformation);

        if (txtStudentInfo != null) {
            txtStudentInfo.setText("rollNO: " + rollNo + " ,name: " + (name != null ? name : ""));
        }

        if (getSupportActionBar() != null) {
            if (title != null) {
                getSupportActionBar().setTitle(title);
            }
        }
    }
}

