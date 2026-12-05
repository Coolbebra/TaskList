package com.example.anotherapp;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private final List<TheTask> theTasks = new ArrayList<>();
    private ArrayAdapter<TheTask> adapter;
    private ListView listView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        listView = findViewById(R.id.listView);
        adapter = new ArrayAdapter<>(
            this,
            android.R.layout.simple_list_item_1,
                theTasks
        );
        listView.setAdapter(adapter);
        Button button = findViewById(R.id.btAdd);
        button.setOnClickListener(x -> initTask());
    }
    public void initTask(){
        TextView textView = findViewById(R.id.tv1);
        EditText editText1 = findViewById(R.id.et1);
        EditText editText2 = findViewById(R.id.et2);
        RadioGroup radioGroup = findViewById(R.id.rg1);
        String taskName = editText1.getText().toString();
        String taskText = editText2.getText().toString();
        int checkedId = radioGroup.getCheckedRadioButtonId();
        if(taskText.isEmpty()) {
            Toast.makeText(MainActivity.this, "Напишите требуемую задачу", Toast.LENGTH_SHORT).show();
            return;
        }
        if (checkedId == -1) {
            Toast.makeText(MainActivity.this, "Выберите срочность задачи", Toast.LENGTH_SHORT).show();
            return;
        }
        boolean priority = false;
        if(checkedId == 1) {
            priority = true;
        }
        theTasks.add(new TheTask(taskName, taskText, priority));
        adapter.notifyDataSetChanged();
        textView.setText("Количество задач: " + theTasks.size());
        listView.smoothScrollToPosition(theTasks.size()-1);
        editText1.setText("");
        editText2.setText("");
        radioGroup.check(-1);
    }
}