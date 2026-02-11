package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dopy {
    public final dopg a;
    public final doph b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dopy(dopg dopgVar, doph dophVar) {
        this.a = dopgVar;
        this.b = dophVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
    
        if (r7 != r1) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(doqi doqiVar, fcxy fcxyVar) throws Throwable {
        dopq dopqVar;
        if (fcxyVar instanceof dopq) {
            dopqVar = (dopq) fcxyVar;
            int i = dopqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dopqVar.c = i - Integer.MIN_VALUE;
            } else {
                dopqVar = new dopq(this, fcxyVar);
            }
        }
        Object objB = dopqVar.a;
        Object obj = fcyl.a;
        int i2 = dopqVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            dopqVar.c = 1;
            objB = b(doqiVar, dopqVar);
            if (objB != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
            dook dookVar = (dook) objB;
            if (dookVar instanceof dooj) {
                return ((dooj) dookVar).a;
            }
            if (dookVar instanceof dooh) {
                throw new dooe((dooh) dookVar);
            }
            throw new fctg();
        }
        fctl.b(objB);
        dopp doppVar = new dopp((fdpl) objB);
        dopqVar.c = 2;
        objB = fdtc.a(doppVar, dopqVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(doqi doqiVar, fcxy fcxyVar) throws Throwable {
        dopu dopuVar;
        if (fcxyVar instanceof dopu) {
            dopuVar = (dopu) fcxyVar;
            int i = dopuVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dopuVar.c = i - Integer.MIN_VALUE;
            } else {
                dopuVar = new dopu(this, fcxyVar);
            }
        }
        Object objA = dopuVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dopuVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            doph dophVar = this.b;
            dopv dopvVar = new dopv(doqiVar, null);
            dopuVar.c = 1;
            objA = dophVar.a(dopvVar, dopuVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return new dopt((fdpl) objA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(dlsu dlsuVar, List list, fcxy fcxyVar) throws Throwable {
        dopw dopwVar;
        if (fcxyVar instanceof dopw) {
            dopwVar = (dopw) fcxyVar;
            int i = dopwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dopwVar.c = i - Integer.MIN_VALUE;
            } else {
                dopwVar = new dopw(this, fcxyVar);
            }
        }
        Object objA = dopwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dopwVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            doph dophVar = this.b;
            dopx dopxVar = new dopx(dlsuVar, list, this, null);
            dopwVar.c = 1;
            objA = dophVar.a(dopxVar, dopwVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        String str = (String) objA;
        str.getClass();
        return new doqi(str);
    }
}
