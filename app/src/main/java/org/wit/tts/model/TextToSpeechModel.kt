package org.wit.tts.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class TextToSpeechModel(var id: Long = 0,
                             var title: String = "",
                             var description: String = "") : Parcelable
