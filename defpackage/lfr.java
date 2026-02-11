package defpackage;

import android.view.WindowInsetsAnimation;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class lfr {
    public final kzc a;
    public final kzc b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lfr(kzc kzcVar, kzc kzcVar2) {
        this.a = kzcVar;
        this.b = kzcVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Bounds{lower=" + this.a + " upper=" + this.b + "}";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public lfr(WindowInsetsAnimation.Bounds bounds) {
        this.a = kzc.e(bounds.getLowerBound());
        this.b = kzc.e(bounds.getUpperBound());
    }
}
