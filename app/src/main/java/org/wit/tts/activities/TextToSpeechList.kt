package org.wit.tts.activities

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import org.wit.tts.R
import org.wit.tts.adapters.TextToSpeechAdapter
import org.wit.tts.adapters.TextToSpeechListener
import org.wit.tts.databinding.TextToSpeechListBinding
import org.wit.tts.main.MainApp
import org.wit.tts.model.TextToSpeechModel

class TextToSpeechList : AppCompatActivity(), TextToSpeechListener {

    lateinit var app: MainApp
    private lateinit var binding: TextToSpeechListBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = TextToSpeechListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.toolbar.title = title
        setSupportActionBar(binding.toolbar)

        app = application as MainApp

        val layoutManager = LinearLayoutManager(this)
        binding.recyclerView.layoutManager = layoutManager
        binding.recyclerView.adapter = TextToSpeechAdapter(app.textToSpeeches.findAll(), this)

        binding.fab.setOnClickListener {
            val launcherIntent = Intent(this, TextToSpeechActivity::class.java)
            getResult.launch(launcherIntent)
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.item_add -> {
                val launcherIntent = Intent(this, TextToSpeechActivity::class.java)
                getResult.launch(launcherIntent)
            }
        }
        return super.onOptionsItemSelected(item)
    }

    private val getResult =
        registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) {
            if (it.resultCode == Activity.RESULT_OK) {
                (binding.recyclerView.adapter)?.
                notifyItemRangeChanged(0, app.textToSpeeches.findAll().size)
            }
        }

    override fun onTextToSpeechClick(textToSpeech: TextToSpeechModel) {
        val launcherIntent = Intent(this, TextToSpeechActivity::class.java)
        launcherIntent.putExtra("text_to_speech_edit", textToSpeech)
        getClickResult.launch(launcherIntent)
    }

    private val getClickResult =
        registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) {
            if (it.resultCode == Activity.RESULT_OK) {
                (binding.recyclerView.adapter)?.
                notifyItemRangeChanged(0, app.textToSpeeches.findAll().size)
            }
        }
}
