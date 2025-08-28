package tool.xfy9326.schedule

import android.app.Application
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import tool.xfy9326.schedule.utils.CrashLoggerUtils
import tool.xfy9326.schedule.utils.view.NextCourseWidgetUtils
import tool.xfy9326.schedule.utils.view.ViewUtils

class App : Application() {
    companion object {
        lateinit var instance: App
            private set
    }

    val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)

    override fun onCreate() {
        super.onCreate()
        instance = this

        // 异常收集器初始化
        CrashLoggerUtils.init(this)

        // 初始化夜间模式设定
        ViewUtils.initNightMode()

        // 初始化'下一节课'的数据监听（仅限运行APP期间）
        NextCourseWidgetUtils.initDataObserver()
    }
}