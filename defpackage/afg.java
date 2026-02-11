package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class afg {
    private final String a;
    private int b = 2;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afg(String str) {
        lcg.i(str);
        this.a = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final afh a() {
        return new afh(new ajy(this.a, 3, this.b, null, null, null, null, null, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(int i) {
        lcg.f(i, 1, 3, "cardinality");
        this.b = i;
    }
}
