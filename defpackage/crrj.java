package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class crrj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v3, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(ecjh ecjhVar, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        crri crriVar;
        fdap fdapVar2;
        if (fcxyVar instanceof crri) {
            crriVar = (crri) fcxyVar;
            int i = crriVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                crriVar.c = i - Integer.MIN_VALUE;
            } else {
                crriVar = new crri(fcxyVar);
            }
        }
        Object objC = crriVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = crriVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureA = ecjhVar.a();
            listenableFutureA.getClass();
            crriVar.a = fdapVar;
            crriVar.c = 1;
            objC = fdxs.c(listenableFutureA, crriVar);
            fdapVar2 = fdapVar;
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = crriVar.a;
            fctl.b(objC);
            fdapVar2 = obj;
        }
        objC.getClass();
        return fdapVar2.invoke(objC);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Object b(ecjh ecjhVar, final fdap fdapVar, fcxy fcxyVar) {
        final fdap fdapVar2 = new fdap() { // from class: crrg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                evsf builder;
                evsn evsnVar = (evsn) obj;
                if (evsnVar == null || (builder = evsnVar.toBuilder()) == null) {
                    return null;
                }
                fdapVar.invoke(builder);
                return builder.build();
            }
        };
        return fdxs.c(ecjhVar.b(new ejvr() { // from class: crrh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return fdapVar2.invoke(obj);
            }
        }, eoqg.a), fcxyVar);
    }
}
