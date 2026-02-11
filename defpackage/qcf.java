package defpackage;

import android.os.Handler;
import android.os.Looper;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qcf implements qbi {
    private final Handler a = laf.a(Looper.getMainLooper());

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qbi
    public final void a(Runnable runnable) {
        this.a.removeCallbacks(runnable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qbi
    public final void b(long j, Runnable runnable) {
        this.a.postDelayed(runnable, j);
    }
}
