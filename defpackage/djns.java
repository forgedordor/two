package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class djns implements fdat {
    final /* synthetic */ djmv a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public djns(djmv djmvVar) {
        this.a = djmvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            djmd.i(this.a.d, null, hmlVar, 0);
        }
        return fctx.a;
    }
}
