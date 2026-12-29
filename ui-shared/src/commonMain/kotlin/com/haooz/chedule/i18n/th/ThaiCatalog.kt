package com.haooz.chedule.i18n.th

/**
 * Separated Thai (TH) localization overlay catalog.
 *
 * Kept outside upstream `*Str.kt` files so `git merge upstream/master`
 * stays clean and free of translation merge conflicts.
 */
object ThaiCatalog {

    private val entriesMap: Map<Pair<String, String>, String> by lazy {
        buildMap(2048) {
            val put: (String, String, String) -> Unit = { zh, en, th ->
                this[zh to en] = th
            }
            registerThaiPart1(put)
            registerThaiPart2(put)
            registerThaiPart3(put)
            registerThaiPart4(put)
            registerThaiPart5(put)
        }
    }

    /** Returns the Thai template for `(zh, en)`, or null if unmapped. */
    fun lookup(zh: String, en: String): String? = entriesMap[zh to en]

    /** All registered `(zh, en) -> th` mappings (used by tests and audit checks). */
    fun allEntries(): Map<Pair<String, String>, String> = entriesMap
}
