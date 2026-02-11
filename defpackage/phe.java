package defpackage;

import java.lang.reflect.Method;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class phe implements pft, pgu {
    public final pgz a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public phe(pgz pgzVar) {
        this.a = pgzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.pei
    public final Object a(String str, fdap fdapVar, fcxy fcxyVar) throws Exception {
        phi phiVarA = this.a.a(str);
        try {
            Object objInvoke = fdapVar.invoke(phiVarA);
            fdaa.a(phiVarA, null);
            return objInvoke;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pft
    public final Object b(pfs pfsVar, fdat fdatVar, fcxy fcxyVar) {
        return e(pfsVar, fdatVar, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pft
    public final Object c() {
        return Boolean.valueOf(this.a.a.i());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pgu
    public final pgz d() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(pfs pfsVar, fdat fdatVar, fcxy fcxyVar) throws Throwable {
        phd phdVar;
        Throwable th;
        pjo pjoVar;
        if (fcxyVar instanceof phd) {
            phdVar = (phd) fcxyVar;
            int i = phdVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                phdVar.c = i - Integer.MIN_VALUE;
            } else {
                phdVar = new phd(this, fcxyVar);
            }
        }
        Object obj = phdVar.a;
        Object obj2 = fcyl.a;
        int i2 = phdVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            pjo pjoVar2 = this.a.a;
            pjoVar2.i();
            int iOrdinal = pfsVar.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    pjoVar2.e();
                } else {
                    if (iOrdinal != 2) {
                        throw new fctg();
                    }
                    pjoVar2.d();
                }
            } else if (pka.a() == null || pka.b() == null) {
                ((pkb) pjoVar2).d();
            } else {
                Method methodA = pka.a();
                methodA.getClass();
                Method methodB = pka.b();
                methodB.getClass();
                Object objInvoke = methodB.invoke(((pkb) pjoVar2).d, null);
                if (objInvoke == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                methodA.invoke(objInvoke, 0, null, 0, null);
            }
            try {
                Object phcVar = new phc(this);
                phdVar.d = (pkb) pjoVar2;
                phdVar.c = 1;
                Object objA = fdatVar.a(phcVar, phdVar);
                if (objA == obj2) {
                    return obj2;
                }
                obj = objA;
                pjoVar = pjoVar2;
            } catch (pgq unused) {
                pjoVar = pjoVar2;
                throw null;
            } catch (Throwable th2) {
                th = th2;
                pjoVar = pjoVar2;
                pjoVar.f();
                pjoVar.i();
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pjoVar = phdVar.d;
            try {
                try {
                    fctl.b(obj);
                } catch (pgq unused2) {
                    throw null;
                }
            } catch (Throwable th3) {
                th = th3;
                pjoVar.f();
                pjoVar.i();
                throw th;
            }
        }
        pjoVar.h();
        pjoVar.f();
        pjoVar.i();
        return obj;
    }
}
