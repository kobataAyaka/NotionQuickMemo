package com.example.notionquickmemo.data

import com.google.gson.annotations.SerializedName

/**
 * Notion 페이지 생성을 요청할 때 보내는 데이터의 최상위 구조
 */
data class CreatePageRequest(
    val parent: Parent,
    val properties: Properties
)

data class Parent(
    @SerializedName("database_id")
    val databaseId: String
)

data class Properties(
    // 'name'은 Notion DB의 타이틀 속성의 실제 이름입니다.
    // 이 이름은 사용하는 DB에 따라 변경될 수 있습니다.
    @SerializedName("name")
    val title: TitleProperty,

    // 'status'는 Notion DB의 선택 속성의 실제 이름입니다.
    @SerializedName("status")
    val status: SelectProperty
)

data class TitleProperty(
    val title: List<TitleContent>
)

data class TitleContent(
    val text: Text
)

data class Text(
    val content: String
)

data class SelectProperty(
    val select: SelectOption
)

data class SelectOption(
    val name: String
)