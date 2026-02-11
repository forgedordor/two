package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class djli implements fdat {
    final /* synthetic */ djml a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public djli(djml djmlVar) {
        this.a = djmlVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            dktq dktqVar = this.a.h;
            if (dktqVar != null) {
                djmd.a(null, dktqVar.c, dktqVar.a, false, hmlVar, 0, 9);
            }
        }
        return fctx.a;
    }
}
