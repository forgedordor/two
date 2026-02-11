package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ppk {
    public final ppm[] a;
    public final byte[] b;
    public final int c;
    private final String d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ppk(String str, ppm[] ppmVarArr) {
        this.d = str;
        this.b = null;
        this.a = ppmVarArr;
        this.c = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final String c(int i) {
        return i != 0 ? "ArrayBuffer" : "String";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String a() {
        b(0);
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(int i) {
        int i2 = this.c;
        if (i == i2) {
            return;
        }
        throw new IllegalStateException("Wrong data accessor type detected. " + c(i2) + " expected, but got " + c(i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ppk(byte[] bArr, ppm[] ppmVarArr) {
        bArr.getClass();
        this.b = bArr;
        this.d = null;
        this.a = ppmVarArr;
        this.c = 1;
    }
}
