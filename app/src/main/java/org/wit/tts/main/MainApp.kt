package org.wit.tts.main

import android.app.Application
import org.wit.tts.model.TextToSpeechModel
import timber.log.Timber
import timber.log.Timber.Forest.i

class MainApp : Application() {

    val textToSpeeches = ArrayList<TextToSpeechModel>()

    override fun onCreate() {
        super.onCreate()
        Timber.plant(Timber.DebugTree())
        i("TextToSpeech started")

    }
}
