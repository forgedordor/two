package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fgsp extends fgsu {
    final StringBuilder a = new StringBuilder();
    String b = null;
    final StringBuilder c = new StringBuilder();
    final StringBuilder d = new StringBuilder();
    boolean e = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgsp() {
        this.h = 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgsu
    public final void a() {
        r(this.a);
        this.b = null;
        r(this.c);
        r(this.d);
        this.e = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final String b() {
        return this.a.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "<!doctype " + b() + ">";
    }
}
