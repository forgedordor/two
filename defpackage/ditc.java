package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class ditc implements fdpm {
    final /* synthetic */ disb a;
    final /* synthetic */ hox b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ditc(disb disbVar, hox hoxVar) {
        this.a = disbVar;
        this.b = hoxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdpm
    public final /* bridge */ /* synthetic */ Object fO(Object obj, fcxy fcxyVar) {
        gvt gvtVar = (gvt) obj;
        if (gvtVar == gvt.a || gvtVar == gvt.b) {
            fdae fdaeVar = this.a.f;
            if (fdaeVar != null) {
                fdaeVar.invoke();
            }
            this.b.b(true);
        }
        return fctx.a;
    }
}
