package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class afj {
    private final String a;
    private int b = 2;
    private int c = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afj(String str) {
        lcg.i(str);
        this.a = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final afk a() {
        return new afk(new ajy(this.a, 2, this.b, null, null, null, new ajv(this.c), null, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(int i) {
        lcg.f(i, 1, 3, "cardinality");
        this.b = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(int i) {
        lcg.f(i, 0, 1, "indexingType");
        this.c = i;
    }
}
