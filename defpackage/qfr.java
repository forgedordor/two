package defpackage;

import android.content.Intent;

/* compiled from: PG */
/* loaded from: classes.dex */
final class qfr implements Runnable {
    private final qfu a;
    private final Intent b;
    private final int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qfr(qfu qfuVar, Intent intent, int i) {
        this.a = qfuVar;
        this.b = intent;
        this.c = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.a.d(this.b, this.c);
    }
}
