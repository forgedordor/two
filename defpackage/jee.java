package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class jee {
    public final jcr a;
    public final jed b;
    public final jbx c;
    public jer d;
    public final icr e;
    public icr f;
    public hum g;
    public hum h;
    public final hum i;
    private jec j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public jee(jcr jcrVar) {
        this.a = jcrVar;
        jed jedVar = new jed();
        jedVar.u = -1;
        this.b = jedVar;
        jbx jbxVar = new jbx(jcrVar);
        this.c = jbxVar;
        this.d = jbxVar;
        jgc jgcVar = jbxVar.f;
        this.e = jgcVar;
        this.f = jgcVar;
        this.i = new hum(new ics[16]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final icr k(icq icqVar, icr icrVar) {
        icr japVar;
        if (icqVar instanceof jdy) {
            japVar = ((jdy) icqVar).d();
            japVar.t = jet.c(japVar);
        } else {
            japVar = new jap(icqVar);
        }
        if (japVar.C) {
            itw.d("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        japVar.z = true;
        icr icrVar2 = icrVar.w;
        if (icrVar2 != null) {
            icrVar2.v = japVar;
            japVar.w = icrVar2;
        }
        icrVar.w = japVar;
        japVar.v = icrVar;
        return japVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final icr l(icr icrVar) {
        if (icrVar.C) {
            jet.f(icrVar);
            icrVar.J();
            icrVar.G();
        }
        icr icrVar2 = icrVar.w;
        icr icrVar3 = icrVar.v;
        if (icrVar2 != null) {
            icrVar2.v = icrVar3;
            icrVar.w = null;
        }
        if (icrVar3 != null) {
            icrVar3.w = icrVar2;
            icrVar.v = null;
        }
        icrVar3.getClass();
        return icrVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void m(icq icqVar, icq icqVar2, icr icrVar) {
        if ((icqVar instanceof jdy) && (icqVar2 instanceof jdy)) {
            icrVar.getClass();
            ((jdy) icqVar2).e(icrVar);
            if (icrVar.C) {
                jet.g(icrVar);
                return;
            } else {
                icrVar.A = true;
                return;
            }
        }
        if (!(icrVar instanceof jap)) {
            itw.d("Unknown Modifier.Node type");
            return;
        }
        jap japVar = (jap) icrVar;
        if (japVar.C) {
            japVar.x();
        }
        japVar.a = icqVar2;
        japVar.t = jet.a(icqVar2);
        if (japVar.C) {
            japVar.w(false);
        }
        if (icrVar.C) {
            jet.g(icrVar);
        } else {
            icrVar.A = true;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a() {
        return this.f.u;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        for (icr icrVar = this.f; icrVar != null; icrVar = icrVar.w) {
            icrVar.F();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        for (icr icrVar = this.e; icrVar != null; icrVar = icrVar.v) {
            if (icrVar.C) {
                icrVar.G();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(icr icrVar, jer jerVar) {
        for (icr icrVar2 = icrVar.v; icrVar2 != null; icrVar2 = icrVar2.v) {
            if (icrVar2 == this.b) {
                jcr jcrVarS = this.a.s();
                jerVar.x = jcrVarS != null ? jcrVarS.w() : null;
                this.d = jerVar;
                return;
            } else {
                if ((icrVar2.t & 2) != 0) {
                    return;
                }
                icrVar2.L(jerVar);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() {
        jbx jbxVar;
        jer jerVar = this.d;
        while (true) {
            jbxVar = this.c;
            if (jerVar == jbxVar) {
                break;
            }
            jerVar.an();
            jerVar = jerVar.w;
            jerVar.getClass();
        }
        jbxVar.an();
        for (icr icrVar = this.f; icrVar != null; icrVar = icrVar.w) {
            icrVar.I();
            if (icrVar.z) {
                jet.d(icrVar);
            }
            if (icrVar.A) {
                jet.g(icrVar);
            }
            icrVar.z = false;
            icrVar.A = false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f() {
        for (icr icrVar = this.e; icrVar != null; icrVar = icrVar.v) {
            if (icrVar.C) {
                icrVar.J();
            }
        }
        jer jerVar = this.c;
        jer jerVar2 = this.d;
        while (jerVar != jerVar2) {
            jerVar.ap();
            jerVar = jerVar.x;
            jerVar.getClass();
        }
        jerVar2.ap();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:167:0x0314 */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x012d, code lost:
    
        r1 = r12;
        r20 = r13;
        r13 = r15;
        r12 = r11;
        r11 = r14;
        r15 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0135, code lost:
    
        if (r15 > r5) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0137, code lost:
    
        if (r15 == r9) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0139, code lost:
    
        r14 = r15 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x013b, code lost:
    
        if (r15 == r5) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x013d, code lost:
    
        r32 = r12;
        r19 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x014b, code lost:
    
        if (defpackage.jav.a(r3, r15 + 1) >= defpackage.jav.a(r3, r14)) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x014e, code lost:
    
        r32 = r12;
        r19 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0152, code lost:
    
        r12 = defpackage.jav.a(r3, r14);
        r13 = r12 - 1;
        r14 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x015a, code lost:
    
        r32 = r12;
        r19 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x015e, code lost:
    
        r13 = defpackage.jav.a(r3, r15 + 1);
        r14 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0166, code lost:
    
        r12 = r1 - ((r19 - r13) - r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x016b, code lost:
    
        if (r5 == 0) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x016d, code lost:
    
        r21 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0170, code lost:
    
        r21 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0172, code lost:
    
        if (r13 != r14) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0174, code lost:
    
        r22 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0177, code lost:
    
        r22 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x017b, code lost:
    
        if (r13 <= r6) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x017d, code lost:
    
        if (r12 <= r11) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x017f, code lost:
    
        r24 = r12;
        r12 = r13 - 1;
        r25 = r14;
        r14 = r24 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x018b, code lost:
    
        if (r0.a(r12, r14) == false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x018d, code lost:
    
        r13 = r12;
        r12 = r14;
        r14 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0192, code lost:
    
        r24 = r12;
        r25 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0196, code lost:
    
        r12 = (r18 & 1) ^ 1;
        defpackage.jav.b(r3, r15, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x019d, code lost:
    
        if (r12 == 0) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x019f, code lost:
    
        r12 = r18 - r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01a1, code lost:
    
        if (r12 < r9) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01a3, code lost:
    
        if (r12 > r5) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01a9, code lost:
    
        if (defpackage.jav.a(r10, r12) < r13) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01ab, code lost:
    
        r17 = r32;
        r5 = r19;
        r9 = 3;
        defpackage.jeb.a(r13, r24, r25, r12 + (r21 & r22), true, r17);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0217, code lost:
    
        r12 = r32;
        r13 = r19;
        r15 = r15 + 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0220, code lost:
    
        r5 = r5 + 1;
        r9 = r31;
        r14 = r11;
        r11 = r12;
        r15 = r13;
        r13 = r20;
        r12 = r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:147:0x011b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00db A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ef  */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(int i, hum humVar, hum humVar2, icr icrVar, boolean z) {
        int i2;
        hum humVar3;
        hum humVar4;
        int i3;
        ?? r6;
        int i4;
        int i5;
        int[] iArr;
        int i6;
        int i7;
        int[] iArr2;
        int i8;
        char c;
        char c2;
        int[] iArr3;
        int i9;
        int i10;
        int iA;
        int i11;
        int i12;
        jec jecVar = this.j;
        if (jecVar == null) {
            i2 = i;
            humVar3 = humVar;
            humVar4 = humVar2;
            jecVar = new jec(this, icrVar, i2, humVar3, humVar4, z);
            this.j = jecVar;
        } else {
            i2 = i;
            humVar3 = humVar;
            humVar4 = humVar2;
            jecVar.a = icrVar;
            jecVar.b = i2;
            jecVar.c = humVar3;
            jecVar.d = humVar4;
            jecVar.e = z;
        }
        int i13 = humVar3.b - i2;
        int i14 = humVar4.b - i2;
        int i15 = 1;
        char c3 = 2;
        int i16 = ((i13 + i14) + 1) / 2;
        jby jbyVar = new jby(i16 * 3);
        jby jbyVar2 = new jby(i16 * 4);
        int i17 = 0;
        jbyVar2.d(0, i13, 0, i14);
        int i18 = i16 + i16 + 1;
        int[] iArr4 = new int[i18];
        int[] iArr5 = new int[i18];
        int[] iArr6 = new int[5];
        while (jbyVar2.a != 0) {
            int iB = jbyVar2.b();
            int iB2 = jbyVar2.b();
            int iB3 = jbyVar2.b();
            char c4 = c3;
            int iB4 = jbyVar2.b();
            int i19 = iB3 - iB4;
            int i20 = iB - iB2;
            if (i19 <= 0 || i20 <= 0) {
                i4 = i15;
            } else {
                int i21 = ((i19 + i20) + 1) / 2;
                jav.b(iArr4, i15, iB4);
                jav.b(iArr5, i15, iB3);
                i4 = i15;
                int i22 = i17;
                while (i22 < i21) {
                    i5 = i17;
                    int i23 = -i22;
                    int i24 = i19 - i20;
                    int iAbs = Math.abs(i24) & 1;
                    int i25 = i23;
                    while (true) {
                        if (i25 > i22) {
                            break;
                        }
                        if (i25 != i23) {
                            iArr3 = iArr6;
                            int i26 = i25 - 1;
                            if (i25 != i22) {
                                i9 = i21;
                                i10 = iB2;
                                if (jav.a(iArr4, i25 + 1) > jav.a(iArr4, i26)) {
                                }
                                int i27 = i10 + (i11 - iB4);
                                int i28 = i22 != 0 ? i4 : i5;
                                int i29 = i11 == iA ? i4 : i5;
                                int i30 = i27 - i25;
                                int i31 = iA;
                                i12 = i30;
                                while (i11 < iB3 && i12 < iB && jecVar.a(i11, i12)) {
                                    i11++;
                                    i12++;
                                }
                                jav.b(iArr4, i25, i11);
                                int i32 = i25;
                                if (iAbs != 0) {
                                    int i33 = i24 - i32;
                                    int i34 = i12;
                                    if (i33 >= i23 + 1 && i33 <= i22 - 1 && jav.a(iArr5, i33) <= i11) {
                                        iArr2 = iArr3;
                                        i6 = iB;
                                        i8 = iB3;
                                        i7 = i10;
                                        c = 3;
                                        jeb.a(i31, i30 - (i28 & i29), i11, i34, false, iArr2);
                                        break;
                                    }
                                }
                                iB2 = i10;
                                iArr6 = iArr3;
                                iB = iB;
                                i25 = i32 + 2;
                                iB3 = iB3;
                                i21 = i9;
                            } else {
                                i9 = i21;
                                i10 = iB2;
                            }
                            iA = jav.a(iArr4, i26);
                            i11 = iA + 1;
                            int i272 = i10 + (i11 - iB4);
                            if (i22 != 0) {
                            }
                            if (i11 == iA) {
                            }
                            int i302 = i272 - i25;
                            int i312 = iA;
                            i12 = i302;
                            while (i11 < iB3) {
                                i11++;
                                i12++;
                            }
                            jav.b(iArr4, i25, i11);
                            int i322 = i25;
                            if (iAbs != 0) {
                            }
                            iB2 = i10;
                            iArr6 = iArr3;
                            iB = iB;
                            i25 = i322 + 2;
                            iB3 = iB3;
                            i21 = i9;
                        } else {
                            iArr3 = iArr6;
                            i9 = i21;
                            i10 = iB2;
                        }
                        iA = jav.a(iArr4, i25 + 1);
                        i11 = iA;
                        int i2722 = i10 + (i11 - iB4);
                        if (i22 != 0) {
                        }
                        if (i11 == iA) {
                        }
                        int i3022 = i2722 - i25;
                        int i3122 = iA;
                        i12 = i3022;
                        while (i11 < iB3) {
                        }
                        jav.b(iArr4, i25, i11);
                        int i3222 = i25;
                        if (iAbs != 0) {
                        }
                        iB2 = i10;
                        iArr6 = iArr3;
                        iB = iB;
                        i25 = i3222 + 2;
                        iB3 = iB3;
                        i21 = i9;
                    }
                    iArr = iArr2;
                    if (Math.min(iArr[c4] - iArr[i5], iArr[c] - iArr[i4]) > 0) {
                        int i35 = iArr[i5];
                        int i36 = iArr[i4];
                        int i37 = iArr[c] - i36;
                        c2 = c;
                        int iMin = iArr[c4] - i35;
                        if (i37 != iMin) {
                            iMin = Math.min(iMin, i37);
                            int i38 = iArr[4] != 0 ? i4 : i5;
                            i35 += (i38 | (jga.a(iArr) ? 1 : 0)) ^ 1;
                            i36 += (i38 | (!jga.a(iArr) ? 1 : 0)) ^ 1;
                        }
                        jbyVar.c(i35, i36, iMin);
                    } else {
                        c2 = c;
                    }
                    jbyVar2.d(iB4, iArr[i5], i7, iArr[i4]);
                    jbyVar2.d(iArr[c4], i8, iArr[c2], i6);
                    c3 = c4;
                    i15 = i4;
                    i17 = i5;
                    iArr6 = iArr;
                }
            }
            i5 = i17;
            iArr = iArr6;
            c3 = c4;
            i15 = i4;
            i17 = i5;
            iArr6 = iArr;
        }
        int i39 = i15;
        int i40 = i17;
        int i41 = jbyVar.a;
        if (i41 % 3 != 0) {
            itw.d("Array size not a multiple of 3");
        }
        if (i41 > 3) {
            i3 = i40;
            jbyVar.e(i3, i41 - 3);
        } else {
            i3 = i40;
        }
        jbyVar.c(i13, i14, i3);
        int i42 = i3;
        int i43 = i42;
        while (i43 < jbyVar.a) {
            int i44 = i43 + 2;
            int iA2 = jbyVar.a(i43) - jbyVar.a(i44);
            int iA3 = jbyVar.a(i43 + 1) - jbyVar.a(i44);
            int iA4 = jbyVar.a(i44);
            i43 += 3;
            while (i3 < iA2) {
                icr icrVar2 = jecVar.a;
                icr icrVar3 = icrVar2.w;
                icrVar3.getClass();
                if ((icrVar3.t & 2) != 0) {
                    jer jerVar = icrVar3.y;
                    jerVar.getClass();
                    jer jerVar2 = jerVar.x;
                    jer jerVar3 = jerVar.w;
                    jerVar3.getClass();
                    if (jerVar2 != null) {
                        jerVar2.w = jerVar3;
                    }
                    jerVar3.x = jerVar2;
                    jecVar.f.d(icrVar2, jerVar3);
                }
                jecVar.a = l(icrVar3);
                i3++;
            }
            while (i42 < iA3) {
                int i45 = jecVar.b + i42;
                icr icrVar4 = jecVar.a;
                jee jeeVar = jecVar.f;
                jecVar.a = k((icq) jecVar.d.a[i45], icrVar4);
                if (jecVar.e) {
                    icr icrVar5 = jecVar.a;
                    icr icrVar6 = icrVar5.w;
                    icrVar6.getClass();
                    jer jerVar4 = icrVar6.y;
                    jerVar4.getClass();
                    jcd jcdVarC = jbg.c(icrVar5);
                    if (jcdVarC != null) {
                        jcg jcgVar = new jcg(jeeVar.a, jcdVarC);
                        jecVar.a.L(jcgVar);
                        jeeVar.d(jecVar.a, jcgVar);
                        jcgVar.x = jerVar4.x;
                        jcgVar.w = jerVar4;
                        jerVar4.x = jcgVar;
                    } else {
                        jecVar.a.L(jerVar4);
                    }
                    jecVar.a.F();
                    jecVar.a.I();
                    jet.d(jecVar.a);
                    r6 = i39;
                } else {
                    r6 = i39;
                    jecVar.a.z = r6;
                }
                i42++;
                i39 = r6;
            }
            int i46 = i39;
            while (true) {
                int i47 = iA4 - 1;
                if (iA4 > 0) {
                    icr icrVar7 = jecVar.a.w;
                    icrVar7.getClass();
                    jecVar.a = icrVar7;
                    hum humVar5 = jecVar.c;
                    int i48 = jecVar.b;
                    icq icqVar = (icq) humVar5.a[i48 + i3];
                    icq icqVar2 = (icq) jecVar.d.a[i48 + i42];
                    if (!fdbq.f(icqVar, icqVar2)) {
                        m(icqVar, icqVar2, jecVar.a);
                    }
                    i3++;
                    i42++;
                    iA4 = i47;
                }
            }
            i39 = i46;
        }
        h();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h() {
        int i = 0;
        for (icr icrVar = this.e.v; icrVar != null && icrVar != this.b; icrVar = icrVar.v) {
            i |= icrVar.t;
            icrVar.u = i;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i() {
        jer jerVar;
        jer jerVar2 = this.c;
        for (icr icrVar = this.e.v; icrVar != null; icrVar = icrVar.v) {
            jcd jcdVarC = jbg.c(icrVar);
            if (jcdVarC != null) {
                jer jerVar3 = icrVar.y;
                if (jerVar3 != null) {
                    jcg jcgVar = (jcg) jerVar3;
                    jcd jcdVar = jcgVar.f;
                    jcgVar.H(jcdVarC);
                    jerVar = jcgVar;
                    if (jcdVar != icrVar) {
                        jcgVar.aq();
                        jerVar = jcgVar;
                    }
                } else {
                    jer jcgVar2 = new jcg(this.a, jcdVarC);
                    icrVar.L(jcgVar2);
                    jerVar = jcgVar2;
                }
                jerVar2.x = jerVar;
                jerVar.w = jerVar2;
                jerVar2 = jerVar;
            } else {
                icrVar.L(jerVar2);
            }
        }
        jcr jcrVarS = this.a.s();
        jerVar2.x = jcrVarS != null ? jcrVarS.w() : null;
        this.d = jerVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean j(int i) {
        return (i & a()) != 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        icr icrVar = this.f;
        icr icrVar2 = this.e;
        if (icrVar == icrVar2) {
            sb.append("]");
        } else {
            while (true) {
                if (icrVar == null || icrVar == icrVar2) {
                    break;
                }
                sb.append(icrVar.toString());
                if (icrVar.w == icrVar2) {
                    sb.append("]");
                    break;
                }
                sb.append(",");
                icrVar = icrVar.w;
            }
        }
        return sb.toString();
    }
}
