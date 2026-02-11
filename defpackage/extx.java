package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class extx {
    public final byte a;
    public final byte b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public extx(int i) {
        this.a = (byte) (i & 224);
        this.b = (byte) (i & 31);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a() {
        return (this.a >> 5) & 7;
    }
}
