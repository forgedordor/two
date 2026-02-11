package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eiht implements eooy {
    final /* synthetic */ eifn a;
    final /* synthetic */ eooy b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eiht(eifn eifnVar, eooy eooyVar) {
        this.a = eifnVar;
        this.b = eooyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.eooy
    public final ListenableFuture a() {
        eifi eifiVarB = eidc.b();
        eifn eifnVarH = eidc.h(eifiVarB, this.a);
        try {
            ListenableFuture listenableFutureA = this.b.a();
            eidc.h(eifiVarB, eifnVarH);
            listenableFutureA.getClass();
            return listenableFutureA;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "propagating=[" + this.b + "]";
    }
}
