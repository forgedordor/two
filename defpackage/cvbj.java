package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cvbj implements ehaw {
    final /* synthetic */ cvbm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cvbj(cvbm cvbmVar) {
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
        return eiju.g(((ecjh) this.a.e.b()).a()).h(new ejvr() { // from class: cvbi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return Optional.ofNullable((cvbc) obj);
            }
        }, eoqg.a);
    }
}
