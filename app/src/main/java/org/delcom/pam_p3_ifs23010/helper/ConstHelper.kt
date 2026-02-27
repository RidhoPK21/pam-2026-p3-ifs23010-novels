package org.delcom.pam_p3_ifs23010.helper

class ConstHelper {
    // Route Names
    enum class RouteNames(val path: String) {
        Home(path = "home"),
        Profile(path = "profile"),
        Novels(path = "novels"),
        NovelsDetail(path = "novels/{name}"),
    }
}