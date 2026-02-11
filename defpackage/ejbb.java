package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ejbb implements eora {
    final /* synthetic */ ejbc a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejbb(ejbc ejbcVar) {
        this.a = ejbcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        this.a.set((ejba) obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final void hi(Throwable th) {
        this.a.setException(th);
    }
}
