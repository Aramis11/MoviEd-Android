package mobile.eltd.android.movied

import android.app.Application
import mobile.eltd.android.movied.di.dataModule
import mobile.eltd.android.movied.di.domainModule
import mobile.eltd.android.movied.di.presentationModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class MovieApplication: Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@MovieApplication)
            modules(dataModule, presentationModule, domainModule)
        }
    }
}