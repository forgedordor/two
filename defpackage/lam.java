package defpackage;

import android.graphics.Typeface;

/* compiled from: PG */
/* loaded from: classes.dex */
final class lam implements Runnable {
    final /* synthetic */ lbe a;
    final /* synthetic */ Typeface b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lam(lbe lbeVar, Typeface typeface) {
        this.a = lbeVar;
        this.b = typeface;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.a.b(this.b);
    }
}
