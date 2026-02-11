package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class crmo extends crol {
    public int a;
    public boolean b;
    public String c;
    public int d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public int j;
    public int k;
    public String l;
    public String m;
    public String n;
    public int o;
    public short p;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crol
    public final void a() {
        this.p = (short) (this.p | 16);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crol
    public final void b() {
        this.b = true;
        this.p = (short) (this.p | 2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crol
    public final void c(int i) {
        this.j = i;
        this.p = (short) (this.p | 128);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crol
    public final void d(int i) {
        this.k = i;
        this.p = (short) (this.p | 256);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crol
    public final void e(String str) {
        if (str == null) {
            throw new NullPointerException("Null networkCountryIso");
        }
        this.m = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crol
    public final void f() {
        this.p = (short) (this.p | 32);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crol
    public final void g(String str) {
        if (str == null) {
            throw new NullPointerException("Null simCountryIso");
        }
        this.l = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crol
    public final void h(int i) {
        this.d = i;
        this.p = (short) (this.p | 4);
    }
}
