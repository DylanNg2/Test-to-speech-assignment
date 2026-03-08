package org.wit.tts.activities

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar
import org.wit.tts.R
import org.wit.tts.databinding.TextToSpeechBinding
import org.wit.tts.main.MainApp
import org.wit.tts.model.TextToSpeechModel
import timber.log.Timber.Forest.i

class TextToSpeechActivity : AppCompatActivity() {
    private lateinit var binding: TextToSpeechBinding
    var textToSpeech = TextToSpeechModel()
    lateinit var app: MainApp
    var edit = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = TextToSpeechBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbarTts.title = title
        setSupportActionBar(binding.toolbarTts)

        app = application as MainApp

        if (intent.hasExtra("text_to_speech_edit")) {
            edit = true
            textToSpeech = intent.extras?.getParcelable("text_to_speech_edit")!!
            binding.ttsTitle.setText(textToSpeech.title)
            binding.ttsDescription.setText(textToSpeech.description)
            binding.btnTts.setText(R.string.save_tts)
        }

        binding.btnTts.setOnClickListener {
            textToSpeech.title = binding.ttsTitle.text.toString()
            textToSpeech.description = binding.ttsDescription.text.toString()

            if (textToSpeech.title.isEmpty()) {
                Snackbar.make(it, R.string.enter_tts_title, Snackbar.LENGTH_LONG)
                    .show()
            } else {
                if (edit) {
                    app.textToSpeeches.update(textToSpeech.copy())
                } else {
                    app.textToSpeeches.create(textToSpeech.copy())
                }
                setResult(RESULT_OK)
                finish()
            }
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_text_to_speech, menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.item_cancel -> {
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
