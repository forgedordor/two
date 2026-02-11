package defpackage;

import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fffv implements fffb {
    public final ffgb a;
    public final ffez b = new ffez();
    public boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fffv(ffgb ffgbVar) {
        this.a = ffgbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fffb
    public final void C(long j) throws EOFException {
        if (!F(j)) {
            throw new EOFException();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fffb
    public final void D(long j) throws EOFException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        while (j > 0) {
            ffez ffezVar = this.b;
            if (ffezVar.b == 0 && this.a.b(ffezVar, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, ffezVar.b);
            ffezVar.D(jMin);
            j -= jMin;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fffb
    public final boolean E() {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        ffez ffezVar = this.b;
        return ffezVar.E() && this.a.b(ffezVar, 8192L) == -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fffb
    public final boolean F(long j) {
        ffez ffezVar;
        if (j < 0) {
            throw new IllegalArgumentException(a.u(j, "byteCount < 0: "));
        }
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        do {
            ffezVar = this.b;
            if (ffezVar.b >= j) {
                return true;
            }
        } while (this.a.b(ffezVar, 8192L) != -1);
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fffb
    public final byte[] G() {
        ffez ffezVar = this.b;
        ffezVar.O(this.a);
        return ffezVar.G();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fffb
    public final byte[] H(long j) throws EOFException {
        C(j);
        return this.b.H(j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fffb
    public final void J(fffz fffzVar) {
        ffez ffezVar;
        while (true) {
            ffgb ffgbVar = this.a;
            ffezVar = this.b;
            if (ffgbVar.b(ffezVar, 8192L) == -1) {
                break;
            }
            long jH = ffezVar.h();
            if (jH > 0) {
                fffzVar.hO(ffezVar, jH);
            }
        }
        long j = ffezVar.b;
        if (j > 0) {
            fffzVar.hO(ffezVar, j);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ffgb
    public final ffgd a() {
        return this.a.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ffgb
    public final long b(ffez ffezVar, long j) {
        if (j < 0) {
            throw new IllegalArgumentException(a.u(j, "byteCount < 0: "));
        }
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        ffez ffezVar2 = this.b;
        if (ffezVar2.b == 0) {
            if (j == 0) {
                return 0L;
            }
            if (this.a.b(ffezVar2, 8192L) == -1) {
                return -1L;
            }
        }
        return ffezVar2.b(ffezVar, Math.min(j, ffezVar2.b));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int c() throws EOFException {
        C(4L);
        int iF = this.b.f();
        int i = iF >>> 24;
        int i2 = 16711680 & iF;
        int i3 = 65280 & iF;
        return ((iF & 255) << 24) | i | (i2 >>> 8) | (i3 << 8);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable, defpackage.ffgb
    public final void close() throws EOFException {
        if (this.c) {
            return;
        }
        this.c = true;
        this.a.close();
        this.b.B();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fffb
    public final byte d() throws EOFException {
        C(1L);
        return this.b.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long e() {
        return h((byte) 0, Long.MAX_VALUE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fffb
    public final int f() throws EOFException {
        C(4L);
        return this.b.f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fffb
    public final int g(fffn fffnVar) throws EOFException {
        fffnVar.getClass();
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            ffez ffezVar = this.b;
            int iA = ffgf.a(ffezVar, fffnVar, true);
            if (iA != -2) {
                if (iA != -1) {
                    ffezVar.D(fffnVar.b[iA].b());
                    return iA;
                }
            } else if (this.a.b(ffezVar, 8192L) == -1) {
                break;
            }
        }
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long h(byte b, long j) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        long jMax = 0;
        while (jMax < j) {
            ffez ffezVar = this.b;
            byte b2 = b;
            long j2 = j;
            long jI = ffezVar.i(b2, jMax, j2);
            if (jI != -1) {
                return jI;
            }
            long j3 = ffezVar.b;
            if (j3 >= j2 || this.a.b(ffezVar, 8192L) == -1) {
                return -1L;
            }
            jMax = Math.max(jMax, j3);
            b = b2;
            j = j2;
        }
        return -1L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    @Override // defpackage.fffb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long j(fffd fffdVar) {
        long j;
        int i;
        int i2;
        long j2;
        long j3;
        fffdVar.getClass();
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        long j4 = 0;
        long jMax = 0;
        while (true) {
            ffez ffezVar = this.b;
            if (jMax < j4) {
                throw new IllegalArgumentException(a.u(jMax, "fromIndex < 0: "));
            }
            fffw fffwVar = ffezVar.a;
            if (fffwVar == null) {
                j2 = -1;
                j = -1;
            } else {
                long j5 = ffezVar.b;
                int i3 = 0;
                if (j5 - jMax < jMax) {
                    while (j5 > jMax) {
                        fffwVar = fffwVar.g;
                        fffwVar.getClass();
                        j5 -= fffwVar.c - fffwVar.b;
                    }
                    if (fffwVar != null) {
                        if (fffdVar.b() == 2) {
                            byte bA = fffdVar.a(0);
                            byte bA2 = fffdVar.a(1);
                            long j6 = jMax;
                            while (j5 < ffezVar.b) {
                                byte[] bArr = fffwVar.a;
                                j = -1;
                                long j7 = fffwVar.b + j6;
                                int i4 = fffwVar.c;
                                for (int i5 = (int) (j7 - j5); i5 < i4; i5++) {
                                    byte b = bArr[i5];
                                    if (b == bA || b == bA2) {
                                        j3 = i5 - fffwVar.b;
                                        j2 = j3 + j5;
                                        break;
                                    }
                                }
                                j6 = j5 + (fffwVar.c - fffwVar.b);
                                fffwVar = fffwVar.f;
                                fffwVar.getClass();
                                j5 = j6;
                            }
                            j = -1;
                            j2 = j;
                        } else {
                            j = -1;
                            byte[] bArr2 = fffdVar.b;
                            long j8 = jMax;
                            while (j5 < ffezVar.b) {
                                byte[] bArr3 = fffwVar.a;
                                long j9 = fffwVar.b + j8;
                                int i6 = fffwVar.c;
                                int i7 = (int) (j9 - j5);
                                while (i7 < i6) {
                                    byte b2 = bArr3[i7];
                                    int length = bArr2.length;
                                    for (int i8 = i3; i8 < length; i8++) {
                                        if (b2 == bArr2[i8]) {
                                            j3 = i7 - fffwVar.b;
                                            j2 = j3 + j5;
                                            break;
                                        }
                                    }
                                    i7++;
                                    i3 = 0;
                                }
                                j8 = (fffwVar.c - fffwVar.b) + j5;
                                fffwVar = fffwVar.f;
                                fffwVar.getClass();
                                j5 = j8;
                                i3 = 0;
                            }
                            j2 = j;
                        }
                    }
                } else {
                    j = -1;
                    long j10 = 0;
                    while (true) {
                        long j11 = (fffwVar.c - fffwVar.b) + j10;
                        if (j11 > jMax) {
                            break;
                        }
                        fffwVar = fffwVar.f;
                        fffwVar.getClass();
                        j10 = j11;
                    }
                    if (fffwVar == null) {
                        j2 = j;
                    } else if (fffdVar.b() == 2) {
                        byte bA3 = fffdVar.a(0);
                        byte bA4 = fffdVar.a(1);
                        long j12 = jMax;
                        while (j10 < ffezVar.b) {
                            byte[] bArr4 = fffwVar.a;
                            long j13 = fffwVar.b + j12;
                            int i9 = fffwVar.c;
                            i = (int) (j13 - j10);
                            while (i < i9) {
                                byte b3 = bArr4[i];
                                if (b3 == bA3 || b3 == bA4) {
                                    i2 = fffwVar.b;
                                    j2 = j10 + (i - i2);
                                    break;
                                }
                                i++;
                            }
                            j12 = (fffwVar.c - fffwVar.b) + j10;
                            fffwVar = fffwVar.f;
                            fffwVar.getClass();
                            j10 = j12;
                        }
                        j2 = j;
                    } else {
                        int i10 = 0;
                        byte[] bArr5 = fffdVar.b;
                        long j14 = jMax;
                        while (j10 < ffezVar.b) {
                            byte[] bArr6 = fffwVar.a;
                            long j15 = fffwVar.b + j14;
                            int i11 = fffwVar.c;
                            i = (int) (j15 - j10);
                            while (i < i11) {
                                byte b4 = bArr6[i];
                                int length2 = bArr5.length;
                                for (int i12 = i10; i12 < length2; i12++) {
                                    if (b4 == bArr5[i12]) {
                                        i2 = fffwVar.b;
                                        j2 = j10 + (i - i2);
                                        break;
                                    }
                                }
                                i++;
                                i10 = 0;
                            }
                            j14 = (fffwVar.c - fffwVar.b) + j10;
                            fffwVar = fffwVar.f;
                            fffwVar.getClass();
                            j10 = j14;
                            i10 = 0;
                        }
                        j2 = j;
                    }
                }
            }
            if (j2 != j) {
                return j2;
            }
            long j16 = ffezVar.b;
            if (this.a.b(ffezVar, 8192L) == j) {
                return j;
            }
            jMax = Math.max(jMax, j16);
            j4 = 0;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fffb
    public final InputStream k() {
        return new fffu(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fffb
    public final String l(Charset charset) {
        ffez ffezVar = this.b;
        ffezVar.O(this.a);
        return ffezVar.l(charset);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fffb
    public final String p() {
        return q(Long.MAX_VALUE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fffb
    public final String q(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException(a.u(j, "limit < 0: "));
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jH = h((byte) 10, j2);
        if (jH != -1) {
            return ffgf.b(this.b, jH);
        }
        if (j2 < Long.MAX_VALUE && F(j2)) {
            ffez ffezVar = this.b;
            if (ffezVar.c((-1) + j2) == 13 && F(1 + j2) && ffezVar.c(j2) == 10) {
                return ffgf.b(ffezVar, j2);
            }
        }
        ffez ffezVar2 = new ffez();
        ffez ffezVar3 = this.b;
        ffezVar3.I(ffezVar2, 0L, Math.min(32L, ffezVar3.b));
        throw new EOFException("\\n not found: limit=" + Math.min(ffezVar3.b, j) + " content=" + ffezVar2.u().d() + "…");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        ffez ffezVar = this.b;
        if (ffezVar.b == 0 && this.a.b(ffezVar, 8192L) == -1) {
            return -1;
        }
        return ffezVar.read(byteBuffer);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "buffer(" + this.a + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fffb
    public final fffd v(long j) throws EOFException {
        C(j);
        return this.b.v(j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fffb
    public final short z() throws EOFException {
        C(2L);
        return this.b.z();
    }
}
