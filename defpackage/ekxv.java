package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ekxv {
    public static final double a;
    public static final double b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        double d = ekxm.a * 9.0d * 2.220446049250313E-16d;
        a = d;
        b = d + (ekxm.b * 3.0d * 2.220446049250313E-16d);
        double d2 = ekxm.c.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final double a(ekyj ekyjVar, ekyj ekyjVar2) {
        double d = ekyjVar.e - ekyjVar2.e;
        double d2 = ekyjVar.f - ekyjVar2.f;
        double d3 = ekyjVar.g - ekyjVar2.g;
        return (d * d) + (d2 * d2) + (d3 * d3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static double b(double d, double d2, double d3, double d4, double d5) {
        return Math.abs(d2 - d) <= Math.abs(d3 - d) ? d4 + ((d5 - d4) * ((d - d2) / (d3 - d2))) : d5 + ((d4 - d5) * ((d - d3) / (d2 - d3)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static int c(ekyj ekyjVar, ekyj ekyjVar2, ekyj ekyjVar3, ekyj ekyjVar4, ekyj ekyjVar5, double d, ekxg ekxgVar) {
        double d2;
        double d3;
        double d4;
        double d5 = 1.0d - a;
        double d6 = ekyjVar2.g;
        if (d6 > 0.0d) {
            ekxgVar.c(ekyjVar2.e / d6, ekyjVar2.f / d6);
            if (Math.max(Math.abs(ekxgVar.a), Math.abs(ekxgVar.b)) <= d5) {
                return 0;
            }
        }
        double d7 = ekyjVar3.e;
        double d8 = ekyjVar3.f;
        double d9 = ekyjVar3.g;
        double dAbs = Math.abs(d7);
        double dAbs2 = Math.abs(d8);
        double d10 = dAbs - dAbs2;
        double dAbs3 = Math.abs(d9);
        if (Math.abs(d10) == dAbs3 ? dAbs < dAbs2 ? dAbs2 - dAbs3 < dAbs : dAbs - dAbs3 < dAbs2 : Math.abs(d10) < dAbs3) {
            if (((d7 < 0.0d) ^ (d8 < 0.0d)) ^ (d9 < 0.0d)) {
                if (d8 > 0.0d) {
                    d2 = 0.0d;
                    d3 = 1.0d;
                } else {
                    d2 = 0.0d;
                    d3 = -1.0d;
                }
                d4 = (((-d3) * d7) - d9) / d8;
            } else {
                d2 = 0.0d;
                double d11 = d7 < 0.0d ? 1.0d : -1.0d;
                d4 = d11;
                d3 = (((-d11) * d8) - d9) / d7;
            }
        } else if (Math.abs(d7) >= Math.abs(d8)) {
        }
        double d12 = d3 * d;
        ekxgVar.a = d12;
        double d13 = d4 * d;
        ekxgVar.b = d13;
        ekyj ekyjVar6 = new ekyj(d12, d13, 1.0d);
        int i = ekyj.n(ekyjVar6, ekyjVar).a(ekyjVar4) < d2 ? 2 : ekyj.n(ekyjVar6, ekyjVar2).a(ekyjVar5) < d2 ? 1 : 0;
        if (i > 0) {
            if (d6 <= d2) {
                return 3;
            }
            ekxgVar.c(ekyjVar2.e / d6, ekyjVar2.f / d6);
        }
        return i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean d(ekyj ekyjVar, ekyj ekyjVar2, int i, double d, ekxg ekxgVar, ekxg ekxgVar2) {
        if (ekzf.f(ekyjVar) == i && ekzf.f(ekyjVar2) == i) {
            ekzf.o(i, ekyjVar, ekxgVar);
            ekzf.o(i, ekyjVar2, ekxgVar2);
            return true;
        }
        ekyj ekyjVarJ = ekzf.j(i, ekzo.a(ekyjVar, ekyjVar2));
        ekyj ekyjVarJ2 = ekzf.j(i, ekyjVar);
        ekyj ekyjVarJ3 = ekzf.j(i, ekyjVar2);
        double d2 = d + 1.0d;
        double d3 = ekyjVarJ.e;
        ekyj ekyjVar3 = new ekyj(d2 * d3, d2 * ekyjVarJ.f, ekyjVarJ.g);
        double d4 = ekyjVar3.e;
        double d5 = ekyjVar3.f;
        double d6 = ekyjVar3.g;
        double dAbs = Math.abs(d4);
        double dAbs2 = Math.abs(d5);
        double dAbs3 = Math.abs(d6);
        if (dAbs2 >= dAbs3 - dAbs && dAbs >= dAbs3 - dAbs2) {
            ekyj ekyjVarM = ekyj.m(ekyjVarJ);
            ekyj ekyjVarJ4 = ekyj.j(ekyjVarM, ekyjVarJ2);
            ekyj ekyjVarJ5 = ekyj.j(ekyjVarJ3, ekyjVarM);
            if (c(ekyjVarJ3, ekyjVarJ2, ekyj.l(ekyjVar3), ekyjVarJ5, ekyjVarJ4, d2, ekxgVar) + c(ekyjVarJ2, ekyjVarJ3, ekyjVar3, ekyjVarJ4, ekyjVarJ5, d2, ekxgVar2) < 3) {
                return true;
            }
        }
        return false;
    }
}
