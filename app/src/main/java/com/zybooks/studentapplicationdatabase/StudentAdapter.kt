import android.graphics.Color
import android.util.TypedValue
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.zybooks.studentapplicationdatabase.Student

class StudentAdapter(private val students: MutableList<Student>) :
    RecyclerView.Adapter<StudentAdapter.StudentViewHolder>() {

    private var selectedPosition: Int = RecyclerView.NO_POSITION

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(android.R.layout.simple_list_item_2, parent, false)
        return StudentViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
        val student = students[position]
        holder.nameTextView.text = student.name
        holder.majorTextView.text = student.major
        val textSize = 40f // Set the desired size in pixels or dynamically
        holder.nameTextView.setTextSize(TypedValue.COMPLEX_UNIT_SP, textSize)
        holder.majorTextView.setTextSize(TypedValue.COMPLEX_UNIT_SP, textSize)

        holder.itemView.setOnClickListener {
            val previousPosition = selectedPosition
            selectedPosition = holder.adapterPosition

            // Update UI if needed (like highlighting selection)
            notifyItemChanged(previousPosition)
            notifyItemChanged(selectedPosition)
        }

        holder.itemView.setBackgroundColor(
            if (position == selectedPosition) Color.LTGRAY else Color.TRANSPARENT
        )
    }

    override fun getItemCount() = students.size

    class StudentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nameTextView: TextView = itemView.findViewById(android.R.id.text1)
        val majorTextView: TextView = itemView.findViewById(android.R.id.text2)
    }

    fun getSelectedStudent(): Student? {
        return if (selectedPosition != RecyclerView.NO_POSITION) {
            students[selectedPosition]
        } else {
            null
        }
    }

    fun deleteSelectedStudent() {
        if (selectedPosition != RecyclerView.NO_POSITION) {
            students.removeAt(selectedPosition)
            notifyItemRemoved(selectedPosition)
            selectedPosition = RecyclerView.NO_POSITION
        }
    }


}