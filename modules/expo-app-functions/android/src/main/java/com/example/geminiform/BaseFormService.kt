package com.example.geminiform
import android.content.Context
import androidx.appfunctions.AppFunctionDeclaration
import androidx.appfunctions.AppFunctionService
import androidx.appfunctions.AppFunctionServiceEntryPoint
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject

@AppFunctionServiceEntryPoint(serviceName = "FormService", appFunctionXmlFileName = "form_service")
abstract class BaseFormService : AppFunctionService() {
 /**
  * Reads the current local contact form draft, including edits made before Save.
  * Does not modify or submit the form. Fields that have not been filled are empty strings.
  * @return JSON containing the current username, email, and message text input values.
  */
 @AppFunctionDeclaration(isDescribedByKDoc = true)
    suspend fun readForm(): String = withContext(Dispatchers.IO) {
        val values = getSharedPreferences("contact_form", Context.MODE_PRIVATE).all
        JSONObject().apply {
            for (key in listOf("username", "email", "message")) {
                put(key, values[key] as? String ?: "")
            }
        }.toString()
    }

 /**
  * Updates the local contact form draft without submitting or sending it.
  * @param username New username, or null to leave unchanged.
  * @param email New email address, or null to leave unchanged.
  * @param message New free-text message, or null to leave unchanged.
  * @return Confirmation that the draft was saved.
  */
 @AppFunctionDeclaration(isDescribedByKDoc = true)
    suspend fun fillForm(
        username: String?,
        email: String?,
        message: String?
    ): String = withContext(Dispatchers.IO) {
        val editor = getSharedPreferences("contact_form", Context.MODE_PRIVATE).edit()

        username?.let {
            editor.putString("username", it)
        }
        email?.let {
            editor.putString("email", it)
        }
        message?.let {
            editor.putString("message", it)
        }

        check(editor.commit()) {
            "Could not save draft"
        }

        "Contact form draft saved locally."
    }
}
