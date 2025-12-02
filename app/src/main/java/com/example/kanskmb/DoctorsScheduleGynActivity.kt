package com.example.kanskmb

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class DoctorsScheduleGynActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Устанавливаем xml макет для гинекологического отделения
        setContentView(R.layout.activity_doctors_schedule_gyn)
    }
}
