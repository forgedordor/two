package defpackage;

import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fdkp implements Executor {
    public final fdjq a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdkp(fdjq fdjqVar) {
        this.a = fdjqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        fdjq fdjqVar = this.a;
        fcyi fcyiVar = fcyi.a;
        if (fdyf.c(fdjqVar, fcyiVar)) {
            fdyf.b(fdjqVar, fcyiVar, runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return this.a.toString();
    }
}
