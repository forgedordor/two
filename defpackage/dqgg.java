package defpackage;

import android.net.Uri;
import androidx.compose.foundation.selection.SelectableElement;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dqgg implements fdav {
    final /* synthetic */ List a;
    final /* synthetic */ dqiu b;
    final /* synthetic */ boolean c;
    final /* synthetic */ dqga d;
    final /* synthetic */ hri e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dqgg(List list, dqiu dqiuVar, hri hriVar, boolean z, dqga dqgaVar) {
        this.a = list;
        this.b = dqiuVar;
        this.e = hriVar;
        this.c = z;
        this.d = dqgaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v1, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r6v2, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r6v3, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01f5  */
    @Override // defpackage.fdav
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ Object a(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        dqcs dqcsVar;
        boolean z;
        int i2;
        hri hriVar;
        String str;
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
            dqcs dqcsVar2 = (dqcs) this.a.get(iIntValue);
            hmlVar.v(-2138528359);
            ico icoVar = ics.e;
            ics icsVarA = iex.a(egq.o(egq.b(icoVar, 1.0f), 88.0f), evn.b(15.0f));
            hri hriVar2 = this.e;
            boolean z2 = hriVar2.c() == iIntValue;
            hmlVar.v(-1224400529);
            boolean z3 = (((i & 112) ^ 48) > 32 && hmlVar.B(iIntValue)) || (i & 48) == 32;
            dqiu dqiuVar = this.b;
            boolean zD = z3 | hmlVar.D(dqiuVar) | hmlVar.D(dqcsVar2);
            Object objF = hmlVar.f();
            if (zD || objF == hmk.a) {
                objF = new dqge(iIntValue, dqiuVar, hriVar2, dqcsVar2);
                hmlVar.y(objF);
            }
            hmlVar.o();
            ics icsVarA2 = dkl.a(icsVarA.a(new SelectableElement(z2, null, null, true, true, null, (fdae) objF)), dpgk.a(glz.a(hmlVar)), ikj.a);
            dqck dqckVar = dqcsVar2.e;
            if (dqckVar == null) {
                dqckVar = dqck.a;
            }
            dqcm dqcmVar = dqckVar.c;
            if (dqcmVar == null) {
                dqcmVar = dqcm.a;
            }
            long jD = ijg.d(dqcmVar.b);
            dqck dqckVar2 = dqcsVar2.e;
            if (dqckVar2 == null) {
                dqckVar2 = dqck.a;
            }
            dqcm dqcmVar2 = dqckVar2.c;
            if (dqcmVar2 == null) {
                dqcmVar2 = dqcm.a;
            }
            long jD2 = ijg.d(dqcmVar2.c);
            dqck dqckVar3 = dqcsVar2.e;
            if (dqckVar3 == null) {
                dqckVar3 = dqck.a;
            }
            dqcm dqcmVar3 = dqckVar3.c;
            if (dqcmVar3 == null) {
                dqcmVar3 = dqcm.a;
            }
            ics icsVarA3 = dlrj.a(icsVarA2, jD, jD2, dqcmVar3.d);
            if (hriVar2.c() == iIntValue) {
                icsVarA3 = icsVarA3.a(dkr.c(icoVar, 3.0f, ije.c, evn.b(15.0f)));
            }
            int iB = dqcv.b(dqcsVar2.c);
            if (iB == 0) {
                iB = 1;
            }
            ics icsVarA4 = dihi.a(icsVarA3, jqu.b(dqct.f(iB), hmlVar), true);
            ixm ixmVarA = ecz.a(ibw.e, false);
            long jB = hmg.b(hmlVar);
            long j = jB ^ (jB >>> 32);
            hxi hxiVarN = hmlVar.N();
            ics icsVarB = icj.b(hmlVar, icsVarA4);
            fdae fdaeVar = jbb.a;
            hmlVar.M();
            hmlVar.x();
            if (hmlVar.H()) {
                hmlVar.j(fdaeVar);
            } else {
                hmlVar.z();
            }
            int i3 = (int) j;
            hsk.b(hmlVar, ixmVarA, jbb.e);
            hsk.b(hmlVar, hxiVarN, jbb.d);
            fdat fdatVar = jbb.f;
            if (hmlVar.H() || !fdbq.f(hmlVar.f(), Integer.valueOf(i3))) {
                Integer numValueOf = Integer.valueOf(i3);
                hmlVar.y(numValueOf);
                hmlVar.h(numValueOf, fdatVar);
            }
            hsk.b(hmlVar, icsVarB, jbb.c);
            edf edfVar = edf.a;
            hmlVar.v(-1862156442);
            if (dqct.d(dqcsVar2)) {
                Uri uriA = dqct.a(dqcsVar2);
                if (uriA == null) {
                    dqcsVar = dqcsVar2;
                    z = true;
                    i2 = 0;
                    hriVar = hriVar2;
                } else {
                    ics icsVarB2 = edfVar.b(idb.a(icoVar, 0.0f));
                    i2 = 0;
                    iby ibyVar = ibw.g;
                    iva ivaVar = iuz.d;
                    dqcsVar2.getClass();
                    int iB2 = dqcv.b(dqcsVar2.c);
                    if (iB2 == 0) {
                        str = "UNRECOGNIZED";
                        String strConcat = "mood_selection_background_".concat(str);
                        dqcsVar = dqcsVar2;
                        hriVar = hriVar2;
                        z = true;
                        djrv.a(uriA, null, icsVarB2, null, null, ibyVar, ivaVar, null, 0.0f, null, null, null, strConcat, null, null, null, hmlVar, 14155824, 0, 491320);
                    } else {
                        switch (iB2) {
                            case 2:
                                str = "VOICE_MOOD_TYPE_UNKNOWN";
                                break;
                            case 3:
                                str = "VOICE_MOOD_TYPE_NONE";
                                break;
                            case 4:
                                str = "VOICE_MOOD_TYPE_CELEBRATE";
                                break;
                            case 5:
                                str = "VOICE_MOOD_TYPE_LOVE";
                                break;
                            case 6:
                                str = "VOICE_MOOD_TYPE_LAUGHING";
                                break;
                            case 7:
                                str = "VOICE_MOOD_TYPE_SOBBING";
                                break;
                            case 8:
                                str = "VOICE_MOOD_TYPE_HAPPY";
                                break;
                            case 9:
                                str = "VOICE_MOOD_TYPE_ANGRY";
                                break;
                            case 10:
                                str = "VOICE_MOOD_TYPE_SHOCKED";
                                break;
                            case 11:
                                str = "VOICE_MOOD_TYPE_ANNOYED";
                                break;
                            case 12:
                                str = "VOICE_MOOD_TYPE_SAD";
                                break;
                        }
                        String strConcat2 = "mood_selection_background_".concat(str);
                        dqcsVar = dqcsVar2;
                        hriVar = hriVar2;
                        z = true;
                        djrv.a(uriA, null, icsVarB2, null, null, ibyVar, ivaVar, null, 0.0f, null, null, null, strConcat2, null, null, null, hmlVar, 14155824, 0, 491320);
                    }
                }
                hmlVar = hmlVar;
            } else {
                dqcsVar = dqcsVar2;
                z = true;
                i2 = 0;
                hriVar = hriVar2;
            }
            hmlVar.o();
            hmlVar.v(-1862139498);
            if (this.c) {
                dqga dqgaVar = this.d;
                boolean z4 = (dqgaVar.c && hriVar.c() == 0 && ((Boolean) hro.a(dqgaVar.d, hmlVar).a()).booleanValue()) ? z : i2;
                hmlVar.o();
                dqgh.a(dqcsVar, z4, hmlVar, i2);
                hmlVar.n();
                hmlVar.o();
            }
        } else {
            hmlVar.s();
        }
        return fctx.a;
    }
}
