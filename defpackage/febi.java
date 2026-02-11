package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class febi extends fdzf {
    public final fdhv c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public febi(long j, febi febiVar, int i) {
        super(j, febiVar, i);
        this.c = new fdhv(febh.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdzf
    public final int a() {
        return febh.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdzf
    public final void l(int i) {
        fdhv fdhvVar = this.c;
        fdhvVar.a(i).c(febh.e);
        t();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "SemaphoreSegment[id=" + this.b + ", hashCode=" + hashCode() + "]";
    }
}
