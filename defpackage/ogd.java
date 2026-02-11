package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class ogd {
    public final mcr a;
    public final int b;
    public final String c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public ogd(mcs mcsVar, int i, int i2, String str) {
        this.a = (mcr) mcsVar.b.get(i);
        this.b = i2;
        this.c = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean a() {
        return this.a.c(this.b);
    }
}
