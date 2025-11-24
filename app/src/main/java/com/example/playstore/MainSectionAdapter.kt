package com.example.playstore

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.PagerSnapHelper
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions

/**
 * Adapter chính, quản lý tất cả các loại Section trên màn hình.
 * Sử dụng nhiều loại ViewHolder để hiển thị các giao diện khác nhau.
 */
class MainSectionAdapter(private val sections: List<Section>) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    // Hằng số để định danh các loại ViewHolder
    private companion object {
        const val TYPE_SUGGESTED_PAGER = 0
        const val TYPE_RECOMMENDED_HORIZONTAL = 1
    }

    // Quyết định loại ViewHolder nào sẽ được sử dụng cho một vị trí (position)
    override fun getItemViewType(position: Int): Int {
        return when (sections[position].layoutType) {
            SectionLayout.SUGGESTED_PAGER -> TYPE_SUGGESTED_PAGER
            SectionLayout.RECOMMENDED_HORIZONTAL -> TYPE_RECOMMENDED_HORIZONTAL
        }
    }

    // Tạo ViewHolder tương ứng với viewType
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        // Sử dụng cùng một layout item_section cho cả hai loại ViewHolder
        val view = inflater.inflate(R.layout.item_section, parent, false)
        return when (viewType) {
            TYPE_SUGGESTED_PAGER -> SuggestedSectionVH(view)
            TYPE_RECOMMENDED_HORIZONTAL -> RecommendedSectionVH(view)
            else -> throw IllegalArgumentException("Invalid view type")
        }
    }

    // Gắn dữ liệu vào ViewHolder
    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val section = sections[position]
        when (holder) {
            is SuggestedSectionVH -> holder.bind(section)
            is RecommendedSectionVH -> holder.bind(section)
        }
    }

    override fun getItemCount(): Int = sections.size

    //--- CÁC LỚP VIEWHOLDER ---//

    /**
     * ViewHolder cho Section "Sponsored • Suggested for you".
     * Quản lý một RecyclerView ngang với hiệu ứng PagerSnap.
     */
    class SuggestedSectionVH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val titleText: TextView = itemView.findViewById(R.id.sectionTitle)
        private val moreIcon: View = itemView.findViewById(R.id.moreIcon)
        private val nestedRecycler: RecyclerView = itemView.findViewById(R.id.appsRecyclerView)
        private val arrowButton: ImageView = itemView.findViewById(R.id.arrowButton)

        init {
            // Gắn PagerSnapHelper một lần duy nhất
            PagerSnapHelper().attachToRecyclerView(nestedRecycler)
        }

        fun bind(section: Section) {
            titleText.text = section.title
            arrowButton.visibility = View.GONE

            nestedRecycler.apply {
                layoutManager = LinearLayoutManager(itemView.context, LinearLayoutManager.HORIZONTAL, false)
                // Padding để item có thể nằm giữa màn hình khi snap
                setPadding(48, 0, 48, 0)
                clipToPadding = false
                adapter = PagerAppGroupAdapter(section.pagedAppGroups)
            }
        }
    }

    /**
     * ViewHolder cho các Section cuộn ngang thông thường.
     * Quản lý một RecyclerView ngang đơn giản.
     */
    class RecommendedSectionVH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val titleText: TextView = itemView.findViewById(R.id.sectionTitle)
        private val nestedRecycler: RecyclerView = itemView.findViewById(R.id.appsRecyclerView)
        private val arrowButton: ImageView = itemView.findViewById(R.id.arrowButton)

        fun bind(section: Section) {
            titleText.text = section.title
            arrowButton.visibility = View.VISIBLE

            nestedRecycler.apply {
                layoutManager = LinearLayoutManager(itemView.context, LinearLayoutManager.HORIZONTAL, false)
                // Xóa padding để danh sách cuộn bình thường
                setPadding(0, 0, 0, 0)
                clipToPadding = true
                adapter = HorizontalAppAdapter(section.apps)
            }
        }
    }
}


//--- CÁC LỚP ADAPTER LỒNG NHAU (PRIVATE) ---//

/**
 * Adapter lồng nhau cho Section "Suggested".
 * Tương đương với GroupThreeAdapter cũ.
 */
private class PagerAppGroupAdapter(private val groups: List<List<App>>) :
    RecyclerView.Adapter<PagerAppGroupAdapter.VH>() {

    class VH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val icon1: ImageView = itemView.findViewById(R.id.icon1)
        private val name1: TextView = itemView.findViewById(R.id.name1)
        private val category1: TextView = itemView.findViewById(R.id.category1)
        private val rating1: TextView = itemView.findViewById(R.id.rating1)
        private val size1: TextView = itemView.findViewById(R.id.size1)
        private val icon2: ImageView = itemView.findViewById(R.id.icon2)
        private val name2: TextView = itemView.findViewById(R.id.name2)
        private val category2: TextView = itemView.findViewById(R.id.category2)
        private val rating2: TextView = itemView.findViewById(R.id.rating2)
        private val size2: TextView = itemView.findViewById(R.id.size2)
        private val icon3: ImageView = itemView.findViewById(R.id.icon3)
        private val name3: TextView = itemView.findViewById(R.id.name3)
        private val category3: TextView = itemView.findViewById(R.id.category3)
        private val rating3: TextView = itemView.findViewById(R.id.rating3)
        private val size3: TextView = itemView.findViewById(R.id.size3)

        fun bind(group: List<App>) {
            bindApp(group.getOrNull(0), icon1, name1, category1, size1, rating1)
            bindApp(group.getOrNull(1), icon2, name2, category2, size2, rating2)
            bindApp(group.getOrNull(2), icon3, name3, category3, size3, rating3)
        }

        private fun bindApp(app: App?, icon: ImageView, name: TextView, category: TextView, size: TextView, rating: TextView) {
            val views = listOf(icon, name, category, size, rating)
            if (app != null) {
                Glide.with(itemView.context).load(app.imageUrl).transition(DrawableTransitionOptions.withCrossFade()).centerCrop().into(icon)
                name.text = app.name
                category.text = app.category
                size.text = app.size
                rating.text = app.rating
                views.forEach { it.visibility = View.VISIBLE }
            } else {
                views.forEach { it.visibility = View.INVISIBLE }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(LayoutInflater.from(parent.context).inflate(R.layout.item_group_three, parent, false))

    override fun onBindViewHolder(holder: VH, pos: Int) = holder.bind(groups[pos])
    override fun getItemCount() = groups.size
}

/**
 * Adapter lồng nhau cho các danh sách cuộn ngang thông thường.
 * Tương đương với AppHorizontalAdapter cũ.
 */
private class HorizontalAppAdapter(private val apps: List<App>) :
    RecyclerView.Adapter<HorizontalAppAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val appIcon: ImageView = itemView.findViewById(R.id.appIconHorizontal)
        private val appName: TextView = itemView.findViewById(R.id.appNameHorizontal)
        private val appRating: TextView = itemView.findViewById(R.id.appRatingHorizontal)

        fun bind(app: App) {
            Glide.with(itemView.context).load(app.imageUrl).transition(DrawableTransitionOptions.withCrossFade()).centerCrop().into(appIcon)
            appName.text = app.name
            appRating.text = app.rating
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_app_horizontal, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) = holder.bind(apps[position])
    override fun getItemCount() = apps.size
}