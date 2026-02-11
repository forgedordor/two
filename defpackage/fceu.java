package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fceu extends fcdk {
    final /* synthetic */ fcan a;
    final /* synthetic */ fcev b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fceu(fcev fcevVar, fcan fcanVar) {
        this.a = fcanVar;
        this.b = fcevVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcdk, defpackage.fcan
    public final void m(fcap fcapVar) {
        this.b.a.b();
        this.a.m(new fcet(this, fcapVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcdk
    protected final fcan p() {
        return this.a;
    }
}
