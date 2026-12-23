package com.example.androidlearning.repository

import com.example.androidlearning.network.ApiService
import com.example.androidlearning.network.PostDto
import kotlinx.coroutines.CancellationException
import javax.inject.Inject

class PostRepository @Inject constructor(
    private val apiService: ApiService
) {
    suspend fun getPosts(page: Int = 1, limit: Int = 20): Result<List<PostDto>> {
        return try {
            val response = apiService.getPosts(page = page, limit = limit)
            if (response.isSuccessful) {
                Result.success(response.body().orEmpty())
            } else {
                Result.failure(Exception("HTTP ${response.code()}: ${response.message()}"))
            }
        } catch (e: CancellationException) {
            throw e // never swallow coroutine cancellation!
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getPostById(id: Int): Result<PostDto> {
        return try {
            // Notice: ApiService.getPostById returns PostDto directly (throws HttpException on 4xx/5xx)
            val post = apiService.getPostById(id)
            Result.success(post)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun createPost(post: PostDto): Result<PostDto> {
        return try {
            val response = apiService.createPost(post)
            val body = response.body()
            if (response.isSuccessful && body != null) {
                Result.success(body)
            } else {
                Result.failure(Exception("HTTP ${response.code()}: ${response.message()}"))
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}