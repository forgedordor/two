package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cvbl implements ehaw {
    final /* synthetic */ cvbm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cvbl(cvbm cvbmVar) {
        this.a = cvbmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehaw
    public final /* synthetic */ egyk a() {
        return cvbm.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehaw
    public final ListenableFuture b() {
        cvbm cvbmVar = this.a;
        return !cvbmVar.d.get() ? eijx.e(Optional.empty()) : eiju.g(((ecjh) cvbmVar.e.b()).a()).h(new ejvr() { // from class: cvbk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return Optional.ofNullable((cvbc) obj);
            }
        }, eoqg.a);
    }
}
