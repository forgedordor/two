package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class djnt implements fdat {
    final /* synthetic */ djmv a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public djnt(djmv djmvVar) {
        this.a = djmvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            djnw.b(this.a.g, hmlVar, 0);
        }
        return fctx.a;
    }
}
