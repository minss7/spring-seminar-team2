package com.wafflestudio.spring2026.user.dto

data class patchMyUserRequest(
    val name: String? = null,
    val githubUsername: String? = null,
)
