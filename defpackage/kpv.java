package defpackage;

import android.util.Log;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class kpv implements ksk, kpq {
    private final ksa a;
    private Map b;
    private final Map c;
    private final Map d;
    private final kpy e;
    private final int[] f;
    private final int[] g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public kpv(kio kioVar) {
        ksa ksaVar = new ksa(null);
        ksaVar.af(this);
        this.a = ksaVar;
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.e = new kpy(kioVar);
        this.f = new int[2];
        this.g = new int[2];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long e(krz krzVar, long j) {
        boolean z = krzVar instanceof ksg;
        Object obj = krzVar.aq;
        String str = krzVar.v;
        int i = 0;
        if (!z) {
            if (!(obj instanceof ixk)) {
                Log.w("CCL", "Nothing to measure for widget: ".concat(String.valueOf(str)));
                return ctg.c(0, 0);
            }
            iyl iylVarE = ((ixk) obj).e(j);
            this.b.put(obj, iylVarE);
            return ctg.c(iylVarE.a, iylVarE.b);
        }
        int i2 = kil.k(j) ? 1073741824 : kil.i(j) ? Integer.MIN_VALUE : 0;
        if (kil.j(j)) {
            i = 1073741824;
        } else if (kil.h(j)) {
            i = Integer.MIN_VALUE;
        }
        ksg ksgVar = (ksg) krzVar;
        ksgVar.b(i2, kil.b(j), i, kil.a(j));
        return ctg.c(ksgVar.aU, ksgVar.aV);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void f(int i, int i2, int i3, int i4, boolean z, boolean z2, int i5, int[] iArr) {
        if (i == 0) {
            throw null;
        }
        int i6 = i - 1;
        if (i6 == 0) {
            iArr[0] = i2;
            iArr[1] = i2;
            return;
        }
        if (i6 == 1) {
            iArr[0] = 0;
            iArr[1] = i5;
        } else {
            if (i6 != 2) {
                iArr[0] = i5;
                iArr[1] = i5;
                return;
            }
            boolean z3 = z2 || (i4 == 1 ? i3 != 1 || z : i4 == 2);
            iArr[0] = true != z3 ? 0 : i2;
            if (true != z3) {
                i2 = i5;
            }
            iArr[1] = i2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0199  */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    @Override // defpackage.ksk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(krz krzVar, ksj ksjVar) {
        char c;
        boolean z;
        int iEi;
        ?? r17;
        Object obj;
        Map map = this.c;
        String str = krzVar.v;
        Integer[] numArr = (Integer[]) map.get(str);
        int i = ksjVar.i;
        int i2 = ksjVar.a;
        int i3 = krzVar.C;
        int i4 = ksjVar.h;
        boolean z2 = (numArr != null ? numArr[1].intValue() : 0) == krzVar.h();
        boolean zE = krzVar.e();
        kpy kpyVar = this.e;
        int iB = kil.b(kpyVar.b);
        int[] iArr = this.f;
        f(i, i2, i3, i4, z2, zE, iB, iArr);
        int i5 = ksjVar.j;
        int i6 = ksjVar.b;
        int i7 = krzVar.D;
        int i8 = ksjVar.h;
        boolean z3 = (numArr != null ? numArr[0].intValue() : 0) == krzVar.j();
        boolean zF = krzVar.f();
        int iA = kil.a(kpyVar.b);
        int[] iArr2 = this.g;
        f(i5, i6, i7, i8, z3, zF, iA, iArr2);
        long jD = kim.d(iArr[0], iArr[1], iArr2[0], iArr2[1]);
        int i9 = ksjVar.h;
        if (i9 != 1 && i9 != 2 && ksjVar.i == 3 && krzVar.C == 0 && ksjVar.j == 3 && krzVar.D == 0) {
            c = 2;
        } else {
            long jE = e(krzVar, jD);
            krzVar.r = false;
            Integer numValueOf = Integer.valueOf(ctg.a(jE));
            Integer numValueOf2 = Integer.valueOf(krzVar.F);
            if (numValueOf2.intValue() <= 0) {
                numValueOf2 = null;
            }
            Integer numValueOf3 = Integer.valueOf(krzVar.G);
            if (numValueOf3.intValue() <= 0) {
                numValueOf3 = null;
            }
            int iIntValue = ((Number) fddu.p(numValueOf, numValueOf2, numValueOf3)).intValue();
            Integer numValueOf4 = Integer.valueOf(ctg.b(jE));
            Integer numValueOf5 = Integer.valueOf(krzVar.I);
            if (numValueOf5.intValue() <= 0) {
                numValueOf5 = null;
            }
            c = 2;
            Integer numValueOf6 = Integer.valueOf(krzVar.J);
            int iIntValue2 = ((Number) fddu.p(numValueOf4, numValueOf5, numValueOf6.intValue() > 0 ? numValueOf6 : null)).intValue();
            if (iIntValue != ctg.a(jE)) {
                jD = kim.d(iIntValue, iIntValue, kil.c(jD), kil.a(jD));
                z = true;
            } else {
                z = false;
            }
            if (iIntValue2 != ctg.b(jE)) {
                jD = kim.d(kil.d(jD), kil.b(jD), iIntValue2, iIntValue2);
                z = true;
            }
            if (z) {
                e(krzVar, jD);
                krzVar.r = false;
            }
        }
        iyl iylVar = (iyl) this.b.get(krzVar.aq);
        ksjVar.c = iylVar != null ? iylVar.a : krzVar.j();
        ksjVar.d = iylVar != null ? iylVar.b : krzVar.h();
        if (iylVar == null) {
            iEi = Integer.MIN_VALUE;
        } else {
            if (kpyVar.k) {
                ArrayList arrayList = kpyVar.j;
                arrayList.clear();
                ArrayList arrayList2 = kpyVar.i;
                int size = arrayList2.size();
                for (int i10 = 0; i10 < size; i10++) {
                    krz krzVarB = ((krg) kpyVar.e.get(arrayList2.get(i10))).b();
                    if (krzVarB != null) {
                        arrayList.add(krzVarB);
                    }
                }
                kpyVar.k = false;
            }
            if (kpyVar.j.contains(krzVar)) {
                iEi = iylVar.ei(iuc.a);
            }
        }
        ksjVar.f = iEi != Integer.MIN_VALUE;
        ksjVar.e = iEi;
        Object obj2 = map.get(str);
        if (obj2 == null) {
            Integer[] numArr2 = new Integer[3];
            r17 = 0;
            numArr2[0] = 0;
            numArr2[1] = 0;
            numArr2[c] = Integer.MIN_VALUE;
            map.put(str, numArr2);
            obj = numArr2;
        } else {
            r17 = 0;
            obj = obj2;
        }
        Integer[] numArr3 = (Integer[]) obj;
        numArr3[r17] = Integer.valueOf(ksjVar.c);
        numArr3[1] = Integer.valueOf(ksjVar.d);
        numArr3[c] = Integer.valueOf(ksjVar.e);
        ksjVar.g = (ksjVar.c == ksjVar.a && ksjVar.d == ksjVar.b) ? r17 : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(iyk iykVar, List list, Map map) {
        iyl iylVar;
        iyk iykVar2;
        this.b = map;
        Map map2 = this.d;
        int i = 0;
        if (map2.isEmpty()) {
            ArrayList arrayList = this.a.aL;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                krz krzVar = (krz) arrayList.get(i2);
                Object obj = krzVar.aq;
                if (obj instanceof ixk) {
                    krk krkVar = krzVar.u;
                    krz krzVar2 = krkVar.a;
                    if (krzVar2 != null) {
                        krkVar.b = krzVar2.k();
                        krkVar.c = krkVar.a.l();
                        krkVar.d = krkVar.a.i();
                        krkVar.e = krkVar.a.g();
                        krkVar.a(krkVar.a.u);
                    }
                    map2.put(kpw.a((ixk) obj), new krk(krkVar));
                }
            }
        }
        int size2 = list.size();
        while (i < size2) {
            ixk ixkVar = (ixk) list.get(i);
            final krk krkVar2 = (krk) map2.get(kpw.a(ixkVar));
            if (krkVar2 == null || (iylVar = (iyl) this.b.get(ixkVar)) == null || krkVar2.q == 8) {
                iykVar2 = iykVar;
            } else if (Float.isNaN(krkVar2.h) && Float.isNaN(krkVar2.i) && Float.isNaN(krkVar2.j) && Float.isNaN(krkVar2.k) && Float.isNaN(krkVar2.l) && Float.isNaN(krkVar2.m) && Float.isNaN(krkVar2.n) && Float.isNaN(krkVar2.o) && Float.isNaN(krkVar2.p)) {
                iykVar.t(iylVar, kjc.a(krkVar2.b - kjb.a(0L), krkVar2.c - kjb.b(0L)), 0.0f);
                iykVar2 = iykVar;
            } else {
                iykVar2 = iykVar;
                iykVar2.u(iylVar, krkVar2.b - kjb.a(0L), krkVar2.c - kjb.b(0L), Float.isNaN(krkVar2.m) ? 0.0f : krkVar2.m, new fdap() { // from class: kpb
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        krk krkVar3 = krkVar2;
                        ikl iklVar = (ikl) obj2;
                        if (!Float.isNaN(krkVar3.f) || !Float.isNaN(krkVar3.g)) {
                            iklVar.C(ila.a(Float.isNaN(krkVar3.f) ? 0.5f : krkVar3.f, Float.isNaN(krkVar3.g) ? 0.5f : krkVar3.g));
                        }
                        if (!Float.isNaN(krkVar3.h)) {
                            iklVar.u(krkVar3.h);
                        }
                        if (!Float.isNaN(krkVar3.i)) {
                            iklVar.v(krkVar3.i);
                        }
                        if (!Float.isNaN(krkVar3.j)) {
                            iklVar.w(krkVar3.j);
                        }
                        if (!Float.isNaN(krkVar3.k)) {
                            iklVar.D(krkVar3.k);
                        }
                        if (!Float.isNaN(krkVar3.l)) {
                            iklVar.E(krkVar3.l);
                        }
                        if (!Float.isNaN(krkVar3.m)) {
                            iklVar.z(krkVar3.m);
                        }
                        if (!Float.isNaN(krkVar3.n) || !Float.isNaN(krkVar3.o)) {
                            iklVar.x(Float.isNaN(krkVar3.n) ? 1.0f : krkVar3.n);
                            iklVar.y(Float.isNaN(krkVar3.o) ? 1.0f : krkVar3.o);
                        }
                        if (!Float.isNaN(krkVar3.p)) {
                            iklVar.a(krkVar3.p);
                        }
                        return fctx.a;
                    }
                });
            }
            i++;
            iykVar = iykVar2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:102:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00da A[LOOP:1: B:34:0x00d4->B:36:0x00da, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x022a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long d(long j, kji kjiVar, final kpo kpoVar, final List list, Map map) throws Throwable {
        kre kreVar;
        kre kreVar2;
        Iterator it;
        Iterator it2;
        Iterator it3;
        Iterator it4;
        krf krfVar;
        kse kseVarX;
        kse kseVarX2;
        this.b = map;
        if (list.isEmpty()) {
            return kjh.a(kil.d(j), kil.c(j));
        }
        final kpy kpyVar = this.e;
        if (kil.k(j)) {
            kreVar = kre.a(kil.b(j));
        } else {
            kreVar = new kre(kre.b);
            kreVar.e(kil.d(j));
        }
        kqx kqxVar = kpyVar.h;
        kqxVar.ad = kreVar;
        if (kil.j(j)) {
            kreVar2 = kre.a(kil.a(j));
        } else {
            kreVar2 = new kre(kre.b);
            kreVar2.e(kil.c(j));
        }
        kqxVar.ae = kreVar2;
        kqx kqxVar2 = kpyVar.h;
        kre kreVar3 = kqxVar2.ad;
        ksa ksaVar = this.a;
        kreVar3.d(ksaVar, 0);
        kqxVar2.ae.d(ksaVar, 1);
        kpyVar.b = j;
        kpyVar.d = !(kjiVar == kji.b);
        this.b.clear();
        this.c.clear();
        this.d.clear();
        if (!kpoVar.d) {
            int size = list.size();
            List list2 = kpoVar.f;
            if (size != list2.size()) {
                HashMap map2 = kpyVar.e;
                it = map2.keySet().iterator();
                while (it.hasNext()) {
                    ((krg) map2.get(it.next())).b().u();
                }
                map2.clear();
                map2.put(krj.c, kqxVar);
                HashMap map3 = kpyVar.f;
                map3.clear();
                kpyVar.g.clear();
                kpyVar.i.clear();
                kpyVar.k = true;
                kpoVar.f.clear();
                kpoVar.c.c(fctx.a, kpoVar.e, new fdae() { // from class: kpm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                    /* JADX WARN: Removed duplicated region for block: B:124:0x0210  */
                    /* JADX WARN: Removed duplicated region for block: B:132:0x0237  */
                    /* JADX WARN: Removed duplicated region for block: B:144:0x025e  */
                    /* JADX WARN: Removed duplicated region for block: B:146:0x0261  */
                    /* JADX WARN: Removed duplicated region for block: B:150:0x026e  */
                    /* JADX WARN: Removed duplicated region for block: B:208:0x03f6  */
                    /* JADX WARN: Removed duplicated region for block: B:250:0x04a0  */
                    /* JADX WARN: Removed duplicated region for block: B:275:0x04da A[PHI: r15
                      0x04da: PHI (r15v11 int) = (r15v10 int), (r15v12 int) binds: [B:273:0x04d7, B:270:0x04cf] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Removed duplicated region for block: B:322:0x059b  */
                    /* JADX WARN: Removed duplicated region for block: B:335:0x05bf  */
                    /* JADX WARN: Removed duplicated region for block: B:37:0x00d7  */
                    /* JADX WARN: Removed duplicated region for block: B:86:0x0183  */
                    @Override // defpackage.fdae
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object invoke() throws kqu {
                        int i;
                        kqt kqtVar;
                        ArrayList arrayList;
                        int i2;
                        int i3;
                        char c;
                        String strN;
                        char c2;
                        boolean z;
                        char c3;
                        int i4;
                        int i5;
                        kqn kqnVarE;
                        String str;
                        ArrayList arrayList2;
                        krm krmVar;
                        float fA;
                        float fA2;
                        float fA3;
                        float fA4;
                        float fA5;
                        String strV;
                        char c4;
                        kpm kpmVar = this;
                        List list3 = list;
                        int size2 = list3.size();
                        int i6 = 0;
                        int i7 = 0;
                        while (true) {
                            kpo kpoVar2 = kpoVar;
                            if (i7 >= size2) {
                                kqt kqtVar2 = kpoVar2.a.a;
                                krb krbVar = new krb();
                                ArrayList arrayListP = kqtVar2.p();
                                int size3 = arrayListP.size();
                                int i8 = 0;
                                while (i8 < size3) {
                                    kpy kpyVar2 = kpyVar;
                                    String str2 = (String) arrayListP.get(i8);
                                    kqp kqpVarI = kqtVar2.i(str2);
                                    int iHashCode = str2.hashCode();
                                    if (iHashCode != -1824489883) {
                                        if (iHashCode != 1875016085) {
                                            i = (iHashCode == 1921490263 && str2.equals("Variables")) ? i6 : -1;
                                        } else if (str2.equals("Generate")) {
                                            i = 2;
                                        }
                                    } else if (str2.equals("Helpers")) {
                                        i = 1;
                                    }
                                    if (i == 0) {
                                        kqtVar = kqtVar2;
                                        int i9 = i6;
                                        if (kqpVarI instanceof kqt) {
                                            kqt kqtVar3 = (kqt) kqpVarI;
                                            ArrayList arrayListP2 = kqtVar3.p();
                                            int size4 = arrayListP2.size();
                                            int i10 = i9;
                                            while (i10 < size4) {
                                                String str3 = (String) arrayListP2.get(i10);
                                                kqp kqpVarI2 = kqtVar3.i(str3);
                                                if (kqpVarI2 instanceof kqr) {
                                                    krbVar.b(str3, kqpVarI2.u());
                                                } else {
                                                    if (kqpVarI2 instanceof kqt) {
                                                        kqt kqtVar4 = (kqt) kqpVarI2;
                                                        if (kqtVar4.s("from") && kqtVar4.s("to")) {
                                                            float fA6 = krbVar.a(kqtVar4.i("from"));
                                                            float fA7 = krbVar.a(kqtVar4.i("to"));
                                                            String strO = kqtVar4.o("prefix");
                                                            String strO2 = kqtVar4.o("postfix");
                                                            HashMap map4 = krbVar.b;
                                                            if (map4.containsKey(str3)) {
                                                                arrayList = arrayListP2;
                                                                if (!(map4.get(str3) instanceof krc)) {
                                                                }
                                                            } else {
                                                                arrayList = arrayListP2;
                                                            }
                                                            kqy kqyVar = new kqy(fA6, fA7, strO, strO2);
                                                            map4.put(str3, kqyVar);
                                                            HashMap map5 = krbVar.c;
                                                            ArrayList arrayList3 = new ArrayList();
                                                            float f = kqyVar.e;
                                                            float f2 = kqyVar.f;
                                                            int i11 = (int) f;
                                                            i2 = size4;
                                                            int i12 = i11;
                                                            while (i11 <= ((int) f2)) {
                                                                arrayList3.add(kqyVar.b + i12 + kqyVar.c);
                                                                i12++;
                                                                i11++;
                                                                i10 = i10;
                                                            }
                                                            i3 = i10;
                                                            map5.put(str3, arrayList3);
                                                        } else {
                                                            arrayList = arrayListP2;
                                                            i2 = size4;
                                                            i3 = i10;
                                                            if (kqtVar4.s("from") && kqtVar4.s("step")) {
                                                                float fA8 = krbVar.a(kqtVar4.i("from"));
                                                                float fA9 = krbVar.a(kqtVar4.i("step"));
                                                                HashMap map6 = krbVar.b;
                                                                if (!map6.containsKey(str3) || !(map6.get(str3) instanceof krc)) {
                                                                    map6.put(str3, new kra(fA8, fA9));
                                                                }
                                                            } else if (kqtVar4.s("ids")) {
                                                                kqp kqpVarI3 = kqtVar4.i("ids");
                                                                if (!(kqpVarI3 instanceof kqn)) {
                                                                    throw new kqu("no array found for key <ids>, found [" + kqpVarI3.w() + "] : " + kqpVarI3, kqtVar4);
                                                                }
                                                                kqn kqnVar = (kqn) kqpVarI3;
                                                                ArrayList arrayList4 = new ArrayList();
                                                                for (int i13 = 0; i13 < kqnVar.d(); i13++) {
                                                                    arrayList4.add(kqnVar.m(i13));
                                                                }
                                                                krbVar.c(str3, arrayList4);
                                                            } else if (kqtVar4.s("tag")) {
                                                                String strN2 = kqtVar4.n("tag");
                                                                HashMap map7 = kpyVar2.g;
                                                                krbVar.c(str3, map7.containsKey(strN2) ? (ArrayList) map7.get(strN2) : null);
                                                            }
                                                        }
                                                        i10 = i3 + 1;
                                                        arrayListP2 = arrayList;
                                                        size4 = i2;
                                                    }
                                                    i2 = size4;
                                                    i3 = i10;
                                                    i10 = i3 + 1;
                                                    arrayListP2 = arrayList;
                                                    size4 = i2;
                                                }
                                                arrayList = arrayListP2;
                                                i2 = size4;
                                                i3 = i10;
                                                i10 = i3 + 1;
                                                arrayListP2 = arrayList;
                                                size4 = i2;
                                            }
                                        } else {
                                            continue;
                                        }
                                    } else if (i == 1) {
                                        kqtVar = kqtVar2;
                                        if (kqpVarI instanceof kqn) {
                                            kqn kqnVar2 = (kqn) kqpVarI;
                                            for (int i14 = 0; i14 < kqnVar2.d(); i14++) {
                                                kqp kqpVarH = kqnVar2.h(i14);
                                                if (kqpVarH instanceof kqn) {
                                                    kqn kqnVar3 = (kqn) kqpVarH;
                                                    if (kqnVar3.d() > 1) {
                                                        String strM = kqnVar3.m(0);
                                                        switch (strM.hashCode()) {
                                                            case -1785507558:
                                                                if (strM.equals("vGuideline")) {
                                                                    c = 3;
                                                                    break;
                                                                } else {
                                                                    c = 65535;
                                                                    break;
                                                                }
                                                            case -1252464839:
                                                                if (strM.equals("hChain")) {
                                                                    c = 0;
                                                                    break;
                                                                }
                                                                break;
                                                            case -851656725:
                                                                if (strM.equals("vChain")) {
                                                                    c = 1;
                                                                    break;
                                                                }
                                                                break;
                                                            case 965681512:
                                                                if (strM.equals("hGuideline")) {
                                                                    c = 2;
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                        if (c == 0) {
                                                            krd.d(0, kpyVar2, krbVar, kqnVar3);
                                                        } else if (c == 1) {
                                                            krd.d(1, kpyVar2, krbVar, kqnVar3);
                                                        } else if (c == 2) {
                                                            krd.h(0, kpyVar2, kqnVar3);
                                                        } else if (c == 3) {
                                                            krd.h(1, kpyVar2, kqnVar3);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else if (i == 2) {
                                        kqtVar = kqtVar2;
                                        if (kqpVarI instanceof kqt) {
                                            kqt kqtVar5 = (kqt) kqpVarI;
                                            ArrayList arrayListP3 = kqtVar5.p();
                                            int size5 = arrayListP3.size();
                                            for (int i15 = 0; i15 < size5; i15++) {
                                                String str4 = (String) arrayListP3.get(i15);
                                                kqp kqpVarI4 = kqtVar5.i(str4);
                                                HashMap map8 = krbVar.c;
                                                ArrayList arrayList5 = map8.containsKey(str4) ? (ArrayList) map8.get(str4) : null;
                                                if (arrayList5 != null && (kqpVarI4 instanceof kqt)) {
                                                    int size6 = arrayList5.size();
                                                    for (int i16 = 0; i16 < size6; i16++) {
                                                        krd.j(kpyVar2, krbVar, (String) arrayList5.get(i16), (kqt) kqpVarI4);
                                                    }
                                                }
                                            }
                                        }
                                    } else if (kqpVarI instanceof kqt) {
                                        kqt kqtVar6 = (kqt) kqpVarI;
                                        ArrayList arrayListP4 = kqtVar6.p();
                                        int size7 = arrayListP4.size();
                                        int i17 = 0;
                                        while (true) {
                                            if (i17 < size7) {
                                                ArrayList arrayList6 = arrayListP4;
                                                String str5 = (String) arrayListP4.get(i17);
                                                kqtVar = kqtVar2;
                                                i17++;
                                                if (str5.equals(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE)) {
                                                    strN = kqtVar6.n(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE);
                                                } else {
                                                    kqtVar2 = kqtVar;
                                                    arrayListP4 = arrayList6;
                                                }
                                            } else {
                                                kqtVar = kqtVar2;
                                                strN = null;
                                            }
                                        }
                                        if (strN != null) {
                                            switch (strN) {
                                                case "hGuideline":
                                                    krd.i(0, kpyVar2, str2, kqtVar6);
                                                    break;
                                                case "vGuideline":
                                                    krd.i(1, kpyVar2, str2, kqtVar6);
                                                    break;
                                                case "barrier":
                                                    boolean zF = kpyVar2.f();
                                                    kqx kqxVarB = kpyVar2.b(str2);
                                                    krn krnVar = kqxVarB.c;
                                                    if (krnVar == null || !(krnVar instanceof krl)) {
                                                        krl krlVar = new krl(kpyVar2);
                                                        krlVar.ao = 4;
                                                        kqxVarB.g(krlVar);
                                                    }
                                                    krl krlVar2 = (krl) kqxVarB.c;
                                                    ArrayList arrayListP5 = kqtVar6.p();
                                                    int size8 = arrayListP5.size();
                                                    int i18 = 0;
                                                    while (i18 < size8) {
                                                        String str6 = (String) arrayListP5.get(i18);
                                                        int iHashCode2 = str6.hashCode();
                                                        if (iHashCode2 != -1081309778) {
                                                            if (iHashCode2 != -962590849) {
                                                                c2 = (iHashCode2 == -567445985 && str6.equals("contains")) ? (char) 2 : (char) 65535;
                                                            } else if (str6.equals("direction")) {
                                                                c2 = 0;
                                                            }
                                                        } else if (str6.equals("margin")) {
                                                            c2 = 1;
                                                        }
                                                        if (c2 != 0) {
                                                            int i19 = 1;
                                                            if (c2 != 1) {
                                                                if (c2 == 2 && (kqnVarE = kqtVar6.e(str6)) != null) {
                                                                    int i20 = 0;
                                                                    while (i20 < kqnVarE.d()) {
                                                                        boolean z2 = zF;
                                                                        Object[] objArr = new Object[i19];
                                                                        objArr[0] = kpyVar2.b(kqnVarE.h(i20).v());
                                                                        krlVar2.z(objArr);
                                                                        i20++;
                                                                        zF = z2;
                                                                        i19 = 1;
                                                                    }
                                                                }
                                                                z = zF;
                                                            } else {
                                                                z = zF;
                                                                kqp kqpVarK = kqtVar6.k(str6);
                                                                float fT = kqpVarK instanceof kqr ? kqpVarK.t() : Float.NaN;
                                                                if (!Float.isNaN(fT)) {
                                                                    krlVar2.w(Float.valueOf(krd.a(kpyVar2, fT)));
                                                                }
                                                            }
                                                        } else {
                                                            z = zF;
                                                            String strN3 = kqtVar6.n(str6);
                                                            switch (strN3.hashCode()) {
                                                                case -1383228885:
                                                                    if (strN3.equals("bottom")) {
                                                                        c3 = 5;
                                                                        break;
                                                                    } else {
                                                                        c3 = 65535;
                                                                        break;
                                                                    }
                                                                case 100571:
                                                                    if (strN3.equals(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_END_TIME)) {
                                                                        c3 = 1;
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 115029:
                                                                    if (strN3.equals("top")) {
                                                                        c3 = 4;
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 3317767:
                                                                    if (strN3.equals("left")) {
                                                                        c3 = 2;
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 108511772:
                                                                    if (strN3.equals("right")) {
                                                                        c3 = 3;
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 109757538:
                                                                    if (strN3.equals(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME)) {
                                                                        c3 = 0;
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                            if (c3 != 0) {
                                                                i4 = 1;
                                                                if (c3 == 1) {
                                                                    i5 = 2;
                                                                    if (!z) {
                                                                        krlVar2.ao = i5;
                                                                    }
                                                                } else if (c3 == 2) {
                                                                    i4 = 1;
                                                                } else if (c3 == 3) {
                                                                    krlVar2.ao = 2;
                                                                } else if (c3 == 4) {
                                                                    krlVar2.ao = 5;
                                                                } else if (c3 == 5) {
                                                                    krlVar2.ao = 6;
                                                                }
                                                                krlVar2.ao = i4;
                                                            } else {
                                                                i4 = 1;
                                                                i5 = 2;
                                                                if (!z) {
                                                                    krlVar2.ao = i4;
                                                                }
                                                            }
                                                        }
                                                        i18++;
                                                        zF = z;
                                                    }
                                                    break;
                                                case "vChain":
                                                case "hChain":
                                                    krm krmVarC = strN.charAt(0) == 'h' ? kpyVar2.c() : kpyVar2.d();
                                                    krmVarC.a = str2;
                                                    ArrayList arrayListP6 = kqtVar6.p();
                                                    int size9 = arrayListP6.size();
                                                    int i21 = 0;
                                                    while (i21 < size9) {
                                                        str = (String) arrayListP6.get(i21);
                                                        switch (str) {
                                                            case "contains":
                                                                kqp kqpVarI5 = kqtVar6.i(str);
                                                                if (kqpVarI5 instanceof kqn) {
                                                                    kqn kqnVar4 = (kqn) kqpVarI5;
                                                                    if (kqnVar4.d() > 0) {
                                                                        int i22 = 0;
                                                                        while (i22 < kqnVar4.d()) {
                                                                            kqp kqpVarH2 = kqnVar4.h(i22);
                                                                            if (kqpVarH2 instanceof kqn) {
                                                                                kqn kqnVar5 = (kqn) kqpVarH2;
                                                                                if (kqnVar5.d() > 0) {
                                                                                    String strV2 = kqnVar5.h(0).v();
                                                                                    int iD = kqnVar5.d();
                                                                                    krm krmVar2 = krmVarC;
                                                                                    if (iD != 2) {
                                                                                        if (iD == 3) {
                                                                                            arrayList2 = arrayListP6;
                                                                                            float fA10 = kqnVar5.a(1);
                                                                                            fA5 = krd.a(kpyVar2, kqnVar5.a(2));
                                                                                            fA4 = fA5;
                                                                                            fA = fA10;
                                                                                        } else if (iD == 4) {
                                                                                            arrayList2 = arrayListP6;
                                                                                            float fA11 = kqnVar5.a(1);
                                                                                            fA5 = krd.a(kpyVar2, kqnVar5.a(2));
                                                                                            fA4 = krd.a(kpyVar2, kqnVar5.a(3));
                                                                                            fA = fA11;
                                                                                        } else if (iD != 6) {
                                                                                            arrayList2 = arrayListP6;
                                                                                            fA = Float.NaN;
                                                                                        } else {
                                                                                            float fA12 = kqnVar5.a(1);
                                                                                            arrayList2 = arrayListP6;
                                                                                            float fA13 = krd.a(kpyVar2, kqnVar5.a(2));
                                                                                            float fA14 = krd.a(kpyVar2, kqnVar5.a(3));
                                                                                            fA3 = krd.a(kpyVar2, kqnVar5.a(4));
                                                                                            fA2 = krd.a(kpyVar2, kqnVar5.a(5));
                                                                                            fA = fA12;
                                                                                            fA4 = fA14;
                                                                                            fA5 = fA13;
                                                                                            krmVar2.F(strV2, fA, fA5, fA4, fA3, fA2);
                                                                                            krmVar = krmVar2;
                                                                                        }
                                                                                        fA3 = Float.NaN;
                                                                                        fA2 = Float.NaN;
                                                                                        krmVar2.F(strV2, fA, fA5, fA4, fA3, fA2);
                                                                                        krmVar = krmVar2;
                                                                                    } else {
                                                                                        arrayList2 = arrayListP6;
                                                                                        fA = kqnVar5.a(1);
                                                                                    }
                                                                                    fA5 = Float.NaN;
                                                                                    fA4 = Float.NaN;
                                                                                    fA3 = Float.NaN;
                                                                                    fA2 = Float.NaN;
                                                                                    krmVar2.F(strV2, fA, fA5, fA4, fA3, fA2);
                                                                                    krmVar = krmVar2;
                                                                                } else {
                                                                                    arrayList2 = arrayListP6;
                                                                                    krmVar = krmVarC;
                                                                                }
                                                                            } else {
                                                                                arrayList2 = arrayListP6;
                                                                                krmVar = krmVarC;
                                                                                krmVar.z(kqpVarH2.v());
                                                                            }
                                                                            i22++;
                                                                            krmVarC = krmVar;
                                                                            arrayListP6 = arrayList2;
                                                                        }
                                                                        i21++;
                                                                        krmVarC = krmVarC;
                                                                        arrayListP6 = arrayListP6;
                                                                    }
                                                                }
                                                                System.err.println(str2 + " contains should be an array \"" + kqpVarI5.v() + "\"");
                                                                break;
                                                            case "start":
                                                            case "end":
                                                            case "top":
                                                            case "bottom":
                                                            case "left":
                                                            case "right":
                                                                krd.e(kpyVar2, krbVar, kqtVar6, krmVarC, str);
                                                                i21++;
                                                                krmVarC = krmVarC;
                                                                arrayListP6 = arrayListP6;
                                                            case "style":
                                                                kqp kqpVarI6 = kqtVar6.i(str);
                                                                if (kqpVarI6 instanceof kqn) {
                                                                    kqn kqnVar6 = (kqn) kqpVarI6;
                                                                    if (kqnVar6.d() > 1) {
                                                                        strV = kqnVar6.m(0);
                                                                        krmVarC.ao = kqnVar6.a(1);
                                                                    } else {
                                                                        strV = kqpVarI6.v();
                                                                    }
                                                                    int iHashCode3 = strV.hashCode();
                                                                    if (iHashCode3 != -995865480) {
                                                                        c4 = (iHashCode3 == 1311368264 && strV.equals("spread_inside")) ? (char) 1 : (char) 65535;
                                                                        if (c4 != 0) {
                                                                            krmVarC.as = krh.PACKED;
                                                                        } else if (c4 != 1) {
                                                                            krmVarC.as = krh.SPREAD;
                                                                        } else {
                                                                            krmVarC.as = krh.SPREAD_INSIDE;
                                                                        }
                                                                    } else {
                                                                        if (strV.equals("packed")) {
                                                                            c4 = 0;
                                                                        }
                                                                        if (c4 != 0) {
                                                                        }
                                                                    }
                                                                }
                                                                i21++;
                                                                krmVarC = krmVarC;
                                                                arrayListP6 = arrayListP6;
                                                                break;
                                                            default:
                                                                i21++;
                                                                krmVarC = krmVarC;
                                                                arrayListP6 = arrayListP6;
                                                        }
                                                    }
                                                    break;
                                                case "vFlow":
                                                case "hFlow":
                                                    krd.f(strN, kpyVar2, str2, krbVar, kqtVar6);
                                                    break;
                                                case "grid":
                                                case "row":
                                                case "column":
                                                    krd.g(strN, kpyVar2, str2, krbVar, kqtVar6);
                                                    break;
                                            }
                                        } else {
                                            krd.j(kpyVar2, krbVar, str2, kqtVar6);
                                        }
                                    } else {
                                        kqtVar = kqtVar2;
                                        if (kqpVarI instanceof kqr) {
                                            krbVar.b(str2, kqpVarI.u());
                                        }
                                    }
                                    i8++;
                                    kpmVar = this;
                                    kqtVar2 = kqtVar;
                                    i6 = 0;
                                }
                                return fctx.a;
                            }
                            Object objF = ((ixk) list3.get(i7)).f();
                            kpe kpeVar = objF instanceof kpe ? (kpe) objF : null;
                            if (kpeVar != null) {
                                kph kphVar = kpoVar2.a;
                                String string = kpeVar.a.a.toString();
                                kqt kqtVar7 = kphVar.a;
                                if (kqtVar7.l(string) == null) {
                                    kqtVar7.r(string, new kqt(new char[0]));
                                }
                                kqp kqpVarI7 = kqtVar7.i(string);
                                if (!(kqpVarI7 instanceof kqt)) {
                                    throw new kqu("no object found for key <" + string + ">, found [" + kqpVarI7.w() + "] : " + kqpVarI7, kqtVar7);
                                }
                                kpeVar.b.invoke(new kov((kqt) kqpVarI7));
                            }
                            kpoVar2.f.add(kpeVar);
                            i7++;
                        }
                    }
                });
                kpoVar.d = false;
                kpd.a(kpyVar, list);
                ksaVar.ao();
                kqxVar.ad.d(ksaVar, 0);
                kqxVar.ae.d(ksaVar, 1);
                for (Object obj : map3.keySet()) {
                    kse kseVarX3 = ((krf) map3.get(obj)).x();
                    if (kseVarX3 != null) {
                        krg krgVarB = (krg) map2.get(obj);
                        if (krgVarB == null) {
                            krgVarB = kpyVar.b(obj);
                        }
                        krgVarB.f(kseVarX3);
                    }
                }
                for (Object obj2 : map2.keySet()) {
                    krg krgVar = (krg) map2.get(obj2);
                    if (krgVar != kqxVar && (krgVar.a() instanceof krf) && (kseVarX2 = ((krf) krgVar.a()).x()) != null) {
                        krg krgVarB2 = (krg) map2.get(obj2);
                        if (krgVarB2 == null) {
                            krgVarB2 = kpyVar.b(obj2);
                        }
                        krgVarB2.f(kseVarX2);
                    }
                }
                it2 = map2.keySet().iterator();
                while (it2.hasNext()) {
                    krg krgVar2 = (krg) map2.get(it2.next());
                    if (krgVar2 != kqxVar) {
                        krz krzVarB = krgVar2.b();
                        krzVarB.as = krgVar2.d().toString();
                        krzVarB.ae = null;
                        if (krgVar2.a() instanceof krq) {
                            krgVar2.e();
                        }
                        ksaVar.am(krzVarB);
                    } else {
                        krgVar2.f(ksaVar);
                    }
                }
                it3 = map3.keySet().iterator();
                while (it3.hasNext()) {
                    krf krfVar2 = (krf) map3.get(it3.next());
                    if (krfVar2.x() != null) {
                        ArrayList arrayList = krfVar2.am;
                        int size2 = arrayList.size();
                        for (int i = 0; i < size2; i++) {
                            krfVar2.x().af(((krg) map2.get(arrayList.get(i))).b());
                        }
                        krfVar2.e();
                    } else {
                        krfVar2.e();
                    }
                }
                it4 = map2.keySet().iterator();
                while (it4.hasNext()) {
                    krg krgVar3 = (krg) map2.get(it4.next());
                    if (krgVar3 != kqxVar && (krgVar3.a() instanceof krf) && (kseVarX = (krfVar = (krf) krgVar3.a()).x()) != null) {
                        ArrayList arrayList2 = krfVar.am;
                        int size3 = arrayList2.size();
                        for (int i2 = 0; i2 < size3; i2++) {
                            Object obj3 = arrayList2.get(i2);
                            krg krgVar4 = (krg) map2.get(obj3);
                            if (krgVar4 != null) {
                                kseVarX.af(krgVar4.b());
                            } else if (obj3 instanceof krg) {
                                kseVarX.af(((krg) obj3).b());
                            } else {
                                PrintStream printStream = System.out;
                                Objects.toString(obj3);
                                printStream.println("couldn't find reference for ".concat(String.valueOf(obj3)));
                            }
                        }
                        krgVar3.e();
                    }
                }
                for (Object obj4 : map2.keySet()) {
                    krg krgVar5 = (krg) map2.get(obj4);
                    krgVar5.e();
                    krz krzVarB2 = krgVar5.b();
                    if (krzVarB2 != null && obj4 != null) {
                        krzVarB2.v = obj4.toString();
                    }
                }
            } else {
                int size4 = list.size();
                for (int i3 = 0; i3 < size4; i3++) {
                    Object objF = ((ixk) list.get(i3)).f();
                    if (!fdbq.f(objF instanceof kpe ? (kpe) objF : null, list2.get(i3))) {
                        HashMap map22 = kpyVar.e;
                        it = map22.keySet().iterator();
                        while (it.hasNext()) {
                        }
                        map22.clear();
                        map22.put(krj.c, kqxVar);
                        HashMap map32 = kpyVar.f;
                        map32.clear();
                        kpyVar.g.clear();
                        kpyVar.i.clear();
                        kpyVar.k = true;
                        kpoVar.f.clear();
                        kpoVar.c.c(fctx.a, kpoVar.e, new fdae() { // from class: kpm
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                            /* JADX WARN: Removed duplicated region for block: B:124:0x0210  */
                            /* JADX WARN: Removed duplicated region for block: B:132:0x0237  */
                            /* JADX WARN: Removed duplicated region for block: B:144:0x025e  */
                            /* JADX WARN: Removed duplicated region for block: B:146:0x0261  */
                            /* JADX WARN: Removed duplicated region for block: B:150:0x026e  */
                            /* JADX WARN: Removed duplicated region for block: B:208:0x03f6  */
                            /* JADX WARN: Removed duplicated region for block: B:250:0x04a0  */
                            /* JADX WARN: Removed duplicated region for block: B:275:0x04da A[PHI: r15
                              0x04da: PHI (r15v11 int) = (r15v10 int), (r15v12 int) binds: [B:273:0x04d7, B:270:0x04cf] A[DONT_GENERATE, DONT_INLINE]] */
                            /* JADX WARN: Removed duplicated region for block: B:322:0x059b  */
                            /* JADX WARN: Removed duplicated region for block: B:335:0x05bf  */
                            /* JADX WARN: Removed duplicated region for block: B:37:0x00d7  */
                            /* JADX WARN: Removed duplicated region for block: B:86:0x0183  */
                            @Override // defpackage.fdae
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final Object invoke() throws kqu {
                                int i4;
                                kqt kqtVar;
                                ArrayList arrayList3;
                                int i22;
                                int i32;
                                char c;
                                String strN;
                                char c2;
                                boolean z;
                                char c3;
                                int i42;
                                int i5;
                                kqn kqnVarE;
                                String str;
                                ArrayList arrayList22;
                                krm krmVar;
                                float fA;
                                float fA2;
                                float fA3;
                                float fA4;
                                float fA5;
                                String strV;
                                char c4;
                                kpm kpmVar = this;
                                List list3 = list;
                                int size22 = list3.size();
                                int i6 = 0;
                                int i7 = 0;
                                while (true) {
                                    kpo kpoVar2 = kpoVar;
                                    if (i7 >= size22) {
                                        kqt kqtVar2 = kpoVar2.a.a;
                                        krb krbVar = new krb();
                                        ArrayList arrayListP = kqtVar2.p();
                                        int size32 = arrayListP.size();
                                        int i8 = 0;
                                        while (i8 < size32) {
                                            kpy kpyVar2 = kpyVar;
                                            String str2 = (String) arrayListP.get(i8);
                                            kqp kqpVarI = kqtVar2.i(str2);
                                            int iHashCode = str2.hashCode();
                                            if (iHashCode != -1824489883) {
                                                if (iHashCode != 1875016085) {
                                                    i4 = (iHashCode == 1921490263 && str2.equals("Variables")) ? i6 : -1;
                                                } else if (str2.equals("Generate")) {
                                                    i4 = 2;
                                                }
                                            } else if (str2.equals("Helpers")) {
                                                i4 = 1;
                                            }
                                            if (i4 == 0) {
                                                kqtVar = kqtVar2;
                                                int i9 = i6;
                                                if (kqpVarI instanceof kqt) {
                                                    kqt kqtVar3 = (kqt) kqpVarI;
                                                    ArrayList arrayListP2 = kqtVar3.p();
                                                    int size42 = arrayListP2.size();
                                                    int i10 = i9;
                                                    while (i10 < size42) {
                                                        String str3 = (String) arrayListP2.get(i10);
                                                        kqp kqpVarI2 = kqtVar3.i(str3);
                                                        if (kqpVarI2 instanceof kqr) {
                                                            krbVar.b(str3, kqpVarI2.u());
                                                        } else {
                                                            if (kqpVarI2 instanceof kqt) {
                                                                kqt kqtVar4 = (kqt) kqpVarI2;
                                                                if (kqtVar4.s("from") && kqtVar4.s("to")) {
                                                                    float fA6 = krbVar.a(kqtVar4.i("from"));
                                                                    float fA7 = krbVar.a(kqtVar4.i("to"));
                                                                    String strO = kqtVar4.o("prefix");
                                                                    String strO2 = kqtVar4.o("postfix");
                                                                    HashMap map4 = krbVar.b;
                                                                    if (map4.containsKey(str3)) {
                                                                        arrayList3 = arrayListP2;
                                                                        if (!(map4.get(str3) instanceof krc)) {
                                                                        }
                                                                    } else {
                                                                        arrayList3 = arrayListP2;
                                                                    }
                                                                    kqy kqyVar = new kqy(fA6, fA7, strO, strO2);
                                                                    map4.put(str3, kqyVar);
                                                                    HashMap map5 = krbVar.c;
                                                                    ArrayList arrayList32 = new ArrayList();
                                                                    float f = kqyVar.e;
                                                                    float f2 = kqyVar.f;
                                                                    int i11 = (int) f;
                                                                    i22 = size42;
                                                                    int i12 = i11;
                                                                    while (i11 <= ((int) f2)) {
                                                                        arrayList32.add(kqyVar.b + i12 + kqyVar.c);
                                                                        i12++;
                                                                        i11++;
                                                                        i10 = i10;
                                                                    }
                                                                    i32 = i10;
                                                                    map5.put(str3, arrayList32);
                                                                } else {
                                                                    arrayList3 = arrayListP2;
                                                                    i22 = size42;
                                                                    i32 = i10;
                                                                    if (kqtVar4.s("from") && kqtVar4.s("step")) {
                                                                        float fA8 = krbVar.a(kqtVar4.i("from"));
                                                                        float fA9 = krbVar.a(kqtVar4.i("step"));
                                                                        HashMap map6 = krbVar.b;
                                                                        if (!map6.containsKey(str3) || !(map6.get(str3) instanceof krc)) {
                                                                            map6.put(str3, new kra(fA8, fA9));
                                                                        }
                                                                    } else if (kqtVar4.s("ids")) {
                                                                        kqp kqpVarI3 = kqtVar4.i("ids");
                                                                        if (!(kqpVarI3 instanceof kqn)) {
                                                                            throw new kqu("no array found for key <ids>, found [" + kqpVarI3.w() + "] : " + kqpVarI3, kqtVar4);
                                                                        }
                                                                        kqn kqnVar = (kqn) kqpVarI3;
                                                                        ArrayList arrayList4 = new ArrayList();
                                                                        for (int i13 = 0; i13 < kqnVar.d(); i13++) {
                                                                            arrayList4.add(kqnVar.m(i13));
                                                                        }
                                                                        krbVar.c(str3, arrayList4);
                                                                    } else if (kqtVar4.s("tag")) {
                                                                        String strN2 = kqtVar4.n("tag");
                                                                        HashMap map7 = kpyVar2.g;
                                                                        krbVar.c(str3, map7.containsKey(strN2) ? (ArrayList) map7.get(strN2) : null);
                                                                    }
                                                                }
                                                                i10 = i32 + 1;
                                                                arrayListP2 = arrayList3;
                                                                size42 = i22;
                                                            }
                                                            i22 = size42;
                                                            i32 = i10;
                                                            i10 = i32 + 1;
                                                            arrayListP2 = arrayList3;
                                                            size42 = i22;
                                                        }
                                                        arrayList3 = arrayListP2;
                                                        i22 = size42;
                                                        i32 = i10;
                                                        i10 = i32 + 1;
                                                        arrayListP2 = arrayList3;
                                                        size42 = i22;
                                                    }
                                                } else {
                                                    continue;
                                                }
                                            } else if (i4 == 1) {
                                                kqtVar = kqtVar2;
                                                if (kqpVarI instanceof kqn) {
                                                    kqn kqnVar2 = (kqn) kqpVarI;
                                                    for (int i14 = 0; i14 < kqnVar2.d(); i14++) {
                                                        kqp kqpVarH = kqnVar2.h(i14);
                                                        if (kqpVarH instanceof kqn) {
                                                            kqn kqnVar3 = (kqn) kqpVarH;
                                                            if (kqnVar3.d() > 1) {
                                                                String strM = kqnVar3.m(0);
                                                                switch (strM.hashCode()) {
                                                                    case -1785507558:
                                                                        if (strM.equals("vGuideline")) {
                                                                            c = 3;
                                                                            break;
                                                                        } else {
                                                                            c = 65535;
                                                                            break;
                                                                        }
                                                                    case -1252464839:
                                                                        if (strM.equals("hChain")) {
                                                                            c = 0;
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case -851656725:
                                                                        if (strM.equals("vChain")) {
                                                                            c = 1;
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case 965681512:
                                                                        if (strM.equals("hGuideline")) {
                                                                            c = 2;
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                                if (c == 0) {
                                                                    krd.d(0, kpyVar2, krbVar, kqnVar3);
                                                                } else if (c == 1) {
                                                                    krd.d(1, kpyVar2, krbVar, kqnVar3);
                                                                } else if (c == 2) {
                                                                    krd.h(0, kpyVar2, kqnVar3);
                                                                } else if (c == 3) {
                                                                    krd.h(1, kpyVar2, kqnVar3);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (i4 == 2) {
                                                kqtVar = kqtVar2;
                                                if (kqpVarI instanceof kqt) {
                                                    kqt kqtVar5 = (kqt) kqpVarI;
                                                    ArrayList arrayListP3 = kqtVar5.p();
                                                    int size5 = arrayListP3.size();
                                                    for (int i15 = 0; i15 < size5; i15++) {
                                                        String str4 = (String) arrayListP3.get(i15);
                                                        kqp kqpVarI4 = kqtVar5.i(str4);
                                                        HashMap map8 = krbVar.c;
                                                        ArrayList arrayList5 = map8.containsKey(str4) ? (ArrayList) map8.get(str4) : null;
                                                        if (arrayList5 != null && (kqpVarI4 instanceof kqt)) {
                                                            int size6 = arrayList5.size();
                                                            for (int i16 = 0; i16 < size6; i16++) {
                                                                krd.j(kpyVar2, krbVar, (String) arrayList5.get(i16), (kqt) kqpVarI4);
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (kqpVarI instanceof kqt) {
                                                kqt kqtVar6 = (kqt) kqpVarI;
                                                ArrayList arrayListP4 = kqtVar6.p();
                                                int size7 = arrayListP4.size();
                                                int i17 = 0;
                                                while (true) {
                                                    if (i17 < size7) {
                                                        ArrayList arrayList6 = arrayListP4;
                                                        String str5 = (String) arrayListP4.get(i17);
                                                        kqtVar = kqtVar2;
                                                        i17++;
                                                        if (str5.equals(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE)) {
                                                            strN = kqtVar6.n(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE);
                                                        } else {
                                                            kqtVar2 = kqtVar;
                                                            arrayListP4 = arrayList6;
                                                        }
                                                    } else {
                                                        kqtVar = kqtVar2;
                                                        strN = null;
                                                    }
                                                }
                                                if (strN != null) {
                                                    switch (strN) {
                                                        case "hGuideline":
                                                            krd.i(0, kpyVar2, str2, kqtVar6);
                                                            break;
                                                        case "vGuideline":
                                                            krd.i(1, kpyVar2, str2, kqtVar6);
                                                            break;
                                                        case "barrier":
                                                            boolean zF = kpyVar2.f();
                                                            kqx kqxVarB = kpyVar2.b(str2);
                                                            krn krnVar = kqxVarB.c;
                                                            if (krnVar == null || !(krnVar instanceof krl)) {
                                                                krl krlVar = new krl(kpyVar2);
                                                                krlVar.ao = 4;
                                                                kqxVarB.g(krlVar);
                                                            }
                                                            krl krlVar2 = (krl) kqxVarB.c;
                                                            ArrayList arrayListP5 = kqtVar6.p();
                                                            int size8 = arrayListP5.size();
                                                            int i18 = 0;
                                                            while (i18 < size8) {
                                                                String str6 = (String) arrayListP5.get(i18);
                                                                int iHashCode2 = str6.hashCode();
                                                                if (iHashCode2 != -1081309778) {
                                                                    if (iHashCode2 != -962590849) {
                                                                        c2 = (iHashCode2 == -567445985 && str6.equals("contains")) ? (char) 2 : (char) 65535;
                                                                    } else if (str6.equals("direction")) {
                                                                        c2 = 0;
                                                                    }
                                                                } else if (str6.equals("margin")) {
                                                                    c2 = 1;
                                                                }
                                                                if (c2 != 0) {
                                                                    int i19 = 1;
                                                                    if (c2 != 1) {
                                                                        if (c2 == 2 && (kqnVarE = kqtVar6.e(str6)) != null) {
                                                                            int i20 = 0;
                                                                            while (i20 < kqnVarE.d()) {
                                                                                boolean z2 = zF;
                                                                                Object[] objArr = new Object[i19];
                                                                                objArr[0] = kpyVar2.b(kqnVarE.h(i20).v());
                                                                                krlVar2.z(objArr);
                                                                                i20++;
                                                                                zF = z2;
                                                                                i19 = 1;
                                                                            }
                                                                        }
                                                                        z = zF;
                                                                    } else {
                                                                        z = zF;
                                                                        kqp kqpVarK = kqtVar6.k(str6);
                                                                        float fT = kqpVarK instanceof kqr ? kqpVarK.t() : Float.NaN;
                                                                        if (!Float.isNaN(fT)) {
                                                                            krlVar2.w(Float.valueOf(krd.a(kpyVar2, fT)));
                                                                        }
                                                                    }
                                                                } else {
                                                                    z = zF;
                                                                    String strN3 = kqtVar6.n(str6);
                                                                    switch (strN3.hashCode()) {
                                                                        case -1383228885:
                                                                            if (strN3.equals("bottom")) {
                                                                                c3 = 5;
                                                                                break;
                                                                            } else {
                                                                                c3 = 65535;
                                                                                break;
                                                                            }
                                                                        case 100571:
                                                                            if (strN3.equals(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_END_TIME)) {
                                                                                c3 = 1;
                                                                                break;
                                                                            }
                                                                            break;
                                                                        case 115029:
                                                                            if (strN3.equals("top")) {
                                                                                c3 = 4;
                                                                                break;
                                                                            }
                                                                            break;
                                                                        case 3317767:
                                                                            if (strN3.equals("left")) {
                                                                                c3 = 2;
                                                                                break;
                                                                            }
                                                                            break;
                                                                        case 108511772:
                                                                            if (strN3.equals("right")) {
                                                                                c3 = 3;
                                                                                break;
                                                                            }
                                                                            break;
                                                                        case 109757538:
                                                                            if (strN3.equals(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME)) {
                                                                                c3 = 0;
                                                                                break;
                                                                            }
                                                                            break;
                                                                    }
                                                                    if (c3 != 0) {
                                                                        i42 = 1;
                                                                        if (c3 == 1) {
                                                                            i5 = 2;
                                                                            if (!z) {
                                                                                krlVar2.ao = i5;
                                                                            }
                                                                        } else if (c3 == 2) {
                                                                            i42 = 1;
                                                                        } else if (c3 == 3) {
                                                                            krlVar2.ao = 2;
                                                                        } else if (c3 == 4) {
                                                                            krlVar2.ao = 5;
                                                                        } else if (c3 == 5) {
                                                                            krlVar2.ao = 6;
                                                                        }
                                                                        krlVar2.ao = i42;
                                                                    } else {
                                                                        i42 = 1;
                                                                        i5 = 2;
                                                                        if (!z) {
                                                                            krlVar2.ao = i42;
                                                                        }
                                                                    }
                                                                }
                                                                i18++;
                                                                zF = z;
                                                            }
                                                            break;
                                                        case "vChain":
                                                        case "hChain":
                                                            krm krmVarC = strN.charAt(0) == 'h' ? kpyVar2.c() : kpyVar2.d();
                                                            krmVarC.a = str2;
                                                            ArrayList arrayListP6 = kqtVar6.p();
                                                            int size9 = arrayListP6.size();
                                                            int i21 = 0;
                                                            while (i21 < size9) {
                                                                str = (String) arrayListP6.get(i21);
                                                                switch (str) {
                                                                    case "contains":
                                                                        kqp kqpVarI5 = kqtVar6.i(str);
                                                                        if (kqpVarI5 instanceof kqn) {
                                                                            kqn kqnVar4 = (kqn) kqpVarI5;
                                                                            if (kqnVar4.d() > 0) {
                                                                                int i222 = 0;
                                                                                while (i222 < kqnVar4.d()) {
                                                                                    kqp kqpVarH2 = kqnVar4.h(i222);
                                                                                    if (kqpVarH2 instanceof kqn) {
                                                                                        kqn kqnVar5 = (kqn) kqpVarH2;
                                                                                        if (kqnVar5.d() > 0) {
                                                                                            String strV2 = kqnVar5.h(0).v();
                                                                                            int iD = kqnVar5.d();
                                                                                            krm krmVar2 = krmVarC;
                                                                                            if (iD != 2) {
                                                                                                if (iD == 3) {
                                                                                                    arrayList22 = arrayListP6;
                                                                                                    float fA10 = kqnVar5.a(1);
                                                                                                    fA5 = krd.a(kpyVar2, kqnVar5.a(2));
                                                                                                    fA4 = fA5;
                                                                                                    fA = fA10;
                                                                                                } else if (iD == 4) {
                                                                                                    arrayList22 = arrayListP6;
                                                                                                    float fA11 = kqnVar5.a(1);
                                                                                                    fA5 = krd.a(kpyVar2, kqnVar5.a(2));
                                                                                                    fA4 = krd.a(kpyVar2, kqnVar5.a(3));
                                                                                                    fA = fA11;
                                                                                                } else if (iD != 6) {
                                                                                                    arrayList22 = arrayListP6;
                                                                                                    fA = Float.NaN;
                                                                                                } else {
                                                                                                    float fA12 = kqnVar5.a(1);
                                                                                                    arrayList22 = arrayListP6;
                                                                                                    float fA13 = krd.a(kpyVar2, kqnVar5.a(2));
                                                                                                    float fA14 = krd.a(kpyVar2, kqnVar5.a(3));
                                                                                                    fA3 = krd.a(kpyVar2, kqnVar5.a(4));
                                                                                                    fA2 = krd.a(kpyVar2, kqnVar5.a(5));
                                                                                                    fA = fA12;
                                                                                                    fA4 = fA14;
                                                                                                    fA5 = fA13;
                                                                                                    krmVar2.F(strV2, fA, fA5, fA4, fA3, fA2);
                                                                                                    krmVar = krmVar2;
                                                                                                }
                                                                                                fA3 = Float.NaN;
                                                                                                fA2 = Float.NaN;
                                                                                                krmVar2.F(strV2, fA, fA5, fA4, fA3, fA2);
                                                                                                krmVar = krmVar2;
                                                                                            } else {
                                                                                                arrayList22 = arrayListP6;
                                                                                                fA = kqnVar5.a(1);
                                                                                            }
                                                                                            fA5 = Float.NaN;
                                                                                            fA4 = Float.NaN;
                                                                                            fA3 = Float.NaN;
                                                                                            fA2 = Float.NaN;
                                                                                            krmVar2.F(strV2, fA, fA5, fA4, fA3, fA2);
                                                                                            krmVar = krmVar2;
                                                                                        } else {
                                                                                            arrayList22 = arrayListP6;
                                                                                            krmVar = krmVarC;
                                                                                        }
                                                                                    } else {
                                                                                        arrayList22 = arrayListP6;
                                                                                        krmVar = krmVarC;
                                                                                        krmVar.z(kqpVarH2.v());
                                                                                    }
                                                                                    i222++;
                                                                                    krmVarC = krmVar;
                                                                                    arrayListP6 = arrayList22;
                                                                                }
                                                                                i21++;
                                                                                krmVarC = krmVarC;
                                                                                arrayListP6 = arrayListP6;
                                                                            }
                                                                        }
                                                                        System.err.println(str2 + " contains should be an array \"" + kqpVarI5.v() + "\"");
                                                                        break;
                                                                    case "start":
                                                                    case "end":
                                                                    case "top":
                                                                    case "bottom":
                                                                    case "left":
                                                                    case "right":
                                                                        krd.e(kpyVar2, krbVar, kqtVar6, krmVarC, str);
                                                                        i21++;
                                                                        krmVarC = krmVarC;
                                                                        arrayListP6 = arrayListP6;
                                                                    case "style":
                                                                        kqp kqpVarI6 = kqtVar6.i(str);
                                                                        if (kqpVarI6 instanceof kqn) {
                                                                            kqn kqnVar6 = (kqn) kqpVarI6;
                                                                            if (kqnVar6.d() > 1) {
                                                                                strV = kqnVar6.m(0);
                                                                                krmVarC.ao = kqnVar6.a(1);
                                                                            } else {
                                                                                strV = kqpVarI6.v();
                                                                            }
                                                                            int iHashCode3 = strV.hashCode();
                                                                            if (iHashCode3 != -995865480) {
                                                                                c4 = (iHashCode3 == 1311368264 && strV.equals("spread_inside")) ? (char) 1 : (char) 65535;
                                                                                if (c4 != 0) {
                                                                                    krmVarC.as = krh.PACKED;
                                                                                } else if (c4 != 1) {
                                                                                    krmVarC.as = krh.SPREAD;
                                                                                } else {
                                                                                    krmVarC.as = krh.SPREAD_INSIDE;
                                                                                }
                                                                            } else {
                                                                                if (strV.equals("packed")) {
                                                                                    c4 = 0;
                                                                                }
                                                                                if (c4 != 0) {
                                                                                }
                                                                            }
                                                                        }
                                                                        i21++;
                                                                        krmVarC = krmVarC;
                                                                        arrayListP6 = arrayListP6;
                                                                        break;
                                                                    default:
                                                                        i21++;
                                                                        krmVarC = krmVarC;
                                                                        arrayListP6 = arrayListP6;
                                                                }
                                                            }
                                                            break;
                                                        case "vFlow":
                                                        case "hFlow":
                                                            krd.f(strN, kpyVar2, str2, krbVar, kqtVar6);
                                                            break;
                                                        case "grid":
                                                        case "row":
                                                        case "column":
                                                            krd.g(strN, kpyVar2, str2, krbVar, kqtVar6);
                                                            break;
                                                    }
                                                } else {
                                                    krd.j(kpyVar2, krbVar, str2, kqtVar6);
                                                }
                                            } else {
                                                kqtVar = kqtVar2;
                                                if (kqpVarI instanceof kqr) {
                                                    krbVar.b(str2, kqpVarI.u());
                                                }
                                            }
                                            i8++;
                                            kpmVar = this;
                                            kqtVar2 = kqtVar;
                                            i6 = 0;
                                        }
                                        return fctx.a;
                                    }
                                    Object objF2 = ((ixk) list3.get(i7)).f();
                                    kpe kpeVar = objF2 instanceof kpe ? (kpe) objF2 : null;
                                    if (kpeVar != null) {
                                        kph kphVar = kpoVar2.a;
                                        String string = kpeVar.a.a.toString();
                                        kqt kqtVar7 = kphVar.a;
                                        if (kqtVar7.l(string) == null) {
                                            kqtVar7.r(string, new kqt(new char[0]));
                                        }
                                        kqp kqpVarI7 = kqtVar7.i(string);
                                        if (!(kqpVarI7 instanceof kqt)) {
                                            throw new kqu("no object found for key <" + string + ">, found [" + kqpVarI7.w() + "] : " + kqpVarI7, kqtVar7);
                                        }
                                        kpeVar.b.invoke(new kov((kqt) kqpVarI7));
                                    }
                                    kpoVar2.f.add(kpeVar);
                                    i7++;
                                }
                            }
                        });
                        kpoVar.d = false;
                        kpd.a(kpyVar, list);
                        ksaVar.ao();
                        kqxVar.ad.d(ksaVar, 0);
                        kqxVar.ae.d(ksaVar, 1);
                        while (r1.hasNext()) {
                        }
                        while (r1.hasNext()) {
                        }
                        it2 = map22.keySet().iterator();
                        while (it2.hasNext()) {
                        }
                        it3 = map32.keySet().iterator();
                        while (it3.hasNext()) {
                        }
                        it4 = map22.keySet().iterator();
                        while (it4.hasNext()) {
                        }
                        while (r1.hasNext()) {
                        }
                    }
                }
                kpd.a(kpyVar, list);
            }
        }
        ksaVar.N(kil.b(j));
        ksaVar.C(kil.a(j));
        ksaVar.ah();
        ksaVar.ag(257);
        ksaVar.ak(ksaVar.aC, 0, 0, 0, 0, 0, 0);
        return kjh.a(ksaVar.j(), ksaVar.h());
    }

    @Override // defpackage.ksk
    public final void a() {
    }
}
