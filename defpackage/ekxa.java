package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ekxa {
    public final InputStream a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ekxa(InputStream inputStream) {
        this.a = inputStream;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final byte a() {
        return ekwz.a(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final double b() {
        InputStream inputStream = this.a;
        return Double.longBitsToDouble(((ekwz.a(inputStream) & 255) << 56) | (ekwz.a(inputStream) & 255) | ((ekwz.a(inputStream) & 255) << 8) | ((ekwz.a(inputStream) & 255) << 16) | ((ekwz.a(inputStream) & 255) << 24) | ((ekwz.a(inputStream) & 255) << 32) | ((ekwz.a(inputStream) & 255) << 40) | ((ekwz.a(inputStream) & 255) << 48));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int c() {
        return (a() & 255) | ((a() & 255) << 8) | ((a() & 255) << 16) | ((a() & 255) << 24);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int d() {
        return (int) e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long e() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            j |= (r3 & 127) << i;
            if ((ekwz.a(this.a) & 128) == 0) {
                return j;
            }
        }
        throw new IOException("Malformed varint.");
    }
}
