package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dmln implements fdat {
    final /* synthetic */ dmoz a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dmln(dmoz dmozVar) {
        this.a = dmozVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            dmlr.n(this.a.n, null, hmlVar, 0);
        }
        return fctx.a;
    }
}
