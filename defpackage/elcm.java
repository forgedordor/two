package defpackage;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class elcm extends ByteArrayOutputStream {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public elcm(int i) {
        super(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final int a() {
        return this.count;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void b(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        if (this.count + iRemaining > this.buf.length) {
            this.buf = Arrays.copyOf(this.buf, this.count + iRemaining);
        }
        byteBuffer.get(this.buf, this.count, iRemaining);
        this.count += iRemaining;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final byte[] c() {
        return this.buf;
    }
}
