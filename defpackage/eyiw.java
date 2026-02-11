package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes2.dex */
public abstract class eyiw implements eyiy {
    private final AtomicBoolean b = new AtomicBoolean();
    public final eyiv a = new eyiv();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected eyiw() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eyir
    public final ListenableFuture d() {
        if (this.b.compareAndSet(false, true)) {
            this.a.o(e());
        }
        return this.a;
    }

    protected abstract ListenableFuture e();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eyiy
    public final eyir f() {
        return new eyiu(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eyiy
    public final eyir g(eyiz eyizVar) {
        eyiu eyiuVar = new eyiu(this);
        eyiuVar.a.b(new eyit(eyiuVar, eyizVar), eoqg.a);
        return eyiuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eyiy
    public final void h(boolean z) {
        this.b.set(true);
        this.a.d(z);
    }
}
