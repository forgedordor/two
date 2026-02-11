package defpackage;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class bwf {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ListenableFuture a(Context context) {
        ListenableFuture listenableFutureD;
        context.getClass();
        bwb bwbVar = bwg.a.b;
        synchronized (bwbVar.a) {
            listenableFutureD = bwbVar.b;
            if (listenableFutureD == null) {
                final azp azpVar = new azp(context);
                bpw bpwVarA = bpw.a(bwbVar.c);
                final fdap fdapVar = new fdap() { // from class: bvy
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        return azpVar.m;
                    }
                };
                ListenableFuture listenableFutureG = bqk.g(bpwVarA, new bpr() { // from class: bvz
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX WARN: Type inference failed for: r2v1, types: [com.google.common.util.concurrent.ListenableFuture, java.lang.Object] */
                    @Override // defpackage.bpr
                    public final ListenableFuture a(Object obj) {
                        return fdapVar.invoke(obj);
                    }
                }, bpc.a());
                bwbVar.b = listenableFutureG;
                bqk.i(listenableFutureG, new bwa(bwbVar, azpVar, context), bpc.a());
                listenableFutureD = bqk.d(listenableFutureG);
                listenableFutureD.getClass();
            }
        }
        final fdap fdapVar2 = new fdap() { // from class: bwd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                return bwg.a;
            }
        };
        return bqk.f(listenableFutureD, new akv() { // from class: bwe
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.akv
            public final Object a(Object obj) {
                return fdapVar2.invoke(obj);
            }
        }, bpc.a());
    }
}
