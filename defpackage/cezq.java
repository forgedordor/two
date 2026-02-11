package defpackage;

import io.grpc.Status;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final /* synthetic */ class cezq {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v16, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r12v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r12v7, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v16, resolved type: java.lang.Object */
    /* JADX WARN: Can't wrap try/catch for region: R(10:0|2|(2:4|(1:6)(1:7))(0)|8|(1:(1:(1:(1:(1:(2:15|16)(2:17|18))(3:19|47|(1:49)(1:50)))(3:20|41|(3:43|(3:46|47|(0))|49)(1:51)))(4:21|54|22|23))(1:27))(3:28|(0)|49)|31|52|32|(0)(1:35)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a7, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a8, code lost:
    
        r10 = r2;
        r2 = r11;
        r12 = r12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c2 A[PHI: r2 r11 r12 r13
      0x00c2: PHI (r2v12 cezt) = (r2v11 cezt), (r2v17 cezt) binds: [B:39:0x00bf, B:20:0x0045] A[DONT_GENERATE, DONT_INLINE]
      0x00c2: PHI (r11v5 java.lang.Object) = (r11v19 java.lang.Object), (r11v20 java.lang.Object) binds: [B:39:0x00bf, B:20:0x0045] A[DONT_GENERATE, DONT_INLINE]
      0x00c2: PHI (r12v3 cfrk) = (r12v11 cfrk), (r12v9 cfrk) binds: [B:39:0x00bf, B:20:0x0045] A[DONT_GENERATE, DONT_INLINE]
      0x00c2: PHI (r13v5 cfrh) = (r13v4 cfrh), (r13v12 cfrh) binds: [B:39:0x00bf, B:20:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(cezt ceztVar, cfrk cfrkVar, fcxy fcxyVar) throws Throwable {
        cezr cezrVar;
        cfrh cfrhVarA;
        Object objA;
        cfrk cfrkVar2;
        cezt ceztVar2;
        cfrk cfrkVar3;
        Object obj;
        cfrk cfrkVar4;
        cezt ceztVar3;
        if (fcxyVar instanceof cezr) {
            cezrVar = (cezr) fcxyVar;
            int i = cezrVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cezrVar.d = i - Integer.MIN_VALUE;
            } else {
                cezrVar = new cezr(ceztVar, fcxyVar);
            }
        }
        Object objA2 = cezrVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = cezrVar.d;
        if (i2 == 0) {
            fctl.b(objA2);
            cfrhVarA = cfrkVar.a();
            cezrVar.f = (cezp) ceztVar;
            cezrVar.a = cfrkVar;
            cezrVar.g = (cfre) cfrhVarA;
            cezrVar.d = 1;
            objA = ceztVar.a(cfrhVarA, false, cezrVar);
            cfrkVar2 = cfrkVar;
            if (objA != fcylVar) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                cfre cfreVar = cezrVar.g;
                Object obj2 = cezrVar.a;
                ceztVar2 = cezrVar.f;
                try {
                    fctl.b(objA2);
                    return objA2;
                } catch (Throwable th) {
                    Throwable th2 = th;
                    cfrhVarA = cfreVar;
                    cfrk cfrkVar5 = obj2;
                    Throwable th3 = th2;
                    cezrVar.f = (cezp) ceztVar2;
                    cezrVar.a = cfrkVar5;
                    cezrVar.g = (cfre) cfrhVarA;
                    cezrVar.b = th3;
                    cezrVar.d = 3;
                    Object objE = cfrkVar5.e(th3);
                    obj = th3;
                    cfrkVar3 = cfrkVar5;
                    if (objE != fcylVar) {
                    }
                }
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(objA2);
                    return objA2;
                }
                Object obj3 = cezrVar.a;
                ceztVar3 = cezrVar.f;
                fctl.b(objA2);
                cfrkVar4 = obj3;
                cezrVar.f = null;
                cezrVar.a = null;
                cezrVar.d = 5;
                Object objB = b(ceztVar3, cfrkVar4, (ezns) objA2, cezrVar);
                return objB != fcylVar ? fcylVar : objB;
            }
            Object obj4 = cezrVar.b;
            cfre cfreVar2 = cezrVar.g;
            Object obj5 = cezrVar.a;
            cezp cezpVar = cezrVar.f;
            fctl.b(objA2);
            cfrhVarA = cfreVar2;
            cfrkVar3 = obj5;
            ceztVar2 = cezpVar;
            obj = obj4;
            Throwable th4 = (Throwable) obj;
            if (cems.a(th4) == Status.Code.UNAUTHENTICATED) {
                throw th4;
            }
            cezrVar.f = (cezp) ceztVar2;
            cezrVar.a = cfrkVar3;
            cezrVar.g = null;
            cezrVar.b = null;
            cezrVar.d = 4;
            objA2 = ceztVar2.a(cfrhVarA, true, cezrVar);
            if (objA2 != fcylVar) {
                cfrkVar4 = cfrkVar3;
                ceztVar3 = ceztVar2;
                cezrVar.f = null;
                cezrVar.a = null;
                cezrVar.d = 5;
                Object objB2 = b(ceztVar3, cfrkVar4, (ezns) objA2, cezrVar);
                if (objB2 != fcylVar) {
                }
            }
        }
        cfre cfreVar3 = cezrVar.g;
        Object obj6 = cezrVar.a;
        cezp cezpVar2 = cezrVar.f;
        fctl.b(objA2);
        cfrhVarA = cfreVar3;
        ceztVar = cezpVar2;
        objA = objA2;
        cfrkVar2 = obj6;
        ezns eznsVar = (ezns) objA;
        cezrVar.f = (cezp) ceztVar;
        cezrVar.a = cfrkVar2;
        cezrVar.g = (cfre) cfrhVarA;
        cezrVar.d = 2;
        Object objB3 = b(ceztVar, cfrkVar2, eznsVar, cezrVar);
        if (objB3 != fcylVar) {
            return objB3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v3, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r6v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object b(cezt ceztVar, cfrk cfrkVar, ezns eznsVar, fcxy fcxyVar) throws Throwable {
        cezs cezsVar;
        cfrk cfrkVar2;
        cfrk cfrkVar3;
        if (fcxyVar instanceof cezs) {
            cezsVar = (cezs) fcxyVar;
            int i = cezsVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cezsVar.c = i - Integer.MIN_VALUE;
            } else {
                cezsVar = new cezs(ceztVar, fcxyVar);
            }
        }
        Object objC = cezsVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cezsVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            cezsVar.a = cfrkVar;
            cezsVar.c = 1;
            objC = cfrkVar.c(eznsVar);
            cfrkVar2 = cfrkVar;
            if (objC != fcylVar) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
                return objC;
            }
            Object obj = cezsVar.a;
            fctl.b(objC);
            cfrkVar3 = obj;
            cezsVar.a = null;
            cezsVar.c = 3;
            Object objD = cfrkVar3.d((evuh) objC);
            return objD != fcylVar ? fcylVar : objD;
        }
        Object obj2 = cezsVar.a;
        fctl.b(objC);
        cfrkVar2 = obj2;
        cezsVar.a = cfrkVar2;
        cezsVar.c = 2;
        objC = cfrkVar2.b((evuh) objC, cezsVar);
        cfrkVar3 = cfrkVar2;
        if (objC != fcylVar) {
            cezsVar.a = null;
            cezsVar.c = 3;
            Object objD2 = cfrkVar3.d((evuh) objC);
            if (objD2 != fcylVar) {
            }
        }
    }
}
