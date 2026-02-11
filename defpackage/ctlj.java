package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class ctlj implements fdav {
    final /* synthetic */ oxm a;
    final /* synthetic */ ctju b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctlj(oxm oxmVar, ctju ctjuVar) {
        this.a = oxmVar;
        this.b = ctjuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a5  */
    @Override // defpackage.fdav
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3, Object obj4) {
        ctnf ctncVar;
        boolean z;
        ctmw ctmwVarA;
        ctmw ctmwVarA2;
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
            ctmp ctmpVar = (ctmp) oxmVar.f(iIntValue);
            if (ctmpVar != null) {
                hmlVar.v(-876270041);
                ctmw ctmwVarA3 = ctmpVar.a();
                if (iIntValue > 0) {
                    ctmp ctmpVar2 = (ctmp) oxmVar.g(iIntValue - 1);
                    ctncVar = ctmpVar2 != null ? new ctnc(ctmpVar2.a().c) : ctne.a;
                } else {
                    ctncVar = ctnd.a;
                }
                ctnf ctnfVar = ctncVar;
                boolean z2 = this.b.b;
                if (z2) {
                    if (iIntValue != oxmVar.a() - 1) {
                        ctmp ctmpVar3 = (ctmp) oxmVar.g(iIntValue + 1);
                        String str = null;
                        String str2 = (ctmpVar3 == null || (ctmwVarA2 = ctmpVar3.a()) == null) ? null : ctmwVarA2.c;
                        ctmp ctmpVar4 = (ctmp) oxmVar.f(iIntValue);
                        if (ctmpVar4 != null && (ctmwVarA = ctmpVar4.a()) != null) {
                            str = ctmwVarA.c;
                        }
                        if (!fdbq.f(str2, str)) {
                        }
                        ctna.b(ctmwVarA3, ctnfVar, z, z2, hmlVar, 0);
                        hmlVar.o();
                    }
                    z = true;
                    ctna.b(ctmwVarA3, ctnfVar, z, z2, hmlVar, 0);
                    hmlVar.o();
                } else {
                    z = false;
                    ctna.b(ctmwVarA3, ctnfVar, z, z2, hmlVar, 0);
                    hmlVar.o();
                }
            } else {
                hmlVar.v(-875854362);
                ctna.a(hmlVar, 0);
                hmlVar.o();
            }
        }
        return fctx.a;
    }
}
