package com.idiom.catcher.android

import com.idiom.cathcer.data.model.IdiomSet

interface Analytics {
    fun screenView(screenName: String)
    fun idiomSetOpened(idiomSet: IdiomSet)
}
