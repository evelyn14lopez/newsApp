package com.evelyn.technewsapp

import java.io.Serializable

data class Source(
    val id: String?,
    val name: String?
) : Serializable

data class Article(
    val title: String?,
    val description: String?,
    val url: String?,
    val urlToImage: String?,
    val source: Source?,
    val publishedAt: String?
) : Serializable
