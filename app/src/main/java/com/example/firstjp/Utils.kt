package com.example.firstjp

object Utils {
    private val listItem = listOf(
        BoundItem("Kamen Rider Zeztz", R.drawable.zeztz),
        BoundItem("Kamen Rider Build", R.drawable.build),
        BoundItem("Kamen Rider Geats", R.drawable.geats),
        BoundItem("Kamen Rider OOO", R.drawable.ooo),
        BoundItem("Kamen Rider Zero One", R.drawable.zero_one),
    )

    fun getListItem() = listItem
}