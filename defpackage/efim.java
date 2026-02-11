package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class efim {
    final String a;
    public int b = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public efim(String str) {
        this.a = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final char a() {
        ejwl.l(d());
        String str = this.a;
        str.getClass();
        return str.charAt(this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String b(ejvf ejvfVar) {
        ejwl.l(d());
        int i = this.b;
        String strC = c(ejvfVar);
        ejwl.l(this.b != i);
        return strC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String c(ejvf ejvfVar) {
        String str = this.a;
        str.getClass();
        int i = this.b;
        this.b = ejvfVar.f().e(str, i);
        return d() ? str.substring(i, this.b) : str.substring(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean d() {
        String str = this.a;
        str.getClass();
        int i = this.b;
        return i >= 0 && i < str.length();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(char c) {
        ejwl.l(d());
        ejwl.l(a() == c);
        this.b++;
    }
}
