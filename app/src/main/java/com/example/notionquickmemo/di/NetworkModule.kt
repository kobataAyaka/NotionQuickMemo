package com.example.notionquickmemo.di // 패키지 이름은 본인의 것에 맞게 수정해주세요

import com.example.notionquickmemo.NotionApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    // Retrofit 인스턴스를 제공하는 함수
    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://api.notion.com/") // Notion API의 기본 주소
            .addConverterFactory(GsonConverterFactory.create()) // JSON 변환기
            .build()
    }

    // NotionApiService 인스턴스를 제공하는 함수
    @Provides
    @Singleton
    fun provideNotionApiService(retrofit: Retrofit): NotionApiService {
        return retrofit.create(NotionApiService::class.java)
    }
}