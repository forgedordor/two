package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eciy implements ecid {
    private final ecja a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eciy(ecja ecjaVar) {
        this.a = ecjaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecid
    public final ListenableFuture a(ListenableFuture listenableFuture) {
        return eclq.a(this.a.d(listenableFuture));
    }
}
