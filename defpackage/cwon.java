package defpackage;

import android.net.Uri;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cwon {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Uri a(Uri uri) {
        if (uri.isHierarchical()) {
            return uri;
        }
        String string = uri.toString();
        string.getClass();
        Uri uri2 = Uri.parse(fdgn.r(string));
        uri2.getClass();
        return uri2;
    }
}
