package org.wit.tts.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import org.wit.tts.databinding.CardTexttospeechBinding
import org.wit.tts.model.TextToSpeechModel

interface TextToSpeechListener {
    fun onTextToSpeechClick(textToSpeech: TextToSpeechModel)
}

class TextToSpeechAdapter constructor(
    private var textToSpeeches: List<TextToSpeechModel>,
    private val listener: TextToSpeechListener
) :
    RecyclerView.Adapter<TextToSpeechAdapter.MainHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MainHolder {
        val binding = CardTexttospeechBinding
            .inflate(LayoutInflater.from(parent.context), parent, false)

        return MainHolder(binding)
    }

    override fun onBindViewHolder(holder: MainHolder, position: Int) {
        val textToSpeech = textToSpeeches[holder.adapterPosition]
        holder.bind(textToSpeech, listener)
    }

    override fun getItemCount(): Int = textToSpeeches.size

    class MainHolder(private val binding: CardTexttospeechBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(textToSpeech: TextToSpeechModel, listener: TextToSpeechListener) {
            binding.ttsTitle.text = textToSpeech.title
            binding.ttsDescription.text = textToSpeech.description
            binding.root.setOnClickListener { listener.onTextToSpeechClick(textToSpeech) }
        }
    }
}
