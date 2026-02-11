package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dmju implements fdat {
    final /* synthetic */ fctc a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dmju(fctc fctcVar) {
        this.a = fctcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            dpgp.a(true, null, hxe.d(-1097519108, new dmjt(this.a), hmlVar), hmlVar, 390, 2);
        }
        return fctx.a;
    }
}
