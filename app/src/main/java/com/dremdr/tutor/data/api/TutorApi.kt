package com.dremdr.tutor.data.api

import com.dremdr.tutor.data.models.ChatRequest
import com.dremdr.tutor.data.models.ChatResponse
import com.dremdr.tutor.data.models.Module
import com.dremdr.tutor.data.models.QuizQuestion
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface TutorApi {

    @GET("/api/modules")
    suspend fun getModules(): List<Module>

    @GET("/api/question")
    suspend fun getQuestion(
        @Query("modulo") modulo: Int,
        @Query("disciplina") disciplina: String? = null
    ): QuizQuestion

    @POST("/api/chat")
    suspend fun chat(@Body request: ChatRequest): ChatResponse
}
