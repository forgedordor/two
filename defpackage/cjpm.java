package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cjpm implements cjpl {
    private final fcsu a;
    private final fcsu b;
    private final fcsu c;
    private final fcsu d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cjpm(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        this.a = fcsuVar;
        this.b = fcsuVar2;
        this.c = fcsuVar3;
        this.d = fcsuVar4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final cmmb c() {
        return ((cmlb) this.a.b()).a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final List d(String str) {
        return ((aqsr) this.c.b()).a() ? new evsz(((cebq) this.b.b()).c(str).i, etsz.b) : new evsz(((cebq) this.b.b()).c(str).h, etsz.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean e(cmmb cmmbVar, String str) {
        return fdbq.f(cmmbVar.c, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cjpl
    public final boolean a(dggn dggnVar) {
        if (!((aqsq) this.d.b()).a()) {
            return false;
        }
        List listD = d(dggo.a(dggnVar).a);
        if (!listD.isEmpty()) {
            Iterator it = listD.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((etsu) it.next()) == etsu.SIM_ROLE_MULTI_SIM_DISABLED) {
                    if (!e(c(), dggo.a(dggnVar).a)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0090 A[RETURN] */
    @Override // defpackage.cjpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(dggn dggnVar) {
        boolean z;
        boolean z2;
        dggnVar.getClass();
        String str = dggo.a(dggnVar).a;
        List listD = d(str);
        cmmb cmmbVarC = c();
        if (((aqsq) this.d.b()).a() && !listD.isEmpty()) {
            Iterator it = listD.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((etsu) it.next()) == etsu.SIM_ROLE_MULTI_SIM_DISABLED) {
                    if (!e(cmmbVarC, str)) {
                        return 3;
                    }
                }
            }
        }
        Integer num = (Integer) cozn.a.e();
        int iOrdinal = enmr.TRANSPORT_RCS.ordinal();
        if (num != null && num.intValue() == iOrdinal && !e(cmmbVarC, str)) {
            return 3;
        }
        if (!listD.isEmpty()) {
            Iterator it2 = listD.iterator();
            while (it2.hasNext()) {
                if (((etsu) it2.next()) == etsu.SIM_ROLE_DISABLED_FOR_NON_DEFAULT_CALL) {
                    if (!e(cmmbVarC, str)) {
                        return 3;
                    }
                    if (e(cmmbVarC, str)) {
                    }
                }
            }
            if (listD.isEmpty()) {
            }
        } else if (listD.isEmpty()) {
            if (e(cmmbVarC, str)) {
                return 1;
            }
        }
        if (!listD.isEmpty()) {
            Iterator it3 = listD.iterator();
            while (it3.hasNext()) {
                if (((etsu) it3.next()) == etsu.SIM_ROLE_ANY) {
                    return 1;
                }
            }
        }
        boolean z3 = false;
        if (listD.isEmpty()) {
            z = false;
        } else {
            Iterator it4 = listD.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                if (((etsu) it4.next()) == etsu.SIM_ROLE_DEFAULT_CALL) {
                    if (e(cmmbVarC, str)) {
                        z = true;
                    }
                }
            }
        }
        if (listD.isEmpty()) {
            z2 = false;
        } else {
            Iterator it5 = listD.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                if (((etsu) it5.next()) == etsu.SIM_ROLE_DEFAULT_SMS) {
                    if (fdbq.f(cmmbVarC.d, str)) {
                        z2 = true;
                    }
                }
            }
        }
        if (!listD.isEmpty()) {
            Iterator it6 = listD.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    break;
                }
                if (((etsu) it6.next()) == etsu.SIM_ROLE_DEFAULT_DATA) {
                    if (fdbq.f(cmmbVarC.e, str)) {
                        z3 = true;
                    }
                }
            }
        }
        return (z || z2 || z3) ? 1 : 2;
    }
}
