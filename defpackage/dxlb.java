package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dxlb implements eora {
    final /* synthetic */ ejwy a;
    final /* synthetic */ ejwy b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxlb(ejwy ejwyVar, ejwy ejwyVar2) {
        this.a = ejwyVar;
        this.b = ejwyVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final void b(Object obj) {
        ejwy ejwyVar = this.a;
        if (ejwyVar != null) {
            ejwyVar.a(obj);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final void hi(Throwable th) {
        ejwy ejwyVar = this.b;
        if (ejwyVar != null) {
            ejwyVar.a(th);
        }
    }
}
