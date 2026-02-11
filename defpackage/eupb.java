package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.PriorityQueue;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eupb implements euoz {
    public static final /* synthetic */ int a = 0;
    private static final ekzm b;
    private final ekxq c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        ekgb ekgbVar = ekzm.a;
        ekzi ekziVar = new ekzi();
        ekziVar.a = 100;
        b = new ekzm(ekziVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eupb(ekxq ekxqVar) {
        this.c = ekxqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r16v1, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r16v2, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r16v5, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r5v17, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r5v4, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r5v5, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r6v3, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0346 A[LOOP:4: B:121:0x033f->B:124:0x0346, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x035b  */
    @Override // defpackage.euoz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(double d, double d2, double d3) throws Throwable {
        double d4;
        double d5;
        ekxn ekxnVar;
        ekxn ekxnVar2;
        ekxn ekxnVar3;
        ekyb ekybVar;
        int iMax;
        int i;
        boolean z;
        int i2;
        boolean z2;
        int i3;
        ekyb ekybVarC = ekyb.c(d, d2);
        ekxp ekxpVarU = ekxp.u(ekybVarC.e());
        ekxq ekxqVar = this.c;
        int iBinarySearch = Collections.binarySearch(ekxqVar.a, ekxpVarU);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        if ((iBinarySearch < ekxqVar.a.size() && ((ekxp) ekxqVar.a.get(iBinarySearch)).y().I(ekxpVarU)) || (iBinarySearch != 0 && ((ekxp) ekxqVar.a.get(iBinarySearch - 1)).x().C(ekxpVarU))) {
            return true;
        }
        double d6 = 0.0d;
        int i4 = 0;
        if (d3 <= 0.0d) {
            return false;
        }
        ekyj ekyjVarE = ekybVarC.e();
        ekxi ekxiVar = new ekxi(d3 / 6371010.0d);
        ekyj ekyjVarC = ekxm.c(ekyjVarE);
        int i5 = 3;
        ekxb ekxbVarB = ekxb.b(ekyj.m(ekyj.j(ekyjVarC, ekyjVarE)), ekyjVarC, ekyjVarE);
        ArrayList arrayList = new ArrayList();
        double d7 = ekxiVar.c;
        double dCos = Math.cos(d7);
        double dSin = Math.sin(d7);
        int i6 = 0;
        while (i6 < 24) {
            double d8 = i6 * 0.2617993877991494d;
            ekyj ekyjVar = new ekyj(Math.cos(d8) * dSin, Math.sin(d8) * dSin, dCos);
            ekyj[] ekyjVarArr = new ekyj[1];
            ekyjVarArr[i4] = ekyjVar;
            ekxb ekxbVarB2 = ekxb.b(ekyjVarArr);
            int i7 = ekxbVarB.b;
            ejwl.a(i7 == i5 ? 1 : i4);
            double d9 = d6;
            ekxb ekxbVar = new ekxb(ekxbVarB2.b);
            int i8 = i4;
            while (i8 < i5) {
                int i9 = i4;
                int i10 = i9;
                while (i10 < ekxbVar.b) {
                    ArrayList arrayList2 = arrayList;
                    double dA = d9;
                    for (int i11 = i9; i11 < i7; i11++) {
                        dA += ekxbVarB.a(i8, i11) * ekxbVarB2.a(i11, i10);
                    }
                    ekxbVar.c(i8, i10, dA);
                    i10++;
                    arrayList = arrayList2;
                }
                i8++;
                i4 = i9;
                i5 = 3;
            }
            int i12 = i4;
            ArrayList arrayList3 = arrayList;
            ejwl.l(true);
            ejwl.a(true);
            double[] dArr = ekxbVar.a;
            int i13 = ekxbVar.b;
            arrayList3.add(ekyj.m(new ekyj(dArr[i12], dArr[i13], dArr[i13 + i13])));
            i6++;
            i4 = i12;
            arrayList = arrayList3;
            i5 = 3;
            d6 = d9;
        }
        double d10 = d6;
        int i14 = i4;
        ekyh ekyhVar = new ekyh(arrayList);
        ekzm ekzmVar = b;
        ekxq ekxqVar2 = new ekxq();
        ekzh ekzhVar = new ekzh(ekzmVar, ekyhVar);
        PriorityQueue priorityQueue = ekzhVar.d;
        ejwl.l((priorityQueue.isEmpty() && ekzhVar.c.isEmpty()) ? 1 : i14);
        int i15 = ekzhVar.e.d;
        if (i15 >= 4) {
            ekyd ekydVar = ((ekyh) ekzhVar.a).d;
            if (ekydVar.i()) {
                ekxnVar2 = new ekxn(ekyj.b, ekxj.e);
            } else {
                ekxe ekxeVar = ekydVar.a;
                double d11 = ekxeVar.a;
                double d12 = ekxeVar.b;
                if (d11 + d12 < d10) {
                    d4 = d12 + 1.5707963267948966d;
                    d5 = -1.0d;
                } else {
                    d4 = 1.5707963267948966d - d11;
                    d5 = 1.0d;
                }
                ekxn ekxnVarB = ekxn.b(new ekyj(0.0d, 0.0d, d5), new ekxi(d4 * 1.0000000000000004d));
                ekxk ekxkVar = ekydVar.b;
                if (ekxkVar.a() < 6.283185307179586d) {
                    double d13 = ekxeVar.a + ekxeVar.b;
                    double d14 = (ekxkVar.a + ekxkVar.b) * 0.5d;
                    if (ekxkVar.n()) {
                        d14 += d14 <= d10 ? 3.141592653589793d : -3.141592653589793d;
                    }
                    ekxn ekxnVarB2 = ekxn.b(new ekyb(d13 * 0.5d, d14).e(), ekxi.b);
                    int i16 = i14;
                    while (i16 < 4) {
                        int i17 = i16 & 3;
                        if (i17 == 0) {
                            ekxnVar3 = ekxnVarB;
                            ekybVar = new ekyb(ekxeVar.a, ekxkVar.a);
                        } else if (i17 == 1) {
                            ekxnVar3 = ekxnVarB;
                            ekybVar = new ekyb(ekxeVar.a, ekxkVar.b);
                        } else if (i17 != 2) {
                            ekxnVar3 = ekxnVarB;
                            ekybVar = new ekyb(ekxeVar.b, ekxkVar.a);
                        } else {
                            ekxnVar3 = ekxnVarB;
                            ekybVar = new ekyb(ekxeVar.b, ekxkVar.b);
                        }
                        ekyj ekyjVarE2 = ekybVar.e();
                        ejwl.a(ekxm.d(ekyjVarE2));
                        if (ekxnVarB2.c()) {
                            ekxnVarB2 = new ekxn(ekyjVarE2, ekxj.a);
                        } else {
                            ekyj ekyjVar2 = ekxnVarB2.a;
                            ekxnVarB2 = new ekxn(ekyjVar2, ekxj.c(Math.max(ekxnVarB2.b.f, ekyjVar2.c(ekyjVarE2))));
                        }
                        i16++;
                        ekxnVarB = ekxnVar3;
                    }
                    ekxnVar = ekxnVarB;
                    if (ekxnVarB2.a() < ekxnVar.a()) {
                        ekxnVar2 = ekxnVarB2;
                    }
                } else {
                    ekxnVar = ekxnVarB;
                }
                ekxnVar2 = ekxnVar;
            }
            ekxj ekxjVar = ekxnVar2.b;
            ekxl ekxlVar = ekzf.a;
            double d15 = ekxjVar.b().c;
            double d16 = d15 + d15;
            if (d16 <= d10) {
                iMax = 30;
            } else {
                int exponent = Math.getExponent(ekxlVar.a / d16);
                int i18 = ekxlVar.b;
                iMax = Math.max(i14, Math.min(30, exponent));
            }
            int iE = eonc.e(iMax, 30, 29);
            if (iE > 0) {
                ArrayList arrayList4 = new ArrayList(4);
                ekxp ekxpVarU2 = ekxp.u(ekxnVar2.a);
                long jQ = ekxpVarU2.q();
                int iC = ekxp.c(jQ);
                int iD = ekxp.d(jQ);
                int iG = ekxp.g(iE + 1);
                int i19 = iG + iG;
                if ((iC & iG) != 0) {
                    z = iC + i19 < 1073741824;
                    i = i19;
                } else {
                    int i20 = -i19;
                    if (iC - i19 >= 0) {
                        i = i20;
                        z = true;
                    } else {
                        i = i20;
                        z = false;
                    }
                }
                if ((iG & iD) == 0) {
                    i2 = -i19;
                    z2 = iD - i19 >= 0;
                } else if (iD + i19 < 1073741824) {
                    i2 = i19;
                } else {
                    i2 = i19;
                }
                int iB = ekxpVarU2.b();
                arrayList4.add(ekxpVarU2.w(iE));
                int i21 = i + iC;
                arrayList4.add(ekxp.t(iB, i21, iD, z).w(iE));
                int i22 = iD + i2;
                arrayList4.add(ekxp.t(iB, iC, i22, z2).w(iE));
                if (z) {
                    arrayList4.add(ekxp.t(iB, i21, i22, !z && z2).w(iE));
                    for (i3 = 0; i3 < arrayList4.size(); i3++) {
                        ekzhVar.b(ekzhVar.a(new ekxo((ekxp) arrayList4.get(i3))));
                    }
                } else {
                    if (z2) {
                        z2 = true;
                        if (z) {
                            arrayList4.add(ekxp.t(iB, i21, i22, !z && z2).w(iE));
                        }
                    }
                    while (i3 < arrayList4.size()) {
                    }
                }
            } else {
                for (int i23 = 0; i23 < 6; i23++) {
                    ekzhVar.b(ekzhVar.a((ekxo) ekzm.a.get(i23)));
                }
            }
        }
        while (!priorityQueue.isEmpty()) {
            ekzj ekzjVar = ((ekzl) priorityQueue.poll()).b;
            if (ekzjVar.a.b < 0 || ekzjVar.c == 1 || ekzhVar.c.size() + priorityQueue.size() + ekzjVar.c <= i15) {
                for (int i24 = 0; i24 < ekzjVar.c; i24++) {
                    ekzhVar.b(ekzjVar.d[i24]);
                }
            } else {
                ekzjVar.b = true;
                ekzhVar.b(ekzjVar);
            }
        }
        ArrayList arrayList5 = ekzhVar.c;
        ekxqVar2.a = new ArrayList(arrayList5);
        arrayList5.clear();
        ekxqVar2.c();
        ekxq ekxqVar3 = new ekxq();
        ejwl.a(ekxqVar != ekxqVar3);
        ArrayList arrayList6 = ekxqVar.a;
        ArrayList arrayList7 = ekxqVar2.a;
        ArrayList arrayList8 = ekxqVar3.a;
        arrayList8.clear();
        int iA = 0;
        int iA2 = 0;
        while (iA2 < arrayList6.size() && iA < arrayList7.size()) {
            ekxp ekxpVar = (ekxp) arrayList6.get(iA2);
            ekxp ekxpVarY = ekxpVar.y();
            ekxp ekxpVar2 = (ekxp) arrayList7.get(iA);
            ekxp ekxpVarY2 = ekxpVar2.y();
            if (!ekxpVarY.D(ekxpVarY2)) {
                if (ekxpVarY2.D(ekxpVarY)) {
                    if (ekxpVar2.I(ekxpVar.x())) {
                        arrayList8.add(ekxpVar2);
                    } else {
                        iA2 = ekxq.a(arrayList6, ekxpVarY2, iA2 + 1);
                        int i25 = iA2 - 1;
                        if (ekxpVar2.I(((ekxp) arrayList6.get(i25)).x())) {
                            iA2 = i25;
                        }
                    }
                } else if (ekxp.M(ekxpVar.d, ekxpVar2.d)) {
                    arrayList8.add(ekxpVar);
                    iA2++;
                } else {
                    arrayList8.add(ekxpVar2);
                }
                iA++;
            } else if (ekxpVar.I(ekxpVar2.x())) {
                arrayList8.add(ekxpVar);
                iA2++;
            } else {
                iA = ekxq.a(arrayList7, ekxpVarY, iA + 1);
                int i26 = iA - 1;
                if (ekxpVar.I(((ekxp) arrayList7.get(i26)).x())) {
                    iA = i26;
                }
            }
        }
        return ekxqVar3.b() > 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.euoz
    public final boolean b() {
        ekxq ekxqVar = this.c;
        Iterator<ekxp> it = ekxqVar.iterator();
        while (it.hasNext()) {
            if (!it.next().H()) {
                return false;
            }
        }
        for (int i = 1; i < ekxqVar.a.size(); i++) {
            if (((ekxp) ekxqVar.a.get(i - 1)).x().compareTo(((ekxp) ekxqVar.a.get(i)).y()) >= 0) {
                return false;
            }
        }
        return true;
    }
}
