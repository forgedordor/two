package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class hns extends iay {
    public static final Object a = new Object();
    public long b;
    public int c;
    public cve d;
    public Object e;
    public int f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public hns(long j) {
        super(j);
        this.d = cvf.a();
        this.e = a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iay
    public final iay a(long j) {
        return new hns(j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iay
    public final void b(iay iayVar) {
        iayVar.getClass();
        hns hnsVar = (hns) iayVar;
        this.d = hnsVar.d;
        this.e = hnsVar.e;
        this.f = hnsVar.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int c(hzg hzgVar) throws Throwable {
        cve cveVar;
        long[] jArr;
        int i;
        int i2;
        char c;
        long[] jArr2;
        iay iayVarB;
        synchronized (hzt.c) {
            cveVar = this.d;
        }
        int i3 = 7;
        if (!cveVar.i()) {
            return 7;
        }
        hum humVarA = hrp.a();
        Object[] objArr = humVarA.a;
        int i4 = humVarA.b;
        for (int i5 = 0; i5 < i4; i5++) {
            ((hnv) objArr[i5]).b();
        }
        try {
            Object[] objArr2 = cveVar.b;
            int[] iArr = cveVar.c;
            long[] jArr3 = cveVar.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i6 = 7;
                int i7 = 0;
                while (true) {
                    long j = jArr3[i7];
                    if ((((~j) << i3) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i8 = i7 - length;
                        int i9 = 0;
                        while (true) {
                            i = i3;
                            i2 = 8 - ((~i8) >>> 31);
                            if (i9 >= i2) {
                                break;
                            }
                            if ((j & 255) < 128) {
                                int i10 = (i7 << 3) + i9;
                                c = '\b';
                                iaw iawVar = (iaw) objArr2[i10];
                                if (iArr[i10] == 1) {
                                    if (iawVar instanceof hnt) {
                                        try {
                                            hnt hntVar = (hnt) iawVar;
                                            iayVarB = hntVar.b((hns) hzt.f(hntVar.b, hzgVar), hzgVar, false, hntVar.a);
                                        } catch (Throwable th) {
                                            th = th;
                                            Object[] objArr3 = humVarA.a;
                                            int i11 = humVarA.b;
                                            for (int i12 = 0; i12 < i11; i12++) {
                                                ((hnv) objArr3[i12]).a();
                                            }
                                            throw th;
                                        }
                                    } else {
                                        iayVarB = hzt.f(iawVar.d(), hzgVar);
                                    }
                                    int iIdentityHashCode = ((i6 * 31) + System.identityHashCode(iayVarB)) * 31;
                                    jArr2 = jArr3;
                                    long j2 = iayVarB.g;
                                    i6 = iIdentityHashCode + ((int) (j2 ^ (j2 >>> 32)));
                                    j >>= c;
                                    i9++;
                                    jArr3 = jArr2;
                                    i3 = i;
                                }
                            } else {
                                c = '\b';
                            }
                            jArr2 = jArr3;
                            j >>= c;
                            i9++;
                            jArr3 = jArr2;
                            i3 = i;
                        }
                        jArr = jArr3;
                        if (i2 == 8) {
                            break;
                            break;
                        }
                        break;
                    }
                    jArr = jArr3;
                    i = i3;
                    if (i7 == length) {
                        break;
                    }
                    i7++;
                    jArr3 = jArr;
                    i3 = i;
                }
                i3 = i6;
            }
            Object[] objArr4 = humVarA.a;
            int i13 = humVarA.b;
            for (int i14 = 0; i14 < i13; i14++) {
                ((hnv) objArr4[i14]).a();
            }
            return i3;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(hzg hzgVar) {
        boolean z;
        boolean z2;
        synchronized (hzt.c) {
            z = false;
            if (this.b == hzgVar.v()) {
                z2 = this.c != hzgVar.h();
            }
        }
        if (this.e != a && (!z2 || this.f == c(hzgVar))) {
            z = true;
        }
        if (!z || !z2) {
            return z;
        }
        synchronized (hzt.c) {
            this.b = hzgVar.v();
            this.c = hzgVar.h();
        }
        return z;
    }
}
