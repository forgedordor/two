package defpackage;

import androidx.car.app.model.Alert;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes.dex */
public class krz {
    public int A;
    public int B;
    public int C;
    public int D;
    public final int[] E;
    public int F;
    public int G;
    public float H;
    public int I;
    public int J;
    public float K;
    int L;
    float M;
    public final int[] N;
    public float O;
    public boolean P;
    public boolean Q;
    public int R;
    public int S;
    public final kry T;
    public final kry U;
    public final kry V;
    public final kry W;
    public final kry X;
    final kry Y;
    final kry Z;
    private boolean a;
    public final int[] aA;
    public final kry aa;
    public final kry[] ab;
    protected final ArrayList ac;
    public final boolean[] ad;
    public krz ae;
    int af;
    public int ag;
    public float ah;
    public int ai;
    public int aj;
    public int ak;
    public int al;
    public int am;
    public int an;
    public float ao;
    public float ap;
    public Object aq;
    public int ar;
    public String as;
    public int at;
    public int au;
    public final float[] av;
    protected final krz[] aw;
    protected final krz[] ax;
    public int ay;
    public int az;
    public boolean l;
    public ksm m;
    public ksm n;
    public ksv o;
    public ksx p;
    public final boolean[] q;
    public boolean r;
    public int s;
    public int t;
    public final krk u;
    public String v;
    public boolean w;
    public boolean x;
    public boolean y;
    public int z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public krz() {
        this.l = false;
        this.o = null;
        this.p = null;
        this.q = new boolean[]{true, true};
        this.r = true;
        this.s = -1;
        this.t = -1;
        this.u = new krk(this);
        this.a = false;
        this.w = false;
        this.x = false;
        this.y = false;
        this.z = -1;
        this.A = -1;
        this.B = 0;
        this.C = 0;
        this.D = 0;
        this.E = new int[2];
        this.F = 0;
        this.G = 0;
        this.H = 1.0f;
        this.I = 0;
        this.J = 0;
        this.K = 1.0f;
        this.L = -1;
        this.M = 1.0f;
        this.N = new int[]{Alert.DURATION_SHOW_INDEFINITELY, Alert.DURATION_SHOW_INDEFINITELY};
        this.O = Float.NaN;
        this.P = false;
        this.Q = false;
        this.R = 0;
        this.S = 0;
        kry kryVar = new kry(this, 2);
        this.T = kryVar;
        kry kryVar2 = new kry(this, 3);
        this.U = kryVar2;
        kry kryVar3 = new kry(this, 4);
        this.V = kryVar3;
        kry kryVar4 = new kry(this, 5);
        this.W = kryVar4;
        kry kryVar5 = new kry(this, 6);
        this.X = kryVar5;
        this.Y = new kry(this, 8);
        this.Z = new kry(this, 9);
        kry kryVar6 = new kry(this, 7);
        this.aa = kryVar6;
        this.ab = new kry[]{kryVar, kryVar3, kryVar2, kryVar4, kryVar5, kryVar6};
        this.ac = new ArrayList();
        this.ad = new boolean[2];
        this.aA = new int[]{1, 1};
        this.ae = null;
        this.af = 0;
        this.ag = 0;
        this.ah = 0.0f;
        this.ai = -1;
        this.aj = 0;
        this.ak = 0;
        this.al = 0;
        this.ao = 0.5f;
        this.ap = 0.5f;
        this.ar = 0;
        this.as = null;
        this.at = 0;
        this.au = 0;
        this.av = new float[]{-1.0f, -1.0f};
        this.aw = new krz[]{null, null};
        this.ax = new krz[]{null, null};
        this.ay = -1;
        this.az = -1;
        b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:103:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x03df A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x04b9 A[PHI: r2
      0x04b9: PHI (r2v34 int) = (r2v33 int), (r2v38 int), (r2v38 int), (r2v38 int) binds: [B:284:0x04a9, B:286:0x04af, B:287:0x04b1, B:289:0x04b5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void ae(kqe kqeVar, boolean z, boolean z2, boolean z3, boolean z4, kqj kqjVar, kqj kqjVar2, int i, boolean z5, kry kryVar, kry kryVar2, int i2, int i3, int i4, int i5, float f, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, int i6, int i7, int i8, int i9, float f2, boolean z11) {
        int i10;
        boolean z12;
        int i11;
        int i12;
        boolean z13;
        int i13;
        int i14;
        int i15;
        int i16;
        kqj kqjVar3;
        kqj kqjVar4;
        kqj kqjVar5;
        int i17;
        int i18;
        int i19;
        boolean z14;
        kqj kqjVarB;
        kqj kqjVarB2;
        int i20;
        int i21;
        kry kryVar3;
        boolean z15;
        int i22;
        boolean z16;
        int i23;
        kqj kqjVar6;
        kqj kqjVar7;
        int i24;
        int i25;
        int i26;
        boolean z17;
        boolean z18;
        boolean z19;
        int i27;
        int i28;
        boolean z20;
        boolean z21;
        krz krzVar;
        kqj kqjVar8;
        krz krzVar2;
        boolean z22;
        boolean z23;
        int iMin;
        boolean z24;
        int i29;
        krz krzVar3;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        boolean z25;
        boolean z26;
        kqj kqjVar9;
        kqe kqeVar2 = kqeVar;
        kqj kqjVarB3 = kqeVar2.b(kryVar);
        kqj kqjVarB4 = kqeVar2.b(kryVar2);
        kqj kqjVarB5 = kqeVar2.b(kryVar.e);
        kqj kqjVarB6 = kqeVar2.b(kryVar2.e);
        boolean zJ = kryVar.j();
        boolean zJ2 = kryVar2.j();
        boolean zJ3 = this.aa.j();
        int i36 = zJ2 ? (zJ ? 1 : 0) + 1 : zJ ? 1 : 0;
        if (zJ3) {
            i36++;
        }
        int i37 = true == z6 ? 3 : i6;
        int i38 = i - 1;
        if (i == 0) {
            throw null;
        }
        if (i38 != 0 && i38 != 1 && i38 == 2) {
            i10 = i37;
            z12 = i10 != 4;
            i11 = this.s;
            if (i11 != -1 && z) {
                this.s = -1;
                i3 = i11;
                z12 = false;
            }
            i12 = this.t;
            if (i12 != -1 || z) {
                i12 = i3;
            } else {
                this.t = -1;
                z12 = false;
            }
            int i39 = this.ar;
            int i40 = i12;
            boolean z27 = i39 == 8;
            int iMin2 = i39 != 8 ? 0 : i40;
            if (z11) {
                if (!zJ && !zJ2 && !zJ3) {
                    kqeVar2.f(kqjVarB3, i2);
                } else if (zJ && !zJ2) {
                    kqeVar2.m(kqjVarB3, kqjVarB5, kryVar.b(), 8);
                }
            }
            z13 = z27 & z12;
            if (z13) {
                if (z5) {
                    kqjVar9 = kqjVarB5;
                    kqeVar2.m(kqjVarB4, kqjVarB3, 0, 3);
                    if (i4 > 0) {
                        kqeVar2.g(kqjVarB4, kqjVarB3, i4, 8);
                    }
                    if (i5 < Integer.MAX_VALUE) {
                        kqeVar2.h(kqjVarB4, kqjVarB3, i5, 8);
                    }
                } else {
                    kqjVar9 = kqjVarB5;
                    kqeVar2.m(kqjVarB4, kqjVarB3, iMin2, 8);
                }
                i17 = i9;
                kqjVar3 = kqjVarB4;
                z14 = z4;
                i18 = i8;
                i19 = i10;
                kqjVar4 = kqjVarB6;
                kqjVar5 = kqjVar9;
            } else if (i36 == 2 || z6) {
                i13 = i8 != -2 ? iMin2 : i8;
                i14 = i9 != -2 ? iMin2 : i9;
                if (iMin2 > 0 && i10 != 1) {
                    iMin2 = 0;
                }
                if (i13 > 0) {
                    kqeVar2.g(kqjVarB4, kqjVarB3, i13, 8);
                    iMin2 = Math.max(iMin2, i13);
                }
                if (i14 <= 0) {
                    i15 = 1;
                    if (z2 && i10 == 1) {
                        i20 = 1;
                    } else {
                        kqeVar2.h(kqjVarB4, kqjVarB3, i14, 8);
                        i20 = i10;
                    }
                    iMin2 = Math.min(iMin2, i14);
                    i16 = i20;
                } else {
                    i15 = 1;
                    i16 = i10;
                }
                if (i10 != i15) {
                    if (z2) {
                        kqeVar2.m(kqjVarB4, kqjVarB3, iMin2, 8);
                    } else if (z8) {
                        kqeVar2.m(kqjVarB4, kqjVarB3, iMin2, 5);
                        kqeVar2.h(kqjVarB4, kqjVarB3, iMin2, 8);
                    } else {
                        kqeVar2.m(kqjVarB4, kqjVarB3, iMin2, 5);
                        kqeVar2.h(kqjVarB4, kqjVarB3, iMin2, 8);
                    }
                    kqjVar3 = kqjVarB4;
                    kqjVar4 = kqjVarB6;
                    kqjVar5 = kqjVarB5;
                    i19 = i16;
                    i17 = i14;
                    i18 = i13;
                    z14 = z4;
                } else if (i10 == 2) {
                    int i41 = kryVar.i;
                    if (i41 == 3 || i41 == 5) {
                        kqjVarB = kqeVar2.b(this.ae.V(3));
                        kqjVarB2 = kqeVar2.b(this.ae.V(5));
                    } else {
                        kqjVarB = kqeVar2.b(this.ae.V(2));
                        kqjVarB2 = kqeVar2.b(this.ae.V(4));
                    }
                    kqj kqjVar10 = kqjVarB;
                    kqc kqcVarA = kqeVar2.a();
                    kqjVar3 = kqjVarB4;
                    kqjVar5 = kqjVarB5;
                    kqcVarA.g(kqjVar3, kqjVarB3, kqjVarB2, kqjVar10, f2);
                    kqeVar2.e(kqcVarA);
                    i17 = i14;
                    i18 = i13;
                    i36 = i36;
                    i19 = i16;
                    z14 = z4;
                    z13 = !z2;
                    kqjVar4 = kqjVarB6;
                } else {
                    kqjVar3 = kqjVarB4;
                    kqjVar4 = kqjVarB6;
                    kqjVar5 = kqjVarB5;
                    i17 = i14;
                    i18 = i13;
                    i19 = i16;
                    z14 = true;
                }
            } else {
                if (i10 != 1) {
                    i21 = i10 == 0 ? 0 : 1;
                    if (i8 != -2) {
                    }
                    if (i9 != -2) {
                    }
                    if (iMin2 > 0) {
                        iMin2 = 0;
                    }
                    if (i13 > 0) {
                    }
                    if (i14 <= 0) {
                    }
                    if (i10 != i15) {
                    }
                }
                int iMax = Math.max(i8, iMin2);
                if (i9 > 0) {
                    iMax = Math.min(i9, iMax);
                }
                kqeVar2.m(kqjVarB4, kqjVarB3, iMax, 8);
                i17 = i9;
                kqjVar3 = kqjVarB4;
                z14 = z4;
                i19 = i21;
                i18 = i8;
                kqjVar4 = kqjVarB6;
                kqjVar5 = kqjVarB5;
                z13 = false;
            }
            if (z11 || z8) {
                boolean z28 = z14;
                if (i36 >= 2 && z2 && z28) {
                    kqeVar2.g(kqjVarB3, kqjVar, 0, 8);
                    boolean z29 = z || this.X.e == null;
                    if (!z && (kryVar3 = this.X.e) != null) {
                        krz krzVar4 = kryVar3.d;
                        if (krzVar4.ah == 0.0f) {
                            return;
                        }
                        int[] iArr = krzVar4.aA;
                        if (iArr[0] != 3 || iArr[1] != 3) {
                            return;
                        }
                    } else if (!z29) {
                        return;
                    }
                    kqeVar2.g(kqjVar2, kqjVar3, 0, 8);
                    return;
                }
                return;
            }
            if (zJ || zJ2 || zJ3) {
                if (zJ && !zJ2) {
                    krz krzVar5 = kryVar.e.d;
                    if (z2 && (krzVar5 instanceof krv)) {
                        z16 = z2;
                        z15 = z14;
                        i23 = 8;
                    } else {
                        z16 = z2;
                        z15 = z14;
                        i23 = 5;
                    }
                } else if (zJ || !zJ2) {
                    if (zJ && zJ2) {
                        krz krzVar6 = kryVar.e.d;
                        int i42 = i18;
                        krz krzVar7 = kryVar2.e.d;
                        krz krzVar8 = this.ae;
                        int i43 = 6;
                        if (z13) {
                            if (i19 == 0) {
                                if (i17 != 0 || i42 != 0) {
                                    i33 = i42;
                                    i34 = 5;
                                    i35 = 5;
                                    z25 = true;
                                    z26 = false;
                                    z18 = true;
                                } else {
                                    if (kqjVar5.g && kqjVar4.g) {
                                        kqeVar2.m(kqjVarB3, kqjVar5, kryVar.b(), 8);
                                        kqeVar2.m(kqjVar3, kqjVar4, -kryVar2.b(), 8);
                                        return;
                                    }
                                    i34 = 8;
                                    i35 = 8;
                                    z25 = false;
                                    z26 = true;
                                    z18 = false;
                                    i33 = 0;
                                }
                                if ((krzVar6 instanceof krv) || (krzVar7 instanceof krv)) {
                                    kqeVar2 = kqeVar;
                                    z15 = z14;
                                    i25 = 6;
                                    i24 = i33;
                                    i27 = i19;
                                    z19 = z26;
                                    i28 = i34;
                                    z17 = z25;
                                    i26 = 4;
                                    kqjVar6 = kqjVar5;
                                    kqjVar7 = kqjVar2;
                                    if (z18 || kqjVar6 != kqjVar4 || krzVar6 == krzVar8) {
                                        z20 = z18;
                                        z21 = true;
                                    } else {
                                        z21 = false;
                                        z20 = false;
                                    }
                                    if (z17) {
                                        krzVar = krzVar7;
                                        kqjVar8 = kqjVar6;
                                        krzVar2 = krzVar6;
                                        z22 = z13;
                                        z23 = z9;
                                        z16 = z2;
                                    } else {
                                        if (z13 || z7 || z9 || kqjVar6 != kqjVar || kqjVar4 != kqjVar7) {
                                            i29 = i28;
                                            krzVar3 = krzVar6;
                                            i30 = i25;
                                            z16 = z2;
                                        } else {
                                            krzVar3 = krzVar6;
                                            i30 = 8;
                                            z16 = false;
                                            i29 = 8;
                                            z21 = false;
                                        }
                                        kqj kqjVar11 = kqjVar4;
                                        kqjVar8 = kqjVar6;
                                        z22 = z13;
                                        krzVar = krzVar7;
                                        krzVar2 = krzVar3;
                                        z23 = z9;
                                        kqj kqjVar12 = kqjVar3;
                                        kqeVar2.d(kqjVarB3, kqjVar8, kryVar.b(), f, kqjVar11, kqjVar12, kryVar2.b(), i30);
                                        kqjVar4 = kqjVar11;
                                        kqjVar3 = kqjVar12;
                                        kqjVarB3 = kqjVarB3;
                                        i28 = i29;
                                    }
                                    if (this.ar != 8 && !kryVar2.i()) {
                                        return;
                                    }
                                    if (z20) {
                                        if (z16 && kqjVar8 != kqjVar4 && !z22 && ((krzVar2 instanceof krv) || (krzVar instanceof krv))) {
                                            i28 = 6;
                                        }
                                        kqeVar2.g(kqjVarB3, kqjVar8, kryVar.b(), i28);
                                        kqeVar2.h(kqjVar3, kqjVar4, -kryVar2.b(), i28);
                                    }
                                    if (z16 || !z10 || (krzVar2 instanceof krv) || (krzVar instanceof krv) || krzVar == krzVar8) {
                                        iMin = i26;
                                    } else {
                                        iMin = 6;
                                        i28 = 6;
                                        z21 = true;
                                    }
                                    if (z21) {
                                        if (z19 && (!z23 || z3)) {
                                            if (krzVar2 != krzVar8 && krzVar != krzVar8) {
                                                i43 = iMin;
                                            }
                                            if ((krzVar2 instanceof ksd) || (krzVar instanceof ksd)) {
                                                i43 = 5;
                                            }
                                            if ((krzVar2 instanceof krv) || (krzVar instanceof krv)) {
                                                z24 = true;
                                                i43 = 5;
                                            } else {
                                                z24 = true;
                                            }
                                            iMin = Math.max(z24 == z23 ? 5 : i43, iMin);
                                        }
                                        if (z16) {
                                            iMin = Math.min(i28, iMin);
                                            int i44 = (z6 && !z23 && (krzVar2 == krzVar8 || krzVar == krzVar8)) ? 4 : iMin;
                                            kqeVar2.m(kqjVarB3, kqjVar8, kryVar.b(), i44);
                                            kqeVar2.m(kqjVar3, kqjVar4, -kryVar2.b(), i44);
                                        }
                                    }
                                    if (z16) {
                                        int iB = kqjVar8 == kqjVar ? kryVar.b() : 0;
                                        if (kqjVar8 != kqjVar) {
                                            i22 = 5;
                                            kqeVar2.g(kqjVarB3, kqjVar, iB, 5);
                                        }
                                        if (z16) {
                                            if (i27 != 3) {
                                            }
                                        }
                                    } else {
                                        i22 = 5;
                                        if (z16 && z22 && i4 == 0 && i24 == 0) {
                                            if (i27 != 3) {
                                                kqeVar2.g(kqjVar3, kqjVarB3, 0, 8);
                                            } else {
                                                kqeVar2.g(kqjVar3, kqjVarB3, 0, i22);
                                            }
                                        }
                                    }
                                } else {
                                    kqeVar2 = kqeVar;
                                    z15 = z14;
                                    i24 = i33;
                                    i27 = i19;
                                    z19 = z26;
                                    i28 = i34;
                                    z17 = z25;
                                    kqjVar6 = kqjVar5;
                                    i26 = i35;
                                    kqjVar7 = kqjVar2;
                                    i25 = 6;
                                    if (z18) {
                                        z20 = z18;
                                        z21 = true;
                                        if (z17) {
                                        }
                                        if (this.ar != 8) {
                                        }
                                        if (z20) {
                                        }
                                        if (z16) {
                                            iMin = i26;
                                            if (z21) {
                                            }
                                            if (z16) {
                                            }
                                        }
                                    }
                                }
                            } else {
                                if (i19 == 2) {
                                    if ((krzVar6 instanceof krv) || (krzVar7 instanceof krv)) {
                                        kqeVar2 = kqeVar;
                                        i24 = i42;
                                        kqjVar6 = kqjVar5;
                                        z15 = z14;
                                        i25 = 6;
                                        i26 = 4;
                                    } else {
                                        kqeVar2 = kqeVar;
                                        i24 = i42;
                                        kqjVar6 = kqjVar5;
                                        z15 = z14;
                                        i25 = 6;
                                        i26 = 5;
                                    }
                                    z17 = true;
                                    z18 = true;
                                } else if (i19 == 1) {
                                    kqeVar2 = kqeVar;
                                    i24 = i42;
                                    kqjVar6 = kqjVar5;
                                    z15 = z14;
                                    i25 = 6;
                                    i26 = 4;
                                    z17 = true;
                                    z18 = true;
                                    z19 = false;
                                    kqjVar7 = kqjVar2;
                                    i27 = i19;
                                    i28 = 8;
                                    if (z18) {
                                    }
                                } else if (i19 == 3) {
                                    if (this.L == -1) {
                                        kqeVar2 = kqeVar;
                                        i24 = i42;
                                        kqjVar6 = kqjVar5;
                                        z15 = z14;
                                        i28 = 8;
                                        i27 = 3;
                                        i25 = z9 ? z2 ? 5 : 4 : 8;
                                    } else if (z6) {
                                        if (i7 == 2 || i7 == 1) {
                                            i31 = 5;
                                            i32 = 4;
                                        } else {
                                            i31 = 8;
                                            i32 = 5;
                                        }
                                        i24 = i42;
                                        i28 = i31;
                                        i26 = i32;
                                        z15 = z14;
                                        i25 = 6;
                                        i27 = 3;
                                        z17 = true;
                                        z18 = true;
                                        z19 = true;
                                        kqeVar2 = kqeVar;
                                        kqjVar6 = kqjVar5;
                                        kqjVar7 = kqjVar2;
                                        if (z18) {
                                        }
                                    } else if (i17 > 0) {
                                        kqeVar2 = kqeVar;
                                        i24 = i42;
                                        kqjVar6 = kqjVar5;
                                        z15 = z14;
                                        i25 = 6;
                                        i28 = 5;
                                        i27 = 3;
                                    } else if (i17 == 0 && i42 == 0) {
                                        if (z9) {
                                            i28 = (krzVar6 == krzVar8 || krzVar7 == krzVar8) ? 5 : 4;
                                            kqjVar6 = kqjVar5;
                                            z15 = z14;
                                            i25 = 6;
                                            i27 = 3;
                                            i26 = 4;
                                            z17 = true;
                                            z18 = true;
                                            z19 = true;
                                            i24 = 0;
                                            kqeVar2 = kqeVar;
                                        } else {
                                            kqeVar2 = kqeVar;
                                            kqjVar6 = kqjVar5;
                                            z15 = z14;
                                            i25 = 6;
                                            i28 = 5;
                                            i27 = 3;
                                            i26 = 8;
                                            z17 = true;
                                            z18 = true;
                                            z19 = true;
                                            i24 = 0;
                                        }
                                        kqjVar7 = kqjVar2;
                                        if (z18) {
                                        }
                                    } else {
                                        kqeVar2 = kqeVar;
                                        i24 = i42;
                                        kqjVar6 = kqjVar5;
                                        z15 = z14;
                                        i25 = 6;
                                        i28 = 5;
                                        i27 = 3;
                                        i26 = 4;
                                        z17 = true;
                                        z18 = true;
                                        z19 = true;
                                        kqjVar7 = kqjVar2;
                                        if (z18) {
                                        }
                                    }
                                    i26 = 5;
                                    z17 = true;
                                    z18 = true;
                                    z19 = true;
                                    kqjVar7 = kqjVar2;
                                    if (z18) {
                                    }
                                } else {
                                    kqeVar2 = kqeVar;
                                    i24 = i42;
                                    kqjVar6 = kqjVar5;
                                    z15 = z14;
                                    i25 = 6;
                                    i26 = 4;
                                    z17 = false;
                                    z18 = false;
                                }
                                z19 = false;
                                kqjVar7 = kqjVar2;
                            }
                        } else {
                            if (kqjVar5.g && kqjVar4.g) {
                                kqeVar.d(kqjVarB3, kqjVar5, kryVar.b(), f, kqjVar4, kqjVar3, kryVar2.b(), 8);
                                if (z2 && z14) {
                                    int iB2 = kryVar2.e != null ? kryVar2.b() : 0;
                                    if (kqjVar4 != kqjVar2) {
                                        kqeVar.g(kqjVar2, kqjVar3, iB2, 5);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            kqeVar2 = kqeVar;
                            kqjVar6 = kqjVar5;
                            kqjVar7 = kqjVar2;
                            i24 = i42;
                            z15 = z14;
                            i25 = 6;
                            i26 = 4;
                            z17 = true;
                            z18 = true;
                            z19 = false;
                        }
                        i27 = i19;
                        i28 = 5;
                        if (z18) {
                        }
                    } else {
                        z15 = z14;
                        i22 = 5;
                        z16 = z2;
                    }
                    i23 = i22;
                } else {
                    kqeVar2.m(kqjVar3, kqjVar4, -kryVar2.b(), 8);
                    if (z2) {
                        kqeVar2.g(kqjVarB3, kqjVar, 0, 5);
                    }
                    z16 = z2;
                    z15 = z14;
                    i23 = 5;
                }
            }
            if (z16 && z15) {
                int iB3 = kryVar2.e != null ? kryVar2.b() : 0;
                if (kqjVar4 != kqjVar2) {
                    kqeVar2.g(kqjVar2, kqjVar3, iB3, i23);
                    return;
                }
                return;
            }
            return;
        }
        i10 = i37;
        i11 = this.s;
        if (i11 != -1) {
            this.s = -1;
            i3 = i11;
            z12 = false;
        }
        i12 = this.t;
        if (i12 != -1) {
            i12 = i3;
        }
        int i392 = this.ar;
        int i402 = i12;
        if (i392 == 8) {
        }
        if (i392 != 8) {
        }
        if (z11) {
        }
        z13 = z27 & z12;
        if (z13) {
        }
        if (z11) {
        }
        boolean z282 = z14;
        if (i36 >= 2) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void b() {
        ArrayList arrayList = this.ac;
        arrayList.add(this.T);
        arrayList.add(this.U);
        arrayList.add(this.V);
        arrayList.add(this.W);
        arrayList.add(this.Y);
        arrayList.add(this.Z);
        arrayList.add(this.aa);
        arrayList.add(this.X);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean c(int i) {
        kry kryVar;
        kry kryVar2;
        kry[] kryVarArr = this.ab;
        int i2 = i + i;
        kry kryVar3 = kryVarArr[i2];
        kry kryVar4 = kryVar3.e;
        return (kryVar4 == null || kryVar4.e == kryVar3 || (kryVar2 = (kryVar = kryVarArr[i2 + 1]).e) == null || kryVar2.e != kryVar) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void A(int i, int i2) {
        if (this.a) {
            return;
        }
        this.T.f(i);
        this.V.f(i2);
        this.aj = i;
        this.af = i2 - i;
        this.a = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void B(int i, int i2) {
        if (this.w) {
            return;
        }
        this.U.f(i);
        this.W.f(i2);
        this.ak = i;
        this.ag = i2 - i;
        if (this.P) {
            this.X.f(i + this.al);
        }
        this.w = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void C(int i) {
        this.ag = i;
        int i2 = this.an;
        if (i < i2) {
            this.ag = i2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void D(int i, int i2, int i3, float f) {
        this.C = i;
        this.F = i2;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        this.G = i3;
        this.H = f;
        if (f <= 0.0f || f >= 1.0f || i != 0) {
            return;
        }
        this.C = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void E(float f) {
        this.av[0] = f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void F(int i, boolean z) {
        this.ad[i] = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void G(int i, int i2) {
        this.R = i;
        this.S = i2;
        this.r = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void H(int i) {
        this.N[1] = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void I(int i) {
        this.N[0] = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void J(int i) {
        if (i < 0) {
            this.an = 0;
        } else {
            this.an = i;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void K(int i) {
        if (i < 0) {
            this.am = 0;
        } else {
            this.am = i;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void L(int i, int i2, int i3, float f) {
        this.D = i;
        this.I = i2;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        this.J = i3;
        this.K = f;
        if (f <= 0.0f || f >= 1.0f || i != 0) {
            return;
        }
        this.D = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void M(float f) {
        this.av[1] = f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void N(int i) {
        this.af = i;
        int i2 = this.am;
        if (i < i2) {
            this.af = i2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void O(boolean z, boolean z2) {
        int i;
        int i2;
        ksv ksvVar = this.o;
        boolean z3 = z & ksvVar.h;
        ksx ksxVar = this.p;
        boolean z4 = z2 & ksxVar.h;
        int i3 = ksvVar.i.f;
        int i4 = ksxVar.i.f;
        int i5 = ksvVar.j.f;
        int i6 = ksxVar.j.f;
        int i7 = i6 - i4;
        if (i5 - i3 < 0 || i7 < 0 || i3 == Integer.MIN_VALUE || i3 == Integer.MAX_VALUE || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE) {
            i5 = 0;
            i6 = 0;
            i3 = 0;
            i4 = 0;
        }
        if (z3) {
            this.aj = i3;
        }
        if (z4) {
            this.ak = i4;
        }
        if (this.ar == 8) {
            this.af = 0;
            this.ag = 0;
            return;
        }
        if (z3) {
            int i8 = i5 - i3;
            if (this.aA[0] == 1 && i8 < (i2 = this.af)) {
                i8 = i2;
            }
            this.af = i8;
            int i9 = this.am;
            if (i8 < i9) {
                this.af = i9;
            }
        }
        if (z4) {
            int i10 = i6 - i4;
            if (this.aA[1] == 1 && i10 < (i = this.ag)) {
                i10 = i;
            }
            this.ag = i10;
            int i11 = this.an;
            if (i10 < i11) {
                this.ag = i11;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean P() {
        return (this instanceof ksg) || (this instanceof ksd);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean Q(int i) {
        if (i == 0) {
            return (this.T.e != null ? 1 : 0) + (this.V.e != null ? 1 : 0) < 2;
        }
        return ((this.U.e != null ? 1 : 0) + (this.W.e != null ? 1 : 0)) + (this.X.e != null ? 1 : 0) < 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean R(int i, int i2) {
        kry kryVar;
        kry kryVar2;
        kry kryVar3;
        kry kryVar4;
        if (i == 0) {
            kry kryVar5 = this.T;
            kry kryVar6 = kryVar5.e;
            return kryVar6 != null && kryVar6.c && (kryVar4 = (kryVar3 = this.V).e) != null && kryVar4.c && (kryVar4.a() - kryVar3.b()) - (kryVar5.e.a() + kryVar5.b()) >= i2;
        }
        kry kryVar7 = this.U;
        kry kryVar8 = kryVar7.e;
        if (kryVar8 != null && kryVar8.c && (kryVar2 = (kryVar = this.W).e) != null && kryVar2.c && (kryVar2.a() - kryVar.b()) - (kryVar7.e.a() + kryVar7.b()) >= i2) {
            return true;
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean S() {
        kry kryVar = this.T;
        kry kryVar2 = kryVar.e;
        if (kryVar2 != null && kryVar2.e == kryVar) {
            return true;
        }
        kry kryVar3 = this.V;
        kry kryVar4 = kryVar3.e;
        return kryVar4 != null && kryVar4.e == kryVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean T() {
        kry kryVar = this.U;
        kry kryVar2 = kryVar.e;
        if (kryVar2 != null && kryVar2.e == kryVar) {
            return true;
        }
        kry kryVar3 = this.W;
        kry kryVar4 = kryVar3.e;
        return kryVar4 != null && kryVar4.e == kryVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean U() {
        return this.r && this.ar != 8;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public kry V(int i) {
        switch (i - 1) {
            case 1:
                return this.T;
            case 2:
                return this.U;
            case 3:
                return this.V;
            case 4:
                return this.W;
            case 5:
                return this.X;
            case 6:
                return this.aa;
            case 7:
                return this.Y;
            default:
                return this.Z;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int W(int i) {
        return i == 0 ? X() : Y();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int X() {
        return this.aA[0];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int Y() {
        return this.aA[1];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void Z(int i, krz krzVar, int i2, int i3) {
        int i4;
        boolean z;
        int i5 = 4;
        if (i == 7) {
            if (i2 != 7) {
                if (i2 == 2) {
                    i2 = 2;
                } else if (i2 != 4) {
                    if (i2 != 3) {
                        if (i2 != 5) {
                            return;
                        } else {
                            i2 = 5;
                        }
                    }
                    Z(3, krzVar, i2, 0);
                    Z(5, krzVar, i2, 0);
                    V(7).l(krzVar.V(i2), 0);
                    return;
                }
                Z(2, krzVar, i2, 0);
                Z(4, krzVar, i2, 0);
                V(7).l(krzVar.V(i2), 0);
                return;
            }
            kry kryVarV = V(2);
            kry kryVarV2 = V(4);
            kry kryVarV3 = V(3);
            kry kryVarV4 = V(5);
            boolean z2 = true;
            if ((kryVarV == null || !kryVarV.j()) && (kryVarV2 == null || !kryVarV2.j())) {
                Z(2, krzVar, 2, 0);
                Z(4, krzVar, 4, 0);
                z = true;
            } else {
                z = false;
            }
            if ((kryVarV3 == null || !kryVarV3.j()) && (kryVarV4 == null || !kryVarV4.j())) {
                Z(3, krzVar, 3, 0);
                Z(5, krzVar, 5, 0);
            } else {
                z2 = false;
            }
            if (z && z2) {
                V(7).l(krzVar.V(7), 0);
                return;
            } else if (z) {
                V(8).l(krzVar.V(8), 0);
                return;
            } else {
                if (z2) {
                    V(9).l(krzVar.V(9), 0);
                    return;
                }
                return;
            }
        }
        if (i == 8) {
            if (i2 == 2) {
                i4 = 2;
            } else if (i2 == 4) {
                i4 = 4;
            } else {
                i = 8;
            }
            kry kryVarV5 = V(2);
            kry kryVarV6 = krzVar.V(i4);
            kry kryVarV7 = V(4);
            kryVarV5.l(kryVarV6, 0);
            kryVarV7.l(kryVarV6, 0);
            V(8).l(kryVarV6, 0);
            return;
        }
        if (i == 9 && (i2 == 3 || i2 == 5)) {
            kry kryVarV8 = krzVar.V(i2);
            V(3).l(kryVarV8, 0);
            V(5).l(kryVarV8, 0);
            V(9).l(kryVarV8, 0);
            return;
        }
        if (i == 8 && i2 == 8) {
            V(2).l(krzVar.V(2), 0);
            V(4).l(krzVar.V(4), 0);
            V(8).l(krzVar.V(8), 0);
            return;
        }
        if (i == 9 && i2 == 9) {
            V(3).l(krzVar.V(3), 0);
            V(5).l(krzVar.V(5), 0);
            V(9).l(krzVar.V(9), 0);
            return;
        }
        kry kryVarV9 = V(i);
        kry kryVarV10 = krzVar.V(i2);
        if (kryVarV9.k(kryVarV10)) {
            if (i == 6) {
                kry kryVarV11 = V(3);
                kry kryVarV12 = V(5);
                if (kryVarV11 != null) {
                    kryVarV11.e();
                }
                if (kryVarV12 != null) {
                    kryVarV12.e();
                }
            } else if (i == 3 || i == 5) {
                kry kryVarV13 = V(6);
                if (kryVarV13 != null) {
                    kryVarV13.e();
                }
                kry kryVarV14 = V(7);
                if (kryVarV14.e != kryVarV10) {
                    kryVarV14.e();
                }
                kry kryVarC = V(i).c();
                kry kryVarV15 = V(9);
                if (kryVarV15.j()) {
                    kryVarC.e();
                    kryVarV15.e();
                }
            } else {
                if (i == 2) {
                    i5 = i;
                } else if (i == 4) {
                }
                kry kryVarV16 = V(7);
                if (kryVarV16.e != kryVarV10) {
                    kryVarV16.e();
                }
                kry kryVarC2 = V(i5).c();
                kry kryVarV17 = V(8);
                if (kryVarV17.j()) {
                    kryVarC2.e();
                    kryVarV17.e();
                }
            }
            kryVarV9.l(kryVarV10, i3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:405:0x0084 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0448 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0580  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0604  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x060b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x061b  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0626  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0649  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x064f  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0672  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x069e  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x06a1  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x06dd  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0703  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x070b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0163  */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21, types: [int] */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r13v44, types: [ksa] */
    /* JADX WARN: Type inference failed for: r16v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v12 */
    /* JADX WARN: Type inference failed for: r27v10 */
    /* JADX WARN: Type inference failed for: r27v11 */
    /* JADX WARN: Type inference failed for: r27v4 */
    /* JADX WARN: Type inference failed for: r27v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r27v9 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v69 */
    /* JADX WARN: Type inference failed for: r5v70 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(kqe kqeVar, boolean z) {
        kry kryVar;
        int i;
        boolean z2;
        ?? r12;
        ?? r20;
        krz krzVar;
        krz krzVar2;
        ?? r5;
        krz krzVar3;
        boolean z3;
        kqj kqjVar;
        boolean z4;
        boolean zT;
        int i2;
        int i3;
        float f;
        kqj kqjVar2;
        kry kryVar2;
        int i4;
        kqj kqjVar3;
        int i5;
        int i6;
        int i7;
        boolean z5;
        int i8;
        boolean z6;
        char c;
        boolean z7;
        boolean z8;
        kry kryVar3;
        kry kryVar4;
        kqj kqjVar4;
        kry kryVar5;
        kqj kqjVar5;
        kry kryVar6;
        kqj kqjVar6;
        kry kryVar7;
        kqj kqjVar7;
        int[] iArr;
        kqj kqjVar8;
        boolean z9;
        int i9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        kqj kqjVar9;
        kqj kqjVar10;
        kqj kqjVar11;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        kry kryVar8;
        int i15;
        kry kryVar9;
        ?? r27;
        kqj kqjVar12;
        kqj kqjVar13;
        kqe kqeVar2;
        ksx ksxVar;
        kry kryVar10;
        boolean z16;
        ksv ksvVar;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        float f2;
        boolean zS;
        ?? r122;
        ksv ksvVar2;
        ksx ksxVar2;
        kqe kqeVar3 = kqeVar;
        kry kryVar11 = this.T;
        kry kryVar12 = this.U;
        kqj kqjVarB = kqeVar3.b(kryVar11);
        kry kryVar13 = this.V;
        kqj kqjVarB2 = kqeVar3.b(kryVar13);
        kqj kqjVarB3 = kqeVar3.b(kryVar12);
        kry kryVar14 = this.W;
        kqj kqjVarB4 = kqeVar3.b(kryVar14);
        kry kryVar15 = this.X;
        kqj kqjVarB5 = kqeVar3.b(kryVar15);
        krz krzVar4 = this.ae;
        if (krzVar4 != null) {
            int[] iArr2 = krzVar4.aA;
            i = 0;
            z2 = iArr2[0] == 2;
            boolean z17 = iArr2[1] == 2;
            kryVar = kryVar15;
            int i22 = this.B;
            if (i22 == 1) {
                r12 = false;
            } else if (i22 != 2) {
                r12 = z17;
                if (i22 == 3) {
                }
            } else {
                z2 = false;
                r12 = z17;
            }
            if (this.ar != 8) {
                ArrayList arrayList = this.ac;
                r20 = 1;
                int size = arrayList.size();
                int i23 = i;
                while (true) {
                    if (i23 >= size) {
                        boolean[] zArr = this.ad;
                        if (!zArr[i] && !zArr[1]) {
                            return;
                        }
                    } else if (((kry) arrayList.get(i23)).i()) {
                        break;
                    } else {
                        i23++;
                    }
                }
            } else {
                r20 = 1;
            }
            if (this.a) {
                if (!this.w) {
                    if (z || (ksvVar2 = this.o) == null || (ksxVar2 = this.p) == null) {
                        z3 = r12;
                    } else {
                        ksp kspVar = ksvVar2.i;
                        z3 = r12;
                        if (kspVar.i && ksvVar2.j.i && ksxVar2.i.i && ksxVar2.j.i) {
                            kqeVar3.f(kqjVarB, kspVar.f);
                            kqeVar3.f(kqjVarB2, this.o.j.f);
                            kqeVar3.f(kqjVarB3, this.p.i.f);
                            kqeVar3.f(kqjVarB4, this.p.j.f);
                            kqeVar3.f(kqjVarB5, this.p.a.f);
                            if (this.ae != null) {
                                if (z2 && this.q[i] && !S()) {
                                    kqeVar3.g(kqeVar3.b(this.ae.V), kqjVarB2, i, 8);
                                }
                                if (z3 && this.q[r20] && !T()) {
                                    r5 = 0;
                                    kqeVar3.g(kqeVar3.b(this.ae.W), kqjVarB4, 0, 8);
                                    krzVar2 = this;
                                }
                            }
                            krzVar2 = this;
                        }
                        r5 = 0;
                    }
                    if (this.ae == null) {
                        if (c(0)) {
                            ((ksa) this.ae).b(this, 0);
                            zS = r20;
                            r122 = zS;
                        } else {
                            zS = S();
                            r122 = r20;
                        }
                        if (c(r122)) {
                            ((ksa) this.ae).b(this, r122);
                            zT = true;
                        } else {
                            zT = T();
                        }
                        if (!zS && z2 && this.ar != 8 && kryVar11.e == null && kryVar13.e == null) {
                            kqjVar = kqjVarB3;
                            kqeVar3.g(kqeVar3.b(this.ae.V), kqjVarB2, 0, 1);
                        } else {
                            kqjVar = kqjVarB3;
                        }
                        if (zT) {
                            z4 = zS;
                        } else if (z3) {
                            if (this.ar != 8 && kryVar12.e == null && kryVar14.e == null && kryVar == null) {
                                kqeVar3.g(kqeVar3.b(this.ae.W), kqjVarB4, 0, 1);
                            }
                            z4 = zS;
                            z3 = true;
                        } else {
                            z4 = zS;
                            z3 = false;
                        }
                    } else {
                        kqjVar = kqjVarB3;
                        z4 = false;
                        zT = false;
                    }
                    i2 = this.af;
                    i3 = this.am;
                    if (i2 >= i3) {
                        i3 = i2;
                    }
                    int i24 = this.ag;
                    int i25 = this.an;
                    int i26 = i24 < i25 ? i24 : i25;
                    int[] iArr3 = this.aA;
                    int i27 = iArr3[0];
                    boolean z18 = z4;
                    boolean z19 = i27 == 3;
                    int i28 = iArr3[1];
                    boolean z20 = i28 == 3;
                    int i29 = this.ai;
                    this.L = i29;
                    f = this.ah;
                    this.M = f;
                    int i30 = this.C;
                    int i31 = this.D;
                    if (f <= 0.0f) {
                        kqjVar2 = kqjVarB5;
                        if (this.ar != 8) {
                            if (i27 != 3) {
                                i16 = i27;
                            } else if (i30 == 0) {
                                i17 = 3;
                                i16 = 3;
                                if (i28 == 3) {
                                    kryVar2 = kryVar11;
                                    i18 = i28;
                                    i19 = i31;
                                } else if (i31 == 0) {
                                    i19 = 3;
                                    kryVar2 = kryVar11;
                                    i18 = 3;
                                } else {
                                    kryVar2 = kryVar11;
                                    i19 = i31;
                                    i18 = 3;
                                }
                                if (i16 == 3 || i18 != 3 || i17 != 3) {
                                    i20 = i17;
                                    i21 = i20;
                                } else if (i19 != 3) {
                                    i21 = i17;
                                    i20 = 3;
                                } else if (i29 == -1) {
                                    if (!z19 || z20) {
                                        if (!z19 && z20) {
                                            this.L = 1;
                                            this.M = 1.0f / f;
                                        }
                                        if (this.L == 1 && (!kryVar2.j() || !kryVar13.j())) {
                                            this.L = 0;
                                        }
                                        if (this.L == -1 && (!kryVar12.j() || !kryVar14.j() || !kryVar2.j() || !kryVar13.j())) {
                                            if (!kryVar12.j() && kryVar14.j()) {
                                                this.L = 0;
                                            } else if (kryVar2.j() && kryVar13.j()) {
                                                this.M = 1.0f / this.M;
                                                this.L = 1;
                                            }
                                        }
                                        i29 = this.L;
                                        if (i29 != -1) {
                                            kqj kqjVar14 = kqjVar;
                                            i7 = i19;
                                            kqjVar3 = kqjVar14;
                                            i6 = i17;
                                            i4 = i29;
                                            i5 = i26;
                                            z5 = true;
                                            int[] iArr4 = this.E;
                                            iArr4[0] = i6;
                                            iArr4[1] = i7;
                                            if (z5) {
                                                i8 = -1;
                                            } else {
                                                if (i29 != 0) {
                                                    i8 = -1;
                                                    if (i29 == -1) {
                                                    }
                                                    if (z5 || !(i4 == 1 || i4 == i8)) {
                                                        c = 0;
                                                        z7 = false;
                                                    } else {
                                                        c = 0;
                                                        z7 = true;
                                                    }
                                                    z8 = iArr3[c] != 2 && (this instanceof ksa);
                                                    if (true == z8) {
                                                        i3 = 0;
                                                    }
                                                    kryVar3 = this.aa;
                                                    boolean z21 = !kryVar3.j();
                                                    boolean[] zArr2 = this.ad;
                                                    boolean z22 = zArr2[0];
                                                    boolean z23 = zArr2[1];
                                                    if (this.z != 2 || this.a) {
                                                        kryVar4 = kryVar3;
                                                    } else {
                                                        if (!z || (ksvVar = this.o) == null) {
                                                            kryVar4 = kryVar3;
                                                        } else {
                                                            ksp kspVar2 = ksvVar.i;
                                                            kryVar4 = kryVar3;
                                                            if (kspVar2.i && ksvVar.j.i) {
                                                                kqeVar3.f(kqjVarB, kspVar2.f);
                                                                kqeVar3.f(kqjVarB2, this.o.j.f);
                                                                if (this.ae != null) {
                                                                    if (z2) {
                                                                        if (this.q[0] && !S()) {
                                                                            kqeVar3.g(kqeVar3.b(this.ae.V), kqjVarB2, 0, 8);
                                                                        }
                                                                        kqjVar7 = kqjVarB;
                                                                        kqjVar6 = kqjVar3;
                                                                        z10 = zT;
                                                                        kryVar5 = kryVar;
                                                                        kryVar7 = kryVar12;
                                                                        z11 = z18;
                                                                        kryVar6 = kryVar14;
                                                                        kqjVar5 = kqjVarB4;
                                                                        kqjVar4 = kqjVar2;
                                                                        z14 = true;
                                                                    } else {
                                                                        kqjVar7 = kqjVarB;
                                                                        kqjVar6 = kqjVar3;
                                                                        z10 = zT;
                                                                        kryVar5 = kryVar;
                                                                        kryVar7 = kryVar12;
                                                                        z11 = z18;
                                                                        kryVar6 = kryVar14;
                                                                        kqjVar5 = kqjVarB4;
                                                                        kqjVar4 = kqjVar2;
                                                                        z14 = false;
                                                                    }
                                                                    kqjVar8 = kqjVarB2;
                                                                    z15 = z21;
                                                                    z12 = z3;
                                                                    iArr = iArr3;
                                                                    i9 = i6;
                                                                    if (z || (ksxVar = this.p) == null) {
                                                                        kqjVar9 = kqjVar6;
                                                                        kqjVar10 = kqjVar5;
                                                                        kqjVar11 = kqjVar4;
                                                                        i10 = 0;
                                                                        i11 = 1;
                                                                        i12 = 8;
                                                                        i13 = 1;
                                                                        if (this.A != 2 || i13 == 0 || this.w) {
                                                                            krzVar2 = this;
                                                                            kqjVar12 = kqjVar9;
                                                                            kqjVar13 = kqjVar10;
                                                                        } else {
                                                                            int i32 = (iArr[i11] == 2 || !(this instanceof ksa)) ? i10 : i11;
                                                                            int i33 = i11 != i32 ? i10 : i5;
                                                                            krz krzVar5 = this.ae;
                                                                            kqj kqjVarB6 = krzVar5 == null ? kqeVar3.b(krzVar5.W) : null;
                                                                            krz krzVar6 = this.ae;
                                                                            kqj kqjVarB7 = krzVar6 != null ? kqeVar3.b(krzVar6.U) : null;
                                                                            i14 = this.al;
                                                                            int i34 = i11;
                                                                            if (i14 <= 0 || this.ar == i12) {
                                                                                kryVar8 = kryVar5;
                                                                                if (kryVar8.e == null) {
                                                                                    kqeVar3.m(kqjVar11, kqjVar9, i14, i12);
                                                                                    kqeVar3.m(kqjVar11, kqeVar3.b(kryVar8.e), kryVar8.b(), i12);
                                                                                    if (z12) {
                                                                                        kryVar9 = kryVar6;
                                                                                        kqeVar3.g(kqjVarB6, kqeVar3.b(kryVar9), i10, 5);
                                                                                    } else {
                                                                                        kryVar9 = kryVar6;
                                                                                    }
                                                                                    i15 = i10;
                                                                                    r27 = i15;
                                                                                } else {
                                                                                    i15 = i10;
                                                                                    kryVar9 = kryVar6;
                                                                                    if (this.ar == i12) {
                                                                                        kqeVar3.m(kqjVar11, kqjVar9, kryVar8.b(), i12);
                                                                                        r27 = z15;
                                                                                    } else {
                                                                                        kqeVar3.m(kqjVar11, kqjVar9, i14, i12);
                                                                                        r27 = z15;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                i15 = i10;
                                                                                kryVar9 = kryVar6;
                                                                                r27 = z15;
                                                                            }
                                                                            boolean z24 = this.q[i34];
                                                                            int i35 = iArr[i34];
                                                                            kry kryVar16 = kryVar9;
                                                                            int i36 = this.ak;
                                                                            int i37 = this.an;
                                                                            int i38 = this.N[i34];
                                                                            float f3 = this.ap;
                                                                            ?? r16 = i32;
                                                                            ?? r18 = iArr[i15] != 3 ? i34 : i15;
                                                                            kqjVar12 = kqjVar9;
                                                                            kqjVar13 = kqjVar10;
                                                                            ae(kqeVar, false, z12, z14, z24, kqjVarB7, kqjVarB6, i35, r16, kryVar7, kryVar16, i36, i33, i37, i38, f3, z7, r18, z10, z11, z23, i7, i9, this.I, this.J, this.K, r27);
                                                                            krzVar2 = this;
                                                                        }
                                                                        if (!z5) {
                                                                            kqeVar2 = kqeVar;
                                                                            if (kryVar4.j()) {
                                                                                kry kryVar17 = kryVar4;
                                                                                krz krzVar7 = kryVar17.e.d;
                                                                                float radians = (float) Math.toRadians(krzVar2.O + 90.0f);
                                                                                int iB = kryVar17.b();
                                                                                kqj kqjVarB8 = kqeVar2.b(krzVar2.V(2));
                                                                                kqj kqjVarB9 = kqeVar2.b(krzVar2.V(3));
                                                                                kqj kqjVarB10 = kqeVar2.b(krzVar2.V(4));
                                                                                kqj kqjVarB11 = kqeVar2.b(krzVar2.V(5));
                                                                                kqj kqjVarB12 = kqeVar2.b(krzVar7.V(2));
                                                                                kqj kqjVarB13 = kqeVar2.b(krzVar7.V(3));
                                                                                kqj kqjVarB14 = kqeVar2.b(krzVar7.V(4));
                                                                                kqj kqjVarB15 = kqeVar2.b(krzVar7.V(5));
                                                                                kqc kqcVarA = kqeVar2.a();
                                                                                double d = iB;
                                                                                double d2 = radians;
                                                                                kqcVarA.j(kqjVarB9, kqjVarB11, kqjVarB13, kqjVarB15, (float) (Math.sin(d2) * d));
                                                                                kqeVar2.e(kqcVarA);
                                                                                kqc kqcVarA2 = kqeVar2.a();
                                                                                kqcVarA2.j(kqjVarB8, kqjVarB10, kqjVarB12, kqjVarB14, (float) (Math.cos(d2) * d));
                                                                                kqeVar2.e(kqcVarA2);
                                                                            }
                                                                            r5 = 0;
                                                                        } else if (krzVar2.L == 1) {
                                                                            kqeVar.n(kqjVar13, kqjVar12, kqjVar8, kqjVar7, krzVar2.M);
                                                                            kqeVar2 = kqeVar;
                                                                            if (kryVar4.j()) {
                                                                            }
                                                                            r5 = 0;
                                                                        } else {
                                                                            kqeVar.n(kqjVar8, kqjVar7, kqjVar13, kqjVar12, krzVar2.M);
                                                                            kqeVar2 = kqeVar;
                                                                            if (kryVar4.j()) {
                                                                            }
                                                                            r5 = 0;
                                                                        }
                                                                    } else {
                                                                        ksp kspVar3 = ksxVar.i;
                                                                        if (kspVar3.i && ksxVar.j.i) {
                                                                            int i39 = kspVar3.f;
                                                                            kqjVar9 = kqjVar6;
                                                                            kqeVar3.f(kqjVar9, i39);
                                                                            kqjVar10 = kqjVar5;
                                                                            kqeVar3.f(kqjVar10, this.p.j.f);
                                                                            kqjVar11 = kqjVar4;
                                                                            kqeVar3.f(kqjVar11, this.p.a.f);
                                                                            krz krzVar8 = this.ae;
                                                                            if (krzVar8 == null || z10 || !z12) {
                                                                                i10 = 0;
                                                                                i11 = 1;
                                                                            } else {
                                                                                i11 = 1;
                                                                                i11 = 1;
                                                                                if (this.q[1]) {
                                                                                    i10 = 0;
                                                                                    i12 = 8;
                                                                                    kqeVar3.g(kqeVar3.b(krzVar8.W), kqjVar10, 0, 8);
                                                                                    i13 = i10;
                                                                                } else {
                                                                                    i10 = 0;
                                                                                }
                                                                            }
                                                                            i12 = 8;
                                                                            i13 = i10;
                                                                        }
                                                                        if (this.A != 2) {
                                                                            if (iArr[i11] == 2) {
                                                                                if (i11 != i32) {
                                                                                }
                                                                                krz krzVar52 = this.ae;
                                                                                if (krzVar52 == null) {
                                                                                }
                                                                                krz krzVar62 = this.ae;
                                                                                if (krzVar62 != null) {
                                                                                }
                                                                                i14 = this.al;
                                                                                int i342 = i11;
                                                                                if (i14 <= 0) {
                                                                                    kryVar8 = kryVar5;
                                                                                    if (kryVar8.e == null) {
                                                                                    }
                                                                                    boolean z242 = this.q[i342];
                                                                                    int i352 = iArr[i342];
                                                                                    kry kryVar162 = kryVar9;
                                                                                    int i362 = this.ak;
                                                                                    int i372 = this.an;
                                                                                    int i382 = this.N[i342];
                                                                                    float f32 = this.ap;
                                                                                    ?? r162 = i32;
                                                                                    if (iArr[i15] != 3) {
                                                                                    }
                                                                                    kqjVar12 = kqjVar9;
                                                                                    kqjVar13 = kqjVar10;
                                                                                    ae(kqeVar, false, z12, z14, z242, kqjVarB7, kqjVarB6, i352, r162, kryVar7, kryVar162, i362, i33, i372, i382, f32, z7, r18, z10, z11, z23, i7, i9, this.I, this.J, this.K, r27);
                                                                                    krzVar2 = this;
                                                                                    if (!z5) {
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        krz krzVar9 = this.ae;
                                                        kqj kqjVarB16 = krzVar9 != null ? kqeVar3.b(krzVar9.V) : null;
                                                        krz krzVar10 = this.ae;
                                                        kqj kqjVarB17 = krzVar10 != null ? kqeVar3.b(krzVar10.T) : null;
                                                        boolean z25 = this.q[0];
                                                        z11 = z18;
                                                        boolean z26 = z21;
                                                        int i40 = iArr3[0];
                                                        z10 = zT;
                                                        int i41 = this.aj;
                                                        kqjVar7 = kqjVarB;
                                                        z13 = z2;
                                                        int i42 = this.am;
                                                        int i43 = this.N[0];
                                                        float f4 = this.ao;
                                                        kqj kqjVar15 = kqjVarB16;
                                                        if (iArr3[1] == 3) {
                                                            kryVar10 = kryVar;
                                                            z16 = true;
                                                        } else {
                                                            kryVar10 = kryVar;
                                                            z16 = false;
                                                        }
                                                        kryVar7 = kryVar12;
                                                        kqjVar6 = kqjVar3;
                                                        kryVar6 = kryVar14;
                                                        kqjVar5 = kqjVarB4;
                                                        kqjVar4 = kqjVar2;
                                                        kryVar5 = kryVar10;
                                                        kqjVar8 = kqjVarB2;
                                                        z12 = z3;
                                                        iArr = iArr3;
                                                        i9 = i6;
                                                        kqeVar3 = kqeVar;
                                                        ae(kqeVar3, true, z13, z12, z25, kqjVarB17, kqjVar15, i40, z8, kryVar2, kryVar13, i41, i3, i42, i43, f4, z6, z16, z11, z10, z22, i9, i7, this.F, this.G, this.H, z26);
                                                        z9 = z26;
                                                        z14 = z13;
                                                        z15 = z9;
                                                        if (z) {
                                                            kqjVar9 = kqjVar6;
                                                            kqjVar10 = kqjVar5;
                                                            kqjVar11 = kqjVar4;
                                                            i10 = 0;
                                                            i11 = 1;
                                                            i12 = 8;
                                                            i13 = 1;
                                                            if (this.A != 2) {
                                                            }
                                                        }
                                                    }
                                                    kqjVar7 = kqjVarB;
                                                    kqjVar6 = kqjVar3;
                                                    z10 = zT;
                                                    z13 = z2;
                                                    kryVar5 = kryVar;
                                                    kryVar7 = kryVar12;
                                                    z11 = z18;
                                                    kryVar6 = kryVar14;
                                                    kqjVar5 = kqjVarB4;
                                                    kqjVar4 = kqjVar2;
                                                    kqjVar8 = kqjVarB2;
                                                    z9 = z21;
                                                    z12 = z3;
                                                    iArr = iArr3;
                                                    i9 = i6;
                                                    z14 = z13;
                                                    z15 = z9;
                                                    if (z) {
                                                    }
                                                } else {
                                                    i8 = -1;
                                                }
                                                z6 = true;
                                                if (z5) {
                                                    c = 0;
                                                    z7 = false;
                                                    if (iArr3[c] != 2) {
                                                        if (true == z8) {
                                                        }
                                                        kryVar3 = this.aa;
                                                        boolean z212 = !kryVar3.j();
                                                        boolean[] zArr22 = this.ad;
                                                        boolean z222 = zArr22[0];
                                                        boolean z232 = zArr22[1];
                                                        if (this.z != 2) {
                                                            kryVar4 = kryVar3;
                                                            kqjVar7 = kqjVarB;
                                                            kqjVar6 = kqjVar3;
                                                            z10 = zT;
                                                            z13 = z2;
                                                            kryVar5 = kryVar;
                                                            kryVar7 = kryVar12;
                                                            z11 = z18;
                                                            kryVar6 = kryVar14;
                                                            kqjVar5 = kqjVarB4;
                                                            kqjVar4 = kqjVar2;
                                                            kqjVar8 = kqjVarB2;
                                                            z9 = z212;
                                                            z12 = z3;
                                                            iArr = iArr3;
                                                            i9 = i6;
                                                            z14 = z13;
                                                            z15 = z9;
                                                            if (z) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            z6 = false;
                                            if (z5) {
                                            }
                                        } else {
                                            int i44 = this.F;
                                            if (i44 > 0 && this.I == 0) {
                                                this.L = 0;
                                                kqj kqjVar16 = kqjVar;
                                                i7 = i19;
                                                kqjVar3 = kqjVar16;
                                                i6 = i17;
                                                i5 = i26;
                                                i4 = 0;
                                                i29 = 0;
                                            } else if (i44 == 0 && this.I > 0) {
                                                this.M = 1.0f / this.M;
                                                this.L = 1;
                                                kqj kqjVar17 = kqjVar;
                                                i7 = i19;
                                                kqjVar3 = kqjVar17;
                                                i6 = i17;
                                                i5 = i26;
                                                i4 = 1;
                                                i29 = 1;
                                            }
                                            z5 = true;
                                            int[] iArr42 = this.E;
                                            iArr42[0] = i6;
                                            iArr42[1] = i7;
                                            if (z5) {
                                            }
                                            z6 = false;
                                            if (z5) {
                                            }
                                        }
                                    } else {
                                        this.L = 0;
                                        if (kryVar12.j() || !kryVar14.j()) {
                                            this.L = 1;
                                        } else if (this.L == 1) {
                                            this.L = 0;
                                        }
                                        if (this.L == -1) {
                                            if (!kryVar12.j()) {
                                                if (kryVar2.j()) {
                                                    this.M = 1.0f / this.M;
                                                    this.L = 1;
                                                }
                                            }
                                        }
                                        i29 = this.L;
                                        if (i29 != -1) {
                                        }
                                    }
                                } else if (i29 == 0) {
                                    if (kryVar12.j()) {
                                    }
                                    this.L = 1;
                                    if (this.L == -1) {
                                    }
                                    i29 = this.L;
                                    if (i29 != -1) {
                                    }
                                }
                                if (i16 != 3 && i20 == 3) {
                                    this.L = 0;
                                    int i45 = (int) (f * i24);
                                    if (i18 != 3) {
                                        kqj kqjVar18 = kqjVar;
                                        i7 = i19;
                                        kqjVar3 = kqjVar18;
                                        i3 = i45;
                                        i5 = i26;
                                        i4 = 0;
                                        i29 = 0;
                                        i6 = 4;
                                    } else {
                                        kqj kqjVar19 = kqjVar;
                                        i7 = i19;
                                        kqjVar3 = kqjVar19;
                                        i3 = i45;
                                        i6 = i21;
                                        i4 = 0;
                                        i29 = 0;
                                    }
                                } else if (i18 == 3 || i19 != 3) {
                                    kqj kqjVar20 = kqjVar;
                                    i7 = i19;
                                    kqjVar3 = kqjVar20;
                                    i4 = i29;
                                    i6 = i21;
                                } else {
                                    this.L = 1;
                                    if (i29 == -1) {
                                        f2 = 1.0f / f;
                                        this.M = f2;
                                    } else {
                                        f2 = f;
                                    }
                                    int i46 = (int) (f2 * i2);
                                    if (i16 != 3) {
                                        kqjVar3 = kqjVar;
                                        i6 = i21;
                                        i4 = 1;
                                        i7 = 4;
                                        z5 = false;
                                    } else {
                                        kqj kqjVar21 = kqjVar;
                                        i7 = i19;
                                        kqjVar3 = kqjVar21;
                                        i6 = i21;
                                        i4 = 1;
                                        z5 = true;
                                    }
                                    i5 = i46;
                                    i29 = 1;
                                    int[] iArr422 = this.E;
                                    iArr422[0] = i6;
                                    iArr422[1] = i7;
                                    if (z5) {
                                    }
                                    z6 = false;
                                    if (z5) {
                                    }
                                }
                                z5 = true;
                                i5 = i26;
                                int[] iArr4222 = this.E;
                                iArr4222[0] = i6;
                                iArr4222[1] = i7;
                                if (z5) {
                                }
                                z6 = false;
                                if (z5) {
                                }
                            } else {
                                i16 = 3;
                            }
                            i17 = i30;
                            if (i28 == 3) {
                            }
                            if (i16 == 3) {
                                i20 = i17;
                                i21 = i20;
                                if (i16 != 3) {
                                    if (i18 == 3) {
                                    }
                                    kqj kqjVar202 = kqjVar;
                                    i7 = i19;
                                    kqjVar3 = kqjVar202;
                                    i4 = i29;
                                    i6 = i21;
                                    z5 = true;
                                    i5 = i26;
                                    int[] iArr42222 = this.E;
                                    iArr42222[0] = i6;
                                    iArr42222[1] = i7;
                                    if (z5) {
                                    }
                                    z6 = false;
                                    if (z5) {
                                    }
                                }
                            }
                        }
                        z5 = false;
                        int[] iArr422222 = this.E;
                        iArr422222[0] = i6;
                        iArr422222[1] = i7;
                        if (z5) {
                        }
                        z6 = false;
                        if (z5) {
                        }
                    } else {
                        kqjVar2 = kqjVarB5;
                    }
                    kryVar2 = kryVar11;
                    i4 = i29;
                    kqjVar3 = kqjVar;
                    i5 = i26;
                    i6 = i30;
                    i7 = i31;
                    z5 = false;
                    int[] iArr4222222 = this.E;
                    iArr4222222[0] = i6;
                    iArr4222222[1] = i7;
                    if (z5) {
                    }
                    z6 = false;
                    if (z5) {
                    }
                }
                krzVar2.a = r5;
                krzVar2.w = r5;
            }
            kqeVar3.f(kqjVarB, this.aj);
            kqeVar3.f(kqjVarB2, this.aj + this.af);
            if (z2 && (krzVar = this.ae) != null) {
                ksa ksaVar = (ksa) krzVar;
                WeakReference weakReference = ksaVar.aG;
                if (weakReference == null || weakReference.get() == null || kryVar11.a() > ((kry) ksaVar.aG.get()).a()) {
                    ksaVar.aG = new WeakReference(kryVar11);
                }
                WeakReference weakReference2 = ksaVar.aI;
                if (weakReference2 == null || weakReference2.get() == null || kryVar13.a() > ((kry) ksaVar.aI.get()).a()) {
                    ksaVar.aI = new WeakReference(kryVar13);
                }
            }
            if (this.w) {
                kqeVar3.f(kqjVarB3, this.ak);
                kqeVar3.f(kqjVarB4, this.ak + this.ag);
                if (kryVar.i()) {
                    kqeVar3.f(kqjVarB5, this.ak + this.al);
                }
                if (r12 != false && (krzVar3 = this.ae) != null) {
                    ksa ksaVar2 = (ksa) krzVar3;
                    WeakReference weakReference3 = ksaVar2.aF;
                    if (weakReference3 == null || weakReference3.get() == null || kryVar12.a() > ((kry) ksaVar2.aF.get()).a()) {
                        ksaVar2.aF = new WeakReference(kryVar12);
                    }
                    WeakReference weakReference4 = ksaVar2.aH;
                    if (weakReference4 == null || weakReference4.get() == null || kryVar14.a() > ((kry) ksaVar2.aH.get()).a()) {
                        ksaVar2.aH = new WeakReference(kryVar14);
                    }
                }
            }
            if (!this.a && this.w) {
                krzVar2 = this;
                r5 = i;
            }
            krzVar2.a = r5;
            krzVar2.w = r5;
        }
        kryVar = kryVar15;
        i = 0;
        int i47 = i;
        z2 = i47 == true ? 1 : 0;
        r12 = i47;
        if (this.ar != 8) {
        }
        if (this.a) {
        }
        if (this.w) {
        }
        if (!this.a) {
            if (z) {
                z3 = r12;
                if (this.ae == null) {
                }
                i2 = this.af;
                i3 = this.am;
                if (i2 >= i3) {
                }
                int i242 = this.ag;
                int i252 = this.an;
                if (i242 < i252) {
                }
                int[] iArr32 = this.aA;
                int i272 = iArr32[0];
                boolean z182 = z4;
                if (i272 == 3) {
                }
                int i282 = iArr32[1];
                if (i282 == 3) {
                }
                int i292 = this.ai;
                this.L = i292;
                f = this.ah;
                this.M = f;
                int i302 = this.C;
                int i312 = this.D;
                if (f <= 0.0f) {
                }
                kryVar2 = kryVar11;
                i4 = i292;
                kqjVar3 = kqjVar;
                i5 = i26;
                i6 = i302;
                i7 = i312;
                z5 = false;
                int[] iArr42222222 = this.E;
                iArr42222222[0] = i6;
                iArr42222222[1] = i7;
                if (z5) {
                }
                z6 = false;
                if (z5) {
                }
            }
        }
        krzVar2.a = r5;
        krzVar2.w = r5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void aa(int i, krz krzVar, int i2, int i3, int i4) {
        V(i).n(krzVar.V(i2), i3, i4, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void ab(int i) {
        this.aA[0] = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void ac(int i) {
        this.aA[1] = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void ad(boolean z) {
        int i;
        ksx ksxVar;
        ksv ksvVar;
        int iO = kqe.o(this.T);
        int iO2 = kqe.o(this.U);
        int iO3 = kqe.o(this.V);
        int iO4 = kqe.o(this.W);
        if (z && (ksvVar = this.o) != null) {
            ksp kspVar = ksvVar.i;
            if (kspVar.i) {
                ksp kspVar2 = ksvVar.j;
                if (kspVar2.i) {
                    iO = kspVar.f;
                    iO3 = kspVar2.f;
                }
            }
        }
        if (z && (ksxVar = this.p) != null) {
            ksp kspVar3 = ksxVar.i;
            if (kspVar3.i) {
                ksp kspVar4 = ksxVar.j;
                if (kspVar4.i) {
                    iO2 = kspVar3.f;
                    iO4 = kspVar4.f;
                }
            }
        }
        if (iO3 - iO < 0 || iO4 - iO2 < 0 || iO == Integer.MIN_VALUE || iO == Integer.MAX_VALUE || iO2 == Integer.MIN_VALUE || iO2 == Integer.MAX_VALUE || iO3 == Integer.MIN_VALUE || iO3 == Integer.MAX_VALUE || iO4 == Integer.MIN_VALUE || iO4 == Integer.MAX_VALUE) {
            iO = 0;
            iO2 = 0;
            iO3 = 0;
            iO4 = 0;
        }
        this.aj = iO;
        this.ak = iO2;
        if (this.ar == 8) {
            this.af = 0;
            this.ag = 0;
            return;
        }
        int i2 = iO3 - iO;
        int[] iArr = this.aA;
        int i3 = iArr[0];
        if (i3 == 1) {
            int i4 = this.af;
            if (i2 < i4) {
                i2 = i4;
            }
            i3 = 1;
        }
        int i5 = iO4 - iO2;
        if (iArr[1] == 1 && i5 < (i = this.ag)) {
            i5 = i;
        }
        this.af = i2;
        this.ag = i5;
        int i6 = this.an;
        if (i5 < i6) {
            this.ag = i6;
        }
        int i7 = this.am;
        if (i2 < i7) {
            this.af = i7;
        } else {
            i7 = i2;
        }
        int i8 = this.G;
        if (i8 > 0 && i3 == 3) {
            this.af = Math.min(i7, i8);
        }
        int i9 = this.J;
        if (i9 > 0 && iArr[1] == 3) {
            this.ag = Math.min(this.ag, i9);
        }
        int i10 = this.af;
        if (i2 != i10) {
            this.s = i10;
        }
        int i11 = this.ag;
        if (i5 != i11) {
            this.t = i11;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean ay() {
        return this.ar != 8;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean e() {
        if (this.a) {
            return true;
        }
        return this.T.c && this.V.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean f() {
        if (this.w) {
            return true;
        }
        return this.U.c && this.W.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int g() {
        return l() + this.ag;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int h() {
        if (this.ar == 8) {
            return 0;
        }
        return this.ag;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int i() {
        return k() + this.af;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int j() {
        if (this.ar == 8) {
            return 0;
        }
        return this.af;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int k() {
        krz krzVar = this.ae;
        return (krzVar == null || !(krzVar instanceof ksa)) ? this.aj : ((ksa) krzVar).g + this.aj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int l() {
        krz krzVar = this.ae;
        return (krzVar == null || !(krzVar instanceof ksa)) ? this.ak : ((ksa) krzVar).h + this.ak;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final krz m(int i) {
        kry kryVar;
        kry kryVar2;
        if (i == 0) {
            kry kryVar3 = this.V;
            kryVar2 = kryVar3.e;
            if (kryVar2 == null || kryVar2.e != kryVar3) {
                return null;
            }
        } else if (i != 1 || (kryVar2 = (kryVar = this.W).e) == null || kryVar2.e != kryVar) {
            return null;
        }
        return kryVar2.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final krz n(int i) {
        kry kryVar;
        kry kryVar2;
        if (i == 0) {
            kry kryVar3 = this.T;
            kryVar2 = kryVar3.e;
            if (kryVar2 == null || kryVar2.e != kryVar3) {
                return null;
            }
        } else if (i != 1 || (kryVar2 = (kryVar = this.U).e) == null || kryVar2.e != kryVar) {
            return null;
        }
        return kryVar2.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final kta o(int i) {
        if (i == 0) {
            return this.o;
        }
        if (i == 1) {
            return this.p;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void p(ksa ksaVar, kqe kqeVar, HashSet hashSet, int i, boolean z) {
        if (z) {
            if (!hashSet.contains(this)) {
                return;
            }
            ksf.a(ksaVar, kqeVar, this);
            hashSet.remove(this);
            a(kqeVar, ksaVar.aj(64));
        }
        if (i == 0) {
            HashSet hashSet2 = this.T.a;
            if (hashSet2 != null) {
                Iterator it = hashSet2.iterator();
                while (it.hasNext()) {
                    ((kry) it.next()).d.p(ksaVar, kqeVar, hashSet, 0, true);
                }
            }
            HashSet hashSet3 = this.V.a;
            if (hashSet3 != null) {
                Iterator it2 = hashSet3.iterator();
                while (it2.hasNext()) {
                    ((kry) it2.next()).d.p(ksaVar, kqeVar, hashSet, 0, true);
                }
                return;
            }
            return;
        }
        HashSet hashSet4 = this.U.a;
        if (hashSet4 != null) {
            Iterator it3 = hashSet4.iterator();
            while (it3.hasNext()) {
                ((kry) it3.next()).d.p(ksaVar, kqeVar, hashSet, 1, true);
            }
        }
        HashSet hashSet5 = this.W.a;
        if (hashSet5 != null) {
            Iterator it4 = hashSet5.iterator();
            while (it4.hasNext()) {
                ((kry) it4.next()).d.p(ksaVar, kqeVar, hashSet, 1, true);
            }
        }
        HashSet hashSet6 = this.X.a;
        if (hashSet6 != null) {
            Iterator it5 = hashSet6.iterator();
            while (it5.hasNext()) {
                ((kry) it5.next()).d.p(ksaVar, kqeVar, hashSet, 1, true);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void q(kry kryVar, kry kryVar2, int i) {
        if (kryVar.d == this) {
            Z(kryVar.i, kryVar2.d, kryVar2.i, i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void r(krz krzVar, float f, int i) {
        aa(7, krzVar, 7, i, 0);
        this.O = f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void s(kqe kqeVar) {
        kqeVar.b(this.T);
        kqeVar.b(this.U);
        kqeVar.b(this.V);
        kqeVar.b(this.W);
        if (this.al > 0) {
            kqeVar.b(this.X);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void t() {
        if (this.o == null) {
            this.o = new ksv(this);
        }
        if (this.p == null) {
            this.p = new ksx(this);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String toString() {
        String str = "";
        StringBuilder sb = new StringBuilder("");
        if (this.as != null) {
            str = "id: " + this.as + " ";
        }
        sb.append(str);
        sb.append("(");
        sb.append(this.aj);
        sb.append(", ");
        sb.append(this.ak);
        sb.append(") - (");
        sb.append(this.af);
        sb.append(" x ");
        sb.append(this.ag);
        sb.append(")");
        return sb.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void u() {
        this.T.e();
        this.U.e();
        this.V.e();
        this.W.e();
        this.X.e();
        this.Y.e();
        this.Z.e();
        this.aa.e();
        this.ae = null;
        this.O = Float.NaN;
        this.af = 0;
        this.ag = 0;
        this.ah = 0.0f;
        this.ai = -1;
        this.aj = 0;
        this.ak = 0;
        this.al = 0;
        this.am = 0;
        this.an = 0;
        this.ao = 0.5f;
        this.ap = 0.5f;
        int[] iArr = this.aA;
        iArr[0] = 1;
        iArr[1] = 1;
        this.aq = null;
        this.ar = 0;
        this.at = 0;
        this.au = 0;
        float[] fArr = this.av;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.z = -1;
        this.A = -1;
        int[] iArr2 = this.N;
        iArr2[0] = Integer.MAX_VALUE;
        iArr2[1] = Integer.MAX_VALUE;
        this.C = 0;
        this.D = 0;
        this.H = 1.0f;
        this.K = 1.0f;
        this.G = Alert.DURATION_SHOW_INDEFINITELY;
        this.J = Alert.DURATION_SHOW_INDEFINITELY;
        this.F = 0;
        this.I = 0;
        this.L = -1;
        this.M = 1.0f;
        boolean[] zArr = this.q;
        zArr[0] = true;
        zArr[1] = true;
        this.Q = false;
        boolean[] zArr2 = this.ad;
        zArr2[0] = false;
        zArr2[1] = false;
        this.r = true;
        int[] iArr3 = this.E;
        iArr3[0] = 0;
        iArr3[1] = 0;
        this.s = -1;
        this.t = -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void v() {
        krz krzVar = this.ae;
        if (krzVar != null && (krzVar instanceof ksa)) {
        }
        ArrayList arrayList = this.ac;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((kry) arrayList.get(i)).e();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void w() {
        this.a = false;
        this.w = false;
        this.x = false;
        this.y = false;
        ArrayList arrayList = this.ac;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            kry kryVar = (kry) arrayList.get(i);
            kryVar.c = false;
            kryVar.b = 0;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void x(kqd kqdVar) {
        this.T.m();
        this.U.m();
        this.V.m();
        this.W.m();
        this.X.m();
        this.aa.m();
        this.Y.m();
        this.Z.m();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void y(int i) {
        this.al = i;
        this.P = i > 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0089 A[PHI: r0
      0x0089: PHI (r0v2 int) = (r0v1 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int) binds: [B:47:0x0089, B:37:0x0082, B:25:0x0054, B:27:0x005a, B:29:0x0066, B:31:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0089 -> B:41:0x008a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z(String str) throws NumberFormatException {
        int i;
        float fAbs;
        int i2 = 0;
        if (str == null || str.length() == 0) {
            this.ah = 0.0f;
            return;
        }
        int length = str.length();
        int iIndexOf = str.indexOf(44);
        if (iIndexOf <= 0 || iIndexOf >= length - 1) {
            i = -1;
        } else {
            String strSubstring = str.substring(0, iIndexOf);
            i = iIndexOf + 1;
            i = strSubstring.equalsIgnoreCase("W") ? 0 : strSubstring.equalsIgnoreCase("H") ? 1 : -1;
        }
        int iIndexOf2 = str.indexOf(58);
        if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
            String strSubstring2 = str.substring(i);
            fAbs = strSubstring2.length() > 0 ? Float.parseFloat(strSubstring2) : i2;
        } else {
            String strSubstring3 = str.substring(i, iIndexOf2);
            String strSubstring4 = str.substring(iIndexOf2 + 1);
            if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                float f = Float.parseFloat(strSubstring3);
                float f2 = Float.parseFloat(strSubstring4);
                if (f > 0.0f && f2 > 0.0f) {
                    fAbs = i == 1 ? Math.abs(f2 / f) : Math.abs(f / f2);
                }
            }
        }
        i2 = (fAbs > i2 ? 1 : (fAbs == i2 ? 0 : -1));
        if (i2 > 0) {
            this.ah = fAbs;
            this.ai = i;
        }
    }

    public krz(int i, int i2) {
        this.l = false;
        this.o = null;
        this.p = null;
        this.q = new boolean[]{true, true};
        this.r = true;
        this.s = -1;
        this.t = -1;
        this.u = new krk(this);
        this.a = false;
        this.w = false;
        this.x = false;
        this.y = false;
        this.z = -1;
        this.A = -1;
        this.B = 0;
        this.C = 0;
        this.D = 0;
        this.E = new int[2];
        this.F = 0;
        this.G = 0;
        this.H = 1.0f;
        this.I = 0;
        this.J = 0;
        this.K = 1.0f;
        this.L = -1;
        this.M = 1.0f;
        this.N = new int[]{Alert.DURATION_SHOW_INDEFINITELY, Alert.DURATION_SHOW_INDEFINITELY};
        this.O = Float.NaN;
        this.P = false;
        this.Q = false;
        this.R = 0;
        this.S = 0;
        kry kryVar = new kry(this, 2);
        this.T = kryVar;
        kry kryVar2 = new kry(this, 3);
        this.U = kryVar2;
        kry kryVar3 = new kry(this, 4);
        this.V = kryVar3;
        kry kryVar4 = new kry(this, 5);
        this.W = kryVar4;
        kry kryVar5 = new kry(this, 6);
        this.X = kryVar5;
        this.Y = new kry(this, 8);
        this.Z = new kry(this, 9);
        kry kryVar6 = new kry(this, 7);
        this.aa = kryVar6;
        this.ab = new kry[]{kryVar, kryVar3, kryVar2, kryVar4, kryVar5, kryVar6};
        this.ac = new ArrayList();
        this.ad = new boolean[2];
        this.aA = new int[]{1, 1};
        this.ae = null;
        this.ah = 0.0f;
        this.ai = -1;
        this.aj = 0;
        this.ak = 0;
        this.al = 0;
        this.ao = 0.5f;
        this.ap = 0.5f;
        this.ar = 0;
        this.as = null;
        this.at = 0;
        this.au = 0;
        this.av = new float[]{-1.0f, -1.0f};
        this.aw = new krz[]{null, null};
        this.ax = new krz[]{null, null};
        this.ay = -1;
        this.az = -1;
        this.af = i;
        this.ag = i2;
        b();
    }
}
