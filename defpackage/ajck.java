package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.LinkedHashMap;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ajck implements ajbm {
    public final fcsu a;
    public final egbf b;
    public final ajdy c;
    public final ajch d;
    public final ajcd e;
    private final fdjx f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ajck(fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, crnp crnpVar, egbf egbfVar, ajdy ajdyVar, ajch ajchVar, cogw cogwVar, ajcd ajcdVar) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        crnpVar.getClass();
        egbfVar.getClass();
        ajdyVar.getClass();
        cogwVar.getClass();
        this.f = fdjxVar;
        this.a = fcsuVar2;
        this.b = egbfVar;
        this.c = ajdyVar;
        this.d = ajchVar;
        this.e = ajcdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajbm
    public final void a() {
        auvw.k(this.f, null, null, new ajcj(this, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:21:0x0077 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r1v0, types: [fcyl] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.LinkedHashMap, java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) {
        ajci ajciVar;
        if (fcxyVar instanceof ajci) {
            ajciVar = (ajci) fcxyVar;
            int i = ajciVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ajciVar.c = i - Integer.MIN_VALUE;
            } else {
                ajciVar = new ajci(this, fcxyVar);
            }
        }
        Object objC = ajciVar.a;
        Object linkedHashMap = fcyl.a;
        int i2 = ajciVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureE = this.b.e();
            ajciVar.c = 1;
            objC = fdxs.c(listenableFutureE, ajciVar);
            if (objC != linkedHashMap) {
            }
            return linkedHashMap;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(objC);
        objC.getClass();
        Iterable<efwo> iterable = (Iterable) objC;
        linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(iterable, 10)), 16));
        for (efwo efwoVar : iterable) {
            linkedHashMap.put(new Integer(efwoVar.a()), efwoVar);
        }
        return linkedHashMap;
    }
}
