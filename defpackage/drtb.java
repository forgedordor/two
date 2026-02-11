package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes4.dex */
public abstract class drtb implements AutoCloseable {
    public static final drtb b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        drta drtaVar = drta.a;
        ListenableFuture listenableFutureG = eork.g();
        drue drueVar = new drue();
        drueVar.a = eoqg.a;
        b = e(drtaVar, listenableFutureG, drueVar.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static drtb e(drta drtaVar, ListenableFuture listenableFuture, druc drucVar) {
        eork.r(listenableFuture, drucVar, drucVar.a);
        return new drsz(drtaVar, listenableFuture, drucVar);
    }

    public abstract drta a();

    public abstract ListenableFuture b();

    public abstract druc c();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.AutoCloseable
    public final void close() {
        b().cancel(true);
        c().close();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean d() {
        return !b().isDone();
    }
}
