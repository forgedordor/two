package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ayll {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/action/WaitForRcsServiceConnectionAsyncAction");
    public final fdjx b;
    private final cjpo c;
    private final Optional d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ayll(fdjx fdjxVar, cjpo cjpoVar, Optional optional) {
        this.b = fdjxVar;
        this.c = cjpoVar;
        this.d = optional;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x0032 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:37:0x008f */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:40:0x0028 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:43:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [aylg, fcxy] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        ?? aylgVar;
        eieu eieuVar;
        boolean zBooleanValue;
        if (fcxyVar instanceof aylg) {
            aylg aylgVar2 = (aylg) fcxyVar;
            int i = aylgVar2.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aylgVar2.c = i - Integer.MIN_VALUE;
                aylgVar = aylgVar2;
            } else {
                aylgVar = new aylg(this, fcxyVar);
            }
        }
        Object obj = aylgVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aylgVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                eieu eieuVarA = eiiy.a("WaitForRcsServiceConnectionAction.executeAction");
                try {
                    ekrw ekrwVarG = a.g();
                    ekrwVarG.X(eksq.a, "Bugle");
                    ((ekrd) ekrwVarG.h("com/google/android/apps/messaging/shared/datamodel/action/WaitForRcsServiceConnectionAsyncAction", "execute", 42, "WaitForRcsServiceConnectionAsyncAction.kt")).q("Waiting for Rcs services connection");
                    try {
                        Object objOrElse = this.d.orElse(new Long(3000L));
                        objOrElse.getClass();
                        long jLongValue = ((Number) objOrElse).longValue();
                        aylh aylhVar = new aylh(this, null);
                        aylgVar.d = eieuVarA;
                        aylgVar.c = 1;
                        Object objA = fdna.a(jLongValue, aylhVar, aylgVar);
                        if (objA == fcylVar) {
                            return fcylVar;
                        }
                        eieuVar = eieuVarA;
                        obj = objA;
                    } catch (fdmx unused) {
                        eieuVar = eieuVarA;
                        ekrw ekrwVarJ = a.j();
                        ekrwVarJ.X(eksq.a, "Bugle");
                        ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/datamodel/action/WaitForRcsServiceConnectionAsyncAction", "execute", 51, "WaitForRcsServiceConnectionAsyncAction.kt")).q("Waiting for Rcs services connection timed out");
                        zBooleanValue = false;
                        aylgVar = eieuVar;
                        Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
                        fczl.a(aylgVar, null);
                        return boolValueOf;
                    }
                } catch (Throwable th) {
                    aylgVar = eieuVarA;
                    th = th;
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        fczl.a(aylgVar, th);
                        throw th2;
                    }
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eieuVar = aylgVar.d;
                try {
                    fctl.b(obj);
                    eieuVar = eieuVar;
                } catch (fdmx unused2) {
                    ekrw ekrwVarJ2 = a.j();
                    ekrwVarJ2.X(eksq.a, "Bugle");
                    ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/shared/datamodel/action/WaitForRcsServiceConnectionAsyncAction", "execute", 51, "WaitForRcsServiceConnectionAsyncAction.kt")).q("Waiting for Rcs services connection timed out");
                    zBooleanValue = false;
                    aylgVar = eieuVar;
                    Boolean boolValueOf2 = Boolean.valueOf(zBooleanValue);
                    fczl.a(aylgVar, null);
                    return boolValueOf2;
                }
            }
            zBooleanValue = ((Boolean) obj).booleanValue();
            aylgVar = eieuVar;
            Boolean boolValueOf22 = Boolean.valueOf(zBooleanValue);
            fczl.a(aylgVar, null);
            return boolValueOf22;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        aylj ayljVar;
        fdci fdciVar;
        Throwable th;
        cjpn cjpnVar;
        cjpn cjpnVar2;
        if (fcxyVar instanceof aylj) {
            ayljVar = (aylj) fcxyVar;
            int i = ayljVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ayljVar.c = i - Integer.MIN_VALUE;
            } else {
                ayljVar = new aylj(this, fcxyVar);
            }
        }
        Object obj = ayljVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ayljVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdciVar = ayljVar.d;
            try {
                fctl.b(obj);
                cjpnVar2 = (cjpn) fdciVar.a;
                if (cjpnVar2 != null) {
                    this.c.k(cjpnVar2);
                }
                return fctx.a;
            } catch (Throwable th2) {
                th = th2;
                cjpnVar = (cjpn) fdciVar.a;
                if (cjpnVar != null) {
                }
                throw th;
            }
        }
        fctl.b(obj);
        fdci fdciVar2 = new fdci();
        try {
            ayljVar.d = fdciVar2;
            ayljVar.c = 1;
            fdiu fdiuVar = new fdiu(fcym.c(ayljVar), 1);
            fdiuVar.B();
            fdciVar2.a = new aylk(fdiuVar);
            this.c.j((cjpn) fdciVar2.a);
            if (fdiuVar.m() == fcylVar) {
                return fcylVar;
            }
            fdciVar = fdciVar2;
            cjpnVar2 = (cjpn) fdciVar.a;
            if (cjpnVar2 != null) {
            }
            return fctx.a;
        } catch (Throwable th3) {
            fdciVar = fdciVar2;
            th = th3;
            cjpnVar = (cjpn) fdciVar.a;
            if (cjpnVar != null) {
                this.c.k(cjpnVar);
            }
            throw th;
        }
    }
}
