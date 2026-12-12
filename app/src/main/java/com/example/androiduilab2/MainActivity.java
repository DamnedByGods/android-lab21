package com.example.androiduilab2;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etStudentName;
    private EditText etStudentGroup;
    private RadioGroup rgStudyMode;
    private CheckBox cbConfirm;
    private TextView tvResultBody;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etStudentName = findViewById(R.id.etStudentName);
        etStudentGroup = findViewById(R.id.etStudentGroup);
        rgStudyMode = findViewById(R.id.rgStudyMode);
        cbConfirm = findViewById(R.id.cbConfirm);
        tvResultBody = findViewById(R.id.tvResultBody);

        Button btnSubmit = findViewById(R.id.btnSubmit);
        Button btnReset = findViewById(R.id.btnReset);

        btnSubmit.setOnClickListener(v -> handleSubmit());
        btnReset.setOnClickListener(v -> handleReset());
    }

    private void handleSubmit() {
        String name = etStudentName.getText().toString().trim();
        String group = etStudentGroup.getText().toString().trim();

        if (TextUtils.isEmpty(name)) {
            etStudentName.setError("Введите ФИО студента");
            etStudentName.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(group)) {
            etStudentGroup.setError("Укажите учебную группу");
            etStudentGroup.requestFocus();
            return;
        }
        if (!cbConfirm.isChecked()) {
            Toast.makeText(this, "Отметьте чекбокс подтверждения данных", Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedId = rgStudyMode.getCheckedRadioButtonId();
        RadioButton rbSelected = findViewById(selectedId);
        String studyMode = (rbSelected != null) ? rbSelected.getText().toString() : "Не указан";

        String summary = "Студент: " + name + "\n"
                + "Группа: " + group + "\n"
                + "Формат обучения: " + studyMode + "\n"
                + "Статус: Данные подтверждены";

        tvResultBody.setText(summary);
        Toast.makeText(this, "Карточка успешно сформирована!", Toast.LENGTH_SHORT).show();
    }

    private void handleReset() {
        etStudentName.setText("");
        etStudentGroup.setText("");
        rgStudyMode.check(R.id.rbFullTime);
        cbConfirm.setChecked(false);
        tvResultBody.setText("Заполните поля выше и нажмите «Сформировать карточку».");
        Toast.makeText(this, "Поля очищены", Toast.LENGTH_SHORT).show();
    }
}
