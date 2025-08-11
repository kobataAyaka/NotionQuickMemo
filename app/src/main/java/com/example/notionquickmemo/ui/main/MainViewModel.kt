package com.example.notionquickmemo.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notionquickmemo.repository.NotionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * UI(화면)의 상태를 관리하고, Repository와 통신하는 클래스.
 */
@HiltViewModel
class MainViewModel @Inject constructor(
    private val repository: NotionRepository
) : ViewModel() {

    /**
     * UI에서 호출할 메모 생성 함수.
     * @param title 메모의 제목
     */
    fun createMemo(title: String) {
        // 제목이 비어있으면 아무것도 하지 않음
        if (title.isBlank()) {
            return
        }

        // viewModelScope를 사용하여 코루틴을 실행 (안전한 비동기 처리)
        viewModelScope.launch {
            // Repository에 메모 생성을 요청. 상태는 기본적으로 '미착수'로 설정.
            repository.createMemo(title = title, status = "미착수")
            // TODO: UI에 생성 완료 또는 실패 상태를 알리는 로직 추가
        }
    }
}