package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ebis {
    private int b = 0;
    public int a = 0;
    private final OutputStream c = new ByteArrayOutputStream();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(byte[] bArr) throws IOException {
        this.c.write(bArr);
        this.b += bArr.length;
        this.a++;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() throws IOException {
        this.c.close();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() throws IOException {
        this.c.flush();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        ((ByteArrayOutputStream) this.c).reset();
        this.b = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final byte[] e() {
        return ((ByteArrayOutputStream) this.c).toByteArray();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(byte[] bArr, int i) throws IOException {
        this.c.write(bArr, 0, i);
        this.b += i;
        this.a++;
    }
}
