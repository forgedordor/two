package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class afsd implements fdav {
    final /* synthetic */ oxm a;
    final /* synthetic */ afrs b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afsd(oxm oxmVar, afrs afrsVar) {
        this.a = oxmVar;
        this.b = afrsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0094  */
    @Override // defpackage.fdav
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3, Object obj4) {
        afta afsxVar;
        boolean z;
        int iIntValue = ((Number) obj2).intValue();
        hml hmlVar = (hml) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        ((eih) obj).getClass();
        if ((iIntValue2 & 48) == 0) {
            iIntValue2 |= true != hmlVar.B(iIntValue) ? 16 : 32;
        }
        if ((iIntValue2 & 145) == 144 && hmlVar.I()) {
            hmlVar.s();
        } else {
            oxm oxmVar = this.a;
            afss afssVar = (afss) oxmVar.f(iIntValue);
            if (afssVar != null) {
                hmlVar.v(-1773913595);
                if (iIntValue > 0) {
                    afss afssVar2 = (afss) oxmVar.g(iIntValue - 1);
                    afsxVar = afssVar2 != null ? new afsx(afssVar2.c) : afsz.a;
                } else {
                    afsxVar = afsy.a;
                }
                afta aftaVar = afsxVar;
                boolean z2 = this.b.g.a;
                if (z2) {
                    if (iIntValue != oxmVar.a() - 1) {
                        afss afssVar3 = (afss) oxmVar.g(iIntValue + 1);
                        String str = afssVar3 != null ? afssVar3.c : null;
                        afss afssVar4 = (afss) oxmVar.f(iIntValue);
                        if (!fdbq.f(str, afssVar4 != null ? afssVar4.c : null)) {
                        }
                        afsw.b(afssVar, aftaVar, z, z2, hmlVar, 0);
                        hmlVar.o();
                    }
                    z = true;
                    afsw.b(afssVar, aftaVar, z, z2, hmlVar, 0);
                    hmlVar.o();
                } else {
                    z = false;
                    afsw.b(afssVar, aftaVar, z, z2, hmlVar, 0);
                    hmlVar.o();
                }
            } else {
                hmlVar.v(-1773487345);
                afsw.a(hmlVar, 0);
                hmlVar.o();
            }
        }
        return fctx.a;
    }
}
