package com.example.notionquickmemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.notionquickmemo.ui.main.MainViewModel
import com.example.notionquickmemo.ui.theme.NotionMemoTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    // Hiltを使ってViewModelを取得
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NotionMemoTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MainScreen(viewModel = viewModel)
                }
            }
        }
    }
}

// 【SwiftUIとの違い💡】
// SwiftUIではViewの本体は`body`プロパティに書きますが、
// Composeでは`@Composable`アノテーションを付けた関数そのものがUI部品になります。
@Composable
fun MainScreen(viewModel: MainViewModel) {
    // 【SwiftUIとの違い💡】
    // SwiftUIの`@State`に相当するのが`remember { mutableStateOf(...) }`です。
    // `mutableStateOf`: 状態を保持し、値の変更をComposeに通知します。
    // `remember`: 再描画（Recomposition）が起きても状態を記憶しておくための必須のおまじないです。
    // これがないと、文字を1文字入力するたびにテキストが空に戻ってしまいます。
    var text by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("새 메모 입력") }, // "新しいメモを入力"
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                viewModel.createMemo(text)
                // メモ作成後、テキストフィールドを空にする
                text = ""
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("저장") // "保存"
        }
    }
}