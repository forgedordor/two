package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eijw {
    private final eijz a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eijw(eijz eijzVar) {
        this.a = eijzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju a(Callable callable, Executor executor) {
        return eiju.g(this.a.a(callable, executor));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju b(eooy eooyVar, Executor executor) {
        return eiju.g(this.a.b(eooyVar, executor));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju c(Runnable runnable, Executor executor) {
        return eiju.g(this.a.a.c(eiid.k(runnable), executor));
    }
}
