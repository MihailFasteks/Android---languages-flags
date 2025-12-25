package com.example.helloworld2;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.shashank.sony.fancytoastlib.FancyToast;

import java.util.ArrayList;
import java.util.Random;



public class MainActivity extends AppCompatActivity {
    private int btn_counter=0;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        var songPartsList = new ArrayList<String>();
        songPartsList.add("In ev'ry job that must be done, there is an element of fun,\n" +
                "you find the fun, and snap! The job's a game!\n" +
                "And ev'ry task you undertake, becomes a piece of cake!\n" +
                "A lark! A spree! It's very clear to see, that a...\n");

        songPartsList.add("Spoonful of sugar helps the medicine go down,\n" +
                "the medicine go down, medicine go down.\n" +
                "Just a spoonful of sugar helps the medicine go down,\n" +
                "in a most delightful way.\n");

//        Button b = findViewById(R.id.button);
//        b.setOnClickListener(v -> {
////            Toast.makeText(this, songPartsList.get(btn_counter), Toast.LENGTH_LONG).show();
//              FancyToast.makeText(this, songPartsList.get(btn_counter), FancyToast.LENGTH_LONG,FancyToast.SUCCESS,true).show();
//              btn_counter = (btn_counter+1) % songPartsList.size();
//
//
//
//        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

//    public void f(View view) {
//        if (view instanceof Button){
//            var b = (Button)view;
//            btn_counter++;
//            Random r=new Random();
//            b.setBackgroundColor(Color.rgb(r.nextInt(256),r.nextInt(256),r.nextInt(256)));
//            b.setText(btn_counter+"");
//        }
//    }
}