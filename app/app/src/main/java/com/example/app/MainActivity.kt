package com.example.app

import android.os.Bundle
import android.widget.*
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {

    private lateinit var ownerNameEditText: EditText
    private lateinit var speciesListView: ListView
    private lateinit var ageTextView: TextView
    private lateinit var ageSeekBar: SeekBar
    private lateinit var visitReasonEditText: EditText
    private lateinit var timeEditText: EditText
    private lateinit var submitButton: Button
    private lateinit var resultTextView: TextView

    private var selectedSpecies = "Nie wybrano"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupListView()
        setupSeekBar()
        setupButton()
    }

    private fun initViews() {
        ownerNameEditText = findViewById(R.id.imienazwisko)
        speciesListView = findViewById(R.id.lista)
        ageTextView = findViewById(R.id.wiek)
        ageSeekBar = findViewById(R.id.seekBar)
        visitReasonEditText = findViewById(R.id.celwizyty)
        timeEditText = findViewById(R.id.godzina)
        submitButton = findViewById(R.id.button)

        resultTextView = TextView(this).apply {
            textSize = 16f
            id = TextView.generateViewId()
        }

        findViewById<LinearLayout>(R.id.activity_main_root)
            .addView(resultTextView)
    }

    private fun setupListView() {
        val speciesList = listOf("Pies", "Kot", "Świnka morska")

        speciesListView.apply {
            adapter = ArrayAdapter(
                this@MainActivity,
                android.R.layout.simple_list_item_single_choice,
                speciesList
            )
            choiceMode = ListView.CHOICE_MODE_SINGLE

            setOnItemClickListener { _, _, position, _ ->
                selectedSpecies = speciesList[position]
                ageSeekBar.max = when (selectedSpecies) {
                    "Pies" -> 18
                    "Kot" -> 20
                    else -> 9
                }
                ageSeekBar.progress = 0
                ageTextView.text = "0"
            }
        }
    }

    private fun setupSeekBar() {
        ageSeekBar.setOnSeekBarChangeListener(
            object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(
                    seekBar: SeekBar?,
                    progress: Int,
                    fromUser: Boolean
                ) {
                    ageTextView.text = progress.toString()
                }

                override fun onStartTrackingTouch(seekBar: SeekBar?) {}
                override fun onStopTrackingTouch(seekBar: SeekBar?) {}
            }
        )
    }

    private fun setupButton() {
        submitButton.setOnClickListener {
            val message = buildString {
                appendLine("Imię i nazwisko: ${ownerNameEditText.text}")
                appendLine("Gatunek: $selectedSpecies")
                appendLine("Wiek: ${ageTextView.text}")
                appendLine("Cel wizyty: ${visitReasonEditText.text}")
                appendLine("Czas: ${timeEditText.text}")
            }
            resultTextView.text = message
        }
    }
}