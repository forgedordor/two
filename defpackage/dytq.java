package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dytq extends dyay {
    final /* synthetic */ dytu a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dytq(dytu dytuVar) {
        this.a = dytuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyay
    public final void a() {
        dyrf.a(new Runnable() { // from class: dytn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                dytu dytuVar = this.a.a;
                dytuVar.h(true);
                dytuVar.q(((dyrq) dytuVar.e).b.b(), ((dyrq) dytuVar.e).b.a());
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyay
    public final void b(final Object obj) {
        dyrf.a(new Runnable() { // from class: dyto
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                dytu dytuVar = this.a.a;
                dytuVar.q(((dyrq) dytuVar.e).b.b(), obj);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyay
    public final void c(final ekgb ekgbVar) {
        dyrf.a(new Runnable() { // from class: dytp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                dytu dytuVar = this.a.a;
                dytuVar.q(ekgbVar, ((dyrq) dytuVar.e).b.a());
            }
        });
    }
}
