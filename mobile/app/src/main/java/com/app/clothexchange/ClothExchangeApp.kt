package com.app.clothexchange

import android.app.Application
import com.app.clothexchange.data.local.PreferencesManager

class ClothExchangeApp : Application() {

    companion object {
        lateinit var instance: ClothExchangeApp
            private set
    }

    lateinit var preferencesManager: PreferencesManager
        private set

    override fun onCreate() {
        super.onCreate()
        instance = this
        preferencesManager = PreferencesManager(this)
    }
}












