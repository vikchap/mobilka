package com.example.kanskmb

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DoctorsScheduleActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_doctors_schedule)

        val dept1 = findViewById<TextView>(R.id.dept1)
        dept1.setOnClickListener { v: View? ->
            val intent = Intent(
                this,
                DoctorsScheduleDetailActivity::class.java
            )
            startActivity(intent)
        }
        val dept2 = findViewById<TextView>(R.id.dept2)
        dept2.setOnClickListener {
            val intent = Intent(this, DoctorsScheduleChildrenActivity::class.java)
            startActivity(intent)
        }
        val deptGyn = findViewById<TextView>(R.id.dept3)
        deptGyn.setOnClickListener {
            val intent = Intent(this, DoctorsScheduleGynActivity::class.java)
            startActivity(intent)
        }

        findViewById<TextView>(R.id.dept4).setOnClickListener {
            val intent = Intent(this, DnevnojStacionarActivity::class.java)
            startActivity(intent)
        }
        findViewById<TextView>(R.id.dept5).setOnClickListener {
            val intent = Intent(this, ZhenskayaKonsultaciyaActivity::class.java)
            startActivity(intent)
        }

        findViewById<TextView>(R.id.dept6).setOnClickListener {
            val intent = Intent(this, CardioScheduleActivity::class.java)
            startActivity(intent)
        }
    }
}