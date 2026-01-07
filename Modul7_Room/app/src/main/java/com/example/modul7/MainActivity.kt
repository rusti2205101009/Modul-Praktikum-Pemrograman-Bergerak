package com.example.modul7

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.core.view.setPadding
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.modul7.adapter.StudentAdapter
//import com.example.modul7.db.StudentDAO
import com.example.modul7.model.Student

import com.example.modul7.room.AppDatabase
import com.example.modul7.room.StudentDao
import com.example.modul7.room.StudentEntity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    
//    private lateinit var studentDAO: StudentDAO
    private lateinit var db: AppDatabase
    private lateinit var dao: StudentDao
    private lateinit var adapter: StudentAdapter
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        setContentView(R.layout.activity_main)
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }
        
        setContentView(R.layout.activity_main)
        
//        studentDAO = StudentDAO(this)

        db = AppDatabase.getInstance(this)
        dao = db.studentDao()

        val etNama = findViewById<EditText>(R.id.etNama)
        val etUsia = findViewById<EditText>(R.id.etUsia)
        val btnSimpan = findViewById<Button>(R.id.btnSimpan)
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = StudentAdapter(
//            studentDAO.getAllStudents().toMutableList(),
//            onEdit = { student -> showEditDialog(student) },
//            onDelete = { student -> confirmDelete(student) }

            mutableListOf(),
            onEdit = { student -> showEditDialog(student) },
            onDelete = { student -> confirmDelete(student) }
        )

        recyclerView.adapter = adapter

        loadData()
        
        btnSimpan.setOnClickListener { 
            val nama = etNama.text.toString().trim()
            val usia = etUsia.text.toString().toIntOrNull() ?: 0
            
            if (nama.isNotEmpty()) {
                lifecycleScope.launch {
                    dao.insert(StudentEntity(name = nama, age = usia))
                    loadData()
                }
                etNama.text.clear()
                etUsia.text.clear()

                Toast.makeText(this, "Data tersimpan", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Nama tidak boleh kosong", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun loadData() {
        lifecycleScope.launch {
            val data = dao.getAll().map {
                Student(it.id, it.name, it.age)
            }
            adapter.updateData(data)
        }
    }
    
    private fun showEditDialog(student: Student) {
        val layout = LinearLayout(this).apply { 
            orientation = LinearLayout.VERTICAL
            setPadding(50, 40, 50, 10)
        }
        
        val etNama = EditText(this).apply { 
            setText(student.name)
            hint = "Nama"
        }
            
        val etUsia = EditText(this).apply { 
            setText(student.age.toString())
            hint = "Usia"
            inputType = android.text.InputType.TYPE_CLASS_NUMBER
        }
            layout.addView(etNama)
            layout.addView(etUsia)

        AlertDialog.Builder(this)
            .setTitle("Edit Mahasiswa")
            .setView(layout)
            .setPositiveButton("Simpan") { _, _ ->
                val namaBaru = etNama.text.toString().trim()
                val usiaBaru = etUsia.text.toString().toIntOrNull() ?: 0

                if (namaBaru.isNotEmpty()) {
                    lifecycleScope.launch {
                        dao.update(StudentEntity(student.id, namaBaru, usiaBaru))
                        loadData()
                    }
                    Toast.makeText(this, "Data diperbarui", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Batal", null)
            .show()
    }
    
    private fun confirmDelete(student: Student) {
        AlertDialog.Builder(this)
            .setTitle("Hapus Mahasiswa")
            .setMessage("Yakin ingin menghapus ${student.name}?")
            .setPositiveButton("Ya") {_, _ ->
                lifecycleScope.launch {
                    dao.delete(StudentEntity(student.id, student.name, student.age))
                    loadData()
                }
                Toast.makeText(this, "Data dihapus", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Batal", null)
            .show()
    }
}