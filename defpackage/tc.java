package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class tc {
    public wv a;
    public wv b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public tc(wv wvVar, wv wvVar2, int i, int i2, int i3, int i4) {
        this.a = wvVar;
        this.b = wvVar2;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ChangeInfo{oldHolder=" + this.a + ", newHolder=" + this.b + ", fromX=" + this.c + ", fromY=" + this.d + ", toX=" + this.e + ", toY=" + this.f + '}';
    }
}
