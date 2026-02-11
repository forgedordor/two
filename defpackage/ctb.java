package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ctb {
    public long[] a = cvp.a;
    public float[] b = ctc.a;
    public int c;
    public int d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:46:0x00e6 */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c8, code lost:
    
        if (((((~r12) << 6) & r12) & r21) != 0) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00db, code lost:
    
        return r20;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v5, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean z;
        float[] fArr;
        int i;
        boolean z2;
        float[] fArr2;
        ?? r20;
        long j;
        char c;
        boolean z3 = true;
        if (obj == this) {
            return true;
        }
        int i2 = 0;
        if (!(obj instanceof ctb)) {
            return false;
        }
        ctb ctbVar = (ctb) obj;
        int i3 = ctbVar.d;
        float[] fArr3 = this.b;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i4 = 0;
        loop0: while (true) {
            long j2 = jArr[i4];
            long j3 = -9187201950435737472L;
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i5 = (~(i4 - length)) >>> 31;
                int i6 = i2;
                while (true) {
                    char c2 = '\b';
                    int i7 = 8 - i5;
                    if (i6 < i7) {
                        if ((255 & j2) < 128) {
                            float f = fArr3[(i4 << 3) + i6];
                            int iFloatToIntBits = Float.floatToIntBits(f) * (-862048943);
                            z2 = z3;
                            int i8 = ctbVar.c;
                            int i9 = ((iFloatToIntBits ^ (iFloatToIntBits << 16)) >>> 7) & i8;
                            int i10 = i2;
                            while (true) {
                                r20 = i2;
                                j = j3;
                                long[] jArr2 = ctbVar.a;
                                int i11 = i9 >> 3;
                                c = c2;
                                int i12 = (i9 & 7) << 3;
                                int i13 = i8;
                                fArr2 = fArr3;
                                long j4 = (jArr2[i11] >>> i12) | ((jArr2[i11 + 1] << (64 - i12)) & ((-i12) >> 63));
                                long j5 = ((r16 & 127) * 72340172838076673L) ^ j4;
                                long j6 = (j5 - 72340172838076673L) & (~j5) & j;
                                while (true) {
                                    if (j6 == 0) {
                                        break;
                                    }
                                    int iNumberOfTrailingZeros = (i9 + (Long.numberOfTrailingZeros(j6) >> 3)) & i13;
                                    if (ctbVar.b[iNumberOfTrailingZeros] != f) {
                                        j6 &= j6 - 1;
                                    } else if (iNumberOfTrailingZeros < 0) {
                                        break loop0;
                                    }
                                }
                                i10 += 8;
                                i9 = (i9 + i10) & i13;
                                c2 = c;
                                i2 = r20 == true ? 1 : 0;
                                j3 = j;
                                fArr3 = fArr2;
                                i8 = i13;
                            }
                        } else {
                            z2 = z3;
                            fArr2 = fArr3;
                            r20 = i2;
                            j = j3;
                            c = '\b';
                        }
                        j2 >>= c;
                        i6++;
                        z3 = z2;
                        i2 = r20;
                        j3 = j;
                        fArr3 = fArr2;
                    } else {
                        z = z3;
                        fArr = fArr3;
                        i = i2;
                        if (i7 != 8) {
                            return z;
                        }
                    }
                }
            } else {
                z = z3;
                fArr = fArr3;
                i = i2;
            }
            if (i4 == length) {
                return z;
            }
            i4++;
            z3 = z;
            i2 = i;
            fArr3 = fArr;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int i;
        float[] fArr = this.b;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return 0;
        }
        int i2 = 0;
        int iFloatToIntBits = 0;
        while (true) {
            long j = jArr[i2];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = i2 - length;
                int i4 = 0;
                while (true) {
                    i = 8 - ((~i3) >>> 31);
                    if (i4 >= i) {
                        break;
                    }
                    if ((255 & j) < 128) {
                        iFloatToIntBits += Float.floatToIntBits(fArr[(i2 << 3) + i4]);
                    }
                    j >>= 8;
                    i4++;
                }
                if (i != 8) {
                    return iFloatToIntBits;
                }
            }
            if (i2 == length) {
                return iFloatToIntBits;
            }
            i2++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        float[] fArr = this.b;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            int i2 = 0;
            loop0: while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i == length) {
                        break;
                    }
                    i++;
                } else {
                    int i3 = i - length;
                    int i4 = 0;
                    while (true) {
                        int i5 = 8 - ((~i3) >>> 31);
                        if (i4 >= i5) {
                            if (i5 == 8) {
                                break;
                                break;
                            }
                            break;
                        }
                        if ((255 & j) < 128) {
                            float f = fArr[(i << 3) + i4];
                            if (i2 == -1) {
                                sb.append((CharSequence) "...");
                                break loop0;
                            }
                            if (i2 != 0) {
                                sb.append((CharSequence) ", ");
                            }
                            sb.append(f);
                            i2++;
                        }
                        j >>= 8;
                        i4++;
                    }
                }
            }
            sb.append((CharSequence) "]");
        } else {
            sb.append((CharSequence) "]");
        }
        return sb.toString();
    }
}
