package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eijx {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eiju a(Iterable iterable) {
        return eiju.g(eork.e(iterable));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eiju b(ListenableFuture... listenableFutureArr) {
        return eiju.g(eork.f(listenableFutureArr));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eiju c() {
        return eiju.g(eork.g());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eiju d(Throwable th) {
        return eiju.g(eork.h(th));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eiju e(Object obj) {
        return eiju.g(eork.i(obj));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eiju f(Runnable runnable, Executor executor) {
        return eiju.g(eika.g(runnable, executor));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eiju g(final Callable callable, Executor executor) {
        return h(new eooy() { // from class: eijv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                return eork.i(callable.call());
            }
        }, executor);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eiju h(eooy eooyVar, Executor executor) {
        return eiju.g(eika.i(eooyVar, executor));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eiju i(Iterable iterable) {
        return eiju.g(eork.o(iterable));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eijw j(Iterable iterable) {
        return new eijw(eika.a(iterable));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @SafeVarargs
    public static eijw k(ListenableFuture... listenableFutureArr) {
        return new eijw(eika.b(listenableFutureArr));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eijw l(Iterable iterable) {
        return new eijw(eika.c(iterable));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @SafeVarargs
    public static eijw m(ListenableFuture... listenableFutureArr) {
        return new eijw(eika.d(listenableFutureArr));
    }
}
