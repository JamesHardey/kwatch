package com.jcoding.kwatch.navigation

import com.jcoding.kwatch.R


sealed class Screens(
    val route: String,
    val title: String? = null,
    val icon: Int? = null
) {

    // for home
    object Home: Screens(
        route = "home",
        title = "Home",
        icon = R.drawable.home
    )

    // for search
    object Search: Screens(
        route = "search",
        title = "Search",
        icon = R.drawable.search
    )

    // for download
    object Download: Screens(
        route = "download",
        title = "Download",
        icon = R.drawable.downl
    )

    // for profile
    object Profile: Screens(
        route = "profile",
        title = "Profile",
        icon = R.drawable.profile
    )

    object MovieDetails: Screens("movie_detail")

    object ProfileEdit: Screens("profile_edit")

    object PersonDetails: Screens("person_detail")
}
