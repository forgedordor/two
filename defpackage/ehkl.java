package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ehkl implements eooy {
    final /* synthetic */ fdap a;
    final /* synthetic */ ehkk b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ehkl(fdap fdapVar, ehkk ehkkVar) {
        this.a = fdapVar;
        this.b = ehkkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.common.util.concurrent.ListenableFuture, java.lang.Object] */
    @Override // defpackage.eooy
    public final ListenableFuture a() {
        return this.a.invoke(this.b.e);
    }
}
