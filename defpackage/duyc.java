package defpackage;

import android.location.Location;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class duyc implements duwe {
    private final ejxr a;
    private final Executor b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public duyc(duyb duybVar) {
        this.b = duybVar.b;
        this.a = duybVar.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.common.util.concurrent.ListenableFuture, java.lang.Object] */
    @Override // defpackage.duwe
    public final ListenableFuture a(final List list) {
        ?? r0 = this.a.get();
        ejvr ejvrVar = new ejvr() { // from class: duxy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Multi-variable search result rejected for r5v2, resolved type: E */
            /* JADX DEBUG: Multi-variable search result rejected for r7v9, resolved type: E */
            /* JADX WARN: Code restructure failed: missing block: B:86:0x0216, code lost:
            
                r3.add(r7);
             */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.ejvr
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object apply(Object obj) {
                ekgb ekgbVarN;
                String string;
                int i;
                boolean z;
                double d;
                ekyj ekyjVarL;
                double d2;
                ekyj[] ekyjVarArr;
                double d3;
                ejwi ejwiVar = (ejwi) obj;
                if (!ejwiVar.g()) {
                    durt.b("%s: Null location returned by Location Supplier", "WebrefLocalSlicingFilter");
                    int i2 = ekgb.d;
                    return ekoe.a;
                }
                List list2 = list;
                Location location = (Location) ejwiVar.c();
                ekyb ekybVarC = ekyb.c(location.getLatitude(), location.getLongitude());
                int i3 = ekgb.d;
                ekfw ekfwVar = new ekfw();
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    Iterator it2 = ejxk.d(":").a().g(((dtnq) it.next()).c).iterator();
                    if (it2.hasNext()) {
                        String str = (String) it2.next();
                        if (ekxp.N(str).H()) {
                            ekfwVar.h(ekxp.N(str));
                        } else {
                            durt.c("%s: Invalid location slice id = %s", "WebrefLocalSlicingFilter", str);
                        }
                    }
                }
                ekgb ekgbVarG = ekfwVar.g();
                double d4 = ekybVarC.a;
                double d5 = ekybVarC.b;
                if (Math.abs(d4) > 1.5707963267948966d || Math.abs(d5) > 3.141592653589793d) {
                    ekgbVarN = ekoe.a;
                } else {
                    ekyj ekyjVarE = ekybVarC.e();
                    new elgi(elgh.a).a();
                    ekxn ekxnVarB = ekxn.b(ekyjVarE, new ekxi(0.015696098420815537d));
                    ArrayList arrayList = new ArrayList();
                    int i4 = ((ekoe) ekgbVarG).c;
                    int i5 = 0;
                    while (i5 < i4) {
                        ekxp ekxpVar = (ekxp) ekgbVarG.get(i5);
                        ekxo ekxoVar = new ekxo(ekxpVar);
                        int i6 = 4;
                        ekyj[] ekyjVarArr2 = new ekyj[4];
                        int i7 = 0;
                        while (true) {
                            if (i7 < i6) {
                                byte b = ekxoVar.a;
                                int i8 = (i7 & 3) >> 1;
                                if ((i8 ^ (i7 & 1)) == 0) {
                                    i = i4;
                                    d2 = ekxoVar.e;
                                } else {
                                    i = i4;
                                    d2 = ekxoVar.f;
                                }
                                if (i8 == 0) {
                                    ekyjVarArr = ekyjVarArr2;
                                    d3 = ekxoVar.g;
                                } else {
                                    ekyjVarArr = ekyjVarArr2;
                                    d3 = ekxoVar.h;
                                }
                                ekyj ekyjVarM = ekyj.m(ekzf.i(b, d2, d3));
                                ekyjVarArr[i7] = ekyjVarM;
                                if (new ekxj(ekxnVarB.a, ekyjVarM).compareTo(ekxnVarB.b) <= 0) {
                                    break;
                                }
                                i7++;
                                i4 = i;
                                ekyjVarArr2 = ekyjVarArr;
                                i6 = 4;
                            } else {
                                i = i4;
                                ekyj[] ekyjVarArr3 = ekyjVarArr2;
                                ekxj ekxjVar = ekxnVarB.b;
                                if (ekxjVar.compareTo(ekxj.b) < 0 && !ekxnVarB.c()) {
                                    ekyj ekyjVar = ekxnVarB.a;
                                    byte b2 = ekxoVar.a;
                                    ekxl ekxlVar = ekzf.a;
                                    ekxg ekxgVar = null;
                                    if (b2 >= 3 ? ekyjVar.b(b2 - 3) < 0.0d : ekyjVar.b(b2) > 0.0d) {
                                        ekxgVar = new ekxg();
                                        ekzf.o(b2, ekyjVar, ekxgVar);
                                    }
                                    if (ekxgVar == null) {
                                        z = true;
                                    } else {
                                        z = true;
                                        double d6 = ekxgVar.a;
                                        if (d6 >= ekxoVar.e - 2.220446049250313E-16d && d6 <= ekxoVar.f + 2.220446049250313E-16d) {
                                            double d7 = ekxgVar.b;
                                            if (d7 < ekxoVar.g - 2.220446049250313E-16d || d7 > ekxoVar.h + 2.220446049250313E-16d) {
                                            }
                                        }
                                    }
                                    ejwl.a(((ekxjVar.e() || ekxjVar.d()) ? z : false) ^ z);
                                    double d8 = ekxjVar.f;
                                    double d9 = d8 * (1.0d - (0.25d * d8));
                                    int i9 = 0;
                                    while (i9 < 4) {
                                        int i10 = i9 & 3;
                                        if (i10 == 0) {
                                            d = d9;
                                            ekyjVarL = ekzf.l(ekxoVar.a, ekxoVar.g);
                                        } else if (i10 == z) {
                                            d = d9;
                                            ekyjVarL = ekzf.k(ekxoVar.a, ekxoVar.f);
                                        } else if (i10 != 2) {
                                            d = d9;
                                            ekyjVarL = ekyj.l(ekzf.k(ekxoVar.a, ekxoVar.e));
                                        } else {
                                            d = d9;
                                            ekyjVarL = ekyj.l(ekzf.l(ekxoVar.a, ekxoVar.h));
                                        }
                                        double dA = ekyjVar.a(ekyjVarL);
                                        if (dA <= 0.0d) {
                                            if (dA * dA <= ekyjVarL.e() * d) {
                                                int i11 = i9 + 1;
                                                ekyj ekyjVarJ = ekyj.j(ekyjVarL, ekyjVar);
                                                if (ekyjVarJ.a(ekyjVarArr3[i9]) >= 0.0d || ekyjVarJ.a(ekyjVarArr3[i11 & 3]) <= 0.0d) {
                                                }
                                            }
                                        }
                                        i9++;
                                        d9 = d;
                                        z = true;
                                    }
                                }
                            }
                        }
                        i5++;
                        i4 = i;
                    }
                    ekgbVarN = ekgb.n(arrayList);
                }
                ekfw ekfwVar2 = new ekfw();
                int size = ekgbVarN.size();
                for (int i12 = 0; i12 < size; i12++) {
                    long j = ((ekxp) ekgbVarN.get(i12)).d;
                    if (j != ekxp.a.d) {
                        String strC = ejxq.c(ejuf.c(Long.toHexString(j)), 16);
                        ejvf ejvfVar = ekxp.c;
                        int length = strC.length();
                        while (true) {
                            length--;
                            if (length < 0) {
                                string = "";
                                break;
                            }
                            if (!ejvfVar.c(strC.charAt(length))) {
                                string = strC.subSequence(0, length + 1).toString();
                                break;
                            }
                        }
                    } else {
                        string = "X";
                    }
                    ekfwVar2.h(string);
                }
                return ekfwVar2.g();
            }
        };
        Executor executor = this.b;
        return eika.j(eika.j(r0, ejvrVar, executor), new ejvr() { // from class: duxz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                List list2 = (List) obj;
                int i = ekgb.d;
                ekfw ekfwVar = new ekfw();
                for (dtnq dtnqVar : list) {
                    Iterator it = ejxk.d(":").a().g(dtnqVar.c).iterator();
                    if (it.hasNext() && list2.contains(it.next())) {
                        ekfwVar.h(dtnqVar);
                    }
                }
                return ekfwVar.g();
            }
        }, executor);
    }
}
