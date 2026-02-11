package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class egaw implements eooz {
    public final List a;
    public final int b;
    public final Executor c;
    private final ejwm e;
    public int d = -1;
    private final eooz f = eiid.d(this);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public egaw(List list, ejwm ejwmVar, Executor executor) {
        this.a = list;
        this.b = list.size();
        this.e = ejwmVar;
        this.c = executor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eooz
    public final ListenableFuture a(Object obj) {
        return this.e.a(obj) ? eork.i(obj) : b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ListenableFuture b() {
        int i = this.d + 1;
        this.d = i;
        return i < this.b ? eooq.g((ListenableFuture) this.a.get(i), this.f, this.c) : eork.i(null);
    }
}
