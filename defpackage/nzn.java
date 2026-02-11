package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.Collections;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nzn implements nnr {
    public final List a;
    public final SparseArray b;
    public final SparseBooleanArray c;
    public final SparseBooleanArray d;
    public nnu e;
    public int f;
    public boolean g;
    public int h;
    public final nyc i;
    private final int j;
    private final mfr k;
    private final SparseIntArray l;
    private final nvl m;
    private final nzk n;
    private nzj o;
    private boolean p;
    private boolean q;
    private int r;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public nzn() {
        this(1, nvl.a, new mfy(0L), new nyc((byte[]) null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0254  */
    @Override // defpackage.nnr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(nns nnsVar, non nonVar) {
        long j;
        long j2;
        long j3;
        long j4;
        boolean z = this.g;
        nni nniVar = (nni) nnsVar;
        long j5 = nniVar.a;
        int i = 0;
        if (z) {
            if (j5 != -1) {
                nzk nzkVar = this.n;
                if (!nzkVar.c) {
                    int i2 = this.h;
                    if (i2 <= 0) {
                        nzkVar.a(nnsVar);
                        return 0;
                    }
                    if (nzkVar.e) {
                        if (nzkVar.g == -9223372036854775807L) {
                            nzkVar.a(nnsVar);
                            return 0;
                        }
                        if (nzkVar.d) {
                            long j6 = nzkVar.f;
                            if (j6 == -9223372036854775807L) {
                                nzkVar.a(nnsVar);
                                return 0;
                            }
                            mfy mfyVar = nzkVar.a;
                            nzkVar.h = mfyVar.c(nzkVar.g) - mfyVar.b(j6);
                            nzkVar.a(nnsVar);
                            return 0;
                        }
                        int iMin = (int) Math.min(112800L, j5);
                        if (nniVar.b != 0) {
                            nonVar.a = 0L;
                            return 1;
                        }
                        mfr mfrVar = nzkVar.b;
                        mfrVar.G(iMin);
                        nnsVar.k();
                        nnsVar.i(mfrVar.a, 0, iMin);
                        int i3 = mfrVar.b;
                        int i4 = mfrVar.c;
                        while (true) {
                            if (i3 >= i4) {
                                j3 = -9223372036854775807L;
                                break;
                            }
                            if (mfrVar.a[i3] == 71) {
                                long jB = nzs.b(mfrVar, i3, i2);
                                if (jB != -9223372036854775807L) {
                                    j3 = jB;
                                    break;
                                }
                            }
                            i3++;
                        }
                        nzkVar.f = j3;
                        nzkVar.d = true;
                        return 0;
                    }
                    int iMin2 = (int) Math.min(112800L, j5);
                    long j7 = j5 - iMin2;
                    if (nniVar.b != j7) {
                        nonVar.a = j7;
                        return 1;
                    }
                    mfr mfrVar2 = nzkVar.b;
                    mfrVar2.G(iMin2);
                    nnsVar.k();
                    nnsVar.i(mfrVar2.a, 0, iMin2);
                    int i5 = mfrVar2.b;
                    int i6 = mfrVar2.c;
                    int i7 = i6 - 188;
                    while (true) {
                        if (i7 < i5) {
                            j4 = -9223372036854775807L;
                            break;
                        }
                        byte[] bArr = mfrVar2.a;
                        int i8 = -4;
                        int i9 = 0;
                        while (true) {
                            if (i8 > 4) {
                                break;
                            }
                            int i10 = (i8 * 188) + i7;
                            if (i10 < i5 || i10 >= i6 || bArr[i10] != 71) {
                                i9 = 0;
                            } else {
                                i9++;
                                if (i9 == 5) {
                                    long jB2 = nzs.b(mfrVar2, i7, i2);
                                    if (jB2 != -9223372036854775807L) {
                                        j4 = jB2;
                                        break;
                                    }
                                }
                            }
                            i8++;
                        }
                        i7--;
                    }
                    nzkVar.g = j4;
                    nzkVar.e = true;
                    return 0;
                }
            }
            if (this.p) {
                j = -1;
                j2 = 0;
            } else {
                this.p = true;
                nzk nzkVar2 = this.n;
                long j8 = nzkVar2.h;
                if (j8 != -9223372036854775807L) {
                    j = -1;
                    j2 = 0;
                    nzj nzjVar = new nzj(nzkVar2.a, j8, j5, this.h);
                    this.o = nzjVar;
                    this.e.w(nzjVar.a);
                } else {
                    j = -1;
                    j2 = 0;
                    this.e.w(new nop(-9223372036854775807L));
                }
            }
            if (this.q) {
                this.q = false;
                e(j2, j2);
                if (nniVar.b != j2) {
                    nonVar.a = j2;
                    return 1;
                }
            }
            nzj nzjVar2 = this.o;
            if (nzjVar2 != null && nzjVar2.c()) {
                return nzjVar2.a(nnsVar, nonVar);
            }
        } else {
            j = -1;
        }
        mfr mfrVar3 = this.k;
        byte[] bArr2 = mfrVar3.a;
        if (9400 - mfrVar3.b < 188) {
            int iA = mfrVar3.a();
            if (iA > 0) {
                System.arraycopy(bArr2, mfrVar3.b, bArr2, 0, iA);
            }
            mfrVar3.I(bArr2, iA);
        }
        while (mfrVar3.a() < 188) {
            int i11 = mfrVar3.c;
            int iA2 = nnsVar.a(bArr2, i11, 9400 - i11);
            if (iA2 == -1) {
                while (true) {
                    SparseArray sparseArray = this.b;
                    if (i >= sparseArray.size()) {
                        return -1;
                    }
                    nzr nzrVar = (nzr) sparseArray.valueAt(i);
                    if (nzrVar instanceof nyy) {
                        nyy nyyVar = (nyy) nzrVar;
                        if (nyyVar.a == 3 && nyyVar.b == -1) {
                            nyyVar.a(new mfr(), 1);
                        }
                    }
                    i++;
                }
            } else {
                mfrVar3.J(i11 + iA2);
            }
        }
        int i12 = mfrVar3.b;
        int i13 = mfrVar3.c;
        int iA3 = nzs.a(mfrVar3.a, i12, i13);
        mfrVar3.K(iA3);
        int i14 = iA3 + 188;
        if (i14 > i13) {
            this.r += iA3 - i12;
        } else {
            this.r = 0;
        }
        int i15 = mfrVar3.c;
        if (i14 > i15) {
            return 0;
        }
        int iE = mfrVar3.e();
        if ((8388608 & iE) != 0) {
            mfrVar3.K(i14);
            return 0;
        }
        int i16 = (4194304 & iE) != 0 ? 1 : 0;
        int i17 = iE & 32;
        int i18 = (iE >> 8) & 8191;
        nzr nzrVar2 = (iE & 16) != 0 ? (nzr) this.b.get(i18) : null;
        if (nzrVar2 == null) {
            mfrVar3.K(i14);
            return 0;
        }
        int i19 = iE & 15;
        SparseIntArray sparseIntArray = this.l;
        int i20 = sparseIntArray.get(i18, i19 - 1);
        sparseIntArray.put(i18, i19);
        if (i20 == i19) {
            mfrVar3.K(i14);
            return 0;
        }
        if (i19 != ((i20 + 1) & 15)) {
            nzrVar2.c();
        }
        if (i17 != 0) {
            int iJ = mfrVar3.j();
            i16 |= (mfrVar3.j() & 64) != 0 ? 2 : 0;
            mfrVar3.L(iJ - 1);
        }
        boolean z2 = this.g;
        if (z2 || !this.d.get(i18, false)) {
            mfrVar3.J(i14);
            nzrVar2.a(mfrVar3, i16);
            mfrVar3.J(i15);
            if (!z2) {
                if (this.g && j5 != j) {
                    this.q = true;
                }
            }
        }
        mfrVar3.K(i14);
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final void c(nnu nnuVar) {
        if (this.j == 0) {
            nnuVar = new nvo(nnuVar, this.m);
        }
        this.e = nnuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    @Override // defpackage.nnr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(long j, long j2) {
        nzj nzjVar;
        mee.c(true);
        List list = this.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            mfy mfyVar = (mfy) list.get(i);
            if (mfyVar.f() != -9223372036854775807L) {
                long jD = mfyVar.d();
                if (jD != -9223372036854775807L && jD != 0 && jD != j2) {
                    mfyVar.i(j2);
                }
            }
        }
        if (j2 != 0 && (nzjVar = this.o) != null) {
            nzjVar.b(j2);
        }
        this.k.G(0);
        this.l.clear();
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i2 >= sparseArray.size()) {
                this.r = 0;
                return;
            } else {
                ((nzr) sparseArray.valueAt(i2)).c();
                i2++;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        r1 = r1 + 1;
     */
    @Override // defpackage.nnr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(nns nnsVar) {
        byte[] bArr = this.k.a;
        nnsVar.i(bArr, 0, 940);
        int i = 0;
        while (i < 188) {
            for (int i2 = 0; i2 < 5; i2++) {
                if (bArr[(i2 * 188) + i] != 71) {
                    break;
                }
            }
            nnsVar.l(i);
            return true;
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final /* synthetic */ List x() {
        int i = ekgb.d;
        return ekoe.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public nzn(int i, nvl nvlVar, mfy mfyVar, nyc nycVar) {
        this.i = nycVar;
        this.j = i;
        this.m = nvlVar;
        this.a = Collections.singletonList(mfyVar);
        this.k = new mfr(new byte[9400], 0);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.c = sparseBooleanArray;
        this.d = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.b = sparseArray;
        this.l = new SparseIntArray();
        this.n = new nzk();
        this.e = nnu.y;
        this.h = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.b.put(sparseArray2.keyAt(i2), (nzr) sparseArray2.valueAt(i2));
        }
        this.b.put(0, new nzf(new nzl(this)));
    }

    @Override // defpackage.nnr
    public final void d() {
    }

    @Override // defpackage.nnr
    public final /* synthetic */ void g() {
    }
}
