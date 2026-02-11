package defpackage;

import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;

/* compiled from: PG */
/* loaded from: classes.dex */
final class saa {
    public final DataInputStream a;
    public final InputStream b = new rzy(this);
    public final PrintStream c = new PrintStream(new BufferedOutputStream(new rzz(this, (byte) 49)));
    public final PrintStream d = new PrintStream(new rzz(this, (byte) 50));
    public final DataOutputStream e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public saa(InputStream inputStream, OutputStream outputStream) {
        this.a = new DataInputStream(inputStream);
        this.e = new DataOutputStream(outputStream);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final byte a() {
        return this.a.readByte();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int b() {
        return this.a.readInt();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(int i) throws IOException {
        this.c.flush();
        this.d.flush();
        d((byte) 120, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(byte b, int i) throws IOException {
        DataOutputStream dataOutputStream = this.e;
        dataOutputStream.write(b);
        dataOutputStream.writeInt(i);
    }
}
