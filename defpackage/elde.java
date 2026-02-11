package defpackage;

import j$.util.Objects;
import java.nio.ByteOrder;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class elde {
    private static final eldb a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:9:0x0020) to fix multi-entry loop: BACK_EDGE: B:9:0x0020 -> B:10:0x0022 */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0022, code lost:
    
        r0 = defpackage.elda.a;
     */
    static {
        eldb eldbVar = Objects.equals(System.getProperty("os.arch"), "amd64") ? ByteOrder.nativeOrder().equals(ByteOrder.LITTLE_ENDIAN) ? eldd.UNSAFE_LITTLE_ENDIAN : eldd.UNSAFE_BIG_ENDIAN : elda.a;
        a = eldbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static int a(byte[] bArr, int i) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static long b(byte[] bArr, int i) {
        return a.a(bArr, i);
    }
}
