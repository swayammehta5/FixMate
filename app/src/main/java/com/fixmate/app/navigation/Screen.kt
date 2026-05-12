package com.fixmate.app.navigation

sealed class Screen(val route: String) {

    // =========================
    // SPLASH + ONBOARDING
    // =========================

    object Splash : Screen("splash")

    object Onboarding : Screen("onboarding")

    object RoleSelection : Screen("role_selection")

    // =========================
    // AUTH SCREENS
    // =========================

    object Login : Screen("login/{role}") {

        fun createRoute(role: String): String {
            return "login/$role"
        }
    }

    object Signup : Screen("signup/{role}") {

        fun createRoute(role: String): String {
            return "signup/$role"
        }
    }

    // =========================
    // NAVIGATION GRAPHS
    // =========================

    object UserGraph : Screen("user_graph")

    object ProviderGraph : Screen("provider_graph")

    object AdminGraph : Screen("admin_graph")

    // =========================
    // USER SCREENS
    // =========================

    object UserHome : Screen("user_home")

    object AIScan : Screen("ai_scan")

    object EmergencySOS : Screen("emergency_sos")

    object ServiceList : Screen("service_list/{category}") {

        fun createRoute(category: String): String {
            return "service_list/$category"
        }
    }

    object ServiceDetail : Screen("service_detail/{serviceId}") {

        fun createRoute(serviceId: Int): String {
            return "service_detail/$serviceId"
        }
    }

    object Booking : Screen("booking/{serviceId}") {

        fun createRoute(serviceId: Int): String {
            return "booking/$serviceId"
        }
    }

    object Profile : Screen("profile")

    object Map : Screen("map")

    object Chat : Screen("chat")

    // =========================
    // PROVIDER SCREENS
    // =========================

    object ProviderDashboard : Screen("provider_dashboard")

    object ProviderJobs : Screen("provider_jobs")

    object ProviderHistory : Screen("provider_history")

    // =========================
    // ADMIN SCREENS
    // =========================

    object AdminDashboard : Screen("admin_dashboard")

    object AdminManageUsers : Screen("admin_manage_users")

    object AdminReports : Screen("admin_reports")
}