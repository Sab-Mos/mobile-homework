package com.example.foroom.pom.steps


import com.example.foroom.pom.pages.ProfilePage

class ProfileSteps {
    private val profile = ProfilePage()

    fun changePassword(oldPw: String, newPw: String, successText: String) {
        profile.openFromMenu()
            .openChangePassword()
            .changePassword(oldPw, newPw)
            .assertPasswordChangedByText(successText)
    }

    fun changeLanguageAndVerify(toLangLabel: String, expectedTitle: String) {
        profile.openFromMenu()
            .openLanguage()
            .selectLanguageByText(toLangLabel)
            .assertProfileTitle(expectedTitle)
    }
}
