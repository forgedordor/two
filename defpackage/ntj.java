package defpackage;

import android.util.Pair;
import android.util.SparseArray;
import androidx.car.app.hardware.info.EnergyProfile;
import androidx.car.app.model.Alert;
import j$.util.DesugarCollections;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ntj implements nnr {
    private static final byte[] b = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    private static final mau c;
    private long A;
    private long B;
    private nti C;
    private int D;
    private int E;
    private int F;
    private boolean G;
    private boolean H;
    private nnu I;
    private nox[] J;
    private boolean K;
    public nox[] a;
    private final nvl d;
    private final int e;
    private final List f;
    private final SparseArray g;
    private final mfr h;
    private final mfr i;
    private final mfr j;
    private final byte[] k;
    private final mfr l;
    private final nqr m;
    private final mfr n;
    private final ArrayDeque o;
    private final ArrayDeque p;
    private final mhc q;
    private ekgb r;
    private int s;
    private int t;
    private long u;
    private int v;
    private mfr w;
    private long x;
    private int y;
    private long z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        mat matVar = new mat();
        matVar.c("application/x-emsg");
        c = new mau(matVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Illegal instructions before constructor call */
    @Deprecated
    public ntj() {
        nvl nvlVar = nvl.a;
        int i = ekgb.d;
        this(nvlVar, 32, ekoe.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static mao h(List list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            mgh mghVar = (mgh) list.get(i);
            if (mghVar.d == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = mghVar.a.a;
                ntr ntrVarA = nts.a(bArr);
                UUID uuid = ntrVarA == null ? null : ntrVarA.a;
                if (uuid == null) {
                    mff.f("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new man(uuid, "video/mp4", bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new mao(null, false, (man[]) arrayList.toArray(new man[0]));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void i() {
        this.s = 0;
        this.v = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void j(mfr mfrVar, int i, nty ntyVar) throws mby {
        mfrVar.K(i + 8);
        int iA = ntd.a(mfrVar.e());
        if ((iA & 1) != 0) {
            throw new mby("Overriding TrackEncryptionBox parameters is unsupported.", null, false, 1);
        }
        boolean z = (iA & 2) != 0;
        int iM = mfrVar.m();
        if (iM == 0) {
            Arrays.fill(ntyVar.l, 0, ntyVar.e, false);
            return;
        }
        int i2 = ntyVar.e;
        if (iM != i2) {
            throw new mby(a.s(i2, iM, "Senc sample count ", " is different from fragment sample count"), null, true, 1);
        }
        Arrays.fill(ntyVar.l, 0, iM, z);
        ntyVar.b(mfrVar.a());
        mfr mfrVar2 = ntyVar.n;
        mfrVar.F(mfrVar2.a, 0, mfrVar2.c);
        mfrVar2.K(0);
        ntyVar.o = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x06ec, code lost:
    
        i();
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x06ef, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0400  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void k(long j) throws mby {
        int i;
        List list;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        byte[] bArr;
        int i7;
        boolean z;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z2;
        int iE;
        int i15;
        int iE2;
        int iE3;
        int i16;
        int iE4;
        boolean z3;
        long[] jArr;
        while (true) {
            ArrayDeque arrayDeque = this.o;
            if (arrayDeque.isEmpty() || ((mgg) arrayDeque.peek()).a != j) {
                break;
            }
            mgg mggVar = (mgg) arrayDeque.pop();
            int i17 = mggVar.d;
            int i18 = 12;
            int i19 = 8;
            if (i17 == 1836019574) {
                mee.d(true, "Unexpected moov box.");
                mao maoVarH = h(mggVar.b);
                mgg mggVarA = mggVar.a(1836475768);
                mee.f(mggVarA);
                SparseArray sparseArray = new SparseArray();
                List list2 = mggVarA.b;
                int size = list2.size();
                long jR = -9223372036854775807L;
                int i20 = 0;
                while (i20 < size) {
                    mgh mghVar = (mgh) list2.get(i20);
                    int i21 = mghVar.d;
                    if (i21 == 1953654136) {
                        mfr mfrVar = mghVar.a;
                        mfrVar.K(i18);
                        Pair pairCreate = Pair.create(Integer.valueOf(mfrVar.e()), new nte(mfrVar.e() - 1, mfrVar.e(), mfrVar.e(), mfrVar.e()));
                        sparseArray.put(((Integer) pairCreate.first).intValue(), (nte) pairCreate.second);
                    } else if (i21 == 1835362404) {
                        mfr mfrVar2 = mghVar.a;
                        mfrVar2.K(8);
                        jR = ntd.b(mfrVar2.e()) == 0 ? mfrVar2.r() : mfrVar2.s();
                    }
                    i20++;
                    i18 = 12;
                }
                List listG = ntd.g(mggVar, new nof(), jR, maoVarH, (this.e & 16) != 0, false, new ejvr() { // from class: ntf
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        return (ntw) obj;
                    }
                });
                int size2 = listG.size();
                SparseArray sparseArray2 = this.g;
                if (sparseArray2.size() == 0) {
                    String strA = ntm.a(listG);
                    for (int i22 = 0; i22 < size2; i22++) {
                        ntz ntzVar = (ntz) listG.get(i22);
                        ntw ntwVar = ntzVar.a;
                        nox noxVarP = this.I.p(i22, ntwVar.b);
                        long j2 = ntwVar.e;
                        noxVarP.v();
                        int i23 = ntwVar.a;
                        sparseArray2.put(i23, new nti(noxVarP, ntzVar, m(sparseArray, i23), strA));
                        this.A = Math.max(this.A, j2);
                    }
                    this.I.r();
                } else {
                    mee.c(sparseArray2.size() == size2);
                    for (int i24 = 0; i24 < size2; i24++) {
                        ntz ntzVar2 = (ntz) listG.get(i24);
                        int i25 = ntzVar2.a.a;
                        ((nti) sparseArray2.get(i25)).e(ntzVar2, m(sparseArray, i25));
                    }
                }
            } else {
                int i26 = 16;
                if (i17 == 1836019558) {
                    SparseArray sparseArray3 = this.g;
                    int i27 = this.e;
                    byte[] bArr2 = this.k;
                    List list3 = mggVar.c;
                    int size3 = list3.size();
                    int i28 = 0;
                    while (i28 < size3) {
                        mgg mggVar2 = (mgg) list3.get(i28);
                        if (mggVar2.d == 1953653094) {
                            mgh mghVarB = mggVar2.b(1952868452);
                            mee.f(mghVarB);
                            mfr mfrVar3 = mghVarB.a;
                            mfrVar3.K(i19);
                            int iA = ntd.a(mfrVar3.e());
                            nti ntiVar = (nti) sparseArray3.get(mfrVar3.e());
                            if (ntiVar == null) {
                                ntiVar = null;
                            } else {
                                if ((iA & 1) != 0) {
                                    long jS = mfrVar3.s();
                                    nty ntyVar = ntiVar.b;
                                    ntyVar.b = jS;
                                    ntyVar.c = jS;
                                }
                                nte nteVar = ntiVar.e;
                                ntiVar.b.a = new nte((iA & 2) != 0 ? mfrVar3.e() - 1 : nteVar.a, (iA & 8) != 0 ? mfrVar3.e() : nteVar.b, (iA & 16) != 0 ? mfrVar3.e() : nteVar.c, (iA & 32) != 0 ? mfrVar3.e() : nteVar.d);
                            }
                            if (ntiVar == null) {
                                i = i27;
                                list = list3;
                                i2 = size3;
                                i4 = i28;
                                i5 = i26;
                                i3 = 8;
                            } else {
                                nty ntyVar2 = ntiVar.b;
                                long j3 = ntyVar2.p;
                                boolean z4 = ntyVar2.q;
                                ntiVar.f();
                                ntiVar.k = true;
                                mgh mghVarB2 = mggVar2.b(1952867444);
                                if (mghVarB2 == null || (i27 & 2) != 0) {
                                    ntyVar2.p = j3;
                                    ntyVar2.q = z4;
                                } else {
                                    mfr mfrVar4 = mghVarB2.a;
                                    mfrVar4.K(8);
                                    ntyVar2.p = ntd.b(mfrVar4.e()) == 1 ? mfrVar4.s() : mfrVar4.r();
                                    ntyVar2.q = true;
                                }
                                List list4 = mggVar2.b;
                                int size4 = list4.size();
                                i = i27;
                                int i29 = 0;
                                int i30 = 0;
                                int i31 = 0;
                                while (true) {
                                    i6 = 1953658222;
                                    if (i29 >= size4) {
                                        break;
                                    }
                                    List list5 = list3;
                                    mgh mghVar2 = (mgh) list4.get(i29);
                                    int i32 = size3;
                                    if (mghVar2.d == 1953658222) {
                                        mfr mfrVar5 = mghVar2.a;
                                        mfrVar5.K(12);
                                        int iM = mfrVar5.m();
                                        if (iM > 0) {
                                            i31 += iM;
                                            i30++;
                                        }
                                    }
                                    i29++;
                                    size3 = i32;
                                    list3 = list5;
                                }
                                list = list3;
                                i2 = size3;
                                ntiVar.h = 0;
                                ntiVar.g = 0;
                                ntiVar.f = 0;
                                ntyVar2.d = i30;
                                ntyVar2.e = i31;
                                if (ntyVar2.g.length < i30) {
                                    ntyVar2.f = new long[i30];
                                    ntyVar2.g = new int[i30];
                                }
                                if (ntyVar2.h.length < i31) {
                                    int i33 = (i31 * 125) / 100;
                                    ntyVar2.h = new int[i33];
                                    ntyVar2.i = new long[i33];
                                    ntyVar2.j = new boolean[i33];
                                    ntyVar2.l = new boolean[i33];
                                }
                                int i34 = 0;
                                int i35 = 0;
                                int i36 = 0;
                                while (true) {
                                    long j4 = 0;
                                    if (i34 >= size4) {
                                        break;
                                    }
                                    mgh mghVar3 = (mgh) list4.get(i34);
                                    if (mghVar3.d == i6) {
                                        int i37 = i35 + 1;
                                        mfr mfrVar6 = mghVar3.a;
                                        mfrVar6.K(8);
                                        int iA2 = ntd.a(mfrVar6.e());
                                        i8 = i34;
                                        ntw ntwVar2 = ntiVar.d.a;
                                        int i38 = i35;
                                        nte nteVar2 = ntyVar2.a;
                                        String str = mgb.a;
                                        i9 = size4;
                                        ntyVar2.g[i38] = mfrVar6.m();
                                        long[] jArr2 = ntyVar2.f;
                                        i10 = i28;
                                        long j5 = ntyVar2.b;
                                        jArr2[i38] = j5;
                                        if ((iA2 & 1) != 0) {
                                            jArr2[i38] = j5 + mfrVar6.e();
                                        }
                                        boolean z5 = (iA2 & 4) != 0;
                                        int i39 = nteVar2.d;
                                        int iE5 = z5 ? mfrVar6.e() : i39;
                                        boolean z6 = z5;
                                        int i40 = iA2 & 256;
                                        int i41 = iA2 & 512;
                                        int i42 = iA2 & 1024;
                                        int i43 = iA2 & 2048;
                                        long[] jArr3 = ntwVar2.i;
                                        if (jArr3 != null) {
                                            i11 = i42;
                                            if (jArr3.length == 1 && (jArr = ntwVar2.j) != null) {
                                                long j6 = jArr3[0];
                                                if (j6 == 0) {
                                                    i12 = i39;
                                                } else {
                                                    i12 = i39;
                                                    if (mgb.y(j6, 1000000L, ntwVar2.d) + mgb.y(jArr[0], 1000000L, ntwVar2.c) >= ntwVar2.e) {
                                                    }
                                                }
                                                j4 = jArr[0];
                                            }
                                            int[] iArr = ntyVar2.h;
                                            long[] jArr4 = ntyVar2.i;
                                            boolean[] zArr = ntyVar2.j;
                                            boolean z7 = (ntwVar2.b == 2 || (i & 1) == 0) ? false : true;
                                            i13 = ntyVar2.g[i38] + i36;
                                            long j7 = ntwVar2.c;
                                            long j8 = ntyVar2.p;
                                            i14 = i36;
                                            while (i14 < i13) {
                                                if (i40 != 0) {
                                                    z2 = z7;
                                                    iE = mfrVar6.e();
                                                } else {
                                                    z2 = z7;
                                                    iE = nteVar2.b;
                                                }
                                                l(iE);
                                                if (i41 != 0) {
                                                    i15 = i14;
                                                    iE2 = mfrVar6.e();
                                                } else {
                                                    i15 = i14;
                                                    iE2 = nteVar2.c;
                                                }
                                                l(iE2);
                                                if (i11 != 0) {
                                                    iE3 = mfrVar6.e();
                                                } else if (i15 != 0) {
                                                    iE3 = i12;
                                                } else if (z6) {
                                                    iE3 = iE5;
                                                    i15 = 0;
                                                } else {
                                                    i15 = 0;
                                                    iE3 = i12;
                                                }
                                                if (i43 != 0) {
                                                    i16 = iE2;
                                                    iE4 = mfrVar6.e();
                                                } else {
                                                    i16 = iE2;
                                                    iE4 = 0;
                                                }
                                                nte nteVar3 = nteVar2;
                                                long jY = mgb.y((iE4 + j8) - j4, 1000000L, j7);
                                                jArr4[i15] = jY;
                                                if (!ntyVar2.q) {
                                                    jArr4[i15] = jY + ntiVar.d.h;
                                                }
                                                iArr[i15] = i16;
                                                if (((iE3 >> 16) & 1) != 0) {
                                                    z3 = false;
                                                } else if (!z2) {
                                                    z3 = true;
                                                } else if (i15 == 0) {
                                                    z3 = true;
                                                    i15 = 0;
                                                }
                                                zArr[i15] = z3;
                                                j8 += iE;
                                                i14 = i15 + 1;
                                                z7 = z2;
                                                nteVar2 = nteVar3;
                                            }
                                            ntyVar2.p = j8;
                                            i36 = i13;
                                            i35 = i37;
                                        } else {
                                            i11 = i42;
                                        }
                                        i12 = i39;
                                        int[] iArr2 = ntyVar2.h;
                                        long[] jArr42 = ntyVar2.i;
                                        boolean[] zArr2 = ntyVar2.j;
                                        if (ntwVar2.b == 2) {
                                            i13 = ntyVar2.g[i38] + i36;
                                            long j72 = ntwVar2.c;
                                            long j82 = ntyVar2.p;
                                            i14 = i36;
                                            while (i14 < i13) {
                                            }
                                            ntyVar2.p = j82;
                                            i36 = i13;
                                            i35 = i37;
                                        }
                                    } else {
                                        i8 = i34;
                                        i9 = size4;
                                        i10 = i28;
                                    }
                                    i34 = i8 + 1;
                                    size4 = i9;
                                    i28 = i10;
                                    i6 = 1953658222;
                                }
                                i4 = i28;
                                ntw ntwVar3 = ntiVar.d.a;
                                nte nteVar4 = ntyVar2.a;
                                mee.f(nteVar4);
                                ntx ntxVarB = ntwVar3.b(nteVar4.a);
                                mgh mghVarB3 = mggVar2.b(1935763834);
                                if (mghVarB3 != null) {
                                    mee.f(ntxVarB);
                                    mfr mfrVar7 = mghVarB3.a;
                                    mfrVar7.K(8);
                                    if ((ntd.a(mfrVar7.e()) & 1) == 1) {
                                        mfrVar7.L(8);
                                    }
                                    int iJ = mfrVar7.j();
                                    int iM2 = mfrVar7.m();
                                    int i44 = ntyVar2.e;
                                    if (iM2 > i44) {
                                        throw new mby(a.s(i44, iM2, "Saiz sample count ", " is greater than fragment sample count"), null, true, 1);
                                    }
                                    int i45 = ntxVarB.d;
                                    if (iJ == 0) {
                                        boolean[] zArr3 = ntyVar2.l;
                                        i7 = 0;
                                        for (int i46 = 0; i46 < iM2; i46++) {
                                            int iJ2 = mfrVar7.j();
                                            i7 += iJ2;
                                            zArr3[i46] = iJ2 > i45;
                                        }
                                        z = false;
                                    } else {
                                        boolean z8 = iJ > i45;
                                        i7 = iJ * iM2;
                                        z = false;
                                        Arrays.fill(ntyVar2.l, 0, iM2, z8);
                                    }
                                    Arrays.fill(ntyVar2.l, iM2, ntyVar2.e, z);
                                    if (i7 > 0) {
                                        ntyVar2.b(i7);
                                    }
                                }
                                mgh mghVarB4 = mggVar2.b(1935763823);
                                if (mghVarB4 != null) {
                                    mfr mfrVar8 = mghVarB4.a;
                                    mfrVar8.K(8);
                                    int iE6 = mfrVar8.e();
                                    if ((ntd.a(iE6) & 1) == 1) {
                                        mfrVar8.L(8);
                                    }
                                    int iM3 = mfrVar8.m();
                                    if (iM3 != 1) {
                                        throw new mby(a.g(iM3, "Unexpected saio entry count: "), null, true, 1);
                                    }
                                    ntyVar2.c += ntd.b(iE6) == 0 ? mfrVar8.r() : mfrVar8.s();
                                }
                                mgh mghVarB5 = mggVar2.b(1936027235);
                                if (mghVarB5 != null) {
                                    j(mghVarB5.a, 0, ntyVar2);
                                }
                                String str2 = ntxVarB != null ? ntxVarB.b : null;
                                mfr mfrVar9 = null;
                                mfr mfrVar10 = null;
                                for (int i47 = 0; i47 < list4.size(); i47++) {
                                    mgh mghVar4 = (mgh) list4.get(i47);
                                    mfr mfrVar11 = mghVar4.a;
                                    int i48 = mghVar4.d;
                                    if (i48 == 1935828848) {
                                        mfrVar11.K(12);
                                        if (mfrVar11.e() == 1936025959) {
                                            mfrVar10 = mfrVar11;
                                        }
                                    } else if (i48 == 1936158820) {
                                        mfrVar11.K(12);
                                        if (mfrVar11.e() == 1936025959) {
                                            mfrVar9 = mfrVar11;
                                        }
                                    }
                                }
                                if (mfrVar10 != null && mfrVar9 != null) {
                                    mfrVar10.K(8);
                                    int iB = ntd.b(mfrVar10.e());
                                    mfrVar10.L(4);
                                    if (iB == 1) {
                                        mfrVar10.L(4);
                                    }
                                    if (mfrVar10.e() != 1) {
                                        throw new mby("Entry count in sbgp != 1 (unsupported).", null, false, 1);
                                    }
                                    mfrVar9.K(8);
                                    int iB2 = ntd.b(mfrVar9.e());
                                    mfrVar9.L(4);
                                    if (iB2 == 1) {
                                        if (mfrVar9.r() == 0) {
                                            throw new mby("Variable length description in sgpd found (unsupported)", null, false, 1);
                                        }
                                    } else if (iB2 >= 2) {
                                        mfrVar9.L(4);
                                    }
                                    if (mfrVar9.r() != 1) {
                                        throw new mby("Entry count in sgpd != 1 (unsupported).", null, false, 1);
                                    }
                                    mfrVar9.L(1);
                                    int iJ3 = mfrVar9.j();
                                    int i49 = (iJ3 & 240) >> 4;
                                    int i50 = iJ3 & 15;
                                    if (mfrVar9.j() == 1) {
                                        int iJ4 = mfrVar9.j();
                                        int i51 = i26;
                                        byte[] bArr3 = new byte[i51];
                                        mfrVar9.F(bArr3, 0, i51);
                                        if (iJ4 == 0) {
                                            int iJ5 = mfrVar9.j();
                                            byte[] bArr4 = new byte[iJ5];
                                            mfrVar9.F(bArr4, 0, iJ5);
                                            bArr = bArr4;
                                        } else {
                                            bArr = null;
                                        }
                                        ntyVar2.k = true;
                                        ntyVar2.m = new ntx(true, str2, iJ4, bArr3, i49, i50, bArr);
                                    }
                                }
                                int size5 = list4.size();
                                for (int i52 = 0; i52 < size5; i52++) {
                                    mgh mghVar5 = (mgh) list4.get(i52);
                                    if (mghVar5.d == 1970628964) {
                                        mfr mfrVar12 = mghVar5.a;
                                        mfrVar12.K(8);
                                        mfrVar12.F(bArr2, 0, 16);
                                        if (Arrays.equals(bArr2, b)) {
                                            j(mfrVar12, 16, ntyVar2);
                                        }
                                    }
                                }
                                i3 = 8;
                                i5 = 16;
                            }
                        } else {
                            i = i27;
                            list = list3;
                            i2 = size3;
                            i3 = i19;
                            i4 = i28;
                            i5 = i26;
                        }
                        i28 = i4 + 1;
                        i19 = i3;
                        i26 = i5;
                        i27 = i;
                        size3 = i2;
                        list3 = list;
                    }
                    mao maoVarH2 = h(mggVar.b);
                    if (maoVarH2 != null) {
                        int size6 = sparseArray3.size();
                        for (int i53 = 0; i53 < size6; i53++) {
                            nti ntiVar2 = (nti) sparseArray3.valueAt(i53);
                            ntw ntwVar4 = ntiVar2.d.a;
                            nte nteVar5 = ntiVar2.b.a;
                            String str3 = mgb.a;
                            ntx ntxVarB2 = ntwVar4.b(nteVar5.a);
                            mao maoVarB = maoVarH2.b(ntxVarB2 != null ? ntxVarB2.b : null);
                            mat matVar = new mat(ntiVar2.d.a.g);
                            matVar.a(ntiVar2.j);
                            matVar.q = maoVarB;
                            ntiVar2.a.i(new mau(matVar));
                        }
                    }
                    if (this.z != -9223372036854775807L) {
                        int size7 = sparseArray3.size();
                        for (int i54 = 0; i54 < size7; i54++) {
                            nti ntiVar3 = (nti) sparseArray3.valueAt(i54);
                            long j9 = this.z;
                            int i55 = ntiVar3.f;
                            while (true) {
                                nty ntyVar3 = ntiVar3.b;
                                if (i55 >= ntyVar3.e || ntyVar3.a(i55) > j9) {
                                    break;
                                }
                                if (ntyVar3.j[i55]) {
                                    ntiVar3.i = i55;
                                }
                                i55++;
                            }
                        }
                        this.z = -9223372036854775807L;
                    }
                } else if (!arrayDeque.isEmpty()) {
                    ((mgg) arrayDeque.peek()).c(mggVar);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void l(int i) throws mby {
        if (i < 0) {
            throw new mby(a.g(i, "Unexpected negative value: "), null, true, 1);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final nte m(SparseArray sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return (nte) sparseArray.valueAt(0);
        }
        nte nteVar = (nte) sparseArray.get(i);
        mee.f(nteVar);
        return nteVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v9, resolved type: boolean */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x01f6, code lost:
    
        r21 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01fe, code lost:
    
        if (defpackage.mbw.h(r9.k, r6) == false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0201, code lost:
    
        r22 = r6;
        r6 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0205, code lost:
    
        r21 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0207, code lost:
    
        r22 = r6;
        r6 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x020c, code lost:
    
        if ((r10 & 31) == 6) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0212, code lost:
    
        if (j$.util.Objects.equals(r2, "video/hevc") != false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x021a, code lost:
    
        if (defpackage.mbw.h(r9.k, "video/hevc") == false) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0222, code lost:
    
        if (((r10 & 126) >> 1) != 39) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0224, code lost:
    
        r2 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0227, code lost:
    
        r21 = r3;
        r22 = r6;
        r6 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x022c, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x022d, code lost:
    
        r37.H = r2;
        r11.m(r12, r4);
        r37.E += r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0237, code lost:
    
        if (r4 <= 0) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x023b, code lost:
    
        if (r37.G != false) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0243, code lost:
    
        if (defpackage.mgy.k(r13, r4, r7.g) == false) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0245, code lost:
    
        r37.G = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0249, code lost:
    
        r3 = r21;
        r6 = r22;
        r2 = r27;
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0253, code lost:
    
        r2 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x025d, code lost:
    
        throw new defpackage.mby("Invalid NAL length", null, r2, r2 ? 1 : 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x025e, code lost:
    
        r27 = r2;
        r21 = r3;
        r22 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0267, code lost:
    
        if (r37.H == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0269, code lost:
    
        r2 = r37.j;
        r2.G(r4);
        r38.j(r2.a, 0, r37.F);
        r11.m(r2, r37.F);
        r3 = r37.F;
        r4 = defpackage.mgy.e(r2.a, r2.c);
        r2.K(0);
        r2.J(r4);
        r4 = r7.g.q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0290, code lost:
    
        if (r4 != (-1)) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0292, code lost:
    
        r4 = r37.q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0296, code lost:
    
        if (r4.b == 0) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0298, code lost:
    
        r4.c(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x029c, code lost:
    
        r9 = r37.q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x02a0, code lost:
    
        if (r9.b == r4) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x02a2, code lost:
    
        r9.c(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x02a5, code lost:
    
        r4 = r37.q;
        r4.a(r14, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x02b2, code lost:
    
        if ((r27.a() & 4) == 0) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x02b4, code lost:
    
        r4.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x02b8, code lost:
    
        r3 = r11.e(r38, r4, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x02bd, code lost:
    
        r37.E += r3;
        r37.F -= r3;
        r3 = r21;
        r6 = r22;
        r2 = r27;
        r10 = 0;
        r19 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x02d3, code lost:
    
        r0 = r27.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x02d9, code lost:
    
        if (r37.G != false) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02db, code lost:
    
        r0 = r0 | com.android.vcard.VCardConfig.FLAG_APPEND_TYPE_PARAM;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x02de, code lost:
    
        r22 = r0;
        r0 = r27.d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x02e4, code lost:
    
        if (r0 == null) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x02e6, code lost:
    
        r25 = r0.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x02eb, code lost:
    
        r25 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x02ed, code lost:
    
        r20 = r14;
        r11.o(r20, r22, r37.D, 0, r25);
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x02fa, code lost:
    
        r0 = r37.p;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0300, code lost:
    
        if (r0.isEmpty() != false) goto L448;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0302, code lost:
    
        r0 = (defpackage.nth) r0.removeFirst();
        r2 = r37.y;
        r7 = r0.c;
        r37.y = r2 - r7;
        r2 = r0.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0313, code lost:
    
        if (r0.b == false) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0315, code lost:
    
        r2 = r2 + r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0317, code lost:
    
        r4 = r2;
        r0 = r37.J;
        r2 = r0.length;
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x031c, code lost:
    
        if (r10 >= r2) goto L451;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x031e, code lost:
    
        r0[r10].o(r4, 1, r7, r37.y, null);
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x032e, code lost:
    
        if (r27.g() != false) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0330, code lost:
    
        r37.C = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0333, code lost:
    
        r0 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0334, code lost:
    
        r37.s = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0338, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0099, code lost:
    
        r6 = "video/avc";
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a0, code lost:
    
        if (r37.s != 3) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a4, code lost:
    
        if (r2.k != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a6, code lost:
    
        r3 = r2.d.d[r2.f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00af, code lost:
    
        r3 = r2.b.h[r2.f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b7, code lost:
    
        r37.D = r3;
        r3 = r2.d.a.g.o;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c5, code lost:
    
        if (j$.util.Objects.equals(r3, "video/avc") != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c7, code lost:
    
        j$.util.Objects.equals(r3, "video/hevc");
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ca, code lost:
    
        r37.G = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d0, code lost:
    
        if (r2.f >= r2.i) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d2, code lost:
    
        r38.l(r37.D);
        r0 = r2.d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00db, code lost:
    
        if (r0 != null) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00de, code lost:
    
        r3 = r2.b;
        r5 = r3.n;
        r0 = r0.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e4, code lost:
    
        if (r0 == 0) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e6, code lost:
    
        r5.L(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ef, code lost:
    
        if (r3.c(r2.f) == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00f1, code lost:
    
        r5.L(r5.n() * 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00fd, code lost:
    
        if (r2.g() != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00ff, code lost:
    
        r37.C = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0101, code lost:
    
        r0 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x010a, code lost:
    
        if (r2.d.a.h != 1) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x010c, code lost:
    
        r37.D -= 8;
        r38.l(8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0123, code lost:
    
        if ("audio/ac4".equals(r2.d.a.g.o) == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0125, code lost:
    
        r37.E = r2.b(r37.D, 7);
        r3 = r37.D;
        r11 = r37.l;
        defpackage.nmw.b(r3, r11);
        r2.a.m(r11, 7);
        r3 = r37.E + 7;
        r37.E = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0140, code lost:
    
        r3 = r2.b(r37.D, 0);
        r37.E = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0148, code lost:
    
        r37.D += r3;
        r37.s = 4;
        r37.F = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0152, code lost:
    
        r3 = r2.d;
        r7 = r3.a;
        r11 = r2.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x015a, code lost:
    
        if (r2.k != false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x015c, code lost:
    
        r14 = r3.f[r2.f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0163, code lost:
    
        r14 = r2.b.a(r2.f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x016b, code lost:
    
        r3 = r7.k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x016d, code lost:
    
        if (r3 != 0) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x016f, code lost:
    
        r3 = r37.E;
        r4 = r37.D;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0173, code lost:
    
        if (r3 >= r4) goto L447;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0175, code lost:
    
        r37.E += r11.e(r38, r4 - r3, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0180, code lost:
    
        r27 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0184, code lost:
    
        r12 = r37.i;
        r13 = r12.a;
        r13[0] = 0;
        r13[1] = 0;
        r13[r39] = 0;
        r8 = 4 - r3;
        r19 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0196, code lost:
    
        if (r37.E >= r37.D) goto L452;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0198, code lost:
    
        r4 = r37.F;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x019a, code lost:
    
        if (r4 != 0) goto L453;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x019f, code lost:
    
        if (r37.a.length > 0) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01a3, code lost:
    
        if (r37.G != false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01a6, code lost:
    
        r27 = r2;
        r4 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01aa, code lost:
    
        r4 = defpackage.mgy.d(r7.g);
        r27 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01b9, code lost:
    
        if ((r3 + r4) <= (r37.D - r37.E)) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01bb, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01bc, code lost:
    
        r38.j(r13, r8, r3 + r4);
        r12.K(0);
        r9 = r12.e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01c9, code lost:
    
        if (r9 < 0) goto L454;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01cb, code lost:
    
        r37.F = r9 - r4;
        r9 = r37.h;
        r9.K(0);
        r11.m(r9, 4);
        r37.E += 4;
        r37.D += r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01e4, code lost:
    
        if (r37.a.length <= 0) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01e6, code lost:
    
        if (r4 <= 0) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01e8, code lost:
    
        r9 = r7.g;
        r10 = r13[4];
        r2 = defpackage.mgy.a;
        r2 = r9.o;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01f4, code lost:
    
        if (j$.util.Objects.equals(r2, r6) != false) goto L104;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    @Override // defpackage.nnr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(nns nnsVar, non nonVar) throws IOException {
        char c2;
        String strW;
        String strW2;
        long jY;
        long jR;
        long j;
        long j2;
        long jS;
        long jS2;
        while (true) {
            int i = this.s;
            char c3 = 2;
            int i2 = 0;
            if (i == 0) {
                if (this.v == 0) {
                    mfr mfrVar = this.n;
                    if (!nnsVar.o(mfrVar.a, 0, 8, true)) {
                        this.q.b();
                        return -1;
                    }
                    this.v = 8;
                    mfrVar.K(0);
                    this.u = mfrVar.r();
                    this.t = mfrVar.e();
                }
                long j3 = this.u;
                if (j3 == 1) {
                    mfr mfrVar2 = this.n;
                    nnsVar.j(mfrVar2.a, 8, 8);
                    this.v += 8;
                    this.u = mfrVar2.s();
                } else if (j3 == 0) {
                    nni nniVar = (nni) nnsVar;
                    long j4 = nniVar.a;
                    if (j4 == -1) {
                        ArrayDeque arrayDeque = this.o;
                        j4 = !arrayDeque.isEmpty() ? ((mgg) arrayDeque.peek()).a : -1L;
                    }
                    if (j4 != -1) {
                        this.u = (j4 - nniVar.b) + this.v;
                    }
                }
                long j5 = this.u;
                long j6 = this.v;
                if (j5 < j6) {
                    throw new mby("Atom size less than header length (unsupported).", null, false, 1);
                }
                nni nniVar2 = (nni) nnsVar;
                long j7 = nniVar2.b - j6;
                int i3 = this.t;
                if ((i3 == 1836019558 || i3 == 1835295092) && !this.K) {
                    this.I.w(new nop(this.A, j7));
                    this.K = true;
                }
                if (this.t == 1836019558) {
                    SparseArray sparseArray = this.g;
                    int size = sparseArray.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        nty ntyVar = ((nti) sparseArray.valueAt(i4)).b;
                        ntyVar.c = j7;
                        ntyVar.b = j7;
                    }
                }
                int i5 = this.t;
                if (i5 == 1835295092) {
                    this.C = null;
                    this.x = j7 + this.u;
                    this.s = 2;
                } else if (i5 == 1836019574 || i5 == 1953653099 || i5 == 1835297121 || i5 == 1835626086 || i5 == 1937007212 || i5 == 1836019558 || i5 == 1953653094 || i5 == 1836475768 || i5 == 1701082227) {
                    long j8 = (nniVar2.b + this.u) - 8;
                    this.o.push(new mgg(i5, j8));
                    if (this.u == this.v) {
                        k(j8);
                    } else {
                        i();
                    }
                } else if (i5 == 1751411826 || i5 == 1835296868 || i5 == 1836476516 || i5 == 1936286840 || i5 == 1937011556 || i5 == 1937011827 || i5 == 1668576371 || i5 == 1937011555 || i5 == 1937011578 || i5 == 1937013298 || i5 == 1937007471 || i5 == 1668232756 || i5 == 1937011571 || i5 == 1952867444 || i5 == 1952868452 || i5 == 1953196132 || i5 == 1953654136 || i5 == 1953658222 || i5 == 1886614376 || i5 == 1935763834 || i5 == 1935763823 || i5 == 1936027235 || i5 == 1970628964 || i5 == 1935828848 || i5 == 1936158820 || i5 == 1701606260 || i5 == 1835362404 || i5 == 1701671783) {
                    if (this.v != 8) {
                        throw new mby("Leaf atom defines extended atom size (unsupported).", null, false, 1);
                    }
                    if (this.u > 2147483647L) {
                        throw new mby("Leaf atom with length > 2147483647 (unsupported).", null, false, 1);
                    }
                    mfr mfrVar3 = new mfr((int) this.u);
                    System.arraycopy(this.n.a, 0, mfrVar3.a, 0, 8);
                    this.w = mfrVar3;
                    this.s = 1;
                } else {
                    if (this.u > 2147483647L) {
                        throw new mby("Skipping atom with length > 2147483647 (unsupported).", null, false, 1);
                    }
                    this.w = null;
                    this.s = 1;
                }
            } else if (i != 1) {
                long j9 = Long.MAX_VALUE;
                if (i != 2) {
                    nti ntiVar = this.C;
                    if (ntiVar != null) {
                        c2 = 2;
                        break;
                    }
                    SparseArray sparseArray2 = this.g;
                    int size2 = sparseArray2.size();
                    long j10 = Long.MAX_VALUE;
                    nti ntiVar2 = null;
                    int i6 = 0;
                    while (i6 < size2) {
                        char c4 = c3;
                        nti ntiVar3 = (nti) sparseArray2.valueAt(i6);
                        if (ntiVar3.k) {
                            if (ntiVar3.h == ntiVar3.b.d) {
                            }
                        } else if (ntiVar3.f != ntiVar3.d.b) {
                            long jC = ntiVar3.c();
                            if (jC < j10) {
                                ntiVar2 = ntiVar3;
                                j10 = jC;
                            }
                        }
                        i6++;
                        c3 = c4;
                    }
                    c2 = c3;
                    if (ntiVar2 == null) {
                        int i7 = (int) (this.x - ((nni) nnsVar).b);
                        if (i7 < 0) {
                            throw new mby("Offset to end of mdat was negative.", null, true, 1);
                        }
                        nnsVar.l(i7);
                        i();
                    } else {
                        int iC = (int) (ntiVar2.c() - ((nni) nnsVar).b);
                        if (iC < 0) {
                            mff.f("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                            iC = 0;
                        }
                        nnsVar.l(iC);
                        this.C = ntiVar2;
                        ntiVar = ntiVar2;
                    }
                } else {
                    SparseArray sparseArray3 = this.g;
                    int size3 = sparseArray3.size();
                    nti ntiVar4 = null;
                    for (int i8 = 0; i8 < size3; i8++) {
                        nty ntyVar2 = ((nti) sparseArray3.valueAt(i8)).b;
                        if (ntyVar2.o) {
                            long j11 = ntyVar2.c;
                            if (j11 < j9) {
                                ntiVar4 = (nti) sparseArray3.valueAt(i8);
                                j9 = j11;
                            }
                        }
                    }
                    if (ntiVar4 == null) {
                        this.s = 3;
                    } else {
                        int i9 = (int) (j9 - ((nni) nnsVar).b);
                        if (i9 < 0) {
                            throw new mby("Offset to encryption data was negative.", null, true, 1);
                        }
                        nnsVar.l(i9);
                        nty ntyVar3 = ntiVar4.b;
                        mfr mfrVar4 = ntyVar3.n;
                        nnsVar.j(mfrVar4.a, 0, mfrVar4.c);
                        mfrVar4.K(0);
                        ntyVar3.o = false;
                    }
                }
            } else {
                long j12 = this.u - this.v;
                mfr mfrVar5 = this.w;
                int i10 = (int) j12;
                if (mfrVar5 != null) {
                    nnsVar.j(mfrVar5.a, 8, i10);
                    mgh mghVar = new mgh(this.t, mfrVar5);
                    long j13 = ((nni) nnsVar).b;
                    ArrayDeque arrayDeque2 = this.o;
                    if (arrayDeque2.isEmpty()) {
                        int i11 = mghVar.d;
                        if (i11 == 1936286840) {
                            mfr mfrVar6 = mghVar.a;
                            mfrVar6.K(8);
                            int iB = ntd.b(mfrVar6.e());
                            mfrVar6.L(4);
                            long jR2 = mfrVar6.r();
                            if (iB == 0) {
                                jS = mfrVar6.r();
                                jS2 = mfrVar6.r();
                            } else {
                                jS = mfrVar6.s();
                                jS2 = mfrVar6.s();
                            }
                            long j14 = j13 + jS2;
                            long j15 = jS;
                            long jY2 = mgb.y(j15, 1000000L, jR2);
                            mfrVar6.L(2);
                            int iN = mfrVar6.n();
                            int[] iArr = new int[iN];
                            long[] jArr = new long[iN];
                            long[] jArr2 = new long[iN];
                            long[] jArr3 = new long[iN];
                            long j16 = jY2;
                            long j17 = j15;
                            int i12 = 0;
                            while (i12 < iN) {
                                int iE = mfrVar6.e();
                                if ((iE & Integer.MIN_VALUE) != 0) {
                                    throw new mby("Unhandled indirect reference", null, true, 1);
                                }
                                long jR3 = mfrVar6.r();
                                iArr[i12] = iE & Alert.DURATION_SHOW_INDEFINITELY;
                                jArr[i12] = j14;
                                jArr3[i12] = j16;
                                long j18 = j17 + jR3;
                                long[] jArr4 = jArr2;
                                long[] jArr5 = jArr3;
                                int i13 = i12;
                                long jY3 = mgb.y(j18, 1000000L, jR2);
                                jArr4[i13] = jY3 - jArr5[i13];
                                mfrVar6.L(4);
                                j14 += iArr[i13];
                                j17 = j18;
                                i12 = i13 + 1;
                                iN = iN;
                                jArr2 = jArr4;
                                jArr3 = jArr5;
                                jY2 = jY2;
                                j16 = jY3;
                            }
                            Pair pairCreate = Pair.create(Long.valueOf(jY2), new nng(iArr, jArr, jArr2, jArr3));
                            this.B = ((Long) pairCreate.first).longValue();
                            this.I.w((noq) pairCreate.second);
                            this.K = true;
                        } else if (i11 == 1701671783) {
                            mfr mfrVar7 = mghVar.a;
                            if (this.J.length != 0) {
                                mfrVar7.K(8);
                                int iB2 = ntd.b(mfrVar7.e());
                                if (iB2 == 0) {
                                    strW = mfrVar7.w();
                                    mee.f(strW);
                                    strW2 = mfrVar7.w();
                                    mee.f(strW2);
                                    long jR4 = mfrVar7.r();
                                    jY = mgb.y(mfrVar7.r(), 1000000L, jR4);
                                    long j19 = this.B;
                                    long j20 = j19 != -9223372036854775807L ? j19 + jY : -9223372036854775807L;
                                    long jY4 = mgb.y(mfrVar7.r(), 1000L, jR4);
                                    jR = mfrVar7.r();
                                    j = jY4;
                                    j2 = j20;
                                } else if (iB2 != 1) {
                                    mff.f("FragmentedMp4Extractor", a.g(iB2, "Skipping unsupported emsg version: "));
                                } else {
                                    long jR5 = mfrVar7.r();
                                    long jY5 = mgb.y(mfrVar7.s(), 1000000L, jR5);
                                    long jY6 = mgb.y(mfrVar7.r(), 1000L, jR5);
                                    jR = mfrVar7.r();
                                    strW = mfrVar7.w();
                                    mee.f(strW);
                                    strW2 = mfrVar7.w();
                                    mee.f(strW2);
                                    jY = -9223372036854775807L;
                                    j = jY6;
                                    j2 = jY5;
                                }
                                String str = strW;
                                long j21 = jR;
                                String str2 = strW2;
                                byte[] bArr = new byte[mfrVar7.a()];
                                mfrVar7.F(bArr, 0, mfrVar7.a());
                                nqp nqpVar = new nqp(str, str2, j, j21, bArr);
                                nqr nqrVar = this.m;
                                ByteArrayOutputStream byteArrayOutputStream = nqrVar.a;
                                byteArrayOutputStream.reset();
                                try {
                                    DataOutputStream dataOutputStream = nqrVar.b;
                                    nqr.a(dataOutputStream, nqpVar.a);
                                    nqr.a(dataOutputStream, nqpVar.b);
                                    dataOutputStream.writeLong(nqpVar.c);
                                    dataOutputStream.writeLong(nqpVar.d);
                                    dataOutputStream.write(nqpVar.e);
                                    dataOutputStream.flush();
                                    mfr mfrVar8 = new mfr(byteArrayOutputStream.toByteArray());
                                    int iA = mfrVar8.a();
                                    for (nox noxVar : this.J) {
                                        mfrVar8.K(0);
                                        noxVar.m(mfrVar8, iA);
                                    }
                                    if (j2 == -9223372036854775807L) {
                                        this.p.addLast(new nth(jY, true, iA));
                                        this.y += iA;
                                    } else {
                                        ArrayDeque arrayDeque3 = this.p;
                                        if (arrayDeque3.isEmpty()) {
                                            for (nox noxVar2 : this.J) {
                                                noxVar2.o(j2, 1, iA, 0, null);
                                            }
                                        } else {
                                            arrayDeque3.addLast(new nth(j2, false, iA));
                                            this.y += iA;
                                        }
                                    }
                                } catch (IOException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                        }
                    } else {
                        ((mgg) arrayDeque2.peek()).d(mghVar);
                    }
                } else {
                    nnsVar.l(i10);
                }
                k(((nni) nnsVar).b);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final void c(nnu nnuVar) {
        int i;
        int i2 = this.e;
        if ((i2 & 32) == 0) {
            nnuVar = new nvo(nnuVar, this.d);
        }
        this.I = nnuVar;
        i();
        nox[] noxVarArr = new nox[2];
        this.J = noxVarArr;
        int i3 = 100;
        int i4 = 0;
        if ((i2 & 4) != 0) {
            noxVarArr[0] = this.I.p(100, 5);
            i = 1;
            i3 = EnergyProfile.EVCONNECTOR_TYPE_OTHER;
        } else {
            i = 0;
        }
        nox[] noxVarArr2 = (nox[]) mgb.ag(this.J, i);
        this.J = noxVarArr2;
        for (nox noxVar : noxVarArr2) {
            noxVar.i(c);
        }
        List list = this.f;
        this.a = new nox[list.size()];
        while (i4 < this.a.length) {
            nox noxVarP = this.I.p(i3, 3);
            noxVarP.i((mau) list.get(i4));
            this.a[i4] = noxVarP;
            i4++;
            i3++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final void e(long j, long j2) {
        SparseArray sparseArray = this.g;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            ((nti) sparseArray.valueAt(i)).f();
        }
        this.p.clear();
        this.y = 0;
        this.q.a.clear();
        this.z = j2;
        this.o.clear();
        i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final boolean f(nns nnsVar) {
        ekgb ekgbVarR;
        nou nouVarA = ntv.a(nnsVar, true, false);
        if (nouVarA != null) {
            ekgbVarR = ekgb.r(nouVarA);
        } else {
            int i = ekgb.d;
            ekgbVarR = ekoe.a;
        }
        this.r = ekgbVarR;
        return nouVarA == null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final /* synthetic */ List x() {
        return this.r;
    }

    public ntj(nvl nvlVar, int i, List list) {
        this.d = nvlVar;
        this.e = i;
        this.f = DesugarCollections.unmodifiableList(list);
        this.m = new nqr();
        this.n = new mfr(16);
        this.h = new mfr(mgy.a);
        this.i = new mfr(6);
        this.j = new mfr();
        byte[] bArr = new byte[16];
        this.k = bArr;
        this.l = new mfr(bArr);
        this.o = new ArrayDeque();
        this.p = new ArrayDeque();
        this.g = new SparseArray();
        int i2 = ekgb.d;
        this.r = ekoe.a;
        this.A = -9223372036854775807L;
        this.z = -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.I = nnu.y;
        this.J = new nox[0];
        this.a = new nox[0];
        this.q = new mhc(new mhb() { // from class: ntg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.mhb
            public final void a(long j, mfr mfrVar) {
                nnf.a(j, mfrVar, this.a.a);
            }
        });
    }

    @Override // defpackage.nnr
    public final void d() {
    }

    @Override // defpackage.nnr
    public final /* synthetic */ void g() {
    }
}
