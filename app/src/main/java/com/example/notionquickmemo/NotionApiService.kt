package com.example.notionquickmemo

import com.example.notionquickmemo.data.CreatePageRequest
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path

// Notion API와 통신하기 위한 함수의 설계도
interface NotionApiService {

    // 페이지를 생성(메모를 추가)하기 위한 함수
    @POST("v1/pages")
    suspend fun createPage(
        // 요청 헤더 정보
        @Header("Authorization") authorization: String,
        @Header("Notion-Version") notionVersion: String = "2022-06-28",
        // 요청 본문(body) 정보
        @Body body: CreatePageRequest
    ): Any // TODO: 나중에 정식 데이터 클래스로 교체할 것입니다

    // TODO: 나중에 데이터베이스에서 정보를 가져오는 함수도 여기에 추가할 것입니다
}