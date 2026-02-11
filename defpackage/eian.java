package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eian implements eiah {
    final /* synthetic */ eiar a;
    final /* synthetic */ ehwf b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eian(eiar eiarVar, ehwf ehwfVar) {
        this.a = eiarVar;
        this.b = ehwfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eiah
    public final ListenableFuture a(ListenableFuture listenableFuture, long j) {
        return this.a.a(listenableFuture, this.b, j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eiah
    public final ListenableFuture b() {
        return this.a.b(this.b);
    }
}
