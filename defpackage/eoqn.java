package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eoqn implements eooy {
    final /* synthetic */ eoqp a;
    final /* synthetic */ eooy b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eoqn(eoqp eoqpVar, eooy eooyVar) {
        this.a = eoqpVar;
        this.b = eooyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eooy
    public final ListenableFuture a() {
        return !this.a.compareAndSet(eoqo.NOT_RUN, eoqo.STARTED) ? eork.g() : this.b.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return this.b.toString();
    }
}
