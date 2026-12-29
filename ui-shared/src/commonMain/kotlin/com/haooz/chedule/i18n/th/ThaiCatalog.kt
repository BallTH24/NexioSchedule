package com.haooz.chedule.i18n.th

/**
 * Separated Thai (TH) localization overlay catalog.
 *
 * Kept outside upstream `*Str.kt` files so `git merge upstream/master`
 * stays clean and free of translation merge conflicts.
 */
object ThaiCatalog {

    // Nested map avoids allocating Pair(zh, en) on every lookup.
    private val nestedEntriesMap: Map<String, Map<String, String>> by lazy {
        val builder = LinkedHashMap<String, LinkedHashMap<String, String>>(1536)
        val put: (String, String, String) -> Unit = { zh, en, th ->
            builder.getOrPut(zh) { LinkedHashMap(1) }[en] = th
        }
        registerThaiPart1(put)
        registerThaiPart2(put)
        registerThaiPart3(put)
        registerThaiPart4(put)
        registerThaiPart5(put)
        builder
    }

    /** Returns the Thai template for `(zh, en)`, or null if unmapped. */
    fun lookup(zh: String, en: String): String? = nestedEntriesMap[zh]?.get(en)

    /** All registered `(zh, en) -> th` mappings (used by tests and audit checks). */
    fun allEntries(): Map<Pair<String, String>, String> = buildMap(nestedEntriesMap.size) {
        nestedEntriesMap.forEach { (zh, enMap) ->
            enMap.forEach { (en, th) ->
                put(zh to en, th)
            }
        }
    }
}
