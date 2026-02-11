package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class egsr implements egsu {
    private final qmy a;
    private final qbr b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public egsr(qmy qmyVar, qbr qbrVar) {
        this.a = qmyVar;
        this.b = qbrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egsu
    public final ListenableFuture a(String str) {
        return this.a.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egsu
    public final ListenableFuture b(String str) {
        return this.a.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egsu
    public final ListenableFuture c(UUID uuid) {
        return this.a.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egsu
    public final ListenableFuture d(qbu qbuVar) {
        return this.a.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egsu
    public final ListenableFuture e(String str, pzy pzyVar, qbh qbhVar) {
        return this.a.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egsu
    public final /* synthetic */ ListenableFuture f(String str, pzz pzzVar, qav qavVar) {
        return egst.a(this, str, pzzVar, qavVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egsu
    public final ListenableFuture g(String str, pzz pzzVar, List list) {
        return this.a.f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egsu
    public final ListenableFuture h(qbs qbsVar) {
        return this.a.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egsu
    public final ListenableFuture i() {
        return egst.b(((qbb) this.b.i()).c);
    }
}
