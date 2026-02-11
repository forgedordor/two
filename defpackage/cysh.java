package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cysh implements eind {
    final /* synthetic */ cysg a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cysh(cysg cysgVar) {
        this.a = cysgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eind
    public final /* bridge */ /* synthetic */ eine a(einb einbVar) {
        cyrn cyrnVar = this.a.c;
        ea eaVarH = cyrnVar.I().h("gaia_pairing_reset_primary");
        if (eaVarH != null) {
            cg cgVar = new cg(cyrnVar.I());
            cgVar.o(eaVarH);
            cgVar.c();
        }
        return eine.a;
    }
}
