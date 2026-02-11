package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dlom implements fdat {
    final /* synthetic */ dloh a;
    final /* synthetic */ igr b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dlom(dloh dlohVar, igr igrVar) {
        this.a = dlohVar;
        this.b = igrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            dloh dlohVar = this.a;
            dlob.b(dlohVar.a, this.b, hmlVar, 0);
        }
        return fctx.a;
    }
}
