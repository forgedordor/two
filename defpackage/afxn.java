package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afxn implements fdav {
    final /* synthetic */ List a;
    final /* synthetic */ afvt b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afxn(List list, afvt afvtVar) {
        this.a = list;
        this.b = afvtVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b4  */
    @Override // defpackage.fdav
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        eih eihVar = (eih) obj;
        int iIntValue = ((Number) obj2).intValue();
        hml hmlVar = (hml) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (true != hmlVar.D(eihVar) ? 2 : 4) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= true != hmlVar.B(iIntValue) ? 16 : 32;
        }
        if (hmlVar.J((i & 147) != 146, i & 1)) {
            afwv afwvVar = (afwv) this.a.get(iIntValue);
            hmlVar.v(-1381558881);
            if (afwvVar.a().a instanceof djyp) {
                hmlVar.v(-1381495394);
                djyg.e(afwvVar.a().a, egq.d(ics.e, 1.0f), null, null, hmlVar, 48, 12);
                hmlVar.o();
            } else {
                hmlVar.v(-1381304217);
                hmlVar.v(-460200884);
                if (iIntValue == 0) {
                    egt.a(egq.e(ics.e, 16.0f), hmlVar);
                    iIntValue = 0;
                }
                hmlVar.o();
                if (iIntValue != 0) {
                    boolean z = ((afwv) this.b.b.get(iIntValue + (-1))).a().a instanceof djyp;
                    List list = this.b.b;
                    boolean z2 = iIntValue == fcva.e(list) || (((afwv) list.get(iIntValue + 1)).a().a instanceof djyp);
                    djyu djyuVar = afwvVar.a().a;
                    ico icoVar = ics.e;
                    djyg.e(djyuVar, efy.i(icoVar, 12.0f, 0.0f, 2), new ije(dljt.a(hmlVar).F), djyh.a(z, z2, hmlVar), hmlVar, 0, 0);
                    if (!z2) {
                        egt.a(egq.e(icoVar, 2.0f), hmlVar);
                    }
                    hmlVar.o();
                }
            }
            hmlVar.o();
        } else {
            hmlVar.s();
        }
        return fctx.a;
    }
}
