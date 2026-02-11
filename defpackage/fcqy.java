package defpackage;

import androidx.car.app.model.Alert;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fcqy implements fcqq {
    public int a;
    private final fffa b;
    private final ffez c;
    private final fcqt d;
    private boolean e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcqy(fffa fffaVar) {
        this.b = fffaVar;
        ffez ffezVar = new ffez();
        this.c = ffezVar;
        this.d = new fcqt(ffezVar);
        this.a = 16384;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcqq
    public final synchronized void a(fcrc fcrcVar) {
        if (this.e) {
            throw new IOException("closed");
        }
        int i = this.a;
        if ((fcrcVar.a & 32) != 0) {
            i = fcrcVar.b[5];
        }
        this.a = i;
        k(0, 0, (byte) 4, (byte) 1);
        this.b.flush();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcqq
    public final synchronized void b() {
        if (this.e) {
            throw new IOException("closed");
        }
        Logger logger = fcqz.a;
        if (logger.isLoggable(Level.FINE)) {
            logger.logp(Level.FINE, "io.grpc.okhttp.internal.framed.Http2$Writer", "connectionPreface", String.format(">> CONNECTION %s", fcqz.b.d()));
        }
        fffa fffaVar = this.b;
        fffaVar.aa(fcqz.b.k());
        fffaVar.flush();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcqq
    public final synchronized void c(boolean z, int i, ffez ffezVar, int i2) {
        if (this.e) {
            throw new IOException("closed");
        }
        k(i, i2, (byte) 0, z ? (byte) 1 : (byte) 0);
        if (i2 > 0) {
            this.b.hO(ffezVar, i2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.e = true;
        this.b.close();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcqq
    public final synchronized void d() {
        if (this.e) {
            throw new IOException("closed");
        }
        this.b.flush();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcqq
    public final synchronized void e(boolean z, int i, int i2) {
        if (this.e) {
            throw new IOException("closed");
        }
        k(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
        fffa fffaVar = this.b;
        fffaVar.S(i);
        fffaVar.S(i2);
        fffaVar.flush();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcqq
    public final synchronized void f(int i, fcqp fcqpVar) {
        if (this.e) {
            throw new IOException("closed");
        }
        int i2 = fcqpVar.s;
        if (i2 == -1) {
            throw new IllegalArgumentException();
        }
        k(i, 4, (byte) 3, (byte) 0);
        fffa fffaVar = this.b;
        fffaVar.S(i2);
        fffaVar.flush();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcqq
    public final synchronized void g(fcrc fcrcVar) {
        int i;
        if (this.e) {
            throw new IOException("closed");
        }
        int i2 = 0;
        k(0, Integer.bitCount(fcrcVar.a) * 6, (byte) 4, (byte) 0);
        while (i2 < 10) {
            if (fcrcVar.c(i2)) {
                if (i2 == 4) {
                    int i3 = i2;
                    i2 = 3;
                    i = i3;
                } else {
                    i = 7;
                    if (i2 == 7) {
                        i2 = 4;
                    } else {
                        i = i2;
                    }
                }
                fffa fffaVar = this.b;
                fffaVar.T(i2);
                fffaVar.S(fcrcVar.a(i));
                i2 = i;
            }
            i2++;
        }
        this.b.flush();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcqq
    public final synchronized void h(int i, long j) {
        if (this.e) {
            throw new IOException("closed");
        }
        if (j == 0) {
            throw fcqz.d("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", 0L);
        }
        k(i, 4, (byte) 8, (byte) 0);
        fffa fffaVar = this.b;
        fffaVar.S((int) j);
        fffaVar.flush();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcqq
    public final synchronized void i(fcqp fcqpVar, byte[] bArr) {
        if (this.e) {
            throw new IOException("closed");
        }
        int i = fcqpVar.s;
        if (i == -1) {
            throw fcqz.d("errorCode.httpCode == -1", new Object[0]);
        }
        k(0, 8, (byte) 7, (byte) 0);
        fffa fffaVar = this.b;
        fffaVar.S(0);
        fffaVar.S(i);
        fffaVar.flush();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005b  */
    @Override // defpackage.fcqq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void j(boolean z, int i, List list) {
        int i2;
        int i3;
        if (this.e) {
            throw new IOException("closed");
        }
        fcqt fcqtVar = this.d;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            fcqr fcqrVar = (fcqr) list.get(i4);
            fffd fffdVarG = fcqrVar.f.g();
            fffd fffdVar = fcqrVar.g;
            Integer num = (Integer) fcqu.c.get(fffdVarG);
            if (num != null) {
                int iIntValue = num.intValue();
                i3 = iIntValue + 1;
                if (i3 < 2 || i3 > 7) {
                    i2 = i3;
                    i3 = -1;
                } else {
                    fcqr[] fcqrVarArr = fcqu.b;
                    if (fcqrVarArr[iIntValue].g.equals(fffdVar)) {
                        i2 = i3;
                    } else if (fcqrVarArr[i3].g.equals(fffdVar)) {
                        i3 = iIntValue + 2;
                        i2 = i3;
                    }
                }
            } else {
                i2 = -1;
                i3 = -1;
            }
            if (i3 == -1) {
                int i5 = fcqtVar.d + 1;
                while (true) {
                    fcqr[] fcqrVarArr2 = fcqtVar.b;
                    if (i5 >= fcqrVarArr2.length) {
                        i3 = -1;
                        break;
                    }
                    if (fcqrVarArr2[i5].f.equals(fffdVarG)) {
                        if (fcqtVar.b[i5].g.equals(fffdVar)) {
                            int i6 = i5 - fcqtVar.d;
                            int length = fcqu.b.length;
                            i3 = i6 + 61;
                            break;
                        } else if (i2 == -1) {
                            int i7 = i5 - fcqtVar.d;
                            int length2 = fcqu.b.length;
                            i2 = i7 + 61;
                        }
                    }
                    i5++;
                }
            }
            if (i3 != -1) {
                fcqtVar.c(i3, 127, 128);
            } else if (i2 == -1) {
                fcqtVar.a.P(64);
                fcqtVar.b(fffdVarG);
                fcqtVar.b(fffdVar);
                fcqtVar.a(fcqrVar);
            } else if (!fffdVarG.i(fcqu.a) || fcqr.e.equals(fffdVarG)) {
                fcqtVar.c(i2, 63, 64);
                fcqtVar.b(fffdVar);
                fcqtVar.a(fcqrVar);
            } else {
                fcqtVar.c(i2, 15, 0);
                fcqtVar.b(fffdVar);
            }
        }
        ffez ffezVar = this.c;
        long j = ffezVar.b;
        int iMin = (int) Math.min(this.a, j);
        long j2 = iMin;
        k(i, iMin, (byte) 1, j == j2 ? (byte) 4 : (byte) 0);
        fffa fffaVar = this.b;
        fffaVar.hO(ffezVar, j2);
        if (j > j2) {
            long j3 = j - j2;
            while (j3 > 0) {
                int iMin2 = (int) Math.min(this.a, j3);
                long j4 = iMin2;
                j3 -= j4;
                k(i, iMin2, (byte) 9, j3 == 0 ? (byte) 4 : (byte) 0);
                fffaVar.hO(ffezVar, j4);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void k(int i, int i2, byte b, byte b2) {
        Logger logger = fcqz.a;
        if (logger.isLoggable(Level.FINE)) {
            logger.logp(Level.FINE, "io.grpc.okhttp.internal.framed.Http2$Writer", "frameHeader", fcqw.a(false, i, i2, b, b2));
        }
        int i3 = this.a;
        if (i2 > i3) {
            throw fcqz.d("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i3), Integer.valueOf(i2));
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            throw fcqz.d("reserved bit set: %s", Integer.valueOf(i));
        }
        fffa fffaVar = this.b;
        fffaVar.Q((i2 >>> 16) & 255);
        fffaVar.Q((i2 >>> 8) & 255);
        fffaVar.Q(i2 & 255);
        fffaVar.Q(b);
        fffaVar.Q(b2);
        fffaVar.S(i & Alert.DURATION_SHOW_INDEFINITELY);
    }
}
