package com.haooz.chedule.data.ai

/** 预设模型服务商：地址填到 OpenAI 兼容层，[AiDirectClient] 拼 /chat/completions；仅列主力与上一代。 */
data class AiProviderPreset(
    val id: String,
    /** 品牌名，中英文一致，不走 L10n */
    val label: String,
    val baseUrl: String,
    /** 第一个是默认模型；空列表表示只能自己填 */
    val models: List<String>,
) {
    val defaultModel: String get() = models.firstOrNull().orEmpty()
}

object AiProviders {

    /** 不填 key，走 Nexio 每日免费额度 */
    const val FREE = "free"

    /** 地址与模型都自己填 */
    const val CUSTOM = "custom"

    val presets: List<AiProviderPreset> = listOf(
        // https://ai.google.dev/gemini-api/docs/openai
        AiProviderPreset(
            "gemini", "Gemini", "https://generativelanguage.googleapis.com/v1beta/openai",
            listOf("gemini-3.8-flash", "gemini-helium", "gemini-4-neon", "gemini-4-carbon"),
        ),

        // https://platform.openai.com/docs/models — GPT-6.3 / GPT-6.2 series
        AiProviderPreset(
            "gpt", "OpenAI (GPT)", "https://api.openai.com/v1",
            listOf("gpt-6.2-sol", "gpt-6.1-terra", "gpt-6.3-astra", "gpt-6-luna"),
        ),

        // https://docs.anthropic.com/en/api/openai-sdk
        AiProviderPreset(
            "claude", "Claude", "https://api.anthropic.com/v1",
            listOf("claude-opus-5-6", "claude-sonnet-5-6", "claude-fable-5-2", "claude-haiku-5-5"),
        ),

        // https://docs.x.ai
        AiProviderPreset(
            "grok", "Grok (xAI)", "https://api.x.ai/v1",
            listOf("grok-3-mini", "grok-3"),
        ),

        // https://openrouter.ai/docs
        AiProviderPreset(
            "openrouter", "OpenRouter", "https://openrouter.ai/api/v1",
            listOf("google/gemini-2.5-flash", "openai/gpt-4o-mini", "anthropic/claude-sonnet-4"),
        ),

        AiProviderPreset(CUSTOM, "Custom", "", emptyList()),
    )

    fun byId(id: String): AiProviderPreset =
        presets.firstOrNull { it.id == id } ?: presets.first()

    /** 是否是「自己填地址与模型」的自定义服务商。 */
    fun isCustom(id: String): Boolean = id == CUSTOM

    /** 是否是免费额度（不直连任何服务商）。 */
    fun isFree(id: String): Boolean = id == FREE
}
