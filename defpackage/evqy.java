package defpackage;

import androidx.car.app.model.Alert;
import java.nio.ByteBuffer;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class evqy extends evqz {
    public static final /* synthetic */ int a = 0;
    private final ByteBuffer h;
    private final long i;
    private long j;
    private long k;
    private final long l;
    private int m;
    private int n;
    private int o = Alert.DURATION_SHOW_INDEFINITELY;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public evqy(ByteBuffer byteBuffer) {
        this.h = byteBuffer.duplicate();
        long jE = evvz.e(byteBuffer);
        this.i = jE;
        this.j = byteBuffer.limit() + jE;
        long jPosition = jE + byteBuffer.position();
        this.k = jPosition;
        this.l = jPosition;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int G(long j) {
        return (int) (j - this.i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int S() {
        return (int) (this.j - this.k);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void T() {
        long j = this.j + this.m;
        this.j = j;
        int i = (int) (j - this.l);
        int i2 = this.o;
        if (i <= i2) {
            this.m = 0;
            return;
        }
        int i3 = i - i2;
        this.m = i3;
        this.j = j - i3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evqz
    public final void A(int i) {
        this.o = i;
        T();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void B(int i) throws evtj {
        if (i >= 0 && i <= S()) {
            this.k += i;
        } else {
            if (i >= 0) {
                throw new evtj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            throw new evtj("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evqz
    public final boolean C() {
        return this.k == this.j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evqz
    public final boolean D() {
        return r() != 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evqz
    public final boolean E(int i) throws evtj {
        int iB = evwj.b(i);
        int i2 = 0;
        if (iB == 0) {
            if (S() < 10) {
                while (i2 < 10) {
                    if (a() < 0) {
                        i2++;
                    }
                }
                throw new evtj("CodedInputStream encountered a malformed varint.");
            }
            while (i2 < 10) {
                long j = this.k;
                this.k = 1 + j;
                if (evvz.a(j) < 0) {
                    i2++;
                }
            }
            throw new evtj("CodedInputStream encountered a malformed varint.");
            return true;
        }
        if (iB == 1) {
            B(8);
            return true;
        }
        if (iB == 2) {
            B(j());
            return true;
        }
        if (iB == 3) {
            Q();
            z(evwj.c(evwj.a(i), 4));
            return true;
        }
        if (iB == 4) {
            P();
            return false;
        }
        if (iB != 5) {
            throw new evti();
        }
        B(4);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evqz
    public final byte[] F() throws evtj {
        int iJ = j();
        if (iJ < 0 || iJ > S()) {
            if (iJ > 0) {
                throw new evtj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (iJ == 0) {
                return evth.b;
            }
            throw new evtj("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        byte[] bArr = new byte[iJ];
        long j = this.k;
        long j2 = iJ;
        long j3 = j + j2;
        ByteBuffer byteBuffer = this.h;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        try {
            try {
                byteBuffer.position(G(j));
                byteBuffer.limit(G(j3));
                ByteBuffer byteBufferSlice = byteBuffer.slice();
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
                byteBufferSlice.get(bArr);
                this.k += j2;
                return bArr;
            } catch (IllegalArgumentException e) {
                evtj evtjVar = new evtj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                evtjVar.initCause(e);
                throw evtjVar;
            }
        } catch (Throwable th) {
            byteBuffer.position(iPosition);
            byteBuffer.limit(iLimit);
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final byte a() throws evtj {
        long j = this.k;
        if (j == this.j) {
            throw new evtj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.k = 1 + j;
        return evvz.a(j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evqz
    public final double b() {
        return Double.longBitsToDouble(q());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evqz
    public final float c() {
        return Float.intBitsToFloat(i());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evqz
    public final int d() {
        return (int) (this.k - this.l);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evqz
    public final int e(int i) throws evtj {
        if (i < 0) {
            throw new evtj("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int iD = i + d();
        int i2 = this.o;
        if (iD > i2) {
            throw new evtj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.o = iD;
        T();
        return i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evqz
    public final int f() {
        return j();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evqz
    public final int g() {
        return i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evqz
    public final int h() {
        return j();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int i() throws evtj {
        long j = this.k;
        if (this.j - j < 4) {
            throw new evtj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.k = 4 + j;
        int iA = evvz.a(j) & 255;
        int iA2 = evvz.a(1 + j) & 255;
        int iA3 = evvz.a(2 + j) & 255;
        return ((evvz.a(j + 3) & 255) << 24) | (iA2 << 8) | iA | (iA3 << 16);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0089, code lost:
    
        if (defpackage.evvz.a(r3) >= 0) goto L33;
     */
    @Override // defpackage.evqz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int j() {
        int i;
        long j = this.k;
        if (this.j != j) {
            long j2 = 1 + j;
            byte bA = evvz.a(j);
            if (bA >= 0) {
                this.k = j2;
                return bA;
            }
            if (this.j - j2 >= 9) {
                long j3 = 2 + j;
                int iA = (evvz.a(j2) << 7) ^ bA;
                if (iA < 0) {
                    i = iA ^ (-128);
                } else {
                    long j4 = 3 + j;
                    int iA2 = iA ^ (evvz.a(j3) << 14);
                    if (iA2 >= 0) {
                        i = iA2 ^ 16256;
                    } else {
                        j3 = 4 + j;
                        int iA3 = iA2 ^ (evvz.a(j4) << 21);
                        if (iA3 < 0) {
                            i = (-2080896) ^ iA3;
                        } else {
                            j4 = 5 + j;
                            byte bA2 = evvz.a(j3);
                            int i2 = (iA3 ^ (bA2 << 28)) ^ 266354560;
                            if (bA2 < 0) {
                                j3 = 6 + j;
                                if (evvz.a(j4) < 0) {
                                    j4 = 7 + j;
                                    if (evvz.a(j3) < 0) {
                                        j3 = 8 + j;
                                        if (evvz.a(j4) < 0) {
                                            j4 = j + 9;
                                            if (evvz.a(j3) < 0) {
                                                j3 = 10 + j;
                                            }
                                        }
                                    }
                                }
                                i = i2;
                            }
                            i = i2;
                        }
                    }
                    j3 = j4;
                }
                this.k = j3;
                return i;
            }
        }
        return (int) s();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evqz
    public final int k() {
        return i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evqz
    public final int l() {
        return H(j());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evqz
    public final int m() throws evtj {
        if (C()) {
            this.n = 0;
            return 0;
        }
        int iJ = j();
        this.n = iJ;
        if (evwj.a(iJ) != 0) {
            return iJ;
        }
        throw new evtj("Protocol message contained an invalid tag (zero).");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evqz
    public final int n() {
        return j();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evqz
    public final long o() {
        return q();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evqz
    public final long p() {
        return r();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long q() throws evtj {
        long j = this.k;
        if (this.j - j < 8) {
            throw new evtj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.k = 8 + j;
        long jA = evvz.a(j);
        long jA2 = evvz.a(1 + j);
        long jA3 = evvz.a(2 + j);
        long jA4 = evvz.a(3 + j);
        long jA5 = evvz.a(4 + j);
        return ((evvz.a(j + 7) & 255) << 56) | (jA & 255) | ((jA2 & 255) << 8) | ((jA3 & 255) << 16) | ((jA4 & 255) << 24) | ((jA5 & 255) << 32) | ((evvz.a(5 + j) & 255) << 40) | ((evvz.a(6 + j) & 255) << 48);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evqz
    public final long r() {
        long j;
        long j2;
        int i;
        long j3 = this.k;
        if (this.j != j3) {
            long j4 = 1 + j3;
            byte bA = evvz.a(j3);
            if (bA >= 0) {
                this.k = j4;
                return bA;
            }
            if (this.j - j4 >= 9) {
                long j5 = 2 + j3;
                int iA = (evvz.a(j4) << 7) ^ bA;
                if (iA >= 0) {
                    long j6 = 3 + j3;
                    int iA2 = iA ^ (evvz.a(j5) << 14);
                    if (iA2 >= 0) {
                        j = iA2 ^ 16256;
                    } else {
                        j5 = 4 + j3;
                        int iA3 = iA2 ^ (evvz.a(j6) << 21);
                        if (iA3 < 0) {
                            i = (-2080896) ^ iA3;
                        } else {
                            j6 = 5 + j3;
                            long jA = (evvz.a(j5) << 28) ^ iA3;
                            if (jA < 0) {
                                long j7 = 6 + j3;
                                long jA2 = (evvz.a(j6) << 35) ^ jA;
                                if (jA2 >= 0) {
                                    long j8 = 7 + j3;
                                    long jA3 = jA2 ^ (evvz.a(j7) << 42);
                                    if (jA3 >= 0) {
                                        j = 4363953127296L ^ jA3;
                                        j5 = j8;
                                    } else {
                                        j7 = 8 + j3;
                                        jA2 = jA3 ^ (evvz.a(j8) << 49);
                                        if (jA2 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            j5 = j3 + 9;
                                            long jA4 = (jA2 ^ (evvz.a(j7) << 56)) ^ 71499008037633920L;
                                            if (jA4 < 0) {
                                                long j9 = j3 + 10;
                                                if (evvz.a(j5) >= 0) {
                                                    j5 = j9;
                                                }
                                            }
                                            j = jA4;
                                        }
                                    }
                                    this.k = j5;
                                    return j;
                                }
                                j2 = -34093383808L;
                                j = j2 ^ jA2;
                                j5 = j7;
                                this.k = j5;
                                return j;
                            }
                            j = 266354560 ^ jA;
                        }
                    }
                    j5 = j6;
                    this.k = j5;
                    return j;
                }
                i = iA ^ (-128);
                j = i;
                this.k = j5;
                return j;
            }
        }
        return s();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final long s() throws evtj {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            j |= (r3 & 127) << i;
            if ((a() & 128) == 0) {
                return j;
            }
        }
        throw new evtj("CodedInputStream encountered a malformed varint.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evqz
    public final long t() {
        return q();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evqz
    public final long u() {
        return J(r());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evqz
    public final long v() {
        return r();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evqz
    public final evqs w() throws evtj {
        int iJ = j();
        if (iJ <= 0 || iJ > S()) {
            if (iJ == 0) {
                return evqs.b;
            }
            if (iJ < 0) {
                throw new evtj("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            throw new evtj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = new byte[iJ];
        long j = iJ;
        evvz.k(this.k, bArr, 0L, j);
        this.k += j;
        evqs evqsVar = evqs.b;
        return new evqq(bArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evqz
    public final String x() throws evtj {
        int iJ = j();
        if (iJ <= 0 || iJ > S()) {
            if (iJ == 0) {
                return "";
            }
            if (iJ < 0) {
                throw new evtj("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            throw new evtj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = new byte[iJ];
        long j = iJ;
        evvz.k(this.k, bArr, 0L, j);
        String str = new String(bArr, evth.a);
        this.k += j;
        return str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evqz
    public final String y() throws evtj {
        int iJ = j();
        if (iJ > 0 && iJ <= S()) {
            String strF = evwe.f(this.h, G(this.k), iJ);
            this.k += iJ;
            return strF;
        }
        if (iJ == 0) {
            return "";
        }
        if (iJ <= 0) {
            throw new evtj("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new evtj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evqz
    public final void z(int i) throws evtj {
        if (this.n != i) {
            throw new evtj("Protocol message end-group tag did not match expected tag.");
        }
    }
}
