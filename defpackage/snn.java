package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class snn implements eora {
    final /* synthetic */ snq a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public snn(snq snqVar) {
        this.a = snqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final /* bridge */ /* synthetic */ void b(Object obj) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final void hi(Throwable th) {
        snq snqVar = this.a;
        synchronized (snqVar.f) {
            snqVar.g = null;
        }
    }
}
