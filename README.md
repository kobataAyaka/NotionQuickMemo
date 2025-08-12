# **Notion API 연동 퀵 메모 앱**

떠오른 아이디어나 할 일을 빠르게 입력하고, 지정된 Notion 데이터베이스에 새로운 페이지로 저장하기 위한 간단한 안드로이드 앱입니다.

## **개요**

이 앱은 Notion API와 연동하여 작동합니다. 사용자가 텍스트를 입력하고 '저장' 버튼을 누르면, 사전에 설정된 Notion 데이터베이스에 새로운 페이지가 생성됩니다. 이때 상태는 자동으로 '미착수'로 등록됩니다.  
이 프로젝트는 모던 안드로이드 개발 기술(MVVM, Hilt, Retrofit, Jetpack Compose 등)을 학습하고 실습하는 것을 목표로 합니다.

## **주요 기능**

* **퀵 메모 저장**: 입력한 텍스트를 Notion 데이터베이스에 새 페이지로 저장합니다.

## **기술 스택 및 아키텍처**

이 프로젝트에서는 다음 기술과 라이브러리를 사용합니다.

* **언어**: Kotlin  
* **UI**: Jetpack Compose (선언형 UI 툴킷)  
* **아키텍처**: MVVM (Model-View-ViewModel)  
* **비동기 처리**: Kotlin Coroutines (ViewModel에서는 viewModelScope를 이용)  
* **DI (의존성 주입)**: Hilt  
* **네트워크 통신**: Retrofit2 & Gson  
* **빌드 시스템**: Gradle (Kotlin DSL)

## **설정 및 실행 방법**

이 프로젝트를 로컬 환경에서 실행하려면 다음 절차가 필요합니다.

1. **리포지토리 클론**:  
   ```
   git clone https://github.com/kobataAyaka/NotionQuickMemo.git
   ```

3. **Notion 데이터베이스 준비**:  
   * 연동하려는 Notion 데이터베이스에 다음 두 가지 속성이 있는지 확인해 주세요.  
     * name (종류: 제목)  
     * status (종류: 선택)  
       * 옵션에 미착수(한국어)가 포함되어 있어야 합니다.
       * <img width="1085" height="414" alt="notion" src="https://github.com/user-attachments/assets/5e583c8a-a84d-40dc-b35c-60f7af389975" />

   * 만약 속성 이름이 위와 다르다면, app/src/main/java/com/example/notionmemo/data/NotionData.kt 파일 내의 @SerializedName 값을 실제 속성 이름에 맞게 변경해 주세요.  
4. **API 키와 데이터베이스 ID 설정**:  
   * 프로젝트의 루트 디렉토리에 local.properties라는 이름의 파일을 생성합니다.  
   * 다음 형식으로 당신의 Notion 통합 시크릿 토큰과 연동할 데이터베이스의 ID를 기입합니다. (" 큰따옴표는 포함하지 마세요)  
     ```
     NOTION\_API\_KEY=secret\_xxxxxxxxxxxxxxxxxxxxxxxxxxxx  
     NOTION\_DATABASE\_ID=1234567890abcdef1234567890abcdef
     ```

5. **프로젝트 열기**:  
   * Android Studio에서 이 프로젝트 폴더를 엽니다.  
6. **실행**:  
   * Gradle 동기화가 완료되면 실행 버튼(▶️)을 눌러 에뮬레이터 또는 실제 기기에서 앱을 실행합니다.
