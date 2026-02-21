package org.delcom.pam_2026_p3_ifs23008_babi.helper

class ConstHelper {

    enum class RouteNames(val path: String) {
        Home("home"),
        Profile("profile"),
        Pigs("pigs"),
        PigDetail("pigs/{name}")
    }
}