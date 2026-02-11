package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes.dex */
final class bdg implements bpu {
    final /* synthetic */ kog a;
    final /* synthetic */ ListenableFuture b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bdg(kog kogVar, ListenableFuture listenableFuture) {
        this.a = kogVar;
        this.b = listenableFuture;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bpu
    public final void a(Throwable th) {
        if (th instanceof bdl) {
            lcg.c(this.b.cancel(false));
        } else {
            lcg.c(this.a.b(null));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bpu
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        lcg.c(this.a.b(null));
    }
}
