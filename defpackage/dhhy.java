package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dhhy implements eora {
    final /* synthetic */ dbyk a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhhy(dbyk dbykVar) {
        this.a = dbykVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        dejq dejqVar = (dejq) obj;
        if (dejqVar == null) {
            return;
        }
        if (dejqVar.b()) {
            this.a.c();
        } else {
            dhja.d(dhia.a, "skipped logging metric due to user logging consent preferences", new Object[0]);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final void hi(Throwable th) {
        dhja.h(dhia.a, "failed to get User consent with cause %s", th.getMessage());
    }
}
