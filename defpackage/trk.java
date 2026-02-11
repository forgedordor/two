package defpackage;

import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class trk implements efzm {
    final /* synthetic */ trl a;
    private final fcsu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public trk(trl trlVar, fcsu fcsuVar) {
        this.a = trlVar;
        this.b = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efzm
    public final void a(efzk efzkVar) {
        cg cgVar = new cg(this.a.a.a());
        efwo efwoVarA = efzkVar.a();
        trm trmVar = new trm();
        eyhj.e(trmVar);
        ehok.b(trmVar, efwoVarA);
        cgVar.D(R.id.fragment_container, trmVar);
        cgVar.c();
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
