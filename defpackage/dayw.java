package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class dayw implements fdat {
    final /* synthetic */ dayp a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dayw(dayp daypVar) {
        this.a = daypVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            dloh dlohVar = this.a.a;
            if (dlohVar != null) {
                dlor.c(dlohVar, null, null, null, false, null, hmlVar, 0, 62);
            }
        }
        return fctx.a;
    }
}
