package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eexv {
    private static eeyt a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static synchronized eeyt a(Context context) {
        if (a == null) {
            a = new eeyt(new eeyc(efaa.a(context)));
        }
        return a;
    }
}
