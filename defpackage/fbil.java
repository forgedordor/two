package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fbil implements fbik {
    public static final eaci a;
    public static final eaci b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        eadc eadcVar = fbgz.a;
        a = eacj.e("45359255", false, "com.google.android.libraries.performance.primes", eadcVar);
        b = eacj.e("36", true, "com.google.android.libraries.performance.primes", eadcVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbik
    public final boolean a(Context context) {
        return ((Boolean) a.gX(context)).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbik
    public final boolean b(Context context) {
        return ((Boolean) b.gX(context)).booleanValue();
    }
}
