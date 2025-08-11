package com.example.notionquickmemo.repository

import android.util.Log
import com.example.notionquickmemo.data.CreatePageRequest
import com.example.notionquickmemo.NotionApiService
import com.example.notionquickmemo.data.*
import com.example.notionquickmemo.BuildConfig
import javax.inject.Inject

/**
 * Notion API와 관련된 데이터 처리를 담당하는 클래스.
 * ViewModel은 이 Repository를 통해 데이터에 접근합니다.
 */
class NotionRepository @Inject constructor(
    private val apiService: NotionApiService
) {

    /**
     * Notion에 새로운 메모 페이지를 생성합니다.
     * @param databaseId 메모를 추가할 데이터베이스의 ID
     * @param title 메모의 제목
     * @param status 메모의 상태 (예: "미착수", "진행중", "완료")
     */
    suspend fun createMemo(title: String, status: String) {
        try {
            val databaseId = BuildConfig.NOTION_DATABASE_ID
            val authorization = "Bearer ${BuildConfig.NOTION_API_KEY}"

            val request = CreatePageRequest(
                parent = Parent(databaseId = databaseId),
                properties = Properties(
                    title = TitleProperty(
                        title = listOf(
                            TitleContent(
                                text = Text(content = title)
                            )
                        )
                    ),
                    status = SelectProperty(
                        select = SelectOption(name = status)
                    )
                )
            )

            apiService.createPage(
                authorization = authorization,
                body = request
            )
            Log.d("NotionRepository", "메모 생성 성공: $title")
        } catch (e: Exception) {
            // 실패
            Log.e("NotionRepository", "메모 생성 실패", e)
        }
    }
}