package com.example.studentmanagesystem.ui.student

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.PopupMenu
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.studentmanagesystem.R
import com.example.studentmanagesystem.data.entity.Classroom
import com.example.studentmanagesystem.data.entity.Student
import com.example.studentmanagesystem.databinding.ItemStudentBinding

class StudentAdapter(
    private val onEdit: (Student) -> Unit,
    private val onDelete: (Student) -> Unit
): RecyclerView.Adapter<StudentAdapter.StudentViewHolder>() {

    private var items: List<Student> = emptyList()

    fun submitList(list: List<Student>) {
        items = list
        notifyDataSetChanged()
    }

    class StudentViewHolder(val binding: ItemStudentBinding): RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): StudentViewHolder {
        val binding = ItemStudentBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false)

        return StudentViewHolder(binding)
    }

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(
        holder: StudentViewHolder,
        position: Int
    ) {

        val student = items[position]
        holder.binding.tvStudentName.text = student.studentName
        holder.binding.tvStudentCode.text = student.studentCode
        holder.binding.tvAddress.text = student.address
        holder.binding.tvDateOfBirth.text = student.dateOfBirth

        if (student.gender) {
            holder.binding.tvGender.text = "Nữ"
            holder.binding.imgGender.setImageResource(R.drawable.female_24px)

            //Thay đổi màu nền cho cardView sang màu hồng nếu là nữ
        }
        else {
            holder.binding.tvGender.text = "Nam"
            holder.binding.imgGender.setImageResource(R.drawable.male_24px)
        }

        holder.itemView.setOnLongClickListener {
            showOptionsMenu(holder.itemView, student)
            true
        }

    }

    override fun getItemCount(): Int = items.size

    private fun showOptionsMenu(view: View, student: Student) {
        val popup = PopupMenu(view.context, view)
        popup.menuInflater.inflate(R.menu.menu_class_options, popup.menu)
        popup.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.action_edit -> {
                    onEdit(student)
                    true
                }
                R.id.action_delete -> {
                    onDelete(student)
                    true
                }
                else -> false
            }
        }
        popup.show()
    }
}