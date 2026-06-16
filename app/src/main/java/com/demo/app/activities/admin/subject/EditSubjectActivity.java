package com.demo.app.activities.admin.subject;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import com.demo.app.R;

import com.demo.app.models.Subject;
import com.demo.app.services.SubjectService;

public class EditSubjectActivity
        extends AppCompatActivity {

    private EditText edtCode;
    private EditText edtName;
    private EditText edtCredits;

    Button btnUpdate;

    private Subject subject;

    private SubjectService subjectService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_edit_subject);

        edtCode = findViewById(R.id.edtCode);

        edtName = findViewById(R.id.edtName);

        edtCredits = findViewById(R.id.edtCredits);

        btnUpdate = findViewById(R.id.btnUpdate);

        subjectService = new SubjectService(this);

        // NHẬN OBJECT
        subject = (Subject)
                getIntent().getSerializableExtra("subject");

        // ĐỔ DỮ LIỆU
        if(subject != null){

            edtCode.setText(subject.getCode());

            edtName.setText(subject.getName());

            edtCredits.setText(
                    String.valueOf(subject.getCredits())
            );
        }

        // UPDATE
        btnUpdate.setOnClickListener(v -> {

            String code =
                    edtCode.getText().toString();

            String name =
                    edtName.getText().toString();

            int credits =
                    Integer.parseInt(
                            edtCredits.getText().toString()
                    );

            subjectService.updateSubject(
                    subject.getId(),
                    code,
                    name,
                    credits
            );

            Toast.makeText(
                    this,
                    "Cập nhật thành công",
                    Toast.LENGTH_SHORT
            ).show();

            finish();
        });
    }
}