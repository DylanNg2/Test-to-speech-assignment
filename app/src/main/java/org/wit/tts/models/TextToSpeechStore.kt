package org.wit.tts.models

import org.wit.tts.model.TextToSpeechModel

interface TextToSpeechStore {
    fun findAll(): List<TextToSpeechModel>
    fun create(textToSpeech: TextToSpeechModel)
    fun update(textToSpeech: TextToSpeechModel)
}
