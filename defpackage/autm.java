package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class autm {
    public final cpuw a;
    public final cqce b;
    private final cpmc c;
    private final fdjx d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public autm(cpmc cpmcVar, cpuw cpuwVar, fdjx fdjxVar, auso ausoVar, aurx aurxVar, cpmd cpmdVar, ceqp ceqpVar, crmx crmxVar, alrj alrjVar) {
        cpmcVar.getClass();
        fdjxVar.getClass();
        ausoVar.getClass();
        aurxVar.getClass();
        cpmdVar.getClass();
        ceqpVar.getClass();
        crmxVar.getClass();
        alrjVar.getClass();
        this.c = cpmcVar;
        this.a = cpuwVar;
        this.d = fdjxVar;
        this.b = cqce.g("BugleCmsFolsom", "CmsInitialRestoreEncryptionStatusChecker");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju a(efwo efwoVar, boolean z, Context context) {
        efwoVar.getClass();
        context.getClass();
        return auvw.c(this.d, fcyi.a, fdjz.a, new autl(this, context, efwoVar, z, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0097, code lost:
    
        if (r2.a(r9, r10, r0) != r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fdau fdauVar, fcxy fcxyVar) throws Throwable {
        autj autjVar;
        fdau fdauVar2;
        Boolean bool;
        if (fcxyVar instanceof autj) {
            autjVar = (autj) fcxyVar;
            int i = autjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                autjVar.c = i - Integer.MIN_VALUE;
            } else {
                autjVar = new autj(this, fcxyVar);
            }
        }
        Object objC = autjVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = autjVar.c;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarX = this.c.x();
            autjVar.e = (autk) fdauVar;
            autjVar.c = 1;
            objC = fdxs.c(eijuVarX, autjVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 == 1) {
            fdauVar = autjVar.e;
            fctl.b(objC);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
                return fctx.a;
            }
            bool = autjVar.d;
            fdauVar2 = autjVar.e;
            fctl.b(objC);
            Boolean bool2 = (Boolean) objC;
            if (!bool.booleanValue() && !bool2.booleanValue()) {
                z = false;
            }
            Object objValueOf = Boolean.valueOf(z);
            bool2.getClass();
            autjVar.e = null;
            autjVar.d = null;
            autjVar.c = 3;
        }
        Boolean bool3 = (Boolean) objC;
        eiju eijuVarW = this.c.w();
        autjVar.e = (autk) fdauVar;
        autjVar.d = bool3;
        autjVar.c = 2;
        Object objC2 = fdxs.c(eijuVarW, autjVar);
        if (objC2 != fcylVar) {
            fdauVar2 = fdauVar;
            bool = bool3;
            objC = objC2;
            Boolean bool22 = (Boolean) objC;
            if (!bool.booleanValue()) {
                z = false;
            }
            Object objValueOf2 = Boolean.valueOf(z);
            bool22.getClass();
            autjVar.e = null;
            autjVar.d = null;
            autjVar.c = 3;
        }
        return fcylVar;
    }
}
