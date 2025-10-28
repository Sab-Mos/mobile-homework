//@file:Suppress("PackageName")
//
//
//import androidx.test.ext.junit.runners.AndroidJUnit4
//import com.example.foroom.pom.steps.AuthSteps
//import com.example.foroom.pom.steps.RegistrationSteps
//import org.junit.Rule
//import org.junit.Test
//import org.junit.runner.RunWith
//
//
//
//@RunWith(AndroidJUnit4::class)
//class LoginAndRegisterTests {
//
//    @Test
//    fun invalidName_showsError() {
//        AuthSteps().loginExpectInvalidName(
//            username = "",
//            password = "SomePassword1!"
//        )
//    }
//
//    @Test
//    fun invalidPassword_showsError() {
//        AuthSteps().loginExpectInvalidPassword(
//            username = "valid.user",
//            password = "x"
//        )
//    }
//
//    @Test
//    fun registerUser_andVerify() {
//        RegistrationSteps().register(
//            name = "Test User",
//            email = "test${System.currentTimeMillis()}@example.com",
//            pass = "ValidPass123!"
//        )
//    }
//}
