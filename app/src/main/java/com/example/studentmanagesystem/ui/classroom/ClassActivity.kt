package com.example.studentmanagesystem.ui.classroom

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.studentmanagesystem.R
import com.example.studentmanagesystem.databinding.ActivityClassBinding
import com.example.studentmanagesystem.data.entity.Classroom
import android.view.LayoutInflater
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.*

class ClassActivity : AppCompatActivity() {

    private lateinit var binding: ActivityClassBinding
    private val viewModel: ClassroomViewModel by viewModels()
    private lateinit var adapter: ClassAdapter

    override fun onCreate(savedInstanceState: Bundle?) {

        Toast.makeText(this, "Bạn đang ở QLSV", Toast.LENGTH_SHORT).show()

        super.onCreate(savedInstanceState)
        binding = ActivityClassBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = ClassAdapter(
            onEdit = { classroom -> showEditDialog(classroom) },
            onDelete = { classroom -> showDeleteConfirmDialog(classroom) }
        )
        binding.recyclerViewClass.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewClass.adapter = adapter

        // Quan sát dữ liệu từ DB
        viewModel.allClassrooms.observe(this) { list ->
            adapter.submitList(list)
        }

        // Thêm lớp mới
        binding.btnAddClass.setOnClickListener {
            showEditDialog(null)
        }
    }


    private fun showEditDialog(classroom: Classroom?) {
        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_class, null)
        val edtName = dialogView.findViewById<EditText>(R.id.edtClassName)
        val edtDesc = dialogView.findViewById<EditText>(R.id.edtClassDesc)
        val edtMaxSize = dialogView.findViewById<EditText>(R.id.edtMaxSize)
        val tvDialogHeader = dialogView.findViewById<TextView>(R.id.tvDialogHeader)

        if (classroom != null) {
            edtName.setText(classroom.name)
            edtDesc.setText(classroom.description)
            edtMaxSize.setText(classroom.maxSize.toString())
        }

        val isUpdate = classroom != null
        val dialogTitle  = if (isUpdate) "Cập nhật lớp học" else "Thêm lớp học"
        val positiveBtnText = if (isUpdate) "Cập nhật" else "Thêm"
        tvDialogHeader.text = if (isUpdate) "Cập nhật lớp học" else "Thêm lớp học mới"

        AlertDialog.Builder(this)
            .setTitle(dialogTitle)
            .setView(dialogView)
            .setPositiveButton(positiveBtnText) { _, _ ->
                val name = edtName.text.toString().trim()
                val desc = edtDesc.text.toString().trim()
                val maxSize = edtMaxSize.text.toString().toIntOrNull() ?: 0

                if (name.isEmpty() || maxSize <= 0) {
                    Toast.makeText(this, "Vui lòng nhập Tên lớp và Sĩ số tối đa > 0", Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }

                if (classroom == null) {
                    viewModel.insert(Classroom(name = name, description = desc, maxSize = maxSize))
                    Toast.makeText(this, "Đã thêm lớp học thành công", Toast.LENGTH_SHORT).show()
                } else {
                    viewModel.update(
                        classroom.copy(
                            name = name,
                            description = desc,
                            maxSize = maxSize
                        )
                    )
                    Toast.makeText(this, "Đã cập nhật lớp học thành công", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Hủy", null)
            .show()
    }

    private fun showDeleteConfirmDialog(classroom: Classroom) {
        AlertDialog.Builder(this)
            .setTitle("Xác nhận xóa")
            .setMessage("Bạn có chắc chắn muốn xóa lớp '${classroom.name}' không?")
            .setPositiveButton("Xóa") { _, _ ->
                viewModel.delete(classroom)
                Toast.makeText(this, "Đã xóa lớp ${classroom.name}", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Hủy", null)
            .show()
    }
}
