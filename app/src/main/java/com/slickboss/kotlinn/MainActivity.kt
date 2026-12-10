package com.slickboss.kotlinn

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Random

class MainActivity : AppCompatActivity() {

    private val nameList = arrayListOf("Ada", "Ifeoma", "Chioma", "Daniella", "Rejoice")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val winnerText = findViewById<TextView>(R.id.winnerText)
        val decideButton = findViewById<Button>(R.id.decideButton)
        val addButton = findViewById<Button>(R.id.addButton)
        val addName = findViewById<EditText>(R.id.addName)

        decideButton.setOnClickListener {
            val random = Random()
            val randomName = random.nextInt(nameList.count())
            winnerText.text = "You just won yourself a swag - ${nameList[randomName]}"
        }

        addButton.setOnClickListener {
            val newName = addName.text.toString()
            if (newName.isNotBlank()) {
                nameList.add(newName)
                addName.text.clear()
            }
        }
    }
}
