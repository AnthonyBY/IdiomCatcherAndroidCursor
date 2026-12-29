package com.idiom.catcher.android

import android.content.Context
import android.os.Bundle
import com.google.firebase.analytics.FirebaseAnalytics
import com.idiom.cathcer.data.model.IdiomSet

class FirebaseAppAnalytics(context: Context) : Analytics {
    private val firebase = FirebaseAnalytics.getInstance(context)

    override fun screenView(screenName: String) {
        firebase.logEvent(
            FirebaseAnalytics.Event.SCREEN_VIEW,
            Bundle().apply {
                putString(FirebaseAnalytics.Param.SCREEN_NAME, screenName)
            },
        )
    }

    override fun idiomSetOpened(idiomSet: IdiomSet) {
        firebase.logEvent(
            FirebaseAnalytics.Event.SELECT_CONTENT,
            Bundle().apply {
                putString(FirebaseAnalytics.Param.CONTENT_TYPE, "idiom_set")
                putString(FirebaseAnalytics.Param.ITEM_ID, idiomSet.id)
            },
        )
    }
}
