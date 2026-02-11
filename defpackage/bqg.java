package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes.dex */
final class bqg implements bpr {
    final /* synthetic */ akv a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bqg(akv akvVar) {
        this.a = akvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bpr
    public final ListenableFuture a(Object obj) {
        return bqk.b(this.a.a(obj));
    }
}
