package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eupc implements euoz {
    private final ekyo a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eupc(ekyo ekyoVar) {
        this.a = ekyoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.euoz
    public final boolean a(double d, double d2, double d3) {
        ekxi ekxiVar;
        double dAsin;
        ekyj ekyjVarE = ekyb.c(d, d2).e();
        ekyo ekyoVar = this.a;
        boolean z = true;
        if (ekyoVar.e(ekyjVarE)) {
            return true;
        }
        double d4 = 0.0d;
        if (d3 <= 0.0d) {
            return false;
        }
        if (ekyoVar.e(ekyjVarE)) {
            ekxiVar = new ekxi(0.0d);
        } else {
            double d5 = 3.141592653589793d;
            ekxi ekxiVar2 = new ekxi(3.141592653589793d);
            int i = 0;
            while (i < ekyoVar.a()) {
                ekyh ekyhVarB = ekyoVar.b(i);
                ekyj ekyjVarM = ekyj.m(ekyjVarE);
                ekxi ekxiVar3 = new ekxi(d5);
                int i2 = 0;
                while (i2 < ekyhVarB.c) {
                    ekyj ekyjVarD = ekyhVarB.d(i2);
                    i2++;
                    boolean z2 = z;
                    ekyj ekyjVarD2 = ekyhVarB.d(i2);
                    double d6 = ekxv.a;
                    double d7 = d4;
                    ejwl.f(ekxm.d(ekyjVarM), "S2Point not normalized: %s", ekyjVarM);
                    ejwl.f(ekxm.d(ekyjVarD), "S2Point not normalized: %s", ekyjVarD);
                    ejwl.f(ekxm.d(ekyjVarD2), "S2Point not normalized: %s", ekyjVarD2);
                    ekyj ekyjVarA = ekzo.a(ekyjVarD, ekyjVarD2);
                    if (ekyj.f(ekyjVarD, ekyjVarM, ekyjVarA) <= d7 || ekyj.f(ekyjVarD2, ekyjVarA, ekyjVarM) <= d7) {
                        double dAsin2 = Math.asin(Math.min(1.0d, Math.sqrt(Math.min(ekxv.a(ekyjVarM, ekyjVarD), ekxv.a(ekyjVarM, ekyjVarD2))) * 0.5d));
                        dAsin = dAsin2 + dAsin2;
                    } else {
                        dAsin = Math.asin(Math.min(1.0d, Math.abs(ekyjVarM.a(ekyjVarA)) / ekyjVarA.d()));
                    }
                    ekxiVar3 = ekxi.c(ekxiVar3, new ekxi(dAsin));
                    z = z2;
                    d4 = d7;
                }
                ekxiVar2 = ekxi.c(ekxiVar2, ekxiVar3);
                i++;
                d5 = 3.141592653589793d;
            }
            ekxiVar = ekxiVar2;
        }
        boolean z3 = z;
        if (ekxiVar.c * 6371010.0d < d3) {
            return z3;
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v0, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r19v0, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r19v6, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r19v8, resolved type: boolean */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0057, code lost:
    
        if (r11 >= 3) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005d, code lost:
    
        if (r6.l() == false) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x01c4, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0060, code lost:
    
        r3.a(defpackage.ekxw.LOOP_NOT_ENOUGH_VERTICES, "Non-empty, non-full loops must have at least 3 vertices", new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006a, code lost:
    
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006b, code lost:
    
        if (r7 >= r11) goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006d, code lost:
    
        r12 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007b, code lost:
    
        if (r6.d(r7).p(r6.d(r12)) == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007d, code lost:
    
        r3.a(defpackage.ekxw.DUPLICATE_VERTICES, defpackage.a.e(r7, "Edge ", " is degenerate (duplicate vertex)."), new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008d, code lost:
    
        r7 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0097, code lost:
    
        if (r1.b(r5).k() == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0099, code lost:
    
        r3.a(defpackage.ekxw.POLYGON_EMPTY_LOOP, defpackage.a.e(r5, "Loop ", ": empty loops are not allowed."), new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00af, code lost:
    
        if (r1.b(r5).m() == false) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b5, code lost:
    
        if (r1.a() <= 1) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b7, code lost:
    
        r3.a(defpackage.ekxw.POLYGON_EXCESS_FULL_LOOP, defpackage.a.e(r5, "Loop ", ": full loop appears in non-full polygon (more than one loop)."), new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c9, code lost:
    
        r3.a(defpackage.ekxw.NOT_UNIT_LENGTH, "Invalid loop bound, possibly due to vertices that are not unit length.", new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d2, code lost:
    
        r3.a(r3.a, "Loop " + r5 + ": " + r3.b, new java.lang.Object[0]);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x052d A[SYNTHETIC] */
    @Override // defpackage.euoz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b() throws Throwable {
        int iA;
        boolean zB;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        ekxt ekxtVar;
        int i6;
        int i7;
        int i8;
        ekyo ekyoVar = this.a;
        List list = ekyoVar.a;
        int i9 = 0;
        if (list.isEmpty()) {
            return false;
        }
        ekxx ekxxVar = new ekxx();
        int i10 = 0;
        loop0: while (true) {
            int i11 = 3;
            int i12 = 1;
            if (i10 >= ekyoVar.a()) {
                ekya ekyaVarA = ekyoVar.c.a();
                while (!ekyaVarA.d()) {
                    ekzu ekzuVar = (ekzu) ekyaVarA.a();
                    for (int i13 = i9; i13 < ekzuVar.a(); i13++) {
                        elat elatVarB = ekzuVar.b(i13);
                        ekyh ekyhVar = (ekyh) list.get(elatVarB.e());
                        int iD = elatVarB.d();
                        int i14 = i9;
                        while (i14 < iD - 1) {
                            int iC = elatVarB.c(i14);
                            int i15 = i11;
                            int i16 = i14 + 1;
                            int i17 = i12;
                            boolean z = i9;
                            int i18 = iC + 1;
                            if (elatVarB.c(i16) == i18) {
                                i7 = i14 + 2;
                                if (i7 >= iD) {
                                    continue;
                                }
                                i14 = i16;
                                i11 = i15;
                                i12 = i17;
                                i9 = z ? 1 : 0;
                            } else {
                                i7 = i16;
                            }
                            ekxt ekxtVar2 = new ekxt(ekyhVar.d(iC), ekyhVar.d(i18));
                            int i19 = -2;
                            while (i7 < iD) {
                                int iC2 = elatVarB.c(i7);
                                int i20 = i19;
                                if (iC2 - iC == ekyhVar.c - 1) {
                                    break;
                                }
                                if (iC2 != i20 + 1) {
                                    ekxtVar2.c(ekyhVar.d(iC2));
                                }
                                int iA2 = ekxtVar2.a(ekyhVar.d(iC2 + 1));
                                if (iA2 >= 0) {
                                    if (iA2 == 0) {
                                        ekxw ekxwVar = ekxw.DUPLICATE_VERTICES;
                                        Integer numValueOf = Integer.valueOf(iC);
                                        Integer numValueOf2 = Integer.valueOf(iC2);
                                        i8 = 2;
                                        Object[] objArr = new Object[2];
                                        objArr[z ? 1 : 0] = numValueOf;
                                        objArr[i17] = numValueOf2;
                                        ekxxVar.a(ekxwVar, "Edge %d has duplicate vertex with edge %d", objArr);
                                    } else {
                                        i8 = 2;
                                        ekxw ekxwVar2 = ekxw.LOOP_SELF_INTERSECTION;
                                        Integer numValueOf3 = Integer.valueOf(iC);
                                        Integer numValueOf4 = Integer.valueOf(iC2);
                                        Object[] objArr2 = new Object[2];
                                        objArr2[z ? 1 : 0] = numValueOf3;
                                        objArr2[i17] = numValueOf4;
                                        ekxxVar.a(ekxwVar2, "Edge %d crosses edge %d", objArr2);
                                    }
                                    ekxw ekxwVar3 = ekxxVar.a;
                                    Integer numValueOf5 = Integer.valueOf(elatVarB.e());
                                    String str = ekxxVar.b;
                                    Object[] objArr3 = new Object[i8];
                                    objArr3[z ? 1 : 0] = numValueOf5;
                                    objArr3[i17] = str;
                                    ekxxVar.a(ekxwVar3, "Loop %d: %s", objArr3);
                                    return z;
                                }
                                i7++;
                                i19 = iC2;
                            }
                            i14 = i16;
                            i11 = i15;
                            i12 = i17;
                            i9 = z ? 1 : 0;
                        }
                    }
                    boolean z2 = i9;
                    int i21 = i11;
                    int i22 = i12;
                    if (((ekzu) ekyaVarA.a()).a() >= 2) {
                        ekzu ekzuVar2 = (ekzu) ekyaVarA.a();
                        for (int i23 = z2 ? 1 : 0; i23 < ekzuVar2.a() - 1; i23 = i3) {
                            i3 = i23 + 1;
                            elat elatVarB2 = ekzuVar2.b(i23);
                            ekyh ekyhVar2 = (ekyh) list.get(elatVarB2.e());
                            int iD2 = elatVarB2.d();
                            int i24 = z2 ? 1 : 0;
                            while (i24 < iD2) {
                                int iC3 = elatVarB2.c(i24);
                                int i25 = iC3 + 1;
                                ekxt ekxtVar3 = new ekxt(ekyhVar2.d(iC3), ekyhVar2.d(i25));
                                int i26 = i3;
                                while (i26 < ekzuVar2.a()) {
                                    elat elatVarB3 = ekzuVar2.b(i26);
                                    ekyh ekyhVar3 = (ekyh) list.get(elatVarB3.e());
                                    ekzu ekzuVar3 = ekzuVar2;
                                    int iD3 = elatVarB3.d();
                                    elat elatVar = elatVarB2;
                                    int i27 = z2 ? 1 : 0;
                                    int i28 = -2;
                                    while (i27 < iD3) {
                                        int i29 = iD3;
                                        int iC4 = elatVarB3.c(i27);
                                        int i30 = i27;
                                        int i31 = iC4 + 1;
                                        int i32 = i3;
                                        if (iC4 != i28 + 1) {
                                            ekxtVar3.c(ekyhVar3.d(iC4));
                                        }
                                        int iA3 = ekxtVar3.a(ekyhVar3.d(i31));
                                        if (iA3 < 0) {
                                            i4 = iD2;
                                        } else {
                                            i4 = iD2;
                                            if (iA3 > 0) {
                                                ekxw ekxwVar4 = ekxw.POLYGON_LOOPS_CROSS;
                                                Integer numValueOf6 = Integer.valueOf(elax.a(list, ekyhVar2));
                                                Integer numValueOf7 = Integer.valueOf(iC3);
                                                Integer numValueOf8 = Integer.valueOf(elax.a(list, ekyhVar3));
                                                Integer numValueOf9 = Integer.valueOf(iC4);
                                                Object[] objArr4 = new Object[4];
                                                objArr4[z2 ? 1 : 0] = numValueOf6;
                                                objArr4[i22] = numValueOf7;
                                                objArr4[2] = numValueOf8;
                                                objArr4[i21] = numValueOf9;
                                                ekxxVar.a(ekxwVar4, "Loop %d edge %d crosses loop %d edge %d", objArr4);
                                                return z2;
                                            }
                                            if (ekyhVar2.d(i25).p(ekyhVar3.d(i31))) {
                                                if (!ekyhVar2.d(iC3).p(ekyhVar3.d(iC4))) {
                                                    int i33 = iC4 + 2;
                                                    i5 = i24;
                                                    if (!ekyhVar2.d(iC3).p(ekyhVar3.d(i33))) {
                                                        ekyj ekyjVarD = ekyhVar2.d(iC3);
                                                        ekyj ekyjVarD2 = ekyhVar2.d(i25);
                                                        ekxtVar = ekxtVar3;
                                                        ekyj ekyjVarD3 = ekyhVar2.d(iC3 + 2);
                                                        i6 = i26;
                                                        ekyj ekyjVarD4 = ekyhVar3.d(iC4);
                                                        ekyj ekyjVarD5 = ekyhVar3.d(i33);
                                                        double d = ekxv.a;
                                                        if (!ekyjVarD.p(ekyjVarD4) || !ekyjVarD3.p(ekyjVarD5)) {
                                                            if (ekyq.b(ekyjVarD, ekyjVarD3, ekyjVarD5, ekyjVarD2)) {
                                                                if (!ekyq.b(ekyjVarD5, ekyjVarD4, ekyjVarD, ekyjVarD2) && !ekyjVarD3.p(ekyjVarD5)) {
                                                                    ekxw ekxwVar5 = ekxw.POLYGON_LOOPS_CROSS;
                                                                    Integer numValueOf10 = Integer.valueOf(elax.a(list, ekyhVar2));
                                                                    Integer numValueOf11 = Integer.valueOf(iC3);
                                                                    Integer numValueOf12 = Integer.valueOf(elax.a(list, ekyhVar3));
                                                                    Integer numValueOf13 = Integer.valueOf(iC4);
                                                                    Object[] objArr5 = new Object[4];
                                                                    objArr5[z2 ? 1 : 0] = numValueOf10;
                                                                    objArr5[i22] = numValueOf11;
                                                                    objArr5[2] = numValueOf12;
                                                                    objArr5[i21] = numValueOf13;
                                                                    ekxxVar.a(ekxwVar5, "Loop %d edge %d crosses loop %d edge %d", objArr5);
                                                                    return z2;
                                                                }
                                                            } else if (!ekyq.b(ekyjVarD, ekyjVarD4, ekyjVarD5, ekyjVarD2) && !ekyq.b(ekyjVarD, ekyjVarD4, ekyjVarD3, ekyjVarD2)) {
                                                                ekxw ekxwVar52 = ekxw.POLYGON_LOOPS_CROSS;
                                                                Integer numValueOf102 = Integer.valueOf(elax.a(list, ekyhVar2));
                                                                Integer numValueOf112 = Integer.valueOf(iC3);
                                                                Integer numValueOf122 = Integer.valueOf(elax.a(list, ekyhVar3));
                                                                Integer numValueOf132 = Integer.valueOf(iC4);
                                                                Object[] objArr52 = new Object[4];
                                                                objArr52[z2 ? 1 : 0] = numValueOf102;
                                                                objArr52[i22] = numValueOf112;
                                                                objArr52[2] = numValueOf122;
                                                                objArr52[i21] = numValueOf132;
                                                                ekxxVar.a(ekxwVar52, "Loop %d edge %d crosses loop %d edge %d", objArr52);
                                                                return z2;
                                                            }
                                                        }
                                                    }
                                                }
                                                ekxw ekxwVar6 = ekxw.POLYGON_LOOPS_SHARE_EDGE;
                                                Integer numValueOf14 = Integer.valueOf(elax.a(list, ekyhVar2));
                                                Integer numValueOf15 = Integer.valueOf(iC3);
                                                Integer numValueOf16 = Integer.valueOf(elax.a(list, ekyhVar3));
                                                Integer numValueOf17 = Integer.valueOf(iC4);
                                                String strO = ekyhVar2.d(iC3).o();
                                                String strO2 = ekyhVar2.d(i25).o();
                                                Object[] objArr6 = new Object[6];
                                                objArr6[z2 ? 1 : 0] = numValueOf14;
                                                objArr6[i22] = numValueOf15;
                                                objArr6[2] = numValueOf16;
                                                objArr6[i21] = numValueOf17;
                                                objArr6[4] = strO;
                                                objArr6[5] = strO2;
                                                ekxxVar.a(ekxwVar6, "Loop %d edge %d has duplicate near loop %d edge %d: (%s)-(%s)", objArr6);
                                                return z2;
                                            }
                                            i27 = i30 + 1;
                                            i28 = iC4;
                                            iD3 = i29;
                                            i3 = i32;
                                            iD2 = i4;
                                            i24 = i5;
                                            ekxtVar3 = ekxtVar;
                                            i26 = i6;
                                        }
                                        i5 = i24;
                                        ekxtVar = ekxtVar3;
                                        i6 = i26;
                                        i27 = i30 + 1;
                                        i28 = iC4;
                                        iD3 = i29;
                                        i3 = i32;
                                        iD2 = i4;
                                        i24 = i5;
                                        ekxtVar3 = ekxtVar;
                                        i26 = i6;
                                    }
                                    i26++;
                                    ekzuVar2 = ekzuVar3;
                                    elatVarB2 = elatVar;
                                }
                                i24++;
                            }
                        }
                    }
                    if (ekyaVarA.b < ekyaVarA.a.size()) {
                        ekyaVarA.b++;
                    }
                    i11 = i21;
                    i12 = i22;
                    i9 = z2 ? 1 : 0;
                }
                boolean z3 = i9;
                int i34 = i11;
                int i35 = i12;
                int i36 = -1;
                int i37 = z3 ? 1 : 0;
                while (i37 < ekyoVar.a()) {
                    int i38 = ekyoVar.b(i37).f;
                    if (i38 < 0 || i38 > i36 + 1) {
                        ekxw ekxwVar7 = ekxw.POLYGON_INVALID_LOOP_DEPTH;
                        Integer numValueOf18 = Integer.valueOf(i37);
                        Integer numValueOf19 = Integer.valueOf(i38);
                        Object[] objArr7 = new Object[2];
                        objArr7[z3 ? 1 : 0] = numValueOf18;
                        objArr7[i35] = numValueOf19;
                        ekxxVar.a(ekxwVar7, "Loop %d: invalid loop depth (%d)", objArr7);
                        return z3;
                    }
                    i37++;
                    i36 = i38;
                }
                int i39 = z3 ? 1 : 0;
                int i40 = z3;
                while (i39 < ekyoVar.a()) {
                    int i41 = i39 + 1;
                    if (i39 < 0) {
                        iA = ekyoVar.a() - 1;
                    } else {
                        int i42 = ekyoVar.b(i39).f;
                        int i43 = i39;
                        while (true) {
                            int i44 = i43 + 1;
                            if (i44 >= ekyoVar.a() || ekyoVar.b(i44).f <= i42) {
                                break;
                            }
                            i43 = i44;
                        }
                        iA = i43;
                    }
                    int i45 = i40;
                    int i46 = i40;
                    while (i45 < ekyoVar.a()) {
                        if (i39 == i45) {
                            i = i35;
                            i2 = i46;
                        } else {
                            boolean z4 = (i45 < i41 || i45 > iA) ? i46 == true ? 1 : 0 : i35;
                            ekyh ekyhVarB = ekyoVar.b(i39);
                            ekyh ekyhVarB2 = ekyoVar.b(i45);
                            ekyd ekydVar = ekyhVarB.d;
                            ekyd ekydVar2 = ekyhVarB2.d;
                            if (ekydVar.a.h(ekydVar2.a)) {
                                ekxk ekxkVar = ekydVar.b;
                                ekxk ekxkVar2 = ekydVar2.b;
                                if (ekxkVar.l()) {
                                    zB = false;
                                    if (zB != z4) {
                                        ekxw ekxwVar8 = ekxw.POLYGON_INVALID_LOOP_NESTING;
                                        Integer numValueOf20 = Integer.valueOf(i39);
                                        String str2 = true != z4 ? "not " : "";
                                        Integer numValueOf21 = Integer.valueOf(i45);
                                        Object[] objArr8 = new Object[i34];
                                        objArr8[0] = numValueOf20;
                                        objArr8[1] = str2;
                                        objArr8[2] = numValueOf21;
                                        ekxxVar.a(ekxwVar8, "Invalid nesting: loop %d should %scontain loop %d", objArr8);
                                        return false;
                                    }
                                    i = 1;
                                    i2 = 0;
                                } else if (!ekxkVar2.l()) {
                                    if (ekxkVar.n()) {
                                        if (ekxkVar2.n() || ekxkVar2.a <= ekxkVar.b || ekxkVar2.b >= ekxkVar.a) {
                                            if (ekyhVarB.m()) {
                                                zB = i35;
                                            } else if (ekyhVarB2.m()) {
                                                zB = i46 == true ? 1 : 0;
                                            } else {
                                                int i47 = i46 == true ? 1 : 0;
                                                int iB = ekyhVarB.b(ekyhVarB2.d(i47));
                                                if (iB < 0) {
                                                    zB = ekyhVarB.h(ekyhVarB2.d(i47));
                                                } else {
                                                    ekyj ekyjVarD6 = ekyhVarB.d(iB - 1);
                                                    ekyj ekyjVarD7 = ekyhVarB.d(iB);
                                                    ekyj ekyjVarD8 = ekyhVarB.d(iB + 1);
                                                    ekyj ekyjVarD9 = ekyhVarB2.d(i35);
                                                    if (!ekyjVarD9.p(ekyjVarD6)) {
                                                        zB = ekyjVarD9.p(ekyjVarD8) ? true : ekyq.b(ekyjVarD6, ekyjVarD8, ekyjVarD9, ekyjVarD7);
                                                    }
                                                }
                                            }
                                            if (zB != z4) {
                                            }
                                        }
                                    } else if (!ekxkVar2.n()) {
                                        if (ekxkVar2.a <= ekxkVar.b) {
                                            if (ekxkVar2.b < ekxkVar.a) {
                                            }
                                        }
                                        zB = false;
                                        if (zB != z4) {
                                        }
                                    } else if (ekxkVar2.a <= ekxkVar.b || ekxkVar2.b >= ekxkVar.a) {
                                    }
                                }
                            }
                        }
                        i45++;
                        i34 = i34;
                        i35 = i;
                        i46 = i2;
                    }
                    i39 = i41;
                    i40 = i46;
                }
                return i35;
            }
            ekyh ekyhVarB3 = ekyoVar.b(i10);
            if (!ekyhVarB3.d.j() || !ekyhVarB3.e.j()) {
                break;
            }
            int i48 = 0;
            while (true) {
                int i49 = ekyhVarB3.c;
                if (i48 >= i49) {
                    break;
                }
                if (!ekxm.d(ekyhVarB3.d(i48))) {
                    ekxxVar.a(ekxw.NOT_UNIT_LENGTH, a.e(i48, "Vertex ", " is not unit length."), new Object[0]);
                    break loop0;
                }
                i48++;
            }
            i10++;
        }
        return false;
    }
}
