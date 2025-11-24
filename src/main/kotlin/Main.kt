package org.example

import ai.koog.agents.core.agent.AIAgent
import ai.koog.prompt.executor.clients.google.GoogleModels
import ai.koog.prompt.executor.llms.all.simpleGoogleAIExecutor
import io.github.cdimascio.dotenv.dotenv
import kotlinx.coroutines.runBlocking

/**
 * Koog基本サンプル: Geminiを使ったシンプルなAIエージェント
 *
 * 実行前に.envファイルを作成してください:
 * GOOGLE_API_KEY=your-api-key-here
 */
fun main(): Unit = runBlocking {
    println("=== Koog + Gemini 基本サンプル出してみるぞー！ ===\n")

    val dotenv = dotenv {
        ignoreIfMissing = false
    }

    val apiKey = dotenv["GOOGLE_API_KEY"]
        ?: error("GOOGLE_API_KEYが.envファイルに設定されていません。")

    val agent = AIAgent(
        promptExecutor = simpleGoogleAIExecutor(apiKey),
        llmModel = GoogleModels.Gemini2_0Flash
    )

    println("質問: Kotlinの特徴を3つ教えてください。\n")
    val result = agent.run("Kotlinの特徴を3つ、簡潔に教えてください。")

    println("回答:")
    println(result)
}
