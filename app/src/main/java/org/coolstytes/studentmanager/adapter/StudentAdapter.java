package org.coolstytes.studentmanager.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import org.coolstytes.studentmanager.R;
import org.coolstytes.studentmanager.model.Student;

import java.util.List;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.StudentViewHolder> {
    private List<Student> studentList;
    private OnStudentClickListener listener; // Interface để xử lý sự kiện

    // Định nghĩa Interface cho CRUD
    public interface OnStudentClickListener {
        void onEditClick(Student student);
        void onDeleteClick(Student student);
    }

    public StudentAdapter(List<Student> studentList, OnStudentClickListener listener) {
        this.studentList = studentList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public StudentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_student, parent, false);
        return new StudentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StudentViewHolder holder, int position) {
        Student student = studentList.get(position);
        holder.tvName.setText(student.getName());
        holder.tvEmail.setText(student.getEmail());

        // Xử lý sự kiện Sửa khi click vào dòng
        holder.itemView.setOnClickListener(v -> listener.onEditClick(student));

        // Xử lý sự kiện Xóa khi click vào icon xóa (nếu bạn có thêm ImageView xóa vào XML)
        if (holder.imgDelete != null) {
            holder.imgDelete.setOnClickListener(v -> listener.onDeleteClick(student));
        }
    }

    @Override
    public int getItemCount() {
        return studentList != null ? studentList.size() : 0;
    }

    class StudentViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvEmail;
        ImageView imgDelete; // Khai báo thêm nút xóa

        public StudentViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvEmail = itemView.findViewById(R.id.tvEmail);
            imgDelete = itemView.findViewById(R.id.btnDelete); // ID này khớp với XML tôi đã tối ưu cho bạn ở bước trước
        }
    }
}