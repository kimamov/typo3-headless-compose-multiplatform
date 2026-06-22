package mir.app.headless.platform

import android.content.Intent
import android.net.Uri

actual fun openUrl(url: String) {
    val context = mir.app.headless.shared.ContextProvider.context ?: return
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    }
    context.startActivity(intent)
}
