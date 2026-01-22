package com.example.instagram.data.di

import android.app.Application
import com.example.instagram.data.local.AppDatabase
import com.example.instagram.data.local.PostDao
import com.example.instagram.data.repository.PostRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
//the component you mention here will decide how long the dependencies
//you specify in this appmodule will live
//so here singleton means that the dependency will live as long as our application
//ActivityComponent will live as long as the Activity does
//ViewModel component will live as long as the ViewModel does and so on
object AppModule {

    @Provides
    @Singleton //scope of the dependency, i.e number of such instances that dagger might create
    fun providePostDao(app: Application): PostDao {
        //here you just mention how dagger hilt can create that dependency
        return AppDatabase.getDatabase(app).postDao()
    }

    @Provides
    @Singleton
    fun providePostRepository(postDao: PostDao): PostRepository {
        return PostRepository(postDao)
    }

}