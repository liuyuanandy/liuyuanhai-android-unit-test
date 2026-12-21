package com.liuyuanhai.unittest

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * 用 Compose 测试规则启动 MainActivity，并断言界面上的文字。
 *
 * createAndroidComposeRule 内部其实也是通过 ActivityScenario 启动 Activity，
 * 只是额外把 Compose 的语义树接进来，方便做 UI 断言。
 */
@RunWith(AndroidJUnit4::class)
class MainActivityComposeTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun greetingText_isDisplayed() {
        // MainActivity 里 Greeting(name = "Android") 显示 "Hello Android!"
        composeRule.onNodeWithText("Hello Android!").assertIsDisplayed()
    }
}
