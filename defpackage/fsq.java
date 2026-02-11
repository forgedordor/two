package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class fsq implements fdat {
    final /* synthetic */ fdau a;
    final /* synthetic */ fss b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fsq(fdau fdauVar, fss fssVar) {
        this.a = fdauVar;
        this.b = fssVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            this.a.a(this.b, hmlVar, 6);
        }
        return fctx.a;
    }
}
