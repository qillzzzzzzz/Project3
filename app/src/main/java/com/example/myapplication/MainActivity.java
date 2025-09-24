package com.example.myapplication;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
    public static final String EXTRA_MESSAGE = "com.example.myapplication.MESSAGE";
    public static final String EXTRA_REPLY = "com.example.myapplication.REPLY";

    EditText editTextMessage;
    TextView textViewReply;
    Button buttonSend;

    private ActivityResultLauncher<Intent> launcher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        String reply = result.getData().getStringExtra(EXTRA_REPLY);
                        if (reply == null) reply = "(kosong)";
                        textViewReply.setText("Balasan: " + reply);
                    } else {
                        textViewReply.setText("Balasan: (tidak ada)" );
                        }
                    }
                }
    );

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_main);

            editTextMessage = findViewById(R.id.editTextMessage);
            buttonSend = findViewById(R.id.buttonSend);
            textViewReply = findViewById(R.id.textReply);

            buttonSend.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                String message = editTextMessage.getText().toString().trim();
                Intent intent = new Intent(MainActivity.this, MainActivity2.class);
                intent.putExtra(EXTRA_MESSAGE, message);

                launcher.launch(intent);
            }
        });
    }
}