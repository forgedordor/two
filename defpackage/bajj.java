package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bajj {
    public static final Object a = new Object();
    public static String b;
    public static bajj c;
    public final byte[] d;
    public final byte[] e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bajj(byte[] bArr, byte[] bArr2) {
        this.d = bArr;
        this.e = bArr2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static bajj a(String str) {
        synchronized (a) {
            if (!str.equals(b)) {
                return null;
            }
            return c;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b(String str, bajj bajjVar) {
        synchronized (a) {
            b = str;
            c = bajjVar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static byte[] d(byte[] bArr, byte[] bArr2) {
        return eomt.b(bArr, bArr2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean c() {
        byte[] bArr;
        byte[] bArr2 = this.d;
        return bArr2 != null && bArr2.length == 32 && (bArr = this.e) != null && bArr.length == 32;
    }
}
