package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fbvw {
    public volatile boolean a;
    private long b;
    private long c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized boolean a(long j) {
        long j2 = this.c;
        if (j2 - j >= 0) {
            j = j2;
        }
        this.c = j;
        if (this.b - j >= 131072 || !this.a) {
            return false;
        }
        this.a = false;
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized boolean b(long j) {
        long j2 = this.b + j;
        this.b = j2;
        if (j2 - this.c < 131072 || this.a) {
            return false;
        }
        this.a = true;
        return true;
    }
}
