package com.example.rima

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

    private lateinit var dbHelper: UserDatabaseHelper

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        dbHelper = UserDatabaseHelper(this)

        val etUsername = findViewById<EditText>(R.id.txtuser)
        val etPassword = findViewById<EditText>(R.id.txtpass)
        val btnlogin = findViewById<Button>(R.id.klik)

        btnlogin.setOnClickListener {
            val username = etUsername.text.toString()
            val password = etPassword.text.toString()

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Harap isi semua field", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val isValid = dbHelper.checkUser(username, password)
            if (isValid) {
                Toast.makeText(this, "Login berhasil", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, dashbordActivity::class.java)

                intent.putExtra("username", username) // kirim data username
                startActivity(intent)
                //Tutup login activity agar tidak bisa balik pakai tombol back
                finish()
            } else {

            }
        }
    }
}