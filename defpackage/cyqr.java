package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cyqr extends lxd {
    public boolean a = true;
    public boolean b = false;
    private boolean d = false;
    public final lvy c = new lvy(false);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void e() {
        boolean z = false;
        if (this.b && this.a) {
            z = true;
        }
        if (this.d != z) {
            this.d = z;
            this.c.j(Boolean.valueOf(z));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(boolean z) {
        this.a = z;
        e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(boolean z) {
        this.b = z;
        e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        this.b = !this.b;
        e();
    }
}
