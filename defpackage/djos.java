package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class djos implements fdat {
    final /* synthetic */ float a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public djos(float f) {
        this.a = f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            egt.a(joj.a(egq.k(ics.e, this.a), "AnimationPlaceholder"), hmlVar);
        }
        return fctx.a;
    }
}
