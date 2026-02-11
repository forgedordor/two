package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ejzx extends ejzv {
    volatile long a;
    ekal b;
    ekal c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejzx(Object obj, int i, ekal ekalVar) {
        super(obj, i, ekalVar);
        this.a = Long.MAX_VALUE;
        int i2 = ekak.x;
        ejzp ejzpVar = ejzp.a;
        this.b = ejzpVar;
        this.c = ejzpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejyu, defpackage.ekal
    public final long c() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejyu, defpackage.ekal
    public final ekal g() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejyu, defpackage.ekal
    public final ekal i() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejyu, defpackage.ekal
    public final void m(ekal ekalVar) {
        this.b = ekalVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejyu, defpackage.ekal
    public final void o(ekal ekalVar) {
        this.c = ekalVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejyu, defpackage.ekal
    public final void q(long j) {
        this.a = j;
    }
}
