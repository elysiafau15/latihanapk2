package com.example.latihanapk2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    TextView textReceived;
    EditText editReply;
    Button btnReply;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity2_main);

        textReceived = findViewById(R.id.textReceived);
        editReply = findViewById(R.id.editReply);
        btnReply = findViewById(R.id.btnReply);

        Intent intent = getIntent();
        String message = intent.getStringExtra("message");
        if (message != null) {
            textReceived.setText("Dari Activity 1: " + message);
        }


        btnReply.setOnClickListener(v -> {
            String reply = editReply.getText().toString();
            Intent replyIntent = new Intent();
            replyIntent.putExtra("replyMessage", reply);
            setResult(RESULT_OK, replyIntent);
            finish();
        });
    }
}
