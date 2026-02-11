package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class chlx {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v9, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008e, code lost:
    
        if (r8 != r1) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(aoer aoerVar, fcxy fcxyVar) throws Throwable {
        chlw chlwVar;
        Optional optionalE;
        aoer aoerVar2;
        if (fcxyVar instanceof chlw) {
            chlwVar = (chlw) fcxyVar;
            int i = chlwVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                chlwVar.d = i - Integer.MIN_VALUE;
            } else {
                chlwVar = new chlw(this, fcxyVar);
            }
        }
        Object objC = chlwVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = chlwVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            alqm alqmVar = (alqm) fdct.b(aoerVar.o());
            if (((alqmVar == null || (optionalE = alqmVar.e()) == null) ? null : (aubq) fdct.b(optionalE)) == null) {
                return chpr.d;
            }
            eiju eijuVarB = aoerVar.f().b();
            eijuVarB.getClass();
            chlwVar.a = aoerVar;
            chlwVar.d = 1;
            objC = fdxs.c(eijuVarB, chlwVar);
            aoerVar2 = aoerVar;
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return !((Boolean) objC).booleanValue() ? chpr.f : chpr.b;
        }
        Object obj = chlwVar.a;
        fctl.b(objC);
        aoerVar2 = obj;
        if (!((aoio) objC).a()) {
            return chpr.e;
        }
        eiju eijuVarB2 = aoerVar2.g().b();
        eijuVarB2.getClass();
        chlwVar.a = null;
        chlwVar.d = 2;
        objC = fdxs.c(eijuVarB2, chlwVar);
    }
}
