package pro.jayeshseth.quiz.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import pro.jayeshseth.quiz.domain.provider.QuizMockProviderImpl
import pro.jayeshseth.quiz.domain.provider.QuizProvider
import pro.jayeshseth.quiz.domain.provider.QuizRemoteProviderImpl
import pro.jayeshseth.quiz.API_QUIZ_PROVIDER
import pro.jayeshseth.quiz.MOCK_QUIZ_PROVIDER
import javax.inject.Named

@Module
@InstallIn(ViewModelComponent::class)
interface QuizProviderModule {
    @Binds
    @Named(MOCK_QUIZ_PROVIDER)
    fun bindMockQuizProvider(impl: QuizMockProviderImpl): QuizProvider

    @Binds
    @Named(API_QUIZ_PROVIDER)
    fun bindApiQuizProvider(impl: QuizRemoteProviderImpl): QuizProvider
}