package org.wit.tts.activities

import android.app.Activity
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuItem
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import org.wit.tts.R
import org.wit.tts.databinding.TextToSpeechListBinding
import org.wit.tts.databinding.CardTexttospeechBinding
import org.wit.tts.main.MainApp
import org.wit.tts.model.TextToSpeechModel

class TextToSpeechList : AppCompatActivity() {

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
        binding.recyclerView.adapter = TextToSpeechAdapter(app.textToSpeeches)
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
                notifyItemRangeChanged(0,app.textToSpeeches.size)
            }
        }
}

class TextToSpeechAdapter constructor(private var textToSpeeches: List<TextToSpeechModel>) :
    RecyclerView.Adapter<TextToSpeechAdapter.MainHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MainHolder {
        val binding = CardTexttospeechBinding.inflate(LayoutInflater.from(parent.context), parent, false)

        return MainHolder(binding)
    }

    override fun onBindViewHolder(holder: MainHolder, position: Int) {
        val textToSpeech = textToSpeeches[holder.adapterPosition]
        holder.bind(textToSpeech)
    }

    override fun getItemCount(): Int = textToSpeeches.size

    class MainHolder(private val binding : CardTexttospeechBinding) :
            RecyclerView.ViewHolder(binding.root) {

        fun bind(textToSpeech: TextToSpeechModel) {
            binding.ttsTitle.text = textToSpeech.title
            binding.ttsDescription.text = textToSpeech.description
        }
    }
}
