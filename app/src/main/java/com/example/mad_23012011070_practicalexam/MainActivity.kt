package com.example.mad_23012011070_practicalexam

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupFilterButtons()
        setupActionButtons()
    }

    private fun setupFilterButtons() {
        val btnAll = findViewById<Button>(R.id.btnFilterAll)
        val btnKeynote = findViewById<Button>(R.id.btnFilterKeynote)
        val btnWorkshop = findViewById<Button>(R.id.btnFilterWorkshop)
        val btnNetworking = findViewById<Button>(R.id.btnFilterNetworking)

        val filterButtons = listOf(btnAll, btnKeynote, btnWorkshop, btnNetworking)

        btnAll.setOnClickListener {
            updateFilterButtons(filterButtons, btnAll)
            Toast.makeText(this, "Showing all events", Toast.LENGTH_SHORT).show()
        }

        btnKeynote.setOnClickListener {
            updateFilterButtons(filterButtons, btnKeynote)
            Toast.makeText(this, "Showing keynote events", Toast.LENGTH_SHORT).show()
        }

        btnWorkshop.setOnClickListener {
            updateFilterButtons(filterButtons, btnWorkshop)
            Toast.makeText(this, "Showing workshop events", Toast.LENGTH_SHORT).show()
        }

        btnNetworking.setOnClickListener {
            updateFilterButtons(filterButtons, btnNetworking)
            Toast.makeText(this, "Showing networking events", Toast.LENGTH_SHORT).show()
        }
    }

    private fun updateFilterButtons(buttons: List<Button>, selectedButton: Button) {
        buttons.forEach { button ->
            if (button == selectedButton) {
                button.background = ContextCompat.getDrawable(this, R.drawable.filter_button_selected)
                button.setTextColor(ContextCompat.getColor(this, R.color.black))
            } else {
                button.background = ContextCompat.getDrawable(this, R.drawable.filter_button_unselected)
                button.setTextColor(ContextCompat.getColor(this, R.color.black))
            }
        }
    }

    private fun setupActionButtons() {
        findViewById<Button>(R.id.btnBuyTickets).setOnClickListener {
            Toast.makeText(this, "Buy Tickets clicked", Toast.LENGTH_SHORT).show()
        }

        findViewById<Button>(R.id.btnCalendar).setOnClickListener {
            Toast.makeText(this, "Calendar clicked", Toast.LENGTH_SHORT).show()
        }
    }
}