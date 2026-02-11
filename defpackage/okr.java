package defpackage;

import android.net.Uri;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class okr {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final String a(String str) {
        String strDecode = Uri.decode(str);
        strDecode.getClass();
        return strDecode;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Uri b(String str) {
        Uri uri = Uri.parse(str);
        uri.getClass();
        return uri;
    }
}
