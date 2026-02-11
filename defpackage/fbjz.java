package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fbjz {
    public static final eadc a = new eadg(new ejvr() { // from class: fbjy
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.ejvr
        public final Object apply(Object obj) {
            String strC;
            Context context = (Context) obj;
            String str = fbjz.b;
            if (str != null) {
                return str;
            }
            synchronized (fbjz.class) {
                strC = fbjz.b;
                if (strC == null) {
                    strC = dzyc.c(context, "com.google.android.libraries.surveys");
                    fbjz.b = strC;
                }
            }
            return strC;
        }
    }).a();
    public static volatile String b = null;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private fbjz() {
    }
}
