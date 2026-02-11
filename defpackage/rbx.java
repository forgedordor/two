package defpackage;

import java.util.concurrent.Callable;

/* compiled from: PG */
/* loaded from: classes.dex */
final class rbx implements Callable {
    final /* synthetic */ rcc a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rbx(rcc rccVar) {
        this.a = rccVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        rcc rccVar = this.a;
        synchronized (rccVar) {
            if (rccVar.f == null) {
                return null;
            }
            rccVar.h();
            if (rccVar.i()) {
                rccVar.f();
                rccVar.h = 0;
            }
            return null;
        }
    }
}
