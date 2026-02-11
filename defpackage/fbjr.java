package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fbjr {
    public static final eadc a;
    public static volatile String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        eadg eadgVar = new eadg(new ejvr() { // from class: fbjq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                String strC;
                Context context = (Context) obj;
                String str = fbjr.b;
                if (str != null) {
                    return str;
                }
                synchronized (fbjr.class) {
                    strC = fbjr.b;
                    if (strC == null) {
                        strC = dzyc.c(context, "profile_primitives_android");
                        fbjr.b = strC;
                    }
                }
                return strC;
            }
        });
        eadgVar.c(ekhx.r("PROFILE_PRIMITIVES", "GMM_PRIMES"));
        a = eadgVar.a();
        b = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private fbjr() {
    }
}
