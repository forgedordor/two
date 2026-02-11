package defpackage;

import androidx.car.app.model.Alert;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ffcu implements Closeable {
    private static final Logger b = Logger.getLogger(ffbv.class.getName());
    public int a;
    private final fffa c;
    private final ffez d;
    private boolean e;
    private final ffbt f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ffcu(fffa fffaVar) {
        fffaVar.getClass();
        this.c = fffaVar;
        ffez ffezVar = new ffez();
        this.d = ffezVar;
        this.a = 16384;
        this.f = new ffbt(ffezVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
    
        r0 = r3.f;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void a(ffcz ffczVar) {
        ffbt ffbtVar;
        int iMin;
        int i;
        ffczVar.getClass();
        if (this.e) {
            throw new IOException("closed");
        }
        int i2 = this.a;
        if ((ffczVar.a & 32) != 0) {
            i2 = ffczVar.b[5];
        }
        this.a = i2;
        if (ffczVar.b() != -1 && (i = ffbtVar.d) != (iMin = Math.min(ffczVar.b(), 16384))) {
            if (iMin < i) {
                ffbtVar.b = Math.min(ffbtVar.b, iMin);
            }
            ffbtVar.c = true;
            ffbtVar.d = iMin;
            int i3 = ffbtVar.h;
            if (iMin < i3) {
                if (iMin == 0) {
                    ffbtVar.a();
                } else {
                    ffbtVar.e(i3 - iMin);
                }
            }
        }
        e(0, 0, 4, 1);
        this.c.flush();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void b() {
        if (this.e) {
            throw new IOException("closed");
        }
        Logger logger = b;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(fezr.k(">> CONNECTION ".concat(ffbv.a.d()), new Object[0]));
        }
        fffa fffaVar = this.c;
        fffaVar.L(ffbv.a);
        fffaVar.flush();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void c(boolean z, int i, ffez ffezVar, int i2) {
        if (this.e) {
            throw new IOException("closed");
        }
        e(i, i2, 0, z ? 1 : 0);
        if (i2 > 0) {
            fffa fffaVar = this.c;
            ffezVar.getClass();
            fffaVar.hO(ffezVar, i2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.e = true;
        this.c.close();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void d() {
        if (this.e) {
            throw new IOException("closed");
        }
        this.c.flush();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(int i, int i2, int i3, int i4) {
        Logger logger = b;
        if (logger.isLoggable(Level.FINE)) {
            fffd fffdVar = ffbv.a;
            logger.fine(ffbv.b(false, i, i2, i3, i4));
        }
        int i5 = this.a;
        if (i2 > i5) {
            throw new IllegalArgumentException(a.s(i2, i5, "FRAME_SIZE_ERROR length > ", ": "));
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            throw new IllegalArgumentException(a.g(i, "reserved bit set: "));
        }
        fffa fffaVar = this.c;
        byte[] bArr = fezr.a;
        fffaVar.Q((i2 >>> 16) & 255);
        fffaVar.Q((i2 >>> 8) & 255);
        fffaVar.Q(i2 & 255);
        fffaVar.Q(i3);
        fffaVar.Q(i4);
        fffaVar.S(i & Alert.DURATION_SHOW_INDEFINITELY);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void f(boolean z, int i, List list) {
        int i2;
        int i3;
        if (this.e) {
            throw new IOException("closed");
        }
        ffbt ffbtVar = this.f;
        if (ffbtVar.c) {
            int i4 = ffbtVar.b;
            if (i4 < ffbtVar.d) {
                ffbtVar.d(i4, 31, 32);
            }
            ffbtVar.c = false;
            ffbtVar.b = Alert.DURATION_SHOW_INDEFINITELY;
            ffbtVar.d(ffbtVar.d, 31, 32);
        }
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            ffbr ffbrVar = (ffbr) list.get(i5);
            fffd fffdVarG = ffbrVar.g.g();
            fffd fffdVar = ffbrVar.h;
            ffbr[] ffbrVarArr = ffbu.a;
            Integer num = (Integer) ffbu.b.get(fffdVarG);
            if (num != null) {
                int iIntValue = num.intValue();
                i3 = iIntValue + 1;
                if (i3 < 2 || i3 >= 8) {
                    i2 = i3;
                    i3 = -1;
                } else {
                    ffbr[] ffbrVarArr2 = ffbu.a;
                    if (fdbq.f(ffbrVarArr2[iIntValue].h, fffdVar)) {
                        i2 = i3;
                    } else if (fdbq.f(ffbrVarArr2[i3].h, fffdVar)) {
                        i3 = iIntValue + 2;
                        i2 = i3;
                    }
                }
            } else {
                i2 = -1;
                i3 = -1;
            }
            if (i3 == -1) {
                int i6 = ffbtVar.f + 1;
                int length = ffbtVar.e.length;
                while (true) {
                    if (i6 >= length) {
                        i3 = -1;
                        break;
                    }
                    ffbr ffbrVar2 = ffbtVar.e[i6];
                    ffbrVar2.getClass();
                    if (fdbq.f(ffbrVar2.g, fffdVarG)) {
                        ffbr ffbrVar3 = ffbtVar.e[i6];
                        ffbrVar3.getClass();
                        if (fdbq.f(ffbrVar3.h, fffdVar)) {
                            int i7 = i6 - ffbtVar.f;
                            int length2 = ffbu.a.length;
                            i3 = i7 + 61;
                            break;
                        } else if (i2 == -1) {
                            int i8 = i6 - ffbtVar.f;
                            int length3 = ffbu.a.length;
                            i2 = i8 + 61;
                        }
                    }
                    i6++;
                }
            }
            if (i3 != -1) {
                ffbtVar.d(i3, 127, 128);
            } else if (i2 == -1) {
                ffbtVar.a.P(64);
                ffbtVar.c(fffdVarG);
                ffbtVar.c(fffdVar);
                ffbtVar.b(ffbrVar);
            } else if (!fffdVarG.i(ffbr.a) || fdbq.f(ffbr.f, fffdVarG)) {
                ffbtVar.d(i2, 63, 64);
                ffbtVar.c(fffdVar);
                ffbtVar.b(ffbrVar);
            } else {
                ffbtVar.d(i2, 15, 0);
                ffbtVar.c(fffdVar);
            }
        }
        ffez ffezVar = this.d;
        long j = ffezVar.b;
        long jMin = Math.min(this.a, j);
        int i9 = j == jMin ? 4 : 0;
        if (z) {
            i9 |= 1;
        }
        e(i, (int) jMin, 1, i9);
        fffa fffaVar = this.c;
        fffaVar.hO(ffezVar, jMin);
        if (j > jMin) {
            long j2 = j - jMin;
            while (j2 > 0) {
                long jMin2 = Math.min(this.a, j2);
                j2 -= jMin2;
                e(i, (int) jMin2, 9, j2 == 0 ? 4 : 0);
                fffaVar.hO(ffezVar, jMin2);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void g(boolean z, int i, int i2) {
        if (this.e) {
            throw new IOException("closed");
        }
        e(0, 8, 6, z ? 1 : 0);
        fffa fffaVar = this.c;
        fffaVar.S(i);
        fffaVar.S(i2);
        fffaVar.flush();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void h(ffcz ffczVar) {
        if (this.e) {
            throw new IOException("closed");
        }
        int i = 0;
        e(0, Integer.bitCount(ffczVar.a) * 6, 4, 0);
        while (i < 10) {
            if (ffczVar.f(i)) {
                int i2 = i != 4 ? i != 7 ? i : 4 : 3;
                fffa fffaVar = this.c;
                fffaVar.T(i2);
                fffaVar.S(ffczVar.a(i));
            }
            i++;
        }
        this.c.flush();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void i(int i, long j) {
        if (this.e) {
            throw new IOException("closed");
        }
        if (j == 0 || j > 2147483647L) {
            throw new IllegalArgumentException(a.u(j, "windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: "));
        }
        e(i, 4, 8, 0);
        fffa fffaVar = this.c;
        fffaVar.S((int) j);
        fffaVar.flush();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void j(int i, int i2) {
        if (this.e) {
            throw new IOException("closed");
        }
        e(i, 4, 3, 0);
        fffa fffaVar = this.c;
        fffaVar.S(i2 - 1);
        fffaVar.flush();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void k(int i, int i2) {
        if (this.e) {
            throw new IOException("closed");
        }
        e(0, 8, 7, 0);
        fffa fffaVar = this.c;
        fffaVar.S(i);
        fffaVar.S(i2 - 1);
        fffaVar.flush();
    }
}
