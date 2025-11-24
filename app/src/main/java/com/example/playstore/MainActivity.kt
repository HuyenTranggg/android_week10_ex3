package com.example.playstore

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView = findViewById<RecyclerView>(R.id.mainRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        // Sử dụng Adapter mới và truyền vào dữ liệu đã được tạo
        recyclerView.adapter = MainSectionAdapter(createSectionData())
    }

    private fun createSectionData(): List<Section> {
        val sponsoredApps = listOf(
            App("Mech Assemble: Zombie Swarm", "Action", "4.8", "624 MB",
                "https://play-lh.googleusercontent.com/2anpQdZ2VZMk6isYItVsHLCGPvogdBKk4tKZ1LVysz6TeY1EpLgGjkYLGcRdzbdCOZhehBRDDJU-OMwjDErZ"),
            App("MU: Hồng Hoà Đao", "Role Playing", "4.8", "339 MB",
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQWoKxW2Al7FtZcgxc7AzqdUBhF2ioNcO5gxg&s"),
            App("War Inc: Rising", "Strategy", "4.9", "231 MB",
                "https://play-lh.googleusercontent.com/TlTT0BS4ndcYvLhxDEuXUci6QDbASrL52sC9VusupxrGqXcwe89uUV6hspns3EWaEQ"),
            App("Asphalt 9: Legends", "Racing", "4.6", "2.5 GB",
                "https://static.wikia.nocookie.net/asphalt/images/e/ef/A9_v1.5_icon.png/revision/latest?cb=20190410200039"),
            App("Call of Duty®: Mobile", "Action", "4.4", "3.1 GB",
                "https://upload.wikimedia.org/wikipedia/vi/0/07/CODM_logo.png"),
            App("Genshin Impact", "Adventure", "4.5", "18 GB",
                "https://static.wikia.nocookie.net/logopedia/images/4/4f/Yuanshen_Icon.png/revision/latest/scale-to-width-down/250?cb=20241230080300"),
            App("Roblox", "Adventure", "4.4", "168 MB",
                "https://upload.wikimedia.org/wikipedia/commons/4/48/Roblox_Logo_2021.png"),
            App("Honor of Kings", "MOBA", "4.7", "1.9 GB",
                "https://play-lh.googleusercontent.com/hEm5NVeEv7UfFJaK8GZdfWe7p3DB_VvYx57qIEHbR0tMV_NToziH0Vbgd6CxLiWF-iURpAe-jsC_UGUDt0diPQ=w240-h480-rw"),
            App("eFootball™ 2025", "Sports", "4.3", "2.8 GB",
                "https://play-lh.googleusercontent.com/koXfW3JR_z4_3KihWWL0k-Xhdc8Ak6kSMFrQFz2FqTULKuiC5L0w_LTTA37LFWYcF98"),
            App("Stumble Guys", "Action", "4.3", "185 MB",
                "https://play-lh.googleusercontent.com/ZCuHVBuEo6qW1IWxj3bOiDekRCpsZIZ4yfyaHWWaKpYrNUK5fyAsVNRF224KhrPbpuZC=s256-rw"),
            App("Brawl Stars", "Action", "4.6", "490 MB",
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQExCCkKRywsRIhm-Vzd_hxAUkO_1iWSu1MBA&s")
        )

        // Tự động chia thành từng nhóm 3
        val sponsoredGroups = sponsoredApps.chunked(3)

        return listOf(
            Section(
                title = "Sponsored • Suggested for you",
                layoutType = SectionLayout.SUGGESTED_PAGER,
                pagedAppGroups = sponsoredGroups
            ),
            Section(
                title = "Recommended for you",
                layoutType = SectionLayout.RECOMMENDED_HORIZONTAL,
                apps = listOf(
                    App("Suno - AI Music &\nBeat Maker", "Music & Audio", "4.5", "50 MB", "https://play-lh.googleusercontent.com/5UR_1gDasYzAjJYSdx9onJ5FT68TVzxcV6O_FjTS2X_95_qHgexX__mCa_23lUIgWlU"),
                    App("Claude by\nAnthropic", "Productivity", "4.7", "45 MB", "https://play-lh.googleusercontent.com/4S1nfdKsH_1tJodkHrBHimqlCTE6qx6z22zpMyPaMc_Rlr1EdSFDI1I6UEVMnokG5zI"),
                    App("DramaBox -\nShort Drama", "Entertainment", "4.3", "78 MB", "https://play-lh.googleusercontent.com/dYAF42EhNGgGhC7nLHNSZkWs11W5Dv0mRWZBv6IgLDTh3l8eolsjeAVGg-HVHt9YWyA"),
                    App("Pilot - Travel\nAssistant", "Travel", "4.6", "52 MB", "https://play-lh.googleusercontent.com/I-LXgEXnrPtYK2vjhWJTboBDvD1z9UZVV_embK4sq7Z8GVUWZjnFaoLbTZqBY4S3Kr8Z"),
                    App("PhotoRoom -\nBG Remover", "Photo & Video", "4.8", "120 MB", "https://play-lh.googleusercontent.com/0Zb-LP5DFkezAVnX6ez5Op-qbchLdMffqIY9ct9qmmN1cMZlWCEBwK3BLIgKdi-X0Q"),
                    App("Notion - Notes\n& Tasks", "Productivity", "4.6", "95 MB", "https://play-lh.googleusercontent.com/vaxxIC1qaXOd1q1hmL7c66N-Mp4LXuQIuBZGM0dPIbwmyWcJAXbhIIZ8hNBWvar54c_j")
                )
            ),
            Section(
                title = "Popular games",
                layoutType = SectionLayout.RECOMMENDED_HORIZONTAL,
                apps = listOf(
                    App("PUBG Mobile", "Action", "4.2", "750 MB", "https://play-lh.googleusercontent.com/9Q5je4kYh5EVvDLJSp20Vr6fFZB6qWAF0EtXj37o2h8yzD6vuvwa4fph83q7uIHkMQ7O=w240-h480-rw"),
                    App("Mobile Legends", "MOBA", "4.1", "450 MB", "https://play-lh.googleusercontent.com/t1qYs5Ern-dXiip7tUxlNbZQSTWm1wEeWe2-S5ViiIzgg3ccqcYGM0i-KhJ_zVIwd4bk3qqdhGBmy4ZN8nW8"),
                    App("Genshin Impact", "RPG", "4.5", "15 GB", "https://static.wikia.nocookie.net/logopedia/images/4/4f/Yuanshen_Icon.png/revision/latest/scale-to-width-down/250?cb=20241230080300"),
                    App("Free Fire", "Battle Royale", "4.0", "650 MB", "https://play-lh.googleusercontent.com/1wE91ae_1YIJtIjQ1YJz5RhAajxEpF1TfrXGg7tcrKl90MOnF7XdFj71pw_MSQbyhM5PYz-eRdeBFQBzSGrV"),
                    App("Clash of Clans", "Strategy", "4.5", "200 MB", "https://play-lh.googleusercontent.com/sFmWfYbYp_2ea7VRMTnwd3gjIBrPGXHj_d_ab1_k1q1p2OMk4riGMF1vqxdhONOtTYOt_BVpk7a4AYcKU68LNGQ")
                )
            ),
        )
    }
}