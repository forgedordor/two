package defpackage;

import android.net.Uri;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cqcy {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ekri a(final Uri uri) {
        uri.getClass();
        return new ekri() { // from class: cqcx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ekri
            public final Object a() {
                return cqcy.d(uri);
            }
        };
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ekri b(final CharSequence charSequence) {
        charSequence.getClass();
        return new ekri() { // from class: cqcw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ekri
            public final Object a() {
                return cqcy.c(charSequence);
            }
        };
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final CharSequence c(CharSequence charSequence) {
        charSequence.getClass();
        String strE = cqcv.e(charSequence);
        strE.getClass();
        return strE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final String d(Uri uri) {
        uri.getClass();
        if (cqmu.b(uri)) {
            return cqcv.d(uri);
        }
        String string = uri.toString();
        string.getClass();
        return string;
    }
}
