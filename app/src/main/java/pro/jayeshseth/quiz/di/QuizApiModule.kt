package pro.jayeshseth.quiz.di

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.qualifiers.ApplicationContext
import pro.jayeshseth.quiz.GSON
import pro.jayeshseth.quiz.MOCK_RESPONSE
import pro.jayeshseth.quiz.model.api.QuizApi
import retrofit2.Retrofit
import java.io.IOException
import javax.inject.Named

@Module
@InstallIn(ViewModelComponent::class)
class QuizApiModule {
    @Provides
    fun providesQuizApi(
//        @Named(RetailerConsts.RETROFIT)
        retrofit: Retrofit
    ): QuizApi {
        return retrofit.create(QuizApi::class.java)
    }

//    @Provides
//    @Named(MOCK_RESPONSE)
//    fun providesInventoryMockResponse(
//        @ApplicationContext context: Context,
//        @Named(GSON) gson: Gson
//    ): InventoryListingResponse {
//        val responseString = context.getJsonFromAsset(fileName = "mock_response.json")
//        val responseType = object : TypeToken<InventoryListingResponse>() {}.type
//        return gson.fromJson(responseString, responseType)
//    }
}

fun Context.getJsonFromAsset(fileName: String): String? {
    val jsonString: String
    try {
        jsonString = assets.open(fileName).bufferedReader().use { it.readText() }
    } catch (ioException: IOException) {
        ioException.printStackTrace()
        return null
    }
    return jsonString
}