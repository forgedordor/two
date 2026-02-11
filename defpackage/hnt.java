package defpackage;

import androidx.car.app.model.Alert;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class hnt extends iax implements hnu {
    public final fdae a;
    public hns b = new hns(hzt.b().v());
    private final hrn c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public hnt(fdae fdaeVar, hrn hrnVar) {
        this.a = fdaeVar;
        this.c = hrnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hsf
    public final Object a() {
        fdap fdapVarK = hzt.b().k();
        if (fdapVarK != null) {
            fdapVarK.invoke(this);
        }
        hzg hzgVarB = hzt.b();
        return b((hns) hzt.f(this.b, hzgVarB), hzgVarB, true, this.a).e;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[IGET, IGET, CONST]}, finally: {[IGET, IGET, CONST, AGET, CHECK_CAST, INVOKE, ARITH, IF] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final hns b(hns hnsVar, hzg hzgVar, boolean z, fdae fdaeVar) {
        hum humVarA;
        hrn hrnVar;
        int i;
        char c;
        hns hnsVar2 = hnsVar;
        byte[] bArr = null;
        if (hnsVar.d(hzgVar)) {
            if (z) {
                humVarA = hrp.a();
                Object[] objArr = humVarA.a;
                int i2 = humVarA.b;
                for (int i3 = 0; i3 < i2; i3++) {
                    ((hnv) objArr[i3]).b();
                }
                try {
                    cve cveVar = hnsVar2.d;
                    hxn hxnVar = hrp.a;
                    hxg hxgVar = (hxg) hxnVar.a();
                    if (hxgVar == null) {
                        hxgVar = new hxg((byte[]) null);
                        hxnVar.b(hxgVar);
                    }
                    int i4 = hxgVar.a;
                    Object[] objArr2 = cveVar.b;
                    int[] iArr = cveVar.c;
                    long[] jArr = cveVar.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i5 = 0;
                        while (true) {
                            long j = jArr[i5];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i6 = i5 - length;
                                int i7 = 0;
                                while (true) {
                                    i = 8 - ((~i6) >>> 31);
                                    if (i7 >= i) {
                                        break;
                                    }
                                    if ((j & 255) < 128) {
                                        int i8 = (i5 << 3) + i7;
                                        c = '\b';
                                        iaw iawVar = (iaw) objArr2[i8];
                                        hxgVar.a = iArr[i8] + i4;
                                        fdap fdapVarK = hzgVar.k();
                                        if (fdapVarK != null) {
                                            fdapVarK.invoke(iawVar);
                                        }
                                    } else {
                                        c = '\b';
                                    }
                                    j >>= c;
                                    i7++;
                                }
                                if (i != 8) {
                                    break;
                                }
                                if (i5 == length) {
                                    break;
                                }
                                i5++;
                            }
                        }
                    }
                    hxgVar.a = i4;
                } finally {
                }
            }
            return hnsVar2;
        }
        final cuq cuqVar = new cuq(bArr);
        hxn hxnVar2 = hrp.a;
        final hxg hxgVar2 = (hxg) hxnVar2.a();
        if (hxgVar2 == null) {
            hxgVar2 = new hxg((byte[]) null);
            hxnVar2.b(hxgVar2);
        }
        final int i9 = hxgVar2.a;
        humVarA = hrp.a();
        Object[] objArr3 = humVarA.a;
        int i10 = humVarA.b;
        for (int i11 = 0; i11 < i10; i11++) {
            ((hnv) objArr3[i11]).b();
        }
        try {
            hxgVar2.a = i9 + 1;
            Object objD = hzf.d(new fdap() { // from class: hnr
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    if (obj == this.a) {
                        throw new IllegalStateException("A derived state calculation cannot read itself");
                    }
                    if (obj instanceof iaw) {
                        int i12 = i9;
                        cuq cuqVar2 = cuqVar;
                        cuqVar2.c(obj, Math.min(hxgVar2.a - i12, cuqVar2.g(obj, Alert.DURATION_SHOW_INDEFINITELY)));
                    }
                    return fctx.a;
                }
            }, fdaeVar);
            hxgVar2.a = i9;
            Object[] objArr4 = humVarA.a;
            int i12 = humVarA.b;
            for (int i13 = 0; i13 < i12; i13++) {
                ((hnv) objArr4[i13]).a();
            }
            Object obj = hzt.c;
            synchronized (obj) {
                hzg hzgVarB = hzt.b();
                Object obj2 = hnsVar2.e;
                if (obj2 == hns.a || (hrnVar = this.c) == null || !hrnVar.a(objD, obj2)) {
                    hns hnsVar3 = this.b;
                    synchronized (obj) {
                        hnsVar2 = (hns) hzt.h(hnsVar3, this, hzgVarB);
                        hnsVar2.d = cuqVar;
                        hnsVar2.f = hnsVar2.c(hzgVarB);
                        hnsVar2.e = objD;
                    }
                } else {
                    hnsVar2.d = cuqVar;
                    hnsVar2.f = hnsVar2.c(hzgVarB);
                }
            }
            hxg hxgVar3 = (hxg) hrp.a.a();
            if (hxgVar3 == null || hxgVar3.a != 0) {
                return hnsVar2;
            }
            hzf.c();
            synchronized (hzt.c) {
                hzg hzgVarB2 = hzt.b();
                hnsVar2.b = hzgVarB2.v();
                hnsVar2.c = hzgVarB2.h();
            }
            return hnsVar2;
        } finally {
            Object[] objArr5 = humVarA.a;
            int i14 = humVarA.b;
            for (int i15 = 0; i15 < i14; i15++) {
                ((hnv) objArr5[i15]).a();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hnu
    public final hrn c() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iaw
    public final iay d() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iaw
    public final void e(iay iayVar) {
        iayVar.getClass();
        this.b = (hns) iayVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hnu
    public final hns f() {
        hzg hzgVarB = hzt.b();
        return b((hns) hzt.f(this.b, hzgVarB), hzgVarB, false, this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuilder sb = new StringBuilder("DerivedState(value=");
        hns hnsVar = (hns) hzt.e(this.b);
        sb.append(hnsVar.d(hzt.b()) ? String.valueOf(hnsVar.e) : "<Not calculated>");
        sb.append(")@");
        sb.append(hashCode());
        return sb.toString();
    }
}
