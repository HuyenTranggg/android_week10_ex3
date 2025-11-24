package com.example.playstore

// Dữ liệu cho một ứng dụng
data class App(
    val name: String,
    val category: String,
    val rating: String,
    val size: String,
    val imageUrl: String
)

// Dữ liệu cho một Section (danh mục) trên màn hình chính
data class Section(
    val title: String,
    val layoutType: SectionLayout,
    val apps: List<App> = emptyList(),
    val pagedAppGroups: List<List<App>> = emptyList()
)

enum class SectionLayout {
    SUGGESTED_PAGER,      // Giao diện cuộn ngang từng trang (cho 'Sponsored')
    RECOMMENDED_HORIZONTAL // Giao diện cuộn ngang thông thường
}