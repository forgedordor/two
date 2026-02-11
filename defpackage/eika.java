package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eika {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eijz a(Iterable iterable) {
        return new eijz(eork.a(iterable));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @SafeVarargs
    public static eijz b(ListenableFuture... listenableFutureArr) {
        return new eijz(eork.b(listenableFutureArr));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eijz c(Iterable iterable) {
        return new eijz(eork.c(iterable));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @SafeVarargs
    public static eijz d(ListenableFuture... listenableFutureArr) {
        return new eijz(eork.d(listenableFutureArr));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ListenableFuture e(ListenableFuture listenableFuture, Class cls, ejvr ejvrVar, Executor executor) {
        return eooh.f(listenableFuture, cls, eiid.a(ejvrVar), executor);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ListenableFuture f(ListenableFuture listenableFuture, Class cls, eooz eoozVar, Executor executor) {
        return eooh.g(listenableFuture, cls, eiid.d(eoozVar), executor);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ListenableFuture g(Runnable runnable, Executor executor) {
        return eork.l(eiid.k(runnable), executor);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ListenableFuture h(Callable callable, Executor executor) {
        return eork.m(eiid.l(callable), executor);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ListenableFuture i(eooy eooyVar, Executor executor) {
        return eork.n(eiid.c(eooyVar), executor);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ListenableFuture j(ListenableFuture listenableFuture, ejvr ejvrVar, Executor executor) {
        return eooq.f(listenableFuture, eiid.a(ejvrVar), executor);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ListenableFuture k(ListenableFuture listenableFuture, eooz eoozVar, Executor executor) {
        return eooq.g(listenableFuture, eiid.d(eoozVar), executor);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void l(ListenableFuture listenableFuture, eora eoraVar, Executor executor) {
        eork.r(listenableFuture, eiid.h(eoraVar), executor);
    }
}
