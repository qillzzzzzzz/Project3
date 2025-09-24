package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity2 extends AppCompatActivity {

    private TextView textReceived;
    private TextView editReply;
    private Button buttonReply;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        textReceived = findViewById(R.id.textReceived);
        editReply = findViewById(R.id.editReply);
        buttonReply = findViewById(R.id.buttonReply);

        Intent intent = getIntent();
        String message = intent.getStringExtra(MainActivity.EXTRA_MESSAGE);
        if (message == null) message = "(kosong)";
        textReceived.setText("Pesan yang diterima: " + message);

        buttonReply.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    String reply = editReply.getText().toString();
                    Intent replyIntent = new Intent();
                    replyIntent.putExtra(MainActivity.EXTRA_REPLY, reply);

                    setResult(RESULT_OK, replyIntent);
                    finish();
                }
            });
        }


}
