package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eggg {
    public final ecjh a;
    public final Executor b;
    public final dqme c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eggg(ecjh ecjhVar, Executor executor, dqme dqmeVar) {
        this.a = ecjhVar;
        this.b = executor;
        this.c = dqmeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final ListenableFuture a() {
        ListenableFuture listenableFutureA = this.a.a();
        return listenableFutureA.isDone() ? listenableFutureA : new eggf(this, listenableFutureA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final ListenableFuture b(ejvr ejvrVar, Executor executor) {
        return new eggf(this, this.a.b(ejvrVar, new eggc(this, executor)));
    }
}
