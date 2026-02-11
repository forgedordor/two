package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eiam implements eiah {
    final /* synthetic */ eooz a;
    final /* synthetic */ eiaq b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eiam(eooz eoozVar, eiaq eiaqVar) {
        this.a = eoozVar;
        this.b = eiaqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eiah
    public final ListenableFuture a(ListenableFuture listenableFuture, long j) {
        return eorv.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eiah
    public final ListenableFuture b() {
        return this.a.a(this.b);
    }
}
