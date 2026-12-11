//package com.example.arrayadapter;
//
//import android.os.Bundle;
//import android.view.View;
//import android.widget.ArrayAdapter;
//import android.widget.Button;
//import android.widget.EditText;
//import android.widget.ListView;
//import androidx.appcompat.app.AppCompatActivity;
//
//import java.util.ArrayList;
//
//public class MainActivity extends AppCompatActivity {
//    ListView nameView;
//    EditText fName;
//    EditText role;
//    ArrayList<String> fullNameArr = new ArrayList<String>();
//    ArrayList<String> roleArr = new ArrayList<String>();
//    Button btn;
//
//    @Override
//    protected void onCreate(Bundle savedInstance) {
//        super.onCreate(savedInstance);
//        setContentView(R.layout.activity_main);
//
//
//        btn = findViewById(R.id.btn);
//        fName = findViewById(R.id.firstName);
//        role = findViewById(R.id.role);
//        nameView = (ListView) findViewById(R.id.arrayList);
//        ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>(this, R.layout.name_view,R.id.fName, fullNameArr);
//        nameView.setAdapter(arrayAdapter);
//
//        btn.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v){
//                fullNameArr.add(fName.getText().toString());
//                roleArr.add(role.getText().toString());
//                arrayAdapter.notifyDataSetChanged();
//            }
//        });
//    }
//}

package com.example.arrayadapter;


import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity{
    ListView nameView;
    EditText fullName, role;
    Button btn;
//    Person person;
    ArrayList<Person> people = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstance){
        super.onCreate(savedInstance);
        setContentView(R.layout.activity_main);

        fullName = findViewById(R.id.fullName);
        role = findViewById(R.id.role);
        btn = findViewById(R.id.btn);
        nameView = findViewById(R.id.arrayList);

        PersonAdapter adapter = new PersonAdapter(this, people);
        nameView.setAdapter(adapter);

        btn.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                String name = fullName.getText().toString().trim();
                String userRole = role.getText().toString().trim();

                people.add(new Person(name, userRole));
                adapter.notifyDataSetChanged();

                fullName.setText("");
                role.setText("");
            }
        });
    }
}
