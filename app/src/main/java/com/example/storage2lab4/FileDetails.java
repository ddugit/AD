package com.example.storage2lab4;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class FileDetails extends AppCompatActivity {
    FileInputStream fstream;
    private String filename = "file.txt";
    private String filepath = "files";
    Intent intent;
    TextView txt;
    Button button;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        txt = (TextView)findViewById(R.id.textView);
        button   = (Button)findViewById(R.id.button2);
        try {

            File myFile = new File(getExternalFilesDir(filepath),filename);
            fstream = new FileInputStream(myFile);
            StringBuffer sb = new StringBuffer();
            int i;
            while((i=fstream.read())!=-1){
                    sb.append((char)i);

            }
            fstream.close();
            String details[] = sb.toString().split("\n");
            txt.setText("Name: "+ details[0]+"\nPassword: "+details[1]);

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}