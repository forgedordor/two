package defpackage;

import androidx.car.app.model.Alert;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class exty implements Closeable {
    public extx a;
    private final InputStream c;
    private final byte[] d = new byte[8];
    public final extz b = new extz();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public exty(InputStream inputStream) {
        this.c = inputStream;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void f() {
        this.a = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void g(byte[] bArr, int i) throws IOException {
        int i2 = 0;
        while (i2 != i) {
            int i3 = this.c.read(bArr, i2, i - i2);
            if (i3 == -1) {
                throw new EOFException();
            }
            i2 += i3;
        }
        f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void h(int i) throws IOException {
        g(this.d, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long a() throws IOException {
        byte b = this.a.b;
        if (b < 24) {
            f();
            return b;
        }
        if (b == 24) {
            int i = this.c.read();
            if (i == -1) {
                throw new EOFException();
            }
            f();
            return i & 255;
        }
        if (b == 25) {
            h(2);
            byte[] bArr = this.d;
            return (bArr[1] & 255) | ((bArr[0] & 255) << 8);
        }
        if (b == 26) {
            h(4);
            byte[] bArr2 = this.d;
            return (bArr2[3] & 255) | ((bArr2[0] & 255) << 24) | ((bArr2[1] & 255) << 16) | ((bArr2[2] & 255) << 8);
        }
        if (b != 27) {
            throw new IOException(String.format("invalid additional information %s for major type %s", Byte.valueOf(b), Integer.valueOf(this.a.a())));
        }
        h(8);
        byte[] bArr3 = this.d;
        return ((bArr3[0] & 255) << 56) | ((bArr3[1] & 255) << 48) | ((bArr3[2] & 255) << 40) | ((bArr3[3] & 255) << 32) | ((bArr3[4] & 255) << 24) | ((bArr3[5] & 255) << 16) | ((bArr3[6] & 255) << 8) | (bArr3[7] & 255);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final extx b() throws IOException {
        long jA;
        long jA2;
        if (this.a == null) {
            int i = this.c.read();
            if (i == -1) {
                this.b.b();
                return null;
            }
            extx extxVar = new extx(i);
            this.a = extxVar;
            byte b = extxVar.a;
            long j = -2;
            if (b == -128 || b == -96 || b == -64) {
                jA = this.b.a();
                if (jA == -1) {
                    if (jA == -2) {
                    }
                    extz extzVar = this.b;
                    jA2 = extzVar.a();
                    if (jA2 != 1) {
                        extzVar.a.pop();
                    } else if (jA2 > 1) {
                        extzVar.e(jA2 - 1);
                    } else if (jA2 == -4) {
                        extzVar.e(-5L);
                    } else if (jA2 == -5) {
                        extzVar.e(-4L);
                    }
                } else {
                    j = jA;
                }
                extz.g("expected non-string scope but found %s", Long.valueOf(j));
                extz extzVar2 = this.b;
                jA2 = extzVar2.a();
                if (jA2 != 1) {
                }
            } else {
                if (b != -32) {
                    if (b != 0 && b != 32) {
                        if (b == 64) {
                            this.b.c(-1L);
                        } else {
                            if (b != 96) {
                                throw new IllegalStateException(String.format("invalid major type: %s", Integer.valueOf(extxVar.a())));
                            }
                            this.b.c(-2L);
                        }
                    }
                    extz extzVar22 = this.b;
                    jA2 = extzVar22.a();
                    if (jA2 != 1) {
                    }
                } else if (extxVar.b == 31) {
                    extz extzVar3 = this.b;
                    long jA3 = extzVar3.a();
                    if (jA3 >= 0) {
                        extz.g("expected indefinite length scope but found %s", Long.valueOf(jA3));
                    } else if (jA3 == -5) {
                        extz.f("expected a value for dangling key in indefinite-length map");
                    }
                    extzVar3.a.pop();
                }
                jA = this.b.a();
                if (jA == -1) {
                }
                extz.g("expected non-string scope but found %s", Long.valueOf(j));
                extz extzVar222 = this.b;
                jA2 = extzVar222.a();
                if (jA2 != 1) {
                }
            }
        }
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() throws IOException {
        b();
        if (this.a.b == 31) {
            throw new IllegalStateException(String.format("expected definite length but found %s", (byte) 31));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.c.close();
        this.b.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(byte b) throws IOException {
        b();
        if (this.a.a != b) {
            throw new IllegalStateException(String.format("expected major type %s but found %s", Integer.valueOf((b >> 5) & 7), Integer.valueOf(this.a.a())));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final byte[] e() throws IOException {
        c();
        long jA = a();
        if (jA < 0 || jA > 2147483647L) {
            throw new UnsupportedOperationException(String.format("the maximum supported byte/text string length is %s bytes", Integer.valueOf(Alert.DURATION_SHOW_INDEFINITELY)));
        }
        if (this.c.available() < jA) {
            throw new EOFException();
        }
        int i = (int) jA;
        byte[] bArr = new byte[i];
        g(bArr, i);
        return bArr;
    }
}
