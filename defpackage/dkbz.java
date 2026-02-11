package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dkbz implements fdat {
    final /* synthetic */ dkcd a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dkbz(dkcd dkcdVar) {
        this.a = dkcdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            dlcq.a(this.a.f, null, hmlVar, 0, 2);
        }
        return fctx.a;
    }
}
