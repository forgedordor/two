package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class agkw extends fcyz implements fdat {
    int a;
    final /* synthetic */ agkx b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public agkw(agkx agkxVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = agkxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((agkw) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00b8, code lost:
    
        if (r10 != r0) goto L19;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            agkx agkxVar = this.b;
            agkv agkvVar = agkx.a;
            this.a = 1;
            obj = agkvVar.a(agkxVar.f, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        fctl.b(obj);
        if (i != 1) {
            if (i == 2) {
            }
            return new qao();
        }
        agkx agkxVar2 = this.b;
        pzy pzyVar = pzy.c;
        Object objE = ((cczi) agkx.d.get()).e();
        objE.getClass();
        long jLongValue = ((Number) objE).longValue();
        Object objE2 = ((cczi) agkx.c.get()).e();
        objE2.getClass();
        long jLongValue2 = ((Number) objE2).longValue();
        pzyVar.getClass();
        egsj egsjVarN = egsn.n(agkx.class);
        egsjVarN.g(new egsb("BIRTHDAY_NUDGE_SYNC_WORKER", pzyVar));
        ((egrx) egsjVarN).c = new egsa(jLongValue, TimeUnit.SECONDS);
        egsjVarN.e(new egrz(new egsa(jLongValue2, TimeUnit.SECONDS), ejud.a));
        ListenableFuture listenableFutureC = agkxVar2.h.c(egsjVarN.h());
        this.a = 3;
        obj = fdxs.c(listenableFutureC, this);
        if (!((Boolean) obj).booleanValue()) {
            return new qao();
        }
        ((eksl) agkx.b.f()).q("Birthday Nudge Sync worker triggered");
        agkx agkxVar3 = this.b;
        this.a = 2;
        if (agkxVar3.g.a(this) != fcylVar) {
            agkx agkxVar22 = this.b;
            pzy pzyVar2 = pzy.c;
            Object objE3 = ((cczi) agkx.d.get()).e();
            objE3.getClass();
            long jLongValue3 = ((Number) objE3).longValue();
            Object objE22 = ((cczi) agkx.c.get()).e();
            objE22.getClass();
            long jLongValue22 = ((Number) objE22).longValue();
            pzyVar2.getClass();
            egsj egsjVarN2 = egsn.n(agkx.class);
            egsjVarN2.g(new egsb("BIRTHDAY_NUDGE_SYNC_WORKER", pzyVar2));
            ((egrx) egsjVarN2).c = new egsa(jLongValue3, TimeUnit.SECONDS);
            egsjVarN2.e(new egrz(new egsa(jLongValue22, TimeUnit.SECONDS), ejud.a));
            ListenableFuture listenableFutureC2 = agkxVar22.h.c(egsjVarN2.h());
            this.a = 3;
            obj = fdxs.c(listenableFutureC2, this);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new agkw(this.b, fcxyVar);
    }
}
