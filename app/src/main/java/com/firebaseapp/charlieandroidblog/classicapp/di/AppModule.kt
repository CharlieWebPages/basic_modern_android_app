package com.firebaseapp.charlieandroidblog.classicapp.di

import com.firebaseapp.charlieandroidblog.classicapp.data.LoginApiService
import com.firebaseapp.charlieandroidblog.classicapp.data.LoginRepositoryImp
import com.firebaseapp.charlieandroidblog.classicapp.domain.ILoginRepository
import com.firebaseapp.charlieandroidblog.classicapp.domain.usecases.ValidationUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

@Module         // indica que esta clase proporciona dependencias.
@InstallIn(SingletonComponent::class)  //  determina en qué componente de Hilt estarán disponibles..
object AppModule {  // object bc... no se.. necesita ser singleton de ley?

    @Provides  //clasica de dagger, indica que esta función fabrica una dependencia.
    fun providesValidationUseCase():  ValidationUseCase{  //def clasica de funcion
        return ValidationUseCase()   // clase k se inyectara..
    }

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        val client = OkHttpClient.Builder()
            .connectTimeout(10, TimeUnit.SECONDS)
            .readTimeout(15, TimeUnit.SECONDS)
            .writeTimeout(15, TimeUnit.SECONDS)
            .callTimeout(30, TimeUnit.SECONDS)
            .build()
        return Retrofit.Builder()
            .baseUrl("http://10.0.2.2:8080/")
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()
    }

    @Provides
    @Singleton
    fun provideLoginApiService(retrofit: Retrofit): LoginApiService {
        return retrofit.create(LoginApiService::class.java)
    }

    @Provides
    fun provideLoginRepository(api: LoginApiService): ILoginRepository {
        return LoginRepositoryImp(api)
    }

}