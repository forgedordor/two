package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cifz {
    private long a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cifz(long j) {
        this.a = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cigb a() {
        return new cigb(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(ciga cigaVar) {
        this.a &= ~cigaVar.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(ciga cigaVar) {
        this.a |= cigaVar.f;
    }
}
