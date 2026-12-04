package com.kovalevskyi.sudoku

import android.app.Application
import android.util.Log
import timber.log.Timber

/**
 * Application class that configures logging.
 * Debug builds log everything with class-name tags, release builds keep only warnings and errors.
 */
class SudokuApp : Application() {

    override fun onCreate() {
        super.onCreate()
        Timber.plant(if (BuildConfig.DEBUG) Timber.DebugTree() else ReleaseTree())
        Timber.i("Application started, version %s", BuildConfig.VERSION_NAME)
    }

    private class ReleaseTree : Timber.Tree() {

        override fun isLoggable(tag: String?, priority: Int): Boolean = priority >= Log.WARN

        override fun log(priority: Int, tag: String?, message: String, t: Throwable?) {
            Log.println(priority, tag ?: TAG, message)
            if (t != null) {
                Log.println(priority, tag ?: TAG, Log.getStackTraceString(t))
            }
        }
    }

    private companion object {
        const val TAG = "Sudoku"
    }
}
