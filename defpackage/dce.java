package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class dce extends fdbr implements fdap {
    final /* synthetic */ dcf a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dce(dcf dcfVar) {
        super(1);
        this.a = dcfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0113  */
    @Override // defpackage.fdap
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        char c;
        long j;
        long j2;
        long j3;
        boolean z;
        dcf dcfVar = this.a;
        cuz cuzVar = dcfVar.i;
        Object[] objArr = cuzVar.b;
        Object[] objArr2 = cuzVar.c;
        long[] jArr = cuzVar.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            j = 128;
            j2 = 255;
            loop0: while (true) {
                long j4 = jArr[i];
                c = 7;
                j3 = -9187201950435737472L;
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((j4 & 255) < 128) {
                            int i4 = (i << 3) + i3;
                            Object obj2 = objArr[i4];
                            if (((dbl) objArr2[i4]).l()) {
                                z = true;
                                break loop0;
                            }
                        }
                        j4 >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i == length) {
                        break;
                    }
                    i++;
                }
            }
        } else {
            c = 7;
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
        }
        z = false;
        if (z != dcfVar.a()) {
            dcfVar.d.b(Boolean.valueOf(z));
            if (!z) {
                Object[] objArr3 = cuzVar.b;
                Object[] objArr4 = cuzVar.c;
                long[] jArr2 = cuzVar.a;
                int length2 = jArr2.length - 2;
                if (length2 >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j5 = jArr2[i5];
                        if ((((~j5) << c) & j5 & j3) != j3) {
                            int i6 = 8 - ((~(i5 - length2)) >>> 31);
                            for (int i7 = 0; i7 < i6; i7++) {
                                if ((j5 & j2) < j) {
                                    int i8 = (i5 << 3) + i7;
                                    Object obj3 = objArr3[i8];
                                    dbl dblVar = (dbl) objArr4[i8];
                                    dblVar.f(dblVar.f.a() > 1 && dblVar.k());
                                    dblVar.c = null;
                                    dblVar.g(null);
                                }
                                j5 >>= 8;
                            }
                            if (i6 != 8) {
                                break;
                            }
                            if (i5 == length2) {
                                break;
                            }
                            i5++;
                        }
                    }
                }
            }
        }
        Object[] objArr5 = cuzVar.b;
        Object[] objArr6 = cuzVar.c;
        long[] jArr3 = cuzVar.a;
        int length3 = jArr3.length - 2;
        if (length3 >= 0) {
            int i9 = 0;
            while (true) {
                long j6 = jArr3[i9];
                if ((((~j6) << c) & j6 & j3) != j3) {
                    int i10 = 8 - ((~(i9 - length3)) >>> 31);
                    for (int i11 = 0; i11 < i10; i11++) {
                        if ((j6 & j2) < j) {
                            int i12 = (i9 << 3) + i11;
                            Object obj4 = objArr5[i12];
                            ((dbl) objArr6[i12]).h();
                        }
                        j6 >>= 8;
                    }
                    if (i10 != 8) {
                        break;
                    }
                    if (i9 == length3) {
                        break;
                    }
                    i9++;
                }
            }
        }
        dcfVar.f();
        return fctx.a;
    }
}
