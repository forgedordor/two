package defpackage;

import android.text.TextUtils;

/* compiled from: PG */
/* loaded from: classes8.dex */
public abstract class cmnu {
    public abstract int a();

    public abstract int b();

    public abstract long c();

    public abstract String d();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof cmnu) {
            return TextUtils.equals(d(), ((cmnu) obj).d());
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        String strD = d();
        if (strD != null) {
            return strD.hashCode();
        }
        return 0;
    }
}
