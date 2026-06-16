package com.demo.app.activities.admin.subject;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import com.demo.app.R;

import com.demo.app.services.SubjectService;

public class AddSubjectActivity extends AppCompatActivity {

    private EditText edtCode;
    private EditText edtName;
    private EditText edtCredits;
    private Button btnAdd;
    private SubjectService subjectService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_subject);

        edtCode = findViewById(R.id.edtCode);
        edtName = findViewById(R.id.edtName);
        edtCredits = findViewById(R.id.edtCredits);
        btnAdd = findViewById(R.id.btnAdd);

        subjectService = new SubjectService(this);

        btnAdd.setOnClickListener(v -> {
            String code = edtCode.getText().toString().trim();
            String name = edtName.getText().toString().trim();
            String creditsStr = edtCredits.getText().toString().trim();

            if (code.isEmpty() || name.isEmpty() || creditsStr.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                int credits = Integer.parseInt(creditsStr);
                subjectService.createSubject(code, name, credits);
                Toast.makeText(this, "Thêm môn học thành công", Toast.LENGTH_SHORT).show();
                finish();
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Số tín chỉ phải là một số hợp lệ", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
