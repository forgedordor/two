package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xsi {
    public final int a;
    public final dtic b;
    public final int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xsi(int i, dtic dticVar, int i2) {
        dticVar.getClass();
        this.a = i;
        this.b = dticVar;
        this.c = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xsi)) {
            return false;
        }
        xsi xsiVar = (xsi) obj;
        return this.a == xsiVar.a && fdbq.f(this.b, xsiVar.b) && this.c == xsiVar.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((this.a * 31) + this.b.hashCode()) * 31) + this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ExampleTheme(id=" + this.a + ", tonalPalette=" + this.b + ", nameResId=" + this.c + ")";
    }
}
