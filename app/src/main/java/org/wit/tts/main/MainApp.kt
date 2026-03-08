package org.wit.tts.main

import android.app.Application
import org.wit.tts.models.TextToSpeechMemStore
import timber.log.Timber
import timber.log.Timber.Forest.i

class MainApp : Application() {

    lateinit var textToSpeeches: TextToSpeechMemStore

    override fun onCreate() {
        super.onCreate()
        Timber.plant(Timber.DebugTree())
        textToSpeeches = TextToSpeechMemStore()
        i("TextToSpeech started")

    }
}
