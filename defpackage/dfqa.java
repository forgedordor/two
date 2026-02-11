package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfqa {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean a(InputStream inputStream, byte[] bArr) throws IOException {
        inputStream.mark(bArr.length + 4);
        try {
            int i = inputStream.read();
            if (i == 13) {
                i = inputStream.read();
            }
            if (i == 10) {
                i = inputStream.read();
            }
            if (i == 45 && inputStream.read() == 45) {
                for (byte b : bArr) {
                    int i2 = inputStream.read();
                    int i3 = (i2 != -1 && b == i2) ? i3 + 1 : 0;
                }
                inputStream.reset();
                return true;
            }
            return false;
        } finally {
            inputStream.reset();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(InputStream inputStream) throws IOException {
        inputStream.mark(1);
        int i = inputStream.read();
        if (i == 13) {
            inputStream.mark(1);
            i = inputStream.read();
        }
        if (i != 10) {
            inputStream.reset();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r3.read();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String c(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
        try {
            int i = inputStream.read();
            while (true) {
                if (i != -1) {
                    if (i == 13) {
                        break;
                    }
                    if (i == 10) {
                        break;
                    }
                    byteArrayOutputStream.write(i);
                    i = inputStream.read();
                } else {
                    break;
                }
            }
            byteArrayOutputStream.close();
            return new String(byteArrayOutputStream.toByteArray(), "utf-8");
        } catch (Throwable th) {
            byteArrayOutputStream.close();
            throw th;
        }
    }
}
