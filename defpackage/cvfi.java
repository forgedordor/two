package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cvfi implements ehaw {
    final /* synthetic */ cvfm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cvfi(cvfm cvfmVar) {
        this.a = cvfmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehaw
    public final /* bridge */ /* synthetic */ egyk a() {
        return crxn.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehaw
    public final ListenableFuture b() {
        cvfm cvfmVar = this.a;
        return eicj.d(cvfmVar.k, new cvfh(cvfmVar, null));
    }
}
