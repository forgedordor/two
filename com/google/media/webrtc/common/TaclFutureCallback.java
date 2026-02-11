package com.google.media.webrtc.common;

import com.google.common.util.concurrent.ListenableFuture;
import defpackage.eora;
import defpackage.eork;
import io.grpc.Status;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class TaclFutureCallback<T> implements eora<T> {
    private static final Executor a = Executors.newSingleThreadExecutor();
    private final ListenableFuture b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private TaclFutureCallback(ListenableFuture listenableFuture) {
        this.b = listenableFuture;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static <T> TaclFutureCallback<T> attachToFuture(ListenableFuture<T> listenableFuture) {
        return new TaclFutureCallback<>(listenableFuture);
    }

    private native void nativeProcessFailure(Status status);

    private native void nativeProcessResult(T t);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.eora
    public final void b(Object obj) {
        nativeProcessResult(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final void hi(Throwable th) {
        nativeProcessFailure(Status.c(th));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void listen() {
        eork.r(this.b, this, a);
    }
}
