package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctge implements afju {
    private final fcsu a;
    private efwo b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctge(fcsu fcsuVar) {
        fcsuVar.getClass();
        this.a = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afju
    public final void a(efwo efwoVar) {
        if (!crtr.e() || fdbq.f(efwoVar, this.b)) {
            return;
        }
        this.b = efwoVar;
        ((csms) this.a.b()).b(efwoVar);
    }
}
