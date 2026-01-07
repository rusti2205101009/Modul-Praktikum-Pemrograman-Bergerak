package com.example.modul8

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.modul8.api.*
import com.example.modul8.ui.PersonAdapter
import com.example.modul8.api.ApiResponse
import com.example.modul8.api.ApiService
//import com.example.modul8.api.PostRequest
import retrofit2.*
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: PersonAdapter
    private val personList = mutableListOf<Person>()
    private var selectedPerson: Person? = null

//    private lateinit var apiService: ApiService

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

//        val etName = findViewById<EditText>(R.id.etName)
//        val btnSendData = findViewById<Button>(R.id.btnSendData)
//        val btnFetchData = findViewById<Button>(R.id.btnFetchData)
//        val tvResponse = findViewById<TextView>(R.id.tvResponse)
//
//        val retrofit = Retrofit.Builder()
//            .baseUrl("http://10.0.2.2:3000/")
//            .addConverterFactory(GsonConverterFactory.create())
//            .build()
//
//        apiService = retrofit.create(ApiService::class.java)
//
//        btnSendData.setOnClickListener {
//            val name = etName.text.toString().trim()
//            if (name.isEmpty()) {
//                tvResponse.text = "Nama tidak boleh kosong"
//                return@setOnClickListener
//            }
//
//            val request = PostRequest(name)
//            apiService.sendData(request).enqueue(object : Callback<ApiResponse> {
//                override fun onResponse(
//                    call: Call<ApiResponse>,
//                    response: Response<ApiResponse>
//                ) {
//                    if (response.isSuccessful) {
//                        tvResponse.text = response.body()?.message
//                        etName.text.clear()
//                    } else {
//                        tvResponse.text = "Error: ${response.code()}"
//                    }
//                }
//
//                override fun onFailure(call: Call<ApiResponse>, t: Throwable) {
//                    tvResponse.text = "Failure: ${t.message}"
//                }
//            })
//        }
//
//        btnFetchData.setOnClickListener {
//            apiService.getData().enqueue(object : Callback<ApiResponse> {
//                override fun onResponse(
//                    call: Call<ApiResponse>,
//                    response: Response<ApiResponse>
//                ) {
//                    if (response.isSuccessful) {
//                        val dataList = response.body()?.data ?: listOf()
//                        val message = response.body()?.message ?: ""
//                        tvResponse.text = "$message\nData:\n${dataList.joinToString("\n")}"
//                    } else {
//                        tvResponse.text = "Error : ${response.code()}"
//                    }
//                }
//
//                override fun onFailure(call: Call<ApiResponse>, t: Throwable) {
//                    tvResponse.text = "Failure: ${t.message}"
//                }
//            })
//        }
//    }



//    TUGAS MODUL 8
        setContentView(R.layout.activity_main)

        val etName = findViewById<EditText>(R.id.etName)
        val etAge = findViewById<EditText>(R.id.etAge)
        val etGender = findViewById<EditText>(R.id.etGender)
        val etJob = findViewById<EditText>(R.id.etJob)
        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val rvPerson = findViewById<RecyclerView>(R.id.rvPerson)

        adapter = PersonAdapter(personList,
            onEdit = { person -> selectedPerson(person) },
            onDelete = { person -> deletePerson(person) }
        )
        rvPerson.layoutManager = LinearLayoutManager(this)
        rvPerson.adapter = adapter

        btnAdd.setOnClickListener {
            val name = etName.text.toString()
            val age = etAge.text.toString().toIntOrNull() ?: 0
            val gender = etGender.text.toString()
            val job = etJob.text.toString()

            if (name.isEmpty()) {
                Toast.makeText(this, "Nama wajib diisi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val request = PersonRequest(name, age, gender, job)

            if (selectedPerson == null) {
                // CREATE
                ApiClient.apiService.create(request)
                    .enqueue(object : Callback<ApiResponse> {
                        override fun onResponse(call: Call<ApiResponse>, response: Response<ApiResponse>) {
                            Toast.makeText(this@MainActivity, "Data ditambahkan", Toast.LENGTH_SHORT).show()
                            clearForm()
                            getData()
                        }

                        override fun onFailure(call: Call<ApiResponse>, t: Throwable) {
                            t.printStackTrace()
                        }
                    })
            } else {
                // UPDATE
                ApiClient.apiService.update(selectedPerson!!.id!!, request)
                    .enqueue(object : Callback<ApiResponse> {
                        override fun onResponse(call: Call<ApiResponse>, response: Response<ApiResponse>) {
                            Toast.makeText(this@MainActivity, "Data diperbarui", Toast.LENGTH_SHORT).show()
                            clearForm()
                            getData()
                        }

                        override fun onFailure(call: Call<ApiResponse>, t: Throwable) {
                            t.printStackTrace()
                        }
                    })
            }
        }

        findViewById<View>(android.R.id.content).setOnClickListener {
            clearForm()
        }

        getData()
    }

    private fun getData() {
        ApiClient.apiService.getAll().enqueue(object : Callback<ApiResponse> {
            override fun onResponse(call: Call<ApiResponse>, response: Response<ApiResponse>) {
                val people = response.body()?.data ?: emptyList()
                adapter.updateList(people)
            }
            override fun onFailure(call: Call<ApiResponse>, t: Throwable) { t.printStackTrace() }
        })
    }

//    private fun editPerson(person: Person) {
//
//        val etName = findViewById<EditText>(R.id.etName)
//        val etAge = findViewById<EditText>(R.id.etAge)
//        val etGender = findViewById<EditText>(R.id.etGender)
//        val etJob = findViewById<EditText>(R.id.etJob)
//
//        val name = etName.text.toString()
//        val age = etAge.text.toString().toIntOrNull() ?: person.age
//        val gender = etGender.text.toString()
//        val job = etJob.text.toString()
//
//        if (name.isEmpty()) {
//            Toast.makeText(this, "Nama tidak boleh kosong", Toast.LENGTH_SHORT).show()
//            return
//        }
//
//        val updated = PersonRequest(name, age, gender, job)
//
//        ApiClient.apiService.update(person.id!!, updated).enqueue(object : Callback<ApiResponse> {
//            override fun onResponse(call: Call<ApiResponse>, response: Response<ApiResponse>) {
//                Toast.makeText(this@MainActivity, "Updated", Toast.LENGTH_SHORT).show()
//                getData()
//            }
//
//            override fun onFailure(call: Call<ApiResponse>, t: Throwable) {
//                t.printStackTrace()
//            }
//        })
//    }

    private fun selectedPerson(person: Person) {
        selectedPerson = person

        findViewById<EditText>(R.id.etName).setText(person.name)
        findViewById<EditText>(R.id.etAge).setText(person.age.toString())
        findViewById<EditText>(R.id.etGender).setText(person.gender)
        findViewById<EditText>(R.id.etJob).setText(person.job)

        findViewById<Button>(R.id.btnAdd).text = "Update"
    }

    private fun deletePerson(person: Person) {
        ApiClient.apiService.delete(person.id!!)
            .enqueue(object : Callback<ApiResponse> {
                override fun onResponse(call: Call<ApiResponse>, response: Response<ApiResponse>) {
                    Toast.makeText(this@MainActivity, "Data dihapus", Toast.LENGTH_SHORT).show()
                    clearForm()
                    getData()
                }

                override fun onFailure(call: Call<ApiResponse>, t: Throwable) {
                    t.printStackTrace()
                }
            })
    }

    private fun clearForm() {
        findViewById<EditText>(R.id.etName).setText("")
        findViewById<EditText>(R.id.etAge).setText("")
        findViewById<EditText>(R.id.etGender).setText("")
        findViewById<EditText>(R.id.etJob).setText("")
        findViewById<Button>(R.id.btnAdd).text = "Add Person"
        selectedPerson = null
    }
}