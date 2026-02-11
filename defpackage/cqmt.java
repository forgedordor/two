package defpackage;

import android.content.Context;
import android.webkit.MimeTypeMap;
import com.google.android.apps.messaging.R;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cqmt {
    private final Context a;
    private final cogw b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cqmt(Context context, cogw cogwVar) {
        this.a = context;
        this.b = cogwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static String a(Context context, String str) {
        return le.m(str) ? context.getString(R.string.new_image_file_name_format) : le.z(str) ? context.getString(R.string.new_video_file_name_format) : context.getString(R.string.new_file_name_format);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String c(String str) {
        return "3gpp".equals(str) ? "3gp" : "3gpp2".equals(str) ? "3g2" : str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String b(String str) {
        String extensionFromMimeType = str == null ? null : MimeTypeMap.getSingleton().getExtensionFromMimeType(str);
        Context context = this.a;
        String strB = ejwk.b(c(extensionFromMimeType));
        String str2 = new SimpleDateFormat(a(context, str), Locale.US).format(new Date(this.b.f().toEpochMilli()));
        str2.getClass();
        return str2 + "." + strB;
    }
}
