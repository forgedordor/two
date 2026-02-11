package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cfdl {
    private final fdjx a;
    private final Optional b;
    private final crqn c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cfdl(fdjx fdjxVar, Optional optional, crqn crqnVar) {
        fdjxVar.getClass();
        this.a = fdjxVar;
        this.b = optional;
        this.c = crqnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju a() {
        return auvw.c(this.a, fcyi.a, fdjz.a, new cfdi(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju b() {
        return auvw.c(this.a, fcyi.a, fdjz.a, new cfdj(null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v10, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) {
        cfdk cfdkVar;
        bvll bvllVar;
        bvll bvllVar2;
        ListenableFuture listenableFuture;
        ListenableFuture listenableFuture2;
        bvll bvllVar3;
        Long l;
        long jLongValue;
        ListenableFuture listenableFuture3;
        Long l2;
        Long l3;
        if (fcxyVar instanceof cfdk) {
            cfdkVar = (cfdk) fcxyVar;
            int i = cfdkVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfdkVar.e = i - Integer.MIN_VALUE;
            } else {
                cfdkVar = new cfdk(this, fcxyVar);
            }
        }
        Object objC = cfdkVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = cfdkVar.e;
        if (i2 == 0) {
            fctl.b(objC);
            bvllVar = (bvll) fdct.b(this.b);
            ListenableFuture listenableFutureA = this.c.a((String) bvfd.j.e());
            listenableFuture = listenableFutureA;
            if (bvllVar != null) {
                eiju eijuVarI = bvllVar.i();
                cfdkVar.a = bvllVar;
                cfdkVar.b = listenableFutureA;
                cfdkVar.e = 1;
                Object objC2 = fdxs.c(eijuVarI, cfdkVar);
                if (objC2 != fcylVar) {
                    bvllVar2 = bvllVar;
                    objC = objC2;
                    listenableFuture3 = listenableFutureA;
                }
                return fcylVar;
            }
            listenableFuture2 = listenableFuture;
            bvllVar3 = bvllVar;
            l = null;
            if (l != null && l.longValue() == 0) {
                l = null;
            }
            if (l != null) {
                jLongValue = l.longValue();
                return new Long(jLongValue);
            }
            listenableFuture2.getClass();
            cfdkVar.a = bvllVar3;
            cfdkVar.b = null;
            cfdkVar.e = 2;
            objC = fdxs.c(listenableFuture2, cfdkVar);
            if (objC != fcylVar) {
                objC.getClass();
                l2 = new Long(Long.parseLong((String) objC));
                long jLongValue2 = l2.longValue();
                if (bvllVar3 != null) {
                }
                jLongValue = l2.longValue();
                return new Long(jLongValue);
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l3 = (Long) cfdkVar.a;
                fctl.b(objC);
                l2 = l3;
                jLongValue = l2.longValue();
                return new Long(jLongValue);
            }
            bvllVar3 = (bvll) cfdkVar.a;
            fctl.b(objC);
            objC.getClass();
            l2 = new Long(Long.parseLong((String) objC));
            long jLongValue22 = l2.longValue();
            if (bvllVar3 != null) {
                eiju eijuVarL = bvllVar3.l(jLongValue22);
                cfdkVar.a = l2;
                cfdkVar.e = 3;
                Object objC3 = fdxs.c(eijuVarL, cfdkVar);
                if (objC3 != fcylVar) {
                    l3 = l2;
                    objC = objC3;
                    l2 = l3;
                }
                return fcylVar;
            }
            jLongValue = l2.longValue();
            return new Long(jLongValue);
        }
        Object obj = cfdkVar.b;
        bvllVar2 = (bvll) cfdkVar.a;
        fctl.b(objC);
        listenableFuture3 = obj;
        Long l4 = (Long) objC;
        if (l4 != null) {
            l = new Long(l4.longValue());
            bvll bvllVar4 = bvllVar2;
            listenableFuture2 = listenableFuture3;
            bvllVar3 = bvllVar4;
            if (l != null) {
                l = null;
            }
            if (l != null) {
            }
        } else {
            bvllVar = bvllVar2;
            listenableFuture = listenableFuture3;
            listenableFuture2 = listenableFuture;
            bvllVar3 = bvllVar;
            l = null;
            if (l != null) {
            }
            if (l != null) {
            }
        }
    }
}
