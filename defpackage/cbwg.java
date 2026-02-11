package defpackage;

import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbwg {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final byte[] a(byte[] bArr) {
        int length = bArr.length;
        if (length < 32) {
            byte[] bArr2 = new byte[32];
            System.arraycopy(bArr, 0, bArr2, 32 - length, length);
            return bArr2;
        }
        if (length <= 32) {
            return bArr;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, length - 32, length);
        bArrCopyOfRange.getClass();
        return bArrCopyOfRange;
    }
}
