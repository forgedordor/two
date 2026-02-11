package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class hrf extends iay {
    public float a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public hrf(long j, float f) {
        super(j);
        this.a = f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iay
    public final iay a(long j) {
        return new hrf(j, this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iay
    public final void b(iay iayVar) {
        iayVar.getClass();
        this.a = ((hrf) iayVar).a;
    }
}
