package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* compiled from: PG */
/* loaded from: classes5.dex */
public abstract class eoqy<V> extends eoqw<V> implements ListenableFuture<V> {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected eoqy() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void b(Runnable runnable, Executor executor) {
        gM().b(runnable, executor);
    }

    protected abstract ListenableFuture gM();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eoqw
    protected /* bridge */ /* synthetic */ Future gN() {
        throw null;
    }
}
