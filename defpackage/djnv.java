package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class djnv implements fdat {
    final /* synthetic */ djmv a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public djnv(djmv djmvVar) {
        this.a = djmvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            djmv djmvVar = this.a;
            djmd.h(djmvVar.b, djmvVar.c, null, hmlVar, 0, 12);
        }
        return fctx.a;
    }
}
