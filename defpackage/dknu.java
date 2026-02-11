package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dknu implements fdat {
    final /* synthetic */ hsf a;
    final /* synthetic */ dkny b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dknu(hsf hsfVar, dkny dknyVar) {
        this.a = hsfVar;
        this.b = dknyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004a  */
    @Override // defpackage.fdat
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        iby ibyVar;
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            ics icsVarA = joj.a(ien.a(ics.e, ((Number) this.a.a()).floatValue()), "reactions_bar_popup_content");
            dkny dknyVar = this.b;
            dkzd dkzdVar = dknyVar.a;
            dkzc dkzcVar = dkzdVar.h;
            if (dkzcVar.a) {
                int i = dknyVar.b.c - 1;
                if (i == 0) {
                    ibyVar = ibw.d;
                } else if (i != 2) {
                    ibyVar = ibw.f;
                }
                dkzb.c(new dkzd(dkzdVar.a, dkzdVar.b, dkzdVar.d, ibyVar, dkzcVar, dkzdVar.i), icsVarA, hmlVar, 0, 0);
            } else {
                ibyVar = ibw.e;
                dkzb.c(new dkzd(dkzdVar.a, dkzdVar.b, dkzdVar.d, ibyVar, dkzcVar, dkzdVar.i), icsVarA, hmlVar, 0, 0);
            }
        }
        return fctx.a;
    }
}
