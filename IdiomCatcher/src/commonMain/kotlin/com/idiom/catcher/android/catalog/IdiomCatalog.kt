package com.idiom.catcher.android.catalog

import com.idiom.cathcer.data.IdiomsDataSource
import com.idiom.cathcer.data.model.Idiom
import com.idiom.cathcer.data.model.IdiomSet

/** An idiom together with the set it belongs to. */
data class IdiomEntry(val idiomSet: IdiomSet, val idiom: Idiom) {
    /** Idiom ids repeat between sets, so the key has the set id too. It is saved on the phone. */
    val key: String = "${idiomSet.id}/${idiom.id}"
}

/** Every idiom in the app, in the order of the dashboard. */
object IdiomCatalog {
    val entries: List<IdiomEntry> by lazy {
        IdiomsDataSource.getAllIdiomSets().flatMap { it.entries() }
    }

    private val entriesByKey by lazy { entries.associateBy { it.key } }

    /** Skips keys of idioms that the app no longer has. */
    fun find(keys: List<String>): List<IdiomEntry> = keys.mapNotNull { entriesByKey[it] }
}

fun IdiomSet.entries(): List<IdiomEntry> = idioms.map { IdiomEntry(this, it) }
