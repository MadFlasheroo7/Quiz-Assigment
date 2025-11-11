package pro.jayeshseth.quiz.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import pro.jayeshseth.quiz.domain.repo.QuizRepo
import pro.jayeshseth.quiz.domain.repo.QuizRepoImpl
import pro.jayeshseth.quiz.domain.transformer.QuizTransformer
import pro.jayeshseth.quiz.domain.transformer.QuizTransformerImpl

@Module
@InstallIn(ViewModelComponent::class)
abstract class QuizModule {
    @Binds
    abstract fun repo(impl: QuizRepoImpl): QuizRepo

    @Binds
    abstract fun transformer(impl: QuizTransformerImpl): QuizTransformer
}