package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class cui extends ctl {
    private int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cui() {
        this((byte[]) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int f(int i) {
        int i2 = this.c;
        int i3 = i & i2;
        int i4 = 0;
        while (true) {
            long[] jArr = this.a;
            int i5 = i3 >> 3;
            int i6 = (i3 & 7) << 3;
            long j = ((jArr[i5 + 1] << (64 - i6)) & ((-i6) >> 63)) | (jArr[i5] >>> i6);
            long j2 = j & ((~j) << 7) & (-9187201950435737472L);
            if (j2 != 0) {
                return (i3 + (Long.numberOfTrailingZeros(j2) >> 3)) & i2;
            }
            i4 += 8;
            i3 = (i3 + i4) & i2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void g(int i) {
        long[] jArr;
        int iMax = i > 0 ? Math.max(7, cvp.c(i)) : 0;
        this.c = iMax;
        if (iMax == 0) {
            jArr = cvp.a;
        } else {
            jArr = new long[(iMax + 15) >> 3];
            fcur.t(jArr, -9187201950435737472L, jArr.length);
        }
        this.a = jArr;
        long[] jArr2 = this.a;
        int i2 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr2[i2] = (jArr2[i2] & (~j)) | j;
        b();
        this.b = new int[iMax];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        this.e = cvp.a(this.c) - this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(int i) {
        this.d--;
        long[] jArr = this.a;
        int i2 = i >> 3;
        int i3 = this.c;
        int i4 = (i & 7) << 3;
        long j = (jArr[i2] & (~(255 << i4))) | (254 << i4);
        jArr[i2] = j;
        jArr[(((i - 7) & i3) + (i3 & 7)) >> 3] = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0070, code lost:
    
        r22 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x007c, code lost:
    
        if (((r10 & ((~r10) << 6)) & (-9187201950435737472L)) == 0) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x007e, code lost:
    
        r6 = f(r5);
        r11 = 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0086, code lost:
    
        if (r36.e != 0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x009a, code lost:
    
        if (((r36.a[r6 >> 3] >> ((r6 & 7) << 3)) & 255) != 254) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x009e, code lost:
    
        r6 = r36.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00a0, code lost:
    
        if (r6 <= 8) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00a2, code lost:
    
        r19 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00ba, code lost:
    
        if (java.lang.Long.compare((r36.d * 32) ^ Long.MIN_VALUE, (r6 * 25) ^ Long.MIN_VALUE) > 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00bc, code lost:
    
        r6 = r36.a;
        r7 = r36.c;
        r8 = r36.b;
        r9 = r7 + 7;
        r15 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00ca, code lost:
    
        if (r15 >= (r9 >> 3)) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00cc, code lost:
    
        r29 = r11;
        r11 = r6[r15] & (-9187201950435737472L);
        r6[r15] = (-72340172838076674L) & ((~r11) + (r11 >>> 7));
        r15 = r15 + 1;
        r13 = r13;
        r11 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00e7, code lost:
    
        r29 = r11;
        r10 = r13;
        r9 = defpackage.fcur.B(r6);
        r11 = r9 - 1;
        r14 = 72057594037927935L;
        r6[r11] = (r6[r11] & 72057594037927935L) | (-72057594037927936L);
        r6[r9] = r6[0];
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0106, code lost:
    
        if (r9 == r7) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0108, code lost:
    
        r11 = r9 >> 3;
        r17 = (r9 & 7) << 3;
        r12 = (r6[r11] >> r17) & r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0116, code lost:
    
        if (r12 != 128) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0118, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x011d, code lost:
    
        if (r12 == 254) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0120, code lost:
    
        r12 = r8[r9] * r10;
        r12 = r12 ^ (r12 << 16);
        r13 = r12 & 127;
        r12 = r12 >>> 7;
        r18 = f(r12);
        r12 = r12 & r7;
        r31 = r10;
        r32 = r14;
        r14 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x013f, code lost:
    
        if ((((r18 - r12) & r7) / 8) != (((r9 - r12) & r7) / 8)) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0141, code lost:
    
        r6[r11] = (r6[r11] & (~(r29 << r17))) | (r14 << r17);
        r6[defpackage.fcur.B(r6)] = (r6[0] & r32) | Long.MIN_VALUE;
        r9 = r9 + 1;
        r10 = r31;
        r14 = r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0160, code lost:
    
        r10 = r18 >> 3;
        r12 = r6[r10];
        r28 = (r18 & 7) << 3;
        r14 = r14 << r28;
        r34 = r2;
        r1 = (~(r29 << r28)) & r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0176, code lost:
    
        if (((r12 >> r28) & r29) != 128) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0178, code lost:
    
        r12 = ~(r29 << r17);
        r6[r10] = r1 | r14;
        r6[r11] = (r6[r11] & r12) | (128 << r17);
        r8[r18] = r8[r9];
        r8[r9] = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x018d, code lost:
    
        r6[r10] = r1 | r14;
        r1 = r8[r18];
        r8[r18] = r8[r9];
        r8[r9] = r1;
        r9 = r9 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x019a, code lost:
    
        r6[defpackage.fcur.B(r6)] = (r6[0] & r32) | Long.MIN_VALUE;
        r9 = r9 + 1;
        r10 = r31;
        r14 = r32;
        r2 = r34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x01b2, code lost:
    
        r34 = r2;
        b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x01b9, code lost:
    
        r19 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x01bb, code lost:
    
        r34 = r2;
        r29 = 255;
        r1 = defpackage.cvp.b(r36.c);
        r2 = r36.a;
        r3 = r36.b;
        r6 = r36.c;
        g(r1);
        r1 = r36.a;
        r7 = r36.b;
        r8 = r36.c;
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x01da, code lost:
    
        if (r9 >= r6) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x01e9, code lost:
    
        if (((r2[r9 >> 3] >> ((r9 & 7) << 3)) & 255) >= r19) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x01eb, code lost:
    
        r10 = r3[r9];
        r11 = r10 * r13;
        r12 = f((r11 ^ (r11 << 16)) >>> 7);
        r13 = r12 >> 3;
        r14 = (r12 & 7) << 3;
        r21 = r1;
        r15 = r2;
        r1 = (r1[r13] & (~(255 << r14))) | ((r11 & 127) << r14);
        r21[r13] = r1;
        r21[(((r12 - 7) & r8) + (r8 & 7)) >> 3] = r1;
        r7[r12] = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x021f, code lost:
    
        r21 = r1;
        r15 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0222, code lost:
    
        r9 = r9 + 1;
        r2 = r15;
        r1 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0228, code lost:
    
        r12 = f(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x022e, code lost:
    
        r34 = r2;
        r29 = 255;
        r19 = 128;
        r12 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0237, code lost:
    
        r36.d++;
        r1 = r36.e;
        r2 = r36.a;
        r3 = r12 >> 3;
        r5 = r2[r3];
        r7 = (r12 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x024f, code lost:
    
        if (((r5 >> r7) & r29) != r19) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0251, code lost:
    
        r8 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0254, code lost:
    
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0256, code lost:
    
        r36.e = r1 - r8;
        r1 = r36.c;
        r5 = (r5 & (~(r29 << r7))) | (r34 << r7);
        r2[r3] = r5;
        r2[(((r12 - 7) & r1) + (r1 & 7)) >> 3] = r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i) {
        boolean z;
        int iF;
        int i2 = i;
        int i3 = -862048943;
        int i4 = i2 * (-862048943);
        int i5 = i4 ^ (i4 << 16);
        int i6 = this.d;
        int i7 = i5 >>> 7;
        int i8 = this.c;
        int i9 = i7 & i8;
        int i10 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i11 = i9 >> 3;
            int i12 = (i9 & 7) << 3;
            long j = jArr[i11] >>> i12;
            long j2 = jArr[i11 + 1] << (64 - i12);
            int i13 = i3;
            int i14 = i5;
            long j3 = i5 & 127;
            long j4 = (j2 & ((-i12) >> 63)) | j;
            long j5 = (72340172838076673L * j3) ^ j4;
            long j6 = (j5 - 72340172838076673L) & (~j5) & (-9187201950435737472L);
            while (true) {
                if (j6 == 0) {
                    break;
                }
                iF = ((Long.numberOfTrailingZeros(j6) >> 3) + i9) & i8;
                z = false;
                if (this.b[iF] == i2) {
                    break loop0;
                }
                j6 &= j6 - 1;
            }
            i10 += 8;
            i9 = (i9 + i10) & i8;
            i2 = i;
            i5 = i14;
            i3 = i13;
        }
        this.b[iF] = i;
        if (this.d != i6) {
            return true;
        }
        return z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0066, code lost:
    
        if (((((~r7) << 6) & r7) & (-9187201950435737472L)) == 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0068, code lost:
    
        r9 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(int i) {
        int iNumberOfTrailingZeros;
        int i2 = (-862048943) * i;
        int i3 = this.c;
        int i4 = ((i2 ^ (i2 << 16)) >>> 7) & i3;
        int i5 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i6 = i4 >> 3;
            int i7 = (i4 & 7) << 3;
            int i8 = i5;
            long j = (((-i7) >> 63) & (jArr[i6 + 1] << (64 - i7))) | (jArr[i6] >>> i7);
            long j2 = ((r2 & 127) * 72340172838076673L) ^ j;
            long j3 = (~j2) & ((-72340172838076673L) + j2) & (-9187201950435737472L);
            while (true) {
                if (j3 == 0) {
                    break;
                }
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i4) & i3;
                if (this.b[iNumberOfTrailingZeros] == i) {
                    break loop0;
                }
                j3 &= (-1) + j3;
            }
            i5 = i8 + 8;
            i4 = (i4 + i5) & i3;
        }
        boolean z = iNumberOfTrailingZeros >= 0;
        if (z) {
            c(iNumberOfTrailingZeros);
        }
        return z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public cui(int i) {
        if (i < 0) {
            cwh.a("Capacity must be a positive value.");
        }
        g(cvp.d(i));
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (6 int) A[MD:(int):void (m)] (LINE:5) call: cui.<init>(int):void type: THIS */
    public /* synthetic */ cui(byte[] bArr) {
        this(6);
    }
}
