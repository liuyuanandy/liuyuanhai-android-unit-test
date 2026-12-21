package com.liuyuanhai.unittest

import androidx.lifecycle.Lifecycle
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * 演示如何在 androidTest 中启动指定的 Activity。
 *
 * 运行前提：需要连接模拟器或真机（connectedDebugAndroidTest）。
 */
@RunWith(AndroidJUnit4::class)
class MainActivityTest {

    /**
     * 方式一：用 Rule 启动。
     * 每个 @Test 方法执行前会自动启动 MainActivity，执行完自动销毁。
     */
    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun launchMainActivity_isResumed() {
        // 启动后，Activity 应处于 RESUMED 状态
        assertEquals(Lifecycle.State.RESUMED, activityRule.scenario.state)
    }

    @Test
    fun launchMainActivity_packageNameIsCorrect() {
        // 在 UI 线程中拿到 Activity 实例做断言
        activityRule.scenario.onActivity { activity ->
            assertEquals("com.liuyuanhai.unittest", activity.packageName)
        }
    }
}
