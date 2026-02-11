package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class rgr {
    private boolean a;
    private boolean b;
    private boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean e() {
        return (this.c || this.b) && this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final synchronized void a() {
        this.b = false;
        this.a = false;
        this.c = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final synchronized boolean b() {
        this.b = true;
        return e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final synchronized boolean c() {
        this.c = true;
        return e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final synchronized boolean d() {
        this.a = true;
        return e();
    }
}
