package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class byeq {
    public final dqsn a;
    private final fcsu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byeq(fcsu fcsuVar, fcsu fcsuVar2) {
        this.b = fcsuVar;
        this.a = (dqsn) fcsuVar2.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju a(final String str, final ejxr ejxrVar) {
        eieu eieuVarK = eiiy.k("AsyncTransactionManagerImpl#executeInTransaction");
        try {
            eiju eijuVarG = eijx.g(new Callable() { // from class: byep
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.a.a.c(str, ejxrVar);
                }
            }, (Executor) this.b.b());
            eieuVarK.b(eijuVarG);
            eieuVarK.close();
            return eijuVarG;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju b(final String str, final Runnable runnable) {
        eieu eieuVarK = eiiy.k("AsyncTransactionManagerImpl#executeInTransaction");
        try {
            eiju eijuVarG = eijx.g(new Callable() { // from class: byeo
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    this.a.a.d(str, runnable);
                    return null;
                }
            }, (Executor) this.b.b());
            eieuVarK.b(eijuVarG);
            eieuVarK.close();
            return eijuVarG;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
