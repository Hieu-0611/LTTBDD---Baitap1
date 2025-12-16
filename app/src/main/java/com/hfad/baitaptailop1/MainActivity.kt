package com.hfad.baitaptailop1

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val edtEmail = findViewById<TextInputEditText>(R.id.edtEmail)
        val btnCheck = findViewById<MaterialButton>(R.id.btnCheck)
        val tvMessage = findViewById<TextView>(R.id.tvMessage)

        btnCheck.setOnClickListener {
            val email: String? = edtEmail.text?.toString()

            val (msg, isError) = when {
                email.isNullOrBlank() -> "Email không hợp lệ" to true
                !email.contains("@") -> "Email không đúng định dạng" to true
                else -> "Bạn đã nhập email hợp lệ" to false
            }

            tvMessage.text = msg
            tvMessage.setTextColor(
                if (isError) Color.parseColor("#D32F2F") else Color.parseColor("#2E7D32")
            )
            tvMessage.visibility = View.VISIBLE
        }
    }
}
