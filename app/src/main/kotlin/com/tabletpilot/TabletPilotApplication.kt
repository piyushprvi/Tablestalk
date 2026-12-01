package com.tabletpilot

import android.app.Application
import android.util.Log
import com.tabletpilot.data.AppContainer

private const val TAG = "TabletPilotApp"

class TabletPilotApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        Log.i(TAG, "TabletPilotApplication starting")
        AppContainer.initialize(this)
    }
}
