package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dkdc implements fdat {
    final /* synthetic */ dkdh a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dkdc(dkdh dkdhVar) {
        this.a = dkdhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            dkdf.c(this.a.a, hmlVar, 0);
        }
        return fctx.a;
    }
}
