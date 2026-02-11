package defpackage;

import java.util.Set;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class doqz {
    private static final ekrg b = ekrg.c("com/google/android/libraries/compose/photos/ui/transport/GooglePhotosSendTypeValidator");
    public final dopm a;
    private final fdjx c;
    private final doqr d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public doqz(dopm dopmVar, fdjx fdjxVar, doqr doqrVar) {
        dopmVar.getClass();
        fdjxVar.getClass();
        this.a = dopmVar;
        this.c = fdjxVar;
        this.d = doqrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005b, code lost:
    
        if (r9 != r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(dlsu dlsuVar, fdkf fdkfVar, fcxy fcxyVar) throws Throwable {
        doqv doqvVar;
        dooy dooyVar;
        if (fcxyVar instanceof doqv) {
            doqvVar = (doqv) fcxyVar;
            int i = doqvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                doqvVar.c = i - Integer.MIN_VALUE;
            } else {
                doqvVar = new doqv(this, fcxyVar);
            }
        }
        Object objC = doqvVar.a;
        Object obj = fcyl.a;
        int i2 = doqvVar.c;
        boolean z = false;
        if (i2 == 0) {
            fctl.b(objC);
            doqvVar.d = dlsuVar;
            doqvVar.c = 1;
            objC = fdkfVar.c(doqvVar);
            if (objC != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            dooyVar = (dooy) objC;
            if (dooyVar != null && doqu.a[dooyVar.ordinal()] != -1) {
                ((ekrd) b.i().h("com/google/android/libraries/compose/photos/ui/transport/GooglePhotosSendTypeValidator", "canUsePhotosLinkSendType", 67, "GooglePhotosSendTypeValidator.kt")).t("Google Photos requirement %s is still missing, preventing to use its transport.", dooyVar);
            } else {
                z = true;
            }
            return Boolean.valueOf(z);
        }
        dlsuVar = doqvVar.d;
        fctl.b(objC);
        dooy dooyVar2 = (dooy) objC;
        dooyVar = null;
        if (dooyVar2 != null) {
            Set setC = fcwm.c(dooyVar2);
            doqvVar.d = null;
            doqvVar.c = 2;
            objC = c(dlsuVar, dooyVar2, setC, doqvVar);
        }
        if (dooyVar != null) {
            ((ekrd) b.i().h("com/google/android/libraries/compose/photos/ui/transport/GooglePhotosSendTypeValidator", "canUsePhotosLinkSendType", 67, "GooglePhotosSendTypeValidator.kt")).t("Google Photos requirement %s is still missing, preventing to use its transport.", dooyVar);
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v3, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r9v6, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(dlsu dlsuVar, fdae fdaeVar, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        doqw doqwVar;
        fdkf fdkfVarC;
        Object objInvoke;
        fdae fdaeVar2;
        fdae fdaeVar3;
        if (fcxyVar instanceof doqw) {
            doqwVar = (doqw) fcxyVar;
            int i = doqwVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                doqwVar.f = i - Integer.MIN_VALUE;
            } else {
                doqwVar = new doqw(this, fcxyVar);
            }
        }
        Object objA = doqwVar.d;
        Object obj = fcyl.a;
        int i2 = doqwVar.f;
        if (i2 == 0) {
            fctl.b(objA);
            fdkfVarC = fdil.c(this.c, null, new doqx(this, dlsuVar, null), 3);
            doqwVar.a = dlsuVar;
            doqwVar.b = fdaeVar;
            doqwVar.c = fdkfVarC;
            doqwVar.f = 1;
            objInvoke = fdapVar.invoke(doqwVar);
            fdaeVar2 = fdaeVar;
            if (objInvoke != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdaeVar3 = (fdae) doqwVar.a;
            fctl.b(objA);
            if (!((Boolean) objA).booleanValue()) {
                return dosh.a;
            }
            fdaeVar3.invoke();
            return dosh.b;
        }
        Object obj2 = doqwVar.c;
        Object obj3 = doqwVar.b;
        dlsu dlsuVar2 = (dlsu) doqwVar.a;
        fctl.b(objA);
        fdkfVarC = obj2;
        dlsuVar = dlsuVar2;
        objInvoke = objA;
        fdaeVar2 = obj3;
        dosh doshVar = (dosh) objInvoke;
        if (doshVar == null) {
            return null;
        }
        if (doshVar.ordinal() != 0) {
            return doshVar;
        }
        doqwVar.a = fdaeVar2;
        doqwVar.b = null;
        doqwVar.c = null;
        doqwVar.f = 2;
        objA = a(dlsuVar, fdkfVarC, doqwVar);
        if (objA != obj) {
            fdaeVar3 = fdaeVar2;
            if (!((Boolean) objA).booleanValue()) {
            }
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007c, code lost:
    
        if (r12 != r1) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.Collection, java.util.Set] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r8v0, types: [doqz] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(dlsu dlsuVar, dooy dooyVar, Set set, fcxy fcxyVar) throws Throwable {
        doqy doqyVar;
        ?? r11;
        if (fcxyVar instanceof doqy) {
            doqyVar = (doqy) fcxyVar;
            int i = doqyVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                doqyVar.d = i - Integer.MIN_VALUE;
            } else {
                doqyVar = new doqy(this, fcxyVar);
            }
        }
        Object objC = doqyVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = doqyVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            ((ekrd) b.j().h("com/google/android/libraries/compose/photos/ui/transport/GooglePhotosSendTypeValidator", "tryToRecoverFrom", 84, "GooglePhotosSendTypeValidator.kt")).D("Trying to recover from missing Google Photos requirement %s (encountered: %s)", dooyVar, set);
            doqr doqrVar = this.d;
            doqyVar.e = dlsuVar;
            doqyVar.a = set;
            doqyVar.d = 1;
            objC = doqrVar.c(dlsuVar, dooyVar, doqyVar);
            r11 = set;
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return (dooy) objC;
        }
        Object obj = doqyVar.a;
        dlsuVar = doqyVar.e;
        fctl.b(objC);
        r11 = obj;
        dooy dooyVar2 = (dooy) objC;
        if (dooyVar2 == null) {
            return null;
        }
        if (r11.contains(dooyVar2)) {
            return dooyVar2;
        }
        r11.add(dooyVar2);
        doqyVar.e = null;
        doqyVar.a = null;
        doqyVar.d = 2;
        objC = c(dlsuVar, dooyVar2, r11, doqyVar);
    }
}
