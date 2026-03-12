package org.coolstytes.studentmanager;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import org.coolstytes.studentmanager.adapter.StudentAdapter;
import org.coolstytes.studentmanager.database.DatabaseHandler;
import org.coolstytes.studentmanager.model.Student;

import java.util.List;

public class MainActivity extends AppCompatActivity implements StudentAdapter.OnStudentClickListener {
    RecyclerView recyclerView;
    StudentAdapter adapter;
    DatabaseHandler db;
    List<Student> studentList;
    FloatingActionButton btnAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Khởi tạo các đối tượng
        db = new DatabaseHandler(this);
        recyclerView = findViewById(R.id.recyclerView);
        btnAdd = findViewById(R.id.btnAdd);

        // Cấu hình RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Nút thêm sinh viên
        btnAdd.setOnClickListener(v -> showStudentDialog(null));

        loadData();
    }

    private void loadData() {
        studentList = db.getAllStudents();
        // Truyền 'this' vào làm Listener vì MainActivity đã 'implements OnStudentClickListener'
        adapter = new StudentAdapter(studentList, this);
        recyclerView.setAdapter(adapter);
    }

    private void showStudentDialog(Student student) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        // Nạp giao diện dialog_add_student.xml bạn đã làm ở bước trước
        View view = getLayoutInflater().inflate(R.layout.dialog_add_student, null);
        builder.setView(view);

        EditText edtName = view.findViewById(R.id.edtName);
        EditText edtEmail = view.findViewById(R.id.edtEmail);

        if (student != null) {
            edtName.setText(student.getName());
            edtEmail.setText(student.getEmail());
        }

        builder.setPositiveButton(student == null ? "Thêm" : "Cập nhật", (dialog, which) -> {
            String name = edtName.getText().toString().trim();
            String email = edtEmail.getText().toString().trim();

            if (!name.isEmpty() && !email.isEmpty()) {
                if (student == null) {
                    db.addStudent(new Student(0, name, email));
                    Toast.makeText(this, "Đã thêm!", Toast.LENGTH_SHORT).show();
                } else {
                    student.setName(name);
                    student.setEmail(email);
                    db.updateStudent(student);
                    Toast.makeText(this, "Đã cập nhật!", Toast.LENGTH_SHORT).show();
                }
                loadData();
            } else {
                Toast.makeText(this, "Vui lòng nhập đủ thông tin", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Hủy", null);
        builder.create().show();
    }

    @Override
    public void onEditClick(Student student) {
        showStudentDialog(student);
    }

    @Override
    public void onDeleteClick(Student student) {
        new AlertDialog.Builder(this)
                .setTitle("Xóa sinh viên")
                .setMessage("Bạn có chắc chắn muốn xóa " + student.getName() + "?")
                .setPositiveButton("Xóa", (dialog, which) -> {
                    db.deleteStudent(student.getId());
                    loadData();
                    Toast.makeText(this, "Đã xóa", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Không", null)
                .show();
    }
}