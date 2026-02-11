package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dqjc {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(dqiz dqizVar, int i, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        dqjb dqjbVar;
        euxq euxqVar;
        if (fcxyVar instanceof dqjb) {
            dqjbVar = (dqjb) fcxyVar;
            int i2 = dqjbVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dqjbVar.c = i2 - Integer.MIN_VALUE;
            } else {
                dqjbVar = new dqjb(fcxyVar);
            }
        }
        Object objG = dqjbVar.b;
        fcyl fcylVar = fcyl.a;
        int i3 = dqjbVar.c;
        if (i3 == 0) {
            fctl.b(objG);
            dqjbVar.a = dqizVar;
            dqjbVar.e = i;
            dqjbVar.d = (dqja) fdapVar;
            dqjbVar.c = 1;
            if (dqizVar.c(dqjbVar) != fcylVar) {
            }
            return fcylVar;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            euxqVar = (euxq) dqjbVar.a;
            fctl.b(objG);
            return new exlx(euxqVar.c, (exkx) objG);
        }
        fdapVar = dqjbVar.d;
        dqizVar = (dqiz) dqjbVar.a;
        fctl.b(objG);
        euxq euxqVar2 = new euxq(null);
        Object objInvoke = fdapVar.invoke(euxqVar2);
        dqjbVar.a = euxqVar2;
        dqjbVar.e = 0;
        dqjbVar.d = null;
        dqjbVar.c = 2;
        objG = dqizVar.g((exkb) objInvoke, dqjbVar);
        if (objG != fcylVar) {
            euxqVar = euxqVar2;
            return new exlx(euxqVar.c, (exkx) objG);
        }
        return fcylVar;
    }
}
