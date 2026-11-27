package expo.modules.formbridge
import android.content.Context
import android.content.SharedPreferences
import expo.modules.kotlin.modules.Module
import expo.modules.kotlin.modules.ModuleDefinition

class FormBridgeModule : Module() {
 private val prefs get() = requireNotNull(appContext.reactContext).getSharedPreferences("contact_form", Context.MODE_PRIVATE)
 private val listener = SharedPreferences.OnSharedPreferenceChangeListener { _, _ -> sendEvent("onFormChanged", mapOf<String, Any>()) }
 override fun definition() = ModuleDefinition {
  Name("FormBridge")
  Events("onFormChanged")
  OnStartObserving { prefs.registerOnSharedPreferenceChangeListener(listener) }
  OnStopObserving { prefs.unregisterOnSharedPreferenceChangeListener(listener) }
  Function("getForm") { listOf("username","email","message").associateWith { prefs.getString(it, "") ?: "" } }
  Function("setField") { key: String, value: String -> require(key in listOf("username","email","message")); prefs.edit().putString(key,value).apply() }
 }
}
