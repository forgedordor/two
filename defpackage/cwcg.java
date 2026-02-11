package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cwcg implements fdau {
    final /* synthetic */ cwbx a;
    final /* synthetic */ fdae b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cwcg(cwbx cwbxVar, fdae fdaeVar) {
        this.a = cwbxVar;
        this.b = fdaeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        hml hmlVar = (hml) obj2;
        int iIntValue = ((Number) obj3).intValue();
        ((edp) obj).getClass();
        if ((iIntValue & 17) == 16 && hmlVar.I()) {
            hmlVar.s();
        } else {
            cwch.b(hxe.d(-1168386932, new cwcf(this.a, this.b), hmlVar), hmlVar, 6);
        }
        return fctx.a;
    }
}
