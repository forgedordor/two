package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fbvq implements eora {
    final /* synthetic */ String a;
    final /* synthetic */ ListenableFuture b;
    final /* synthetic */ fbvr c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fbvq(fbvr fbvrVar, String str, ListenableFuture listenableFuture) {
        this.a = str;
        this.b = listenableFuture;
        this.c = fbvrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final /* bridge */ /* synthetic */ void b(Object obj) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final void hi(Throwable th) {
        this.c.b.remove(this.a, this.b);
    }
}
