package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eihu implements eooz {
    final /* synthetic */ eifn a;
    final /* synthetic */ eooz b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eihu(eifn eifnVar, eooz eoozVar) {
        this.a = eifnVar;
        this.b = eoozVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.eooz
    public final ListenableFuture a(Object obj) {
        eifn eifnVarH = eidc.h(eidc.b(), this.a);
        try {
            ListenableFuture listenableFutureA = this.b.a(obj);
            if (listenableFutureA != null) {
                return listenableFutureA;
            }
            throw new IllegalStateException("AsyncFunction should return a ListenableFuture instead of null.");
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "propagating=[" + this.b + "]";
    }
}
