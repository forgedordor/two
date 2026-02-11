package defpackage;

import android.net.Uri;
import android.util.Log;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import java.nio.charset.StandardCharsets;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cqcv {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String a(ConversationIdType conversationIdType) {
        return b(conversationIdType.toString());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String b(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        return Log.isLoggable("Bugle", 3) ? a.b(charSequence, "raw-pii[", "]") : e(charSequence);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String c(alqm alqmVar) {
        return b(alqmVar.toString());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String d(Uri uri) {
        String string;
        String path = uri.getPath();
        if (path == null) {
            string = "";
        } else {
            int i = elcz.a;
            string = elcx.a.c(path, StandardCharsets.UTF_8).toString();
        }
        return uri.getScheme() + "://" + uri.getAuthority() + "/redacted-" + string;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String e(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        return "redacted-pii[" + charSequence.length() + "-chars]";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String f(Uri uri) {
        if (uri == null) {
            return null;
        }
        if (Log.isLoggable("Bugle", 3)) {
            return uri.toString();
        }
        return uri.getScheme() + "://" + uri.getAuthority() + "/...Redacted...";
    }
}
