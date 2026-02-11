package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final /* synthetic */ class ehyl implements Runnable {
    public final /* synthetic */ ListenableFuture a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [ehym.g(com.google.common.util.concurrent.ListenableFuture):com.google.common.util.concurrent.ListenableFuture] */
    public /* synthetic */ ehyl(ListenableFuture listenableFuture) {
        this.a = listenableFuture;
    }

    /* JADX DEBUG: Class process forced to load method for inline: ehym.l(com.google.common.util.concurrent.ListenableFuture):void */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        ehym.l(this.a);
    }
}
