package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes.dex */
final class bqr implements Runnable {
    final /* synthetic */ int a;
    final /* synthetic */ ListenableFuture b;
    final /* synthetic */ bqs c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bqr(bqs bqsVar, int i, ListenableFuture listenableFuture) {
        this.c = bqsVar;
        this.a = i;
        this.b = listenableFuture;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.c.a(this.a, this.b);
    }
}
