package defpackage;

import java.io.PrintStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ksa extends ksh {
    final ksl a;
    krx[] aB;
    public int aC;
    public boolean aD;
    public boolean aE;
    public WeakReference aF;
    public WeakReference aG;
    public WeakReference aH;
    public WeakReference aI;
    final HashSet aJ;
    public final ksj aK;
    public final kso b;
    public int c;
    public ksk d;
    public boolean e;
    public final kqe f;
    int g;
    int h;
    public int i;
    public int j;
    krx[] k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ksa() {
        this.a = new ksl(this);
        this.b = new kso(this);
        this.d = null;
        this.e = false;
        this.f = new kqe();
        this.i = 0;
        this.j = 0;
        this.k = new krx[4];
        this.aB = new krx[4];
        this.aC = 257;
        this.aD = false;
        this.aE = false;
        this.aF = null;
        this.aG = null;
        this.aH = null;
        this.aI = null;
        this.aJ = new HashSet();
        this.aK = new ksj();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void al(krz krzVar, ksk kskVar, ksj ksjVar) {
        int i;
        int i2;
        if (kskVar == null) {
            return;
        }
        if (krzVar.ar == 8 || (krzVar instanceof ksd) || (krzVar instanceof krv)) {
            ksjVar.c = 0;
            ksjVar.d = 0;
            return;
        }
        ksjVar.i = krzVar.X();
        ksjVar.j = krzVar.Y();
        ksjVar.a = krzVar.j();
        ksjVar.b = krzVar.h();
        ksjVar.g = false;
        ksjVar.h = 0;
        boolean z = ksjVar.i == 3;
        boolean z2 = ksjVar.j == 3;
        boolean z3 = z && krzVar.ah > 0.0f;
        boolean z4 = z2 && krzVar.ah > 0.0f;
        if (z && krzVar.Q(0) && krzVar.C == 0 && !z3) {
            ksjVar.i = 2;
            if (z2 && krzVar.D == 0) {
                ksjVar.i = 1;
            }
            z = false;
        }
        if (z2 && krzVar.Q(1) && krzVar.D == 0 && !z4) {
            ksjVar.j = 2;
            if (z && krzVar.C == 0) {
                ksjVar.j = 1;
            }
            z2 = false;
        }
        if (krzVar.e()) {
            ksjVar.i = 1;
            z = false;
        }
        if (krzVar.f()) {
            ksjVar.j = 1;
            z2 = false;
        }
        if (z3) {
            if (krzVar.E[0] == 4) {
                ksjVar.i = 1;
            } else if (!z2) {
                if (ksjVar.j == 1) {
                    i2 = ksjVar.b;
                } else {
                    ksjVar.i = 2;
                    kskVar.b(krzVar, ksjVar);
                    i2 = ksjVar.d;
                }
                ksjVar.i = 1;
                ksjVar.a = (int) (krzVar.ah * i2);
            }
        }
        if (z4) {
            if (krzVar.E[1] == 4) {
                ksjVar.j = 1;
            } else if (!z) {
                if (ksjVar.i == 1) {
                    i = ksjVar.a;
                } else {
                    ksjVar.j = 2;
                    kskVar.b(krzVar, ksjVar);
                    i = ksjVar.c;
                }
                ksjVar.j = 1;
                float f = i;
                if (krzVar.ai == -1) {
                    ksjVar.b = (int) (f / krzVar.ah);
                } else {
                    ksjVar.b = (int) (krzVar.ah * f);
                }
            }
        }
        kskVar.b(krzVar, ksjVar);
        krzVar.N(ksjVar.c);
        krzVar.C(ksjVar.d);
        krzVar.P = ksjVar.f;
        krzVar.y(ksjVar.e);
        ksjVar.h = 0;
        boolean z5 = ksjVar.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void ap(kry kryVar, kqj kqjVar) {
        kqe kqeVar = this.f;
        kqeVar.g(kqjVar, kqeVar.b(kryVar), 0, 5);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aq(kry kryVar, kqj kqjVar) {
        kqe kqeVar = this.f;
        kqeVar.g(kqeVar.b(kryVar), kqjVar, 0, 5);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void ar() {
        this.i = 0;
        this.j = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.krz
    public final void O(boolean z, boolean z2) {
        super.O(z, z2);
        int size = this.aL.size();
        for (int i = 0; i < size; i++) {
            ((krz) this.aL.get(i)).O(z, z2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v23, resolved type: int[] */
    /* JADX DEBUG: Multi-variable search result rejected for r4v9, resolved type: int[] */
    /* JADX DEBUG: Multi-variable search result rejected for r6v2, resolved type: char */
    /* JADX DEBUG: Multi-variable search result rejected for r6v3, resolved type: char */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x05f0 A[PHI: r4
      0x05f0: PHI (r4v1 int) = (r4v0 int), (r4v43 int) binds: [B:139:0x0235, B:145:0x024e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:431:0x0714 A[Catch: Exception -> 0x08dc, TryCatch #4 {Exception -> 0x08dc, blocks: (B:386:0x068b, B:395:0x06ae, B:397:0x06ba, B:398:0x06bd, B:400:0x06c1, B:402:0x06cb, B:425:0x06fa, B:405:0x06d4, B:424:0x06f7, B:426:0x0701, B:427:0x0706, B:429:0x070e, B:431:0x0714, B:432:0x071c, B:434:0x0722), top: B:612:0x068b }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x07c4  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x0818  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x081e  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x0823  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x08a0  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x08ae A[Catch: Exception -> 0x08da, TryCatch #6 {Exception -> 0x08da, blocks: (B:522:0x089d, B:524:0x08a1, B:531:0x08ae, B:533:0x08c5, B:535:0x08c9, B:536:0x08cd), top: B:616:0x089d }] */
    /* JADX WARN: Removed duplicated region for block: B:548:0x0917  */
    /* JADX WARN: Removed duplicated region for block: B:558:0x0942 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:563:0x094f A[LOOP:14: B:562:0x094d->B:563:0x094f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:575:0x09b6  */
    /* JADX WARN: Removed duplicated region for block: B:576:0x09c4  */
    /* JADX WARN: Removed duplicated region for block: B:579:0x09d7  */
    /* JADX WARN: Removed duplicated region for block: B:580:0x09e1  */
    /* JADX WARN: Removed duplicated region for block: B:582:0x09e5  */
    /* JADX WARN: Removed duplicated region for block: B:594:0x0a16  */
    /* JADX WARN: Removed duplicated region for block: B:596:0x0a19  */
    /* JADX WARN: Removed duplicated region for block: B:597:0x0a1b  */
    /* JADX WARN: Removed duplicated region for block: B:608:0x0774 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v5 */
    @Override // defpackage.ksh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ae() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        int i6;
        boolean z2;
        int size;
        int i7;
        boolean z3;
        int iMax;
        ?? r5;
        boolean z4;
        int iMax2;
        boolean z5;
        int i8;
        int iMax3;
        int iMax4;
        int i9;
        HashSet hashSet;
        int i10;
        HashSet hashSet2;
        ArrayList arrayList;
        WeakReference weakReference;
        WeakReference weakReference2;
        WeakReference weakReference3;
        WeakReference weakReference4;
        int i11;
        int i12;
        krv krvVar;
        boolean z6;
        char c;
        krz krzVar;
        int iJ;
        int i13;
        int iH;
        boolean z7;
        boolean z8;
        this.aj = 0;
        this.ak = 0;
        this.aD = false;
        this.aE = false;
        int size2 = this.aL.size();
        int iMax5 = Math.max(0, j());
        int iMax6 = Math.max(0, h());
        int[] iArr = this.aA;
        int i14 = iArr[1];
        int i15 = iArr[0];
        int i16 = -1;
        if (this.c == 0 && ksf.b(this.aC, 1)) {
            ksk kskVar = this.d;
            int iX = X();
            int iY = Y();
            ksr.b = 0;
            ksr.c = 0;
            w();
            ArrayList arrayList2 = this.aL;
            int size3 = arrayList2.size();
            for (int i17 = 0; i17 < size3; i17++) {
                ((krz) arrayList2.get(i17)).w();
            }
            boolean z9 = this.e;
            if (iX == 1) {
                A(0, j());
            } else {
                this.T.f(0);
                this.aj = 0;
            }
            int i18 = 0;
            boolean z10 = false;
            boolean z11 = false;
            while (i18 < size3) {
                krz krzVar2 = (krz) arrayList2.get(i18);
                if (krzVar2 instanceof ksd) {
                    ksd ksdVar = (ksd) krzVar2;
                    if (ksdVar.e == 1) {
                        int i19 = ksdVar.b;
                        if (i19 != i16) {
                            ksdVar.b(i19);
                        } else if (ksdVar.c != i16 && e()) {
                            ksdVar.b(j() - ksdVar.c);
                        } else if (e()) {
                            ksdVar.b((int) ((ksdVar.a * j()) + 0.5f));
                        }
                        z10 = true;
                    }
                } else if ((krzVar2 instanceof krv) && ((krv) krzVar2).b() == 0) {
                    z11 = true;
                }
                i18++;
                i16 = -1;
            }
            if (z10) {
                for (int i20 = 0; i20 < size3; i20++) {
                    krz krzVar3 = (krz) arrayList2.get(i20);
                    if (krzVar3 instanceof ksd) {
                        ksd ksdVar2 = (ksd) krzVar3;
                        if (ksdVar2.e == 1) {
                            ksr.a(0, ksdVar2, kskVar, z9);
                        }
                    }
                }
            }
            int i21 = 0;
            ksr.a(0, this, kskVar, z9);
            if (z11) {
                for (int i22 = 0; i22 < size3; i22++) {
                    krz krzVar4 = (krz) arrayList2.get(i22);
                    if (krzVar4 instanceof krv) {
                        krv krvVar2 = (krv) krzVar4;
                        if (krvVar2.b() == 0) {
                            ksr.d(krvVar2, kskVar, 0, z9);
                        }
                    }
                }
            }
            if (iY == 1) {
                B(0, h());
                z7 = false;
                z8 = false;
            } else {
                this.U.f(0);
                this.ak = 0;
                z7 = false;
                z8 = false;
                i21 = 0;
            }
            while (i21 < size3) {
                krz krzVar5 = (krz) arrayList2.get(i21);
                if (krzVar5 instanceof ksd) {
                    ksd ksdVar3 = (ksd) krzVar5;
                    if (ksdVar3.e == 0) {
                        int i23 = ksdVar3.b;
                        if (i23 != -1) {
                            ksdVar3.b(i23);
                        } else if (ksdVar3.c != -1 && f()) {
                            ksdVar3.b(h() - ksdVar3.c);
                        } else if (f()) {
                            ksdVar3.b((int) ((ksdVar3.a * h()) + 0.5f));
                        }
                        z7 = true;
                    }
                } else if ((krzVar5 instanceof krv) && ((krv) krzVar5).b() == 1) {
                    z8 = true;
                }
                i21++;
            }
            if (z7) {
                for (int i24 = 0; i24 < size3; i24++) {
                    krz krzVar6 = (krz) arrayList2.get(i24);
                    if (krzVar6 instanceof ksd) {
                        ksd ksdVar4 = (ksd) krzVar6;
                        if (ksdVar4.e == 0) {
                            ksr.b(1, ksdVar4, kskVar);
                        }
                    }
                }
            }
            ksr.b(0, this, kskVar);
            if (z8) {
                for (int i25 = 0; i25 < size3; i25++) {
                    krz krzVar7 = (krz) arrayList2.get(i25);
                    if (krzVar7 instanceof krv) {
                        krv krvVar3 = (krv) krzVar7;
                        if (krvVar3.b() == 1) {
                            ksr.d(krvVar3, kskVar, 1, z9);
                        }
                    }
                }
            }
            for (int i26 = 0; i26 < size3; i26++) {
                krz krzVar8 = (krz) arrayList2.get(i26);
                if (krzVar8.U() && ksr.c(krzVar8)) {
                    al(krzVar8, kskVar, ksr.a);
                    if (!(krzVar8 instanceof ksd)) {
                        ksr.a(0, krzVar8, kskVar, z9);
                        ksr.b(0, krzVar8, kskVar);
                    } else if (((ksd) krzVar8).e == 0) {
                        ksr.b(0, krzVar8, kskVar);
                    } else {
                        ksr.a(0, krzVar8, kskVar, z9);
                    }
                }
            }
            for (int i27 = 0; i27 < size2; i27++) {
                krz krzVar9 = (krz) this.aL.get(i27);
                if (krzVar9.U() && !(krzVar9 instanceof ksd) && !(krzVar9 instanceof krv) && !(krzVar9 instanceof ksg) && !krzVar9.Q) {
                    int iW = krzVar9.W(0);
                    int iW2 = krzVar9.W(1);
                    if (iW != 3 || krzVar9.C == 1 || iW2 != 3 || krzVar9.D == 1) {
                        al(krzVar9, this.d, new ksj());
                    }
                }
            }
        }
        if (size2 > 2) {
            if (i15 != 2) {
                if (i14 == 2) {
                    i14 = 2;
                    if (!ksf.b(this.aC, 1024)) {
                    }
                    z = false;
                }
                i2 = iMax5;
                i3 = i15;
                i4 = i14;
                i = size2;
                z = false;
                i5 = iMax6;
                break;
            }
            if (!ksf.b(this.aC, 1024)) {
                ksk kskVar2 = this.d;
                ArrayList arrayList3 = this.aL;
                int size4 = arrayList3.size();
                for (int i28 = 0; i28 < size4; i28++) {
                    krz krzVar10 = (krz) arrayList3.get(i28);
                    if (!kss.c(X(), Y(), krzVar10.X(), krzVar10.Y()) || (krzVar10 instanceof ksc)) {
                        i2 = iMax5;
                        i3 = i15;
                        i4 = i14;
                        i = size2;
                        z = false;
                        i5 = iMax6;
                        break;
                    }
                }
                ArrayList arrayList4 = null;
                int i29 = 0;
                ArrayList arrayList5 = null;
                ArrayList arrayList6 = null;
                ArrayList arrayList7 = null;
                ArrayList arrayList8 = null;
                ArrayList arrayList9 = null;
                while (i29 < size4) {
                    int i30 = i29;
                    krz krzVar11 = (krz) arrayList3.get(i29);
                    int i31 = size2;
                    int i32 = iMax6;
                    int i33 = i14;
                    int i34 = iMax5;
                    if (!kss.c(X(), Y(), krzVar11.X(), krzVar11.Y())) {
                        al(krzVar11, kskVar2, this.aK);
                    }
                    boolean z12 = krzVar11 instanceof ksd;
                    if (z12) {
                        ksd ksdVar5 = (ksd) krzVar11;
                        if (ksdVar5.e == 0) {
                            if (arrayList6 == null) {
                                arrayList6 = new ArrayList();
                            }
                            arrayList6.add(ksdVar5);
                        }
                        if (ksdVar5.e == 1) {
                            if (arrayList4 == null) {
                                arrayList4 = new ArrayList();
                            }
                            arrayList4.add(ksdVar5);
                        }
                    }
                    if (krzVar11 instanceof kse) {
                        if (krzVar11 instanceof krv) {
                            krv krvVar4 = (krv) krzVar11;
                            if (krvVar4.b() == 0) {
                                if (arrayList5 == null) {
                                    arrayList5 = new ArrayList();
                                }
                                arrayList5.add(krvVar4);
                            }
                            if (krvVar4.b() == 1) {
                                if (arrayList7 == null) {
                                    arrayList7 = new ArrayList();
                                }
                                arrayList7.add(krvVar4);
                            }
                        } else {
                            kse kseVar = (kse) krzVar11;
                            if (arrayList5 == null) {
                                arrayList5 = new ArrayList();
                            }
                            arrayList5.add(kseVar);
                            if (arrayList7 == null) {
                                arrayList7 = new ArrayList();
                            }
                            arrayList7.add(kseVar);
                        }
                    }
                    if (krzVar11.T.e == null && krzVar11.V.e == null && !z12 && !(krzVar11 instanceof krv)) {
                        if (arrayList8 == null) {
                            arrayList8 = new ArrayList();
                        }
                        arrayList8.add(krzVar11);
                    }
                    if (krzVar11.U.e == null && krzVar11.W.e == null && krzVar11.X.e == null && !z12 && !(krzVar11 instanceof krv)) {
                        if (arrayList9 == null) {
                            arrayList9 = new ArrayList();
                        }
                        arrayList9.add(krzVar11);
                    }
                    i29 = i30 + 1;
                    size2 = i31;
                    iMax6 = i32;
                    i14 = i33;
                    iMax5 = i34;
                }
                int i35 = iMax5;
                int i36 = iMax6;
                int i37 = i14;
                i = size2;
                ArrayList arrayList10 = new ArrayList();
                if (arrayList4 != null) {
                    int size5 = arrayList4.size();
                    for (int i38 = 0; i38 < size5; i38++) {
                        kss.a((ksd) arrayList4.get(i38), 0, arrayList10, null);
                    }
                }
                if (arrayList5 != null) {
                    int size6 = arrayList5.size();
                    for (int i39 = 0; i39 < size6; i39++) {
                        kse kseVar2 = (kse) arrayList5.get(i39);
                        ksz kszVarA = kss.a(kseVar2, 0, arrayList10, null);
                        kseVar2.ag(arrayList10, 0, kszVarA);
                        kszVarA.b(arrayList10);
                    }
                }
                HashSet hashSet3 = V(2).a;
                if (hashSet3 != null) {
                    Iterator it = hashSet3.iterator();
                    while (it.hasNext()) {
                        kss.a(((kry) it.next()).d, 0, arrayList10, null);
                    }
                }
                HashSet hashSet4 = V(4).a;
                if (hashSet4 != null) {
                    Iterator it2 = hashSet4.iterator();
                    while (it2.hasNext()) {
                        kss.a(((kry) it2.next()).d, 0, arrayList10, null);
                    }
                }
                HashSet hashSet5 = V(7).a;
                if (hashSet5 != null) {
                    Iterator it3 = hashSet5.iterator();
                    while (it3.hasNext()) {
                        kss.a(((kry) it3.next()).d, 0, arrayList10, null);
                    }
                }
                ksz kszVar = null;
                int i40 = 0;
                if (arrayList8 != null) {
                    int size7 = arrayList8.size();
                    int i41 = 0;
                    while (i41 < size7) {
                        kss.a((krz) arrayList8.get(i41), i40, arrayList10, kszVar);
                        i41++;
                        kszVar = null;
                        i40 = 0;
                    }
                }
                if (arrayList6 != null) {
                    int size8 = arrayList6.size();
                    for (int i42 = 0; i42 < size8; i42++) {
                        kss.a((ksd) arrayList6.get(i42), 1, arrayList10, null);
                    }
                }
                if (arrayList7 != null) {
                    int size9 = arrayList7.size();
                    for (int i43 = 0; i43 < size9; i43++) {
                        kse kseVar3 = (kse) arrayList7.get(i43);
                        ksz kszVarA2 = kss.a(kseVar3, 1, arrayList10, null);
                        kseVar3.ag(arrayList10, 1, kszVarA2);
                        kszVarA2.b(arrayList10);
                    }
                }
                HashSet hashSet6 = V(3).a;
                if (hashSet6 != null) {
                    Iterator it4 = hashSet6.iterator();
                    while (it4.hasNext()) {
                        kss.a(((kry) it4.next()).d, 1, arrayList10, null);
                    }
                }
                HashSet hashSet7 = V(6).a;
                if (hashSet7 != null) {
                    Iterator it5 = hashSet7.iterator();
                    while (it5.hasNext()) {
                        kss.a(((kry) it5.next()).d, 1, arrayList10, null);
                    }
                }
                HashSet hashSet8 = V(5).a;
                if (hashSet8 != null) {
                    Iterator it6 = hashSet8.iterator();
                    while (it6.hasNext()) {
                        kss.a(((kry) it6.next()).d, 1, arrayList10, null);
                    }
                }
                HashSet hashSet9 = V(7).a;
                if (hashSet9 != null) {
                    Iterator it7 = hashSet9.iterator();
                    while (it7.hasNext()) {
                        kss.a(((kry) it7.next()).d, 1, arrayList10, null);
                    }
                }
                ksz kszVar2 = null;
                int i44 = 1;
                if (arrayList9 != null) {
                    int size10 = arrayList9.size();
                    int i45 = 0;
                    while (i45 < size10) {
                        kss.a((krz) arrayList9.get(i45), i44, arrayList10, kszVar2);
                        i45++;
                        kszVar2 = null;
                        i44 = 1;
                    }
                }
                for (int i46 = 0; i46 < size4; i46++) {
                    krz krzVar12 = (krz) arrayList3.get(i46);
                    int[] iArr2 = krzVar12.aA;
                    if (iArr2[0] == 3 && iArr2[1] == 3) {
                        ksz kszVarB = kss.b(arrayList10, krzVar12.ay);
                        ksz kszVarB2 = kss.b(arrayList10, krzVar12.az);
                        if (kszVarB != null && kszVarB2 != null) {
                            kszVarB.c(0, kszVarB2);
                            kszVarB2.d = 2;
                            arrayList10.remove(kszVarB);
                        }
                    }
                }
                int i47 = 1;
                if (arrayList10.size() > 1) {
                    if (X() == 2) {
                        int size11 = arrayList10.size();
                        ksz kszVar3 = null;
                        int i48 = 0;
                        int i49 = 0;
                        while (i48 < size11) {
                            ksz kszVar4 = (ksz) arrayList10.get(i48);
                            if (kszVar4.d != i47) {
                                int iA = kszVar4.a(this.f, 0);
                                if (iA > i49) {
                                    kszVar3 = kszVar4;
                                }
                                if (iA > i49) {
                                    i49 = iA;
                                }
                            }
                            i48++;
                            i47 = 1;
                        }
                        if (kszVar3 != null) {
                            ab(1);
                            N(i49);
                        } else {
                            kszVar3 = null;
                        }
                        if (Y() == 2) {
                            int size12 = arrayList10.size();
                            ksz kszVar5 = null;
                            int i50 = 0;
                            for (int i51 = 0; i51 < size12; i51++) {
                                ksz kszVar6 = (ksz) arrayList10.get(i51);
                                if (kszVar6.d != 0) {
                                    int iA2 = kszVar6.a(this.f, 1);
                                    if (iA2 > i50) {
                                        kszVar5 = kszVar6;
                                    }
                                    if (iA2 > i50) {
                                        i50 = iA2;
                                    }
                                }
                            }
                            if (kszVar5 != null) {
                                ac(1);
                                C(i50);
                            } else {
                                kszVar5 = null;
                            }
                            if (kszVar3 != null || kszVar5 != null) {
                                int i52 = 2;
                                if (i15 == 2) {
                                    if (i35 >= j() || i35 <= 0) {
                                        iJ = j();
                                    } else {
                                        N(i35);
                                        this.aD = true;
                                        iJ = i35;
                                    }
                                    i13 = i37;
                                    i15 = 2;
                                    i52 = 2;
                                } else {
                                    iJ = i35;
                                    i13 = i37;
                                }
                                if (i13 == i52) {
                                    if (i36 >= h() || i36 <= 0) {
                                        iH = h();
                                    } else {
                                        C(i36);
                                        this.aE = true;
                                        iH = i36;
                                    }
                                    i13 = 2;
                                } else {
                                    iH = i36;
                                }
                                i2 = iJ;
                                i5 = iH;
                                i3 = i15;
                                i4 = i13;
                                z = true;
                            }
                        }
                    }
                }
                i3 = i15;
                i5 = i36;
                i4 = i37;
                i2 = i35;
            }
            z = false;
        } else {
            i = size2;
            i2 = iMax5;
            i3 = i15;
            i4 = i14;
            i5 = iMax6;
            z = false;
        }
        int i53 = 64;
        boolean z13 = aj(64) || aj(128);
        kqe kqeVar = this.f;
        kqeVar.f = false;
        kqeVar.g = false;
        if (this.aC != 0 && z13) {
            kqeVar.g = true;
        }
        ArrayList arrayList11 = this.aL;
        boolean z14 = X() == 2 || Y() == 2;
        ar();
        int i54 = i;
        for (int i55 = 0; i55 < i54; i55++) {
            krz krzVar13 = (krz) this.aL.get(i55);
            if (krzVar13 instanceof ksh) {
                ((ksh) krzVar13).ae();
            }
        }
        boolean z15 = z;
        boolean z16 = true;
        int i56 = 0;
        while (z16) {
            int i57 = i56 + 1;
            try {
                kqeVar.k();
                ar();
                s(kqeVar);
                for (int i58 = 0; i58 < i54; i58++) {
                    ((krz) this.aL.get(i58)).s(kqeVar);
                }
                boolean zAj = aj(i53);
                a(kqeVar, zAj);
                int size13 = this.aL.size();
                int i59 = 0;
                boolean z17 = false;
                while (i59 < size13) {
                    try {
                        krzVar = (krz) this.aL.get(i59);
                        i9 = i57;
                    } catch (Exception e) {
                        e = e;
                        i9 = i57;
                    }
                    try {
                        krzVar.F(0, false);
                        krzVar.F(1, false);
                        z17 |= krzVar instanceof krv;
                        i59++;
                        i57 = i9;
                    } catch (Exception e2) {
                        e = e2;
                        z2 = z14;
                        i6 = i9;
                        e.printStackTrace();
                        PrintStream printStream = System.out;
                        e.toString();
                        printStream.println("EXCEPTION : ".concat(e.toString()));
                        boolean[] zArr = ksf.a;
                        zArr[2] = false;
                        boolean zAj2 = aj(64);
                        ad(zAj2);
                        size = this.aL.size();
                        i7 = 0;
                        z3 = false;
                        while (i7 < size) {
                        }
                        kqe kqeVar2 = kqeVar;
                        if (z2) {
                        }
                        iMax = Math.max(this.am, j());
                        if (iMax > j()) {
                        }
                        iMax2 = Math.max(this.an, h());
                        if (iMax2 > h()) {
                        }
                        if (!z15) {
                        }
                        z16 = z5 & (i6 <= 8);
                        i56 = i6;
                        kqeVar = kqeVar2;
                        z14 = z2;
                        i53 = 64;
                    }
                }
                i9 = i57;
                if (z17) {
                    int i60 = 0;
                    while (i60 < size13) {
                        krz krzVar14 = (krz) this.aL.get(i60);
                        if (krzVar14 instanceof krv) {
                            krv krvVar5 = (krv) krzVar14;
                            int i61 = 0;
                            while (i61 < krvVar5.aM) {
                                krz krzVar15 = krvVar5.aL[i61];
                                int i62 = i60;
                                if (krvVar5.b || krzVar15.ay()) {
                                    int i63 = krvVar5.a;
                                    krvVar = krvVar5;
                                    if (i63 == 0) {
                                        z6 = true;
                                    } else if (i63 == 1) {
                                        z6 = true;
                                    } else {
                                        if (i63 != 2) {
                                            c = 3;
                                            if (i63 != 3) {
                                                continue;
                                            }
                                        } else {
                                            c = 3;
                                        }
                                        try {
                                            krzVar15.F(1, true);
                                        } catch (Exception e3) {
                                            e = e3;
                                            z2 = z14;
                                            i6 = i9;
                                            e.printStackTrace();
                                            PrintStream printStream2 = System.out;
                                            e.toString();
                                            printStream2.println("EXCEPTION : ".concat(e.toString()));
                                            boolean[] zArr2 = ksf.a;
                                            zArr2[2] = false;
                                            boolean zAj22 = aj(64);
                                            ad(zAj22);
                                            size = this.aL.size();
                                            i7 = 0;
                                            z3 = false;
                                            while (i7 < size) {
                                            }
                                            kqe kqeVar22 = kqeVar;
                                            if (z2) {
                                                int iMax7 = 0;
                                                int iMax8 = 0;
                                                while (i8 < i54) {
                                                }
                                                iMax3 = Math.max(this.am, iMax7);
                                                iMax4 = Math.max(this.an, iMax8);
                                                if (i3 == 2) {
                                                    N(iMax3);
                                                    this.aA[0] = 2;
                                                    z15 = true;
                                                    z3 = true;
                                                }
                                                if (i4 == 2) {
                                                    C(iMax4);
                                                    this.aA[1] = 2;
                                                    z15 = true;
                                                    z3 = true;
                                                }
                                            }
                                            iMax = Math.max(this.am, j());
                                            if (iMax > j()) {
                                            }
                                            iMax2 = Math.max(this.an, h());
                                            if (iMax2 > h()) {
                                            }
                                            if (!z15) {
                                            }
                                            z16 = z5 & (i6 <= 8);
                                            i56 = i6;
                                            kqeVar = kqeVar22;
                                            z14 = z2;
                                            i53 = 64;
                                        }
                                    }
                                    krzVar15.F(0, z6);
                                } else {
                                    krvVar = krvVar5;
                                }
                                i61++;
                                i60 = i62;
                                krvVar5 = krvVar;
                            }
                        }
                        i60++;
                    }
                    hashSet = this.aJ;
                    hashSet.clear();
                    i10 = 0;
                    while (i10 < size13) {
                        int i64 = size13;
                        boolean z18 = z14;
                        int i65 = i9;
                        krz krzVar16 = (krz) this.aL.get(i10);
                        if (krzVar16.P()) {
                            if (krzVar16 instanceof ksg) {
                                hashSet.add(krzVar16);
                            } else {
                                krzVar16.a(kqeVar, zAj);
                            }
                        }
                        i10++;
                        i9 = i65;
                        size13 = i64;
                        z14 = z18;
                    }
                    while (hashSet.size() > 0) {
                        int size14 = hashSet.size();
                        Iterator it8 = hashSet.iterator();
                        while (true) {
                            if (!it8.hasNext()) {
                                z2 = z14;
                                break;
                            }
                            ksg ksgVar = (ksg) ((krz) it8.next());
                            Iterator it9 = it8;
                            z2 = z14;
                            for (int i66 = 0; i66 < ksgVar.aM; i66++) {
                                try {
                                    if (hashSet.contains(ksgVar.aL[i66])) {
                                        ksgVar.a(kqeVar, zAj);
                                        hashSet.remove(ksgVar);
                                        break;
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                    i6 = i9;
                                    e.printStackTrace();
                                    PrintStream printStream22 = System.out;
                                    e.toString();
                                    printStream22.println("EXCEPTION : ".concat(e.toString()));
                                    boolean[] zArr22 = ksf.a;
                                    zArr22[2] = false;
                                    boolean zAj222 = aj(64);
                                    ad(zAj222);
                                    size = this.aL.size();
                                    i7 = 0;
                                    z3 = false;
                                    while (i7 < size) {
                                    }
                                    kqe kqeVar222 = kqeVar;
                                    if (z2) {
                                    }
                                    iMax = Math.max(this.am, j());
                                    if (iMax > j()) {
                                    }
                                    iMax2 = Math.max(this.an, h());
                                    if (iMax2 > h()) {
                                    }
                                    if (!z15) {
                                    }
                                    z16 = z5 & (i6 <= 8);
                                    i56 = i6;
                                    kqeVar = kqeVar222;
                                    z14 = z2;
                                    i53 = 64;
                                }
                            }
                            it8 = it9;
                            z14 = z2;
                        }
                        if (size14 == hashSet.size()) {
                            Iterator it10 = hashSet.iterator();
                            while (it10.hasNext()) {
                                ((krz) it10.next()).a(kqeVar, zAj);
                            }
                            hashSet.clear();
                        }
                        z14 = z2;
                    }
                    z2 = z14;
                    if (kqe.a) {
                        i6 = i9;
                        int i67 = 0;
                        while (i67 < size13) {
                            krz krzVar17 = (krz) this.aL.get(i67);
                            if (krzVar17 instanceof ksa) {
                                int[] iArr3 = krzVar17.aA;
                                int i68 = iArr3[0];
                                i11 = i67;
                                int i69 = iArr3[1];
                                i12 = size13;
                                if (i68 == 2) {
                                    krzVar17.ab(1);
                                    i68 = 2;
                                }
                                if (i69 == 2) {
                                    krzVar17.ac(1);
                                    i69 = 2;
                                }
                                krzVar17.a(kqeVar, zAj);
                                if (i68 == 2) {
                                    krzVar17.ab(2);
                                }
                                if (i69 == 2) {
                                    krzVar17.ac(2);
                                }
                            } else {
                                i11 = i67;
                                i12 = size13;
                                ksf.a(this, kqeVar, krzVar17);
                                if (!krzVar17.P()) {
                                    krzVar17.a(kqeVar, zAj);
                                }
                            }
                            i67 = i11 + 1;
                            size13 = i12;
                        }
                    } else {
                        try {
                            hashSet2 = new HashSet();
                            for (int i70 = 0; i70 < size13; i70++) {
                                krz krzVar18 = (krz) this.aL.get(i70);
                                if (!krzVar18.P()) {
                                    hashSet2.add(krzVar18);
                                }
                            }
                            i6 = i9;
                        } catch (Exception e5) {
                            e = e5;
                            i6 = i9;
                        }
                        try {
                            p(this, kqeVar, hashSet2, X() == 2 ? 0 : 1, false);
                            Iterator it11 = hashSet2.iterator();
                            while (it11.hasNext()) {
                                krz krzVar19 = (krz) it11.next();
                                ksf.a(this, kqeVar, krzVar19);
                                krzVar19.a(kqeVar, zAj);
                            }
                        } catch (Exception e6) {
                            e = e6;
                            e.printStackTrace();
                            PrintStream printStream222 = System.out;
                            e.toString();
                            printStream222.println("EXCEPTION : ".concat(e.toString()));
                            boolean[] zArr222 = ksf.a;
                            zArr222[2] = false;
                            boolean zAj2222 = aj(64);
                            ad(zAj2222);
                            size = this.aL.size();
                            i7 = 0;
                            z3 = false;
                            while (i7 < size) {
                            }
                            kqe kqeVar2222 = kqeVar;
                            if (z2) {
                            }
                            iMax = Math.max(this.am, j());
                            if (iMax > j()) {
                            }
                            iMax2 = Math.max(this.an, h());
                            if (iMax2 > h()) {
                            }
                            if (!z15) {
                            }
                            z16 = z5 & (i6 <= 8);
                            i56 = i6;
                            kqeVar = kqeVar2222;
                            z14 = z2;
                            i53 = 64;
                        }
                    }
                    if (this.i <= 0) {
                        arrayList = null;
                        try {
                            krw.a(this, kqeVar, null, 0);
                        } catch (Exception e7) {
                            e = e7;
                            e.printStackTrace();
                            PrintStream printStream2222 = System.out;
                            e.toString();
                            printStream2222.println("EXCEPTION : ".concat(e.toString()));
                            boolean[] zArr2222 = ksf.a;
                            zArr2222[2] = false;
                            boolean zAj22222 = aj(64);
                            ad(zAj22222);
                            size = this.aL.size();
                            i7 = 0;
                            z3 = false;
                            while (i7 < size) {
                            }
                            kqe kqeVar22222 = kqeVar;
                            if (z2) {
                            }
                            iMax = Math.max(this.am, j());
                            if (iMax > j()) {
                            }
                            iMax2 = Math.max(this.an, h());
                            if (iMax2 > h()) {
                            }
                            if (!z15) {
                            }
                            z16 = z5 & (i6 <= 8);
                            i56 = i6;
                            kqeVar = kqeVar22222;
                            z14 = z2;
                            i53 = 64;
                        }
                    } else {
                        arrayList = null;
                    }
                    if (this.j > 0) {
                        krw.a(this, kqeVar, arrayList, 1);
                    }
                    weakReference = this.aF;
                    if (weakReference != null && weakReference.get() != null) {
                        aq((kry) this.aF.get(), kqeVar.b(this.U));
                        this.aF = null;
                    }
                    weakReference2 = this.aH;
                    if (weakReference2 != null && weakReference2.get() != null) {
                        ap((kry) this.aH.get(), kqeVar.b(this.W));
                        this.aH = null;
                    }
                    weakReference3 = this.aG;
                    if (weakReference3 != null && weakReference3.get() != null) {
                        aq((kry) this.aG.get(), kqeVar.b(this.T));
                        this.aG = null;
                    }
                    weakReference4 = this.aI;
                    if (weakReference4 == null && weakReference4.get() != null) {
                        ap((kry) this.aI.get(), kqeVar.b(this.V));
                        try {
                            this.aI = null;
                        } catch (Exception e8) {
                            e = e8;
                            e.printStackTrace();
                            PrintStream printStream22222 = System.out;
                            e.toString();
                            printStream22222.println("EXCEPTION : ".concat(e.toString()));
                            boolean[] zArr22222 = ksf.a;
                            zArr22222[2] = false;
                            boolean zAj222222 = aj(64);
                            ad(zAj222222);
                            size = this.aL.size();
                            i7 = 0;
                            z3 = false;
                            while (i7 < size) {
                            }
                            kqe kqeVar222222 = kqeVar;
                            if (z2) {
                            }
                            iMax = Math.max(this.am, j());
                            if (iMax > j()) {
                            }
                            iMax2 = Math.max(this.an, h());
                            if (iMax2 > h()) {
                            }
                            if (!z15) {
                            }
                            z16 = z5 & (i6 <= 8);
                            i56 = i6;
                            kqeVar = kqeVar222222;
                            z14 = z2;
                            i53 = 64;
                        }
                    }
                    kqeVar.j();
                } else {
                    hashSet = this.aJ;
                    hashSet.clear();
                    i10 = 0;
                    while (i10 < size13) {
                    }
                    while (hashSet.size() > 0) {
                    }
                    z2 = z14;
                    if (kqe.a) {
                    }
                    if (this.i <= 0) {
                    }
                    if (this.j > 0) {
                    }
                    weakReference = this.aF;
                    if (weakReference != null) {
                        aq((kry) this.aF.get(), kqeVar.b(this.U));
                        this.aF = null;
                    }
                    weakReference2 = this.aH;
                    if (weakReference2 != null) {
                        ap((kry) this.aH.get(), kqeVar.b(this.W));
                        this.aH = null;
                    }
                    weakReference3 = this.aG;
                    if (weakReference3 != null) {
                        aq((kry) this.aG.get(), kqeVar.b(this.T));
                        this.aG = null;
                    }
                    weakReference4 = this.aI;
                    if (weakReference4 == null) {
                        kqeVar.j();
                    }
                }
            } catch (Exception e9) {
                e = e9;
                i6 = i57;
                z2 = z14;
            }
            boolean[] zArr222222 = ksf.a;
            zArr222222[2] = false;
            boolean zAj2222222 = aj(64);
            ad(zAj2222222);
            size = this.aL.size();
            i7 = 0;
            z3 = false;
            while (i7 < size) {
                krz krzVar20 = (krz) this.aL.get(i7);
                krzVar20.ad(zAj2222222);
                kqe kqeVar3 = kqeVar;
                z3 = ((krzVar20.s == -1 && krzVar20.t == -1) ? false : true) | z3;
                i7++;
                kqeVar = kqeVar3;
            }
            kqe kqeVar2222222 = kqeVar;
            if (z2 && i6 < 8 && zArr222222[2]) {
                int iMax72 = 0;
                int iMax82 = 0;
                for (i8 = 0; i8 < i54; i8++) {
                    krz krzVar21 = (krz) this.aL.get(i8);
                    iMax72 = Math.max(iMax72, krzVar21.aj + krzVar21.j());
                    iMax82 = Math.max(iMax82, krzVar21.ak + krzVar21.h());
                }
                iMax3 = Math.max(this.am, iMax72);
                iMax4 = Math.max(this.an, iMax82);
                if (i3 == 2 && j() < iMax3) {
                    N(iMax3);
                    this.aA[0] = 2;
                    z15 = true;
                    z3 = true;
                }
                if (i4 == 2 && h() < iMax4) {
                    C(iMax4);
                    this.aA[1] = 2;
                    z15 = true;
                    z3 = true;
                }
            }
            iMax = Math.max(this.am, j());
            if (iMax > j()) {
                N(iMax);
                r5 = 1;
                this.aA[0] = 1;
                z15 = true;
                z4 = true;
            } else {
                r5 = 1;
                z4 = z3;
            }
            iMax2 = Math.max(this.an, h());
            if (iMax2 > h()) {
                C(iMax2);
                this.aA[r5] = r5;
                z5 = r5;
                z15 = z5;
            } else {
                z5 = z4;
            }
            if (!z15) {
                int[] iArr4 = this.aA;
                if (iArr4[0] == 2 && i2 > 0 && j() > i2) {
                    this.aD = r5;
                    iArr4[0] = r5;
                    N(i2);
                    z5 = r5;
                    z15 = z5;
                }
                if (iArr4[r5] == 2 && i5 > 0 && h() > i5) {
                    this.aE = r5;
                    iArr4[r5] = r5;
                    C(i5);
                    z5 = true;
                    z15 = true;
                }
            }
            z16 = z5 & (i6 <= 8);
            i56 = i6;
            kqeVar = kqeVar2222222;
            z14 = z2;
            i53 = 64;
        }
        this.aL = arrayList11;
        if (z15) {
            int[] iArr5 = this.aA;
            iArr5[0] = i3;
            iArr5[1] = i4;
        }
        x(this.f.j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void af(ksk kskVar) {
        this.d = kskVar;
        this.b.f = kskVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void ag(int i) {
        this.aC = i;
        kqe.a = aj(512);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void ah() {
        this.a.a(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x003c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean ai(boolean z, int i) {
        boolean z2;
        int size;
        int i2;
        boolean z3;
        kso ksoVar = this.b;
        ksa ksaVar = ksoVar.a;
        boolean z4 = false;
        int iW = ksaVar.W(0);
        int iW2 = ksaVar.W(1);
        int iK = ksaVar.k();
        int iL = ksaVar.l();
        if (z) {
            if (iW == 2) {
                ArrayList arrayList = ksoVar.e;
                size = arrayList.size();
                i2 = 0;
                while (true) {
                    if (i2 < size) {
                        z3 = true;
                        break;
                    }
                    kta ktaVar = (kta) arrayList.get(i2);
                    if (ktaVar.g == i && !ktaVar.e()) {
                        z3 = false;
                        break;
                    }
                    i2++;
                }
                if (i != 0) {
                    if (z3 && iW == 2) {
                        ksaVar.ab(1);
                        ksaVar.N(ksoVar.a(ksaVar, 0));
                        ksaVar.o.f.c(ksaVar.j());
                    }
                } else if (z3 && iW2 == 2) {
                    ksaVar.ac(1);
                    ksaVar.C(ksoVar.a(ksaVar, 1));
                    ksaVar.p.f.c(ksaVar.h());
                }
            } else if (iW2 == 2) {
                iW2 = 2;
                ArrayList arrayList2 = ksoVar.e;
                size = arrayList2.size();
                i2 = 0;
                while (true) {
                    if (i2 < size) {
                    }
                    i2++;
                }
                if (i != 0) {
                }
            }
        }
        if (i == 0) {
            int i3 = ksaVar.aA[0];
            if (i3 == 1 || i3 == 4) {
                int iJ = ksaVar.j() + iK;
                ksaVar.o.j.c(iJ);
                ksaVar.o.f.c(iJ - iK);
                z2 = true;
            }
            z2 = false;
        } else {
            int i4 = ksaVar.aA[1];
            if (i4 == 1 || i4 == 4) {
                int iH = ksaVar.h() + iL;
                ksaVar.p.j.c(iH);
                ksaVar.p.f.c(iH - iL);
                z2 = true;
            }
            z2 = false;
        }
        ksoVar.c();
        ArrayList arrayList3 = ksoVar.e;
        int size2 = arrayList3.size();
        for (int i5 = 0; i5 < size2; i5++) {
            kta ktaVar2 = (kta) arrayList3.get(i5);
            if (ktaVar2.g == i && (ktaVar2.d != ksaVar || ktaVar2.h)) {
                ktaVar2.c();
            }
        }
        int size3 = arrayList3.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size3) {
                z4 = true;
                break;
            }
            kta ktaVar3 = (kta) arrayList3.get(i6);
            if (ktaVar3.g == i && ((z2 || ktaVar3.d != ksaVar) && !(ktaVar3.i.i && ktaVar3.j.i && ((ktaVar3 instanceof ksm) || ktaVar3.f.i)))) {
                break;
            }
            i6++;
        }
        ksaVar.ab(iW);
        ksaVar.ac(iW2);
        return z4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean aj(int i) {
        return (this.aC & i) == i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ak(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        boolean z;
        boolean z2;
        int i8;
        boolean zAi;
        int i9;
        int i10;
        ArrayList arrayList;
        ksk kskVar;
        int i11;
        int i12;
        char c;
        int i13;
        int i14;
        boolean z3;
        boolean z4;
        ksv ksvVar;
        ksx ksxVar;
        boolean z5;
        int i15;
        boolean zAi2;
        int i16;
        boolean z6;
        boolean z7;
        int[] iArr;
        int i17;
        int i18;
        boolean z8;
        int size;
        int i19;
        int size2;
        int i20;
        int i21;
        this.g = i6;
        this.h = i7;
        ksk kskVar2 = this.d;
        int size3 = this.aL.size();
        boolean zB = ksf.b(i, 128);
        int iJ = j();
        int iH = h();
        boolean z9 = false;
        boolean z10 = zB || ksf.b(i, 64);
        if (z10) {
            int i22 = 0;
            while (i22 < size3) {
                krz krzVar = (krz) this.aL.get(i22);
                boolean z11 = krzVar.X() == 3 && krzVar.Y() == 3 && krzVar.ah > 0.0f;
                if (!krzVar.S()) {
                    if ((!krzVar.T() && z11) || (krzVar instanceof ksg) || krzVar.S() || krzVar.T()) {
                        z10 = false;
                        break;
                    }
                } else if (z11) {
                    z10 = false;
                    break;
                } else {
                    z11 = false;
                    i22 = !krzVar.T() ? i22 + 1 : i22 + 1;
                }
            }
        }
        int i23 = i2;
        int i24 = i4;
        if (i23 != 1073741824) {
            z = !zB;
        } else if (i24 != 1073741824) {
            i23 = 1073741824;
            if (!zB) {
            }
        } else {
            z = true;
            i23 = 1073741824;
            i24 = 1073741824;
        }
        boolean z12 = z10 & z;
        if (z12) {
            int[] iArr2 = this.N;
            int iMin = Math.min(iArr2[0], i3);
            int iMin2 = Math.min(iArr2[1], i5);
            boolean z13 = i23 != 1073741824;
            if (i23 == 1073741824 && j() != iMin) {
                N(iMin);
                c();
            }
            boolean z14 = i24 != 1073741824;
            if (i24 == 1073741824 && h() != iMin2) {
                C(iMin2);
                c();
            }
            if (i23 == 1073741824 && i24 == 1073741824) {
                kso ksoVar = this.b;
                if (ksoVar.b || ksoVar.c) {
                    ksa ksaVar = ksoVar.a;
                    ArrayList arrayList2 = ksaVar.aL;
                    int size4 = arrayList2.size();
                    int i25 = 0;
                    while (i25 < size4) {
                        krz krzVar2 = (krz) arrayList2.get(i25);
                        krzVar2.t();
                        krzVar2.l = z9;
                        krzVar2.o.g();
                        krzVar2.p.g();
                        i25++;
                        z9 = false;
                    }
                    ksaVar.t();
                    i16 = 0;
                    ksaVar.l = false;
                    ksaVar.o.g();
                    ksaVar.p.g();
                    ksoVar.c = false;
                } else {
                    i16 = 0;
                }
                ksoVar.d(ksoVar.d);
                ksa ksaVar2 = ksoVar.a;
                ksaVar2.aj = i16;
                ksaVar2.ak = i16;
                int iW = ksaVar2.W(i16);
                int iW2 = ksaVar2.W(1);
                if (ksoVar.b) {
                    ksoVar.b();
                }
                int iK = ksaVar2.k();
                int iL = ksaVar2.l();
                ksaVar2.o.i.c(iK);
                ksaVar2.p.i.c(iL);
                ksoVar.c();
                if (iW != 2) {
                    if (iW2 == 2) {
                        z6 = true;
                        z7 = !zB;
                        iW2 = 2;
                    }
                    z2 = z12;
                    iArr = ksaVar2.aA;
                    i17 = iArr[0];
                    if (i17 != 1 || i17 == 4) {
                        int iJ2 = ksaVar2.j() + iK;
                        ksaVar2.o.j.c(iJ2);
                        ksaVar2.o.f.c(iJ2 - iK);
                        ksoVar.c();
                        i18 = iArr[1];
                        if (i18 != 1 || i18 == 4) {
                            int iH2 = ksaVar2.h() + iL;
                            ksaVar2.p.j.c(iH2);
                            ksaVar2.p.f.c(iH2 - iL);
                        }
                        ksoVar.c();
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    ArrayList arrayList3 = ksoVar.e;
                    size = arrayList3.size();
                    for (i19 = 0; i19 < size; i19++) {
                        kta ktaVar = (kta) arrayList3.get(i19);
                        if (ktaVar.d != ksaVar2 || ktaVar.h) {
                            ktaVar.c();
                        }
                    }
                    size2 = arrayList3.size();
                    for (i20 = 0; i20 < size2; i20++) {
                        kta ktaVar2 = (kta) arrayList3.get(i20);
                        if ((z8 || ktaVar2.d != ksaVar2) && !(ktaVar2.i.i && ((ktaVar2.j.i || (ktaVar2 instanceof kst)) && (ktaVar2.f.i || (ktaVar2 instanceof ksm) || (ktaVar2 instanceof kst))))) {
                            zAi = false;
                            break;
                        }
                    }
                    zAi = true;
                    ksaVar2.ab(iW);
                    ksaVar2.ac(iW2);
                    i8 = size3;
                    z5 = z14;
                    i9 = 2;
                } else {
                    z6 = true;
                    z7 = !zB;
                }
                if (z6 != z7) {
                    ArrayList arrayList4 = ksoVar.e;
                    int size5 = arrayList4.size();
                    z2 = z12;
                    int i26 = 0;
                    while (true) {
                        if (i26 < size5) {
                            boolean zE = ((kta) arrayList4.get(i26)).e();
                            i26++;
                            if (!zE) {
                                break;
                            }
                        } else {
                            if (iW == 2) {
                                i21 = 1;
                                ksaVar2.ab(1);
                                ksaVar2.N(ksoVar.a(ksaVar2, 0));
                                ksaVar2.o.f.c(ksaVar2.j());
                                iW = 2;
                            } else {
                                i21 = 1;
                            }
                            if (iW2 == 2) {
                                ksaVar2.ac(i21);
                                ksaVar2.C(ksoVar.a(ksaVar2, i21));
                                ksaVar2.p.f.c(ksaVar2.h());
                            }
                        }
                    }
                } else {
                    z2 = z12;
                }
                iArr = ksaVar2.aA;
                i17 = iArr[0];
                if (i17 != 1) {
                    int iJ22 = ksaVar2.j() + iK;
                    ksaVar2.o.j.c(iJ22);
                    ksaVar2.o.f.c(iJ22 - iK);
                    ksoVar.c();
                    i18 = iArr[1];
                    if (i18 != 1) {
                        int iH22 = ksaVar2.h() + iL;
                        ksaVar2.p.j.c(iH22);
                        ksaVar2.p.f.c(iH22 - iL);
                        ksoVar.c();
                        z8 = true;
                        ArrayList arrayList32 = ksoVar.e;
                        size = arrayList32.size();
                        while (i19 < size) {
                        }
                        size2 = arrayList32.size();
                        while (i20 < size2) {
                        }
                        zAi = true;
                        ksaVar2.ab(iW);
                        ksaVar2.ac(iW2);
                        i8 = size3;
                        z5 = z14;
                        i9 = 2;
                    }
                }
            } else {
                z2 = z12;
                kso ksoVar2 = this.b;
                if (ksoVar2.b) {
                    ksa ksaVar3 = ksoVar2.a;
                    ArrayList arrayList5 = ksaVar3.aL;
                    int size6 = arrayList5.size();
                    int i27 = 0;
                    while (i27 < size6) {
                        krz krzVar3 = (krz) arrayList5.get(i27);
                        krzVar3.t();
                        krzVar3.l = false;
                        boolean z15 = z14;
                        ksv ksvVar2 = krzVar3.o;
                        ksvVar2.f.i = false;
                        ksvVar2.h = false;
                        ksvVar2.g();
                        ksx ksxVar2 = krzVar3.p;
                        ksxVar2.f.i = false;
                        ksxVar2.h = false;
                        ksxVar2.g();
                        i27++;
                        z14 = z15;
                        arrayList5 = arrayList5;
                        size3 = size3;
                    }
                    i8 = size3;
                    z5 = z14;
                    i15 = 0;
                    ksaVar3.t();
                    ksaVar3.l = false;
                    ksv ksvVar3 = ksaVar3.o;
                    ksvVar3.f.i = false;
                    ksvVar3.h = false;
                    ksvVar3.g();
                    ksx ksxVar3 = ksaVar3.p;
                    ksxVar3.f.i = false;
                    ksxVar3.h = false;
                    ksxVar3.g();
                    ksoVar2.b();
                } else {
                    i8 = size3;
                    z5 = z14;
                    i15 = 0;
                }
                ksoVar2.d(ksoVar2.d);
                ksa ksaVar4 = ksoVar2.a;
                ksaVar4.aj = i15;
                ksaVar4.ak = i15;
                ksaVar4.o.i.c(i15);
                ksaVar4.p.i.c(i15);
                if (i23 == 1073741824) {
                    zAi2 = ai(zB, i15);
                    i9 = 1;
                } else {
                    i9 = 0;
                    zAi2 = true;
                }
                if (i24 == 1073741824) {
                    zAi = ai(zB, 1) & zAi2;
                    i9++;
                } else {
                    zAi = zAi2;
                }
            }
            if (zAi) {
                O(!z13, !z5);
            }
        } else {
            z2 = z12;
            i8 = size3;
            zAi = false;
            i9 = 0;
        }
        if (zAi && i9 == 2) {
            return;
        }
        ksl kslVar = this.a;
        int i28 = this.aC;
        if (i8 > 0) {
            int size7 = this.aL.size();
            boolean zAj = aj(64);
            ksk kskVar3 = this.d;
            for (int i29 = 0; i29 < size7; i29++) {
                krz krzVar4 = (krz) this.aL.get(i29);
                if (!(krzVar4 instanceof ksd) && !(krzVar4 instanceof krv) && !krzVar4.Q && (!zAj || (ksvVar = krzVar4.o) == null || (ksxVar = krzVar4.p) == null || !ksvVar.f.i || !ksxVar.f.i)) {
                    int iW3 = krzVar4.W(0);
                    int iW4 = krzVar4.W(1);
                    if (iW3 != 3) {
                        z4 = false;
                        if (!z4) {
                            if (aj(1) && !(krzVar4 instanceof ksg)) {
                                boolean z16 = iW3 == 3 && krzVar4.C == 0 && iW4 != 3 && !krzVar4.S();
                                if (iW4 == 3 && krzVar4.D == 0 && iW3 != 3 && !krzVar4.S()) {
                                    z16 = true;
                                }
                                if (((iW3 == 3 || iW4 == 3) && krzVar4.ah > 0.0f) || z16) {
                                }
                            }
                            kslVar.b(kskVar3, krzVar4, 0);
                        }
                    } else {
                        if (krzVar4.C != 1 && iW4 == 3) {
                            if (krzVar4.D != 1) {
                                z4 = true;
                                iW4 = 3;
                                iW3 = 3;
                                if (!z4) {
                                }
                            } else {
                                iW4 = 3;
                            }
                        }
                        iW3 = 3;
                        z4 = false;
                        if (!z4) {
                        }
                    }
                }
            }
            kskVar3.a();
        }
        kslVar.a(this);
        ArrayList arrayList6 = kslVar.a;
        int size8 = arrayList6.size();
        if (i8 > 0) {
            kslVar.c(this, 0, iJ, iH);
        }
        if (size8 > 0) {
            int iX = X();
            int iY = Y();
            int iJ3 = j();
            ksa ksaVar5 = kslVar.b;
            int iMax = Math.max(iJ3, ksaVar5.am);
            int i30 = 0;
            int iMax2 = Math.max(h(), ksaVar5.an);
            boolean z17 = false;
            while (i30 < size8) {
                krz krzVar5 = (krz) arrayList6.get(i30);
                if (krzVar5 instanceof ksg) {
                    int iJ4 = krzVar5.j();
                    i14 = i30;
                    int iH3 = krzVar5.h();
                    boolean zB2 = z17 | kslVar.b(kskVar2, krzVar5, 1);
                    int iJ5 = krzVar5.j();
                    i13 = i28;
                    int iH4 = krzVar5.h();
                    if (iJ5 != iJ4) {
                        krzVar5.N(iJ5);
                        if (iX == 2 && krzVar5.i() > iMax) {
                            iMax = Math.max(iMax, krzVar5.i() + krzVar5.V(4).b());
                        }
                        z3 = true;
                    } else {
                        z3 = zB2;
                    }
                    if (iH4 != iH3) {
                        krzVar5.C(iH4);
                        if (iY == 2 && krzVar5.g() > iMax2) {
                            iMax2 = Math.max(iMax2, krzVar5.g() + krzVar5.V(5).b());
                        }
                        z3 = true;
                    }
                    z17 = ((ksg) krzVar5).aT | z3;
                } else {
                    i13 = i28;
                    i14 = i30;
                }
                i30 = i14 + 1;
                i28 = i13;
            }
            int i31 = i28;
            boolean z18 = z17;
            int i32 = 0;
            int i33 = 2;
            while (i32 < i33) {
                boolean z19 = z18;
                int i34 = 0;
                while (i34 < size8) {
                    krz krzVar6 = (krz) arrayList6.get(i34);
                    if ((!(krzVar6 instanceof kse) || (krzVar6 instanceof ksg)) && !(krzVar6 instanceof ksd)) {
                        arrayList = arrayList6;
                        if (krzVar6.ar == 8 || ((z2 && krzVar6.o.f.i && krzVar6.p.f.i) || (krzVar6 instanceof ksg))) {
                            kskVar = kskVar2;
                        } else {
                            int iJ6 = krzVar6.j();
                            int iH5 = krzVar6.h();
                            i11 = size8;
                            int i35 = krzVar6.al;
                            i12 = i34;
                            boolean zB3 = kslVar.b(kskVar2, krzVar6, i32 == 1 ? 2 : 1) | z19;
                            int iJ7 = krzVar6.j();
                            kskVar = kskVar2;
                            int iH6 = krzVar6.h();
                            if (iJ7 != iJ6) {
                                krzVar6.N(iJ7);
                                if (iX != 2 || krzVar6.i() <= iMax) {
                                    c = 4;
                                } else {
                                    c = 4;
                                    iMax = Math.max(iMax, krzVar6.i() + krzVar6.V(4).b());
                                }
                                zB3 = true;
                            } else {
                                c = 4;
                            }
                            if (iH6 != iH5) {
                                krzVar6.C(iH6);
                                if (iY == 2 && krzVar6.g() > iMax2) {
                                    iMax2 = Math.max(iMax2, krzVar6.g() + krzVar6.V(5).b());
                                }
                                zB3 = true;
                            }
                            z19 = (!krzVar6.P || i35 == krzVar6.al) ? zB3 : true;
                            i34 = i12 + 1;
                            size8 = i11;
                            kskVar2 = kskVar;
                            arrayList6 = arrayList;
                        }
                    } else {
                        kskVar = kskVar2;
                        arrayList = arrayList6;
                    }
                    i11 = size8;
                    i12 = i34;
                    i34 = i12 + 1;
                    size8 = i11;
                    kskVar2 = kskVar;
                    arrayList6 = arrayList;
                }
                ksk kskVar4 = kskVar2;
                ArrayList arrayList7 = arrayList6;
                int i36 = size8;
                if (!z19) {
                    break;
                }
                i32++;
                kslVar.c(this, i32, iJ, iH);
                size8 = i36;
                kskVar2 = kskVar4;
                i33 = 2;
                arrayList6 = arrayList7;
                z18 = false;
            }
            i10 = i31;
        } else {
            i10 = i28;
        }
        ag(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void b(krz krzVar, int i) {
        if (i == 0) {
            int i2 = this.i + 1;
            krx[] krxVarArr = this.aB;
            int length = krxVarArr.length;
            if (i2 >= length) {
                this.aB = (krx[]) Arrays.copyOf(krxVarArr, length + length);
            }
            krx[] krxVarArr2 = this.aB;
            int i3 = this.i;
            krxVarArr2[i3] = new krx(krzVar, 0, this.e);
            this.i = i3 + 1;
            return;
        }
        int i4 = this.j + 1;
        krx[] krxVarArr3 = this.k;
        int length2 = krxVarArr3.length;
        if (i4 >= length2) {
            this.k = (krx[]) Arrays.copyOf(krxVarArr3, length2 + length2);
        }
        krx[] krxVarArr4 = this.k;
        int i5 = this.j;
        krxVarArr4[i5] = new krx(krzVar, 1, this.e);
        this.j = i5 + 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        this.b.b = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ksh, defpackage.krz
    public final void u() {
        this.f.k();
        this.g = 0;
        this.h = 0;
        super.u();
    }

    public ksa(byte[] bArr) {
        super(null);
        this.a = new ksl(this);
        this.b = new kso(this);
        this.d = null;
        this.e = false;
        this.f = new kqe();
        this.i = 0;
        this.j = 0;
        this.k = new krx[4];
        this.aB = new krx[4];
        this.aC = 257;
        this.aD = false;
        this.aE = false;
        this.aF = null;
        this.aG = null;
        this.aH = null;
        this.aI = null;
        this.aJ = new HashSet();
        this.aK = new ksj();
    }
}
