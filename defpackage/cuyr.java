package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cuyr implements efzm {
    final /* synthetic */ cuys a;
    private final fcsu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cuyr(cuys cuysVar, fcsu fcsuVar) {
        this.a = cuysVar;
        this.b = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efzm
    public final void a(efzk efzkVar) {
        cuys cuysVar = this.a;
        if (cuysVar.c.a() <= 1) {
            cuysVar.b.I(cuysVar.a, efzkVar.a());
        } else {
            cuysVar.b.E(cuysVar.a, efzkVar.a());
        }
        cuysVar.a.finish();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efzm
    public final void c(efyg efygVar) {
        ((abxv) this.b.b()).a(efygVar);
    }

    @Override // defpackage.efzm
    public final /* synthetic */ void b() {
    }

    @Override // defpackage.efzm
    public final /* synthetic */ void d() {
    }
}
