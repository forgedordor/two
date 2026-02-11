package defpackage;

import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ayrq {
    public static final ayrq a = new ayrq();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private ayrq() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static final long c(String str, fdae fdaeVar) throws IOException {
        int i = fdhq.a;
        long jB = fdhq.b();
        eieu eieuVarH = eiiy.h(str);
        try {
            fdaeVar.invoke();
            fczl.a(eieuVarH, null);
            return fdhr.b(jB);
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        ayro ayroVar;
        eieu eieuVar;
        Throwable th;
        long j;
        if (fcxyVar instanceof ayro) {
            ayroVar = (ayro) fcxyVar;
            int i = ayroVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ayroVar.d = i - Integer.MIN_VALUE;
            } else {
                ayroVar = new ayro(this, fcxyVar);
            }
        }
        Object obj = ayroVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = ayroVar.d;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = ayroVar.a;
            eieuVar = ayroVar.e;
            try {
                fctl.b(obj);
                fczl.a(eieuVar, null);
                return new fdhi(fdhr.b(j));
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(eieuVar, th);
                    throw th3;
                }
            }
        }
        fctl.b(obj);
        int i3 = fdhq.a;
        long jB = fdhq.b();
        eieu eieuVarH = eiiy.h(str);
        try {
            ayroVar.e = eieuVarH;
            ayroVar.a = jB;
            ayroVar.d = 1;
            if (fdapVar.invoke(ayroVar) == fcylVar) {
                return fcylVar;
            }
            eieuVar = eieuVarH;
            j = jB;
            fczl.a(eieuVar, null);
            return new fdhi(fdhr.b(j));
        } catch (Throwable th4) {
            eieuVar = eieuVarH;
            th = th4;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        ayrp ayrpVar;
        eieu eieuVar;
        Throwable th;
        long j;
        if (fcxyVar instanceof ayrp) {
            ayrpVar = (ayrp) fcxyVar;
            int i = ayrpVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ayrpVar.d = i - Integer.MIN_VALUE;
            } else {
                ayrpVar = new ayrp(this, fcxyVar);
            }
        }
        Object objInvoke = ayrpVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = ayrpVar.d;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = ayrpVar.a;
            eieuVar = ayrpVar.e;
            try {
                fctl.b(objInvoke);
                fczl.a(eieuVar, null);
                return new fdhu(objInvoke, fdhr.b(j));
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(eieuVar, th);
                    throw th3;
                }
            }
        }
        fctl.b(objInvoke);
        int i3 = fdhq.a;
        long jB = fdhq.b();
        eieu eieuVarH = eiiy.h(str);
        try {
            ayrpVar.e = eieuVarH;
            ayrpVar.a = jB;
            ayrpVar.d = 1;
            objInvoke = fdapVar.invoke(ayrpVar);
            if (objInvoke == fcylVar) {
                return fcylVar;
            }
            eieuVar = eieuVarH;
            j = jB;
            fczl.a(eieuVar, null);
            return new fdhu(objInvoke, fdhr.b(j));
        } catch (Throwable th4) {
            eieuVar = eieuVarH;
            th = th4;
            throw th;
        }
    }
}
