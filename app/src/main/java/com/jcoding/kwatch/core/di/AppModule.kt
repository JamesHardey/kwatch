package com.jcoding.kwatch.core.di

import android.app.Application
import android.content.Context
import com.google.android.gms.auth.api.identity.BeginSignInRequest
import com.google.android.gms.auth.api.identity.Identity
import com.jcoding.kwatch.R
import com.jcoding.kwatch.core.util.Constant
import com.jcoding.kwatch.data.datastore.UserPreferencesDataSource
import com.jcoding.kwatch.data.remote.ApiService
import com.jcoding.kwatch.data.repository.GenreRepositoryImpl
import com.jcoding.kwatch.data.repository.MovieAppRepositoryImpl
import com.jcoding.kwatch.data.repository.UserRepositoryImpl
import com.jcoding.kwatch.domain.repository.FirebaseRepository
import com.jcoding.kwatch.domain.repository.GenreRepository
import com.jcoding.kwatch.domain.repository.MovieAppRepository
import com.jcoding.kwatch.domain.repository.UserRepository
import com.jcoding.kwatch.domain.use_case.*
import com.jcoding.kwatch.domain.use_case.user.AddFavoriteUseCase
import com.jcoding.kwatch.domain.use_case.user.ClearUserUseCase
import com.jcoding.kwatch.domain.use_case.user.GetFavoriteUseCase
import com.jcoding.kwatch.domain.use_case.user.GetUserUseCase
import com.jcoding.kwatch.domain.use_case.user.SaveUserUseCase
import com.jcoding.kwatch.domain.use_case.user.UpdateUserUseCase
import com.jcoding.kwatch.domain.use_case.user.UserSignOutUseCase
import com.jcoding.kwatch.domain.use_case.user.UserUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Named
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
object HiltModules {

    @Singleton
    @Provides
    fun provideApiService(): ApiService {
        return Retrofit.Builder().baseUrl(Constant.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create()).build()
            .create(ApiService::class.java)
    }


    @Provides
    @Singleton
    fun provideMainRepository(apiService: ApiService): MovieAppRepository {
        return MovieAppRepositoryImpl(apiService = apiService)
    }


    @Provides
    @Singleton
    fun provideGenreRepository(apiService: ApiService): GenreRepository {
        return GenreRepositoryImpl(apiService = apiService)
    }

    @Provides
    @Singleton
    fun provideUserPreferenceDataSource(
        @ApplicationContext context: Context
    ): UserPreferencesDataSource {
        return UserPreferencesDataSource(context = context)
    }

    @Provides
    @Singleton
    fun provideUserRepository(userPreference: UserPreferencesDataSource): UserRepository {
        return UserRepositoryImpl(userPreference = userPreference)
    }


    @Provides
    @Singleton
    fun provideMovieUseCase(
        repository: MovieAppRepository,
        genreRepository: GenreRepository
    ): MovieUseCase {
        return MovieUseCase(
            getLatestMoviesUseCase = GetLatestMoviesUseCase(repository),
            getUpcomingMoviesUseCase = GetUpcomingMoviesUseCase(repository),
            getMovieDetailUseCase = GetMovieDetailUseCase(repository),
            getTrendingMoviesUseCase = GetTrendingMoviesUseCase(repository),
            getPopularMoviesUseCase = GetPopularMoviesUseCase(repository),
            getRecommendedMoviesUseCase = GetRecommendedMoviesUseCase(repository),
            getMoviesGenresUseCase = GetMoviesGenresUseCase(genreRepository),
            getSearchMovieUseCase = GetSearchMovieUseCase(repository),
            getMovieCastUseCase = GetMovieCastUseCase(repository),
            getSimilarMoviesUseCase = GetSimilarMoviesUseCase(repository),
            getPersonDetailsUseCase = GetPersonDetailsUseCase(repository)
        )
    }

    @Provides
    @Singleton
    fun provideUserUseCase(
        repository: UserRepository,
        firebaseRepository: FirebaseRepository,
    ): UserUseCase {
        return UserUseCase(
            getUserUseCase = GetUserUseCase(repository),
            saveUserUseCase = SaveUserUseCase(repository),
            updateUserUseCase = UpdateUserUseCase(firebaseRepository),
            addFavoriteUseCase = AddFavoriteUseCase(firebaseRepository),
            getFavoriteUseCase = GetFavoriteUseCase(firebaseRepository),
            userSignOutUseCase = UserSignOutUseCase(firebaseRepository),
            clearUserUseCase = ClearUserUseCase(repository)
        )
    }

    @Provides
    fun provideOneTapClient(
        @ApplicationContext
        context: Context
    ) = Identity.getSignInClient(context)

    @Provides
    @Named("signInRequest")
    fun provideSignInRequest(
        app: Application
    ) = BeginSignInRequest.Builder()
        .setGoogleIdTokenRequestOptions(
            BeginSignInRequest
                // 1.
                .GoogleIdTokenRequestOptions.builder()
                .setSupported(true)
                // 2.
                .setServerClientId(app.getString(R.string.web_client_id))
                // 3.
                .setFilterByAuthorizedAccounts(true)
                .build()
        )
        // 4.
        .setAutoSelectEnabled(true)
        .build()


    @Provides
    @Named("signUpRequest")
    fun provideSignUpRequest(
        app: Application
    ) = BeginSignInRequest.Builder()
        .setGoogleIdTokenRequestOptions(
            BeginSignInRequest
                // 1.
                .GoogleIdTokenRequestOptions.builder()
                .setSupported(true)
                // 2.
                .setServerClientId(app.getString(R.string.web_client_id))
                // 5.
                .setFilterByAuthorizedAccounts(false)
                .build()
        )
        .build()


}