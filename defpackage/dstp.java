package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dstp implements ehlj {
    private final dssy a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dstp(dssy dssyVar) {
        this.a = dssyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehlj
    public final ListenableFuture a() {
        ListenableFuture listenableFutureA = this.a.a();
        egoc.d("com/google/android/libraries/internal/growth/growthkit/tiktok/GrowthKitStartupAfterPackageReplacedListener", "onStartupAfterPackageReplaced", 23, listenableFutureA, "Failed to start GrowthKit after package replaced", new Object[0]);
        return listenableFutureA;
    }
}
