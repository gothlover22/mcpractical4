package com.example.practical4;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import android.database.Cursor;

public class MainActivity extends AppCompatActivity {
    private DBHelper dbHelper;
    private EditText etRoll, etName, etEmail, etCourse;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DBHelper(this);

        etRoll = findViewById(R.id.etRoll);
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etCourse = findViewById(R.id.etCourse);
        tvResult = findViewById(R.id.tvResult);

        Button btnAdd = findViewById(R.id.btnAdd);
        Button btnUpdate = findViewById(R.id.btnUpdate);
        Button btnDelete = findViewById(R.id.btnDelete);
        Button btnViewAll = findViewById(R.id.btnViewAll);

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String rollStr = etRoll.getText().toString().trim();
                String name = etName.getText().toString().trim();
                String email = etEmail.getText().toString().trim();
                String course = etCourse.getText().toString().trim();

                if (rollStr.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter roll no", Toast.LENGTH_SHORT).show();
                    return;
                }
                int roll = Integer.parseInt(rollStr);
                boolean ok = dbHelper.insertStudent(roll, name, email, course);
                Toast.makeText(MainActivity.this, ok ? "Record added" : "Add failed (duplicate roll?)", Toast.LENGTH_SHORT).show();
            }
        });

        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String rollStr = etRoll.getText().toString().trim();
                String name = etName.getText().toString().trim();
                String email = etEmail.getText().toString().trim();
                String course = etCourse.getText().toString().trim();

                if (rollStr.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter roll no", Toast.LENGTH_SHORT).show();
                    return;
                }
                int roll = Integer.parseInt(rollStr);
                boolean ok = dbHelper.updateStudent(roll, name, email, course);
                Toast.makeText(MainActivity.this, ok ? "Record updated" : "Update failed (not found)", Toast.LENGTH_SHORT).show();
            }
        });

        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String rollStr = etRoll.getText().toString().trim();
                if (rollStr.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter roll no", Toast.LENGTH_SHORT).show();
                    return;
                }
                int roll = Integer.parseInt(rollStr);
                boolean ok = dbHelper.deleteStudent(roll);
                Toast.makeText(MainActivity.this, ok ? "Record deleted" : "Delete failed (not found)", Toast.LENGTH_SHORT).show();
            }
        });

        btnViewAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Cursor c = dbHelper.getAllStudents();
                StringBuilder sb = new StringBuilder();
                if (c != null) {
                    while (c.moveToNext()) {
                        int roll = c.getInt(c.getColumnIndexOrThrow("rollno"));
                        String name = c.getString(c.getColumnIndexOrThrow("name"));
                        String email = c.getString(c.getColumnIndexOrThrow("email"));
                        String course = c.getString(c.getColumnIndexOrThrow("course"));
                        sb.append("Roll: ").append(roll)
                                .append(", Name: ").append(name)
                                .append(", Email: ").append(email)
                                .append(", Course: ").append(course)
                                .append("\n");
                    }
                    c.close();
                }
                if (sb.length() == 0) {
                    sb.append("No records");
                }
                tvResult.setText(sb.toString());
            }
        });
    }
}