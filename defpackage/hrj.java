package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class hrj extends iay {
    public long a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public hrj(long j, long j2) {
        super(j);
        this.a = j2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iay
    public final iay a(long j) {
        return new hrj(j, this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iay
    public final void b(iay iayVar) {
        iayVar.getClass();
        this.a = ((hrj) iayVar).a;
    }
}
