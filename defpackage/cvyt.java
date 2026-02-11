package defpackage;

import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.conversation.penpal.PenpalBotConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cvyt extends fcyz implements fdax {
    /* synthetic */ Object a;
    /* synthetic */ Object b;
    /* synthetic */ Object c;
    /* synthetic */ Object d;
    /* synthetic */ Object e;
    final /* synthetic */ cvyx f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cvyt(cvyx cvyxVar, fcxy fcxyVar) {
        super(6, fcxyVar);
        this.f = cvyxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdax
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        cvyt cvytVar = new cvyt(this.f, (fcxy) obj6);
        cvytVar.a = (ajlk) obj;
        cvytVar.b = (ajlh) obj2;
        cvytVar.c = (ekgb) obj3;
        cvytVar.d = (ekgb) obj4;
        cvytVar.e = (dihq) obj5;
        return cvytVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02b2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0283  */
    /* JADX WARN: Type inference failed for: r1v0, types: [ajlk, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0, types: [ajlh, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Iterable, java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        String quantityString;
        String strB;
        String str;
        String strV;
        fctl.b(obj);
        ?? r1 = this.a;
        ?? r2 = this.b;
        ?? r3 = this.c;
        ?? r4 = this.d;
        Object obj2 = this.e;
        final cvyx cvyxVar = this.f;
        if (cvyxVar.d instanceof PenpalBotConversationId) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (ResolvedRecipient resolvedRecipient : r3) {
            String strW = resolvedRecipient.w();
            if ((strW == null || strW.length() == 0) && ((strV = resolvedRecipient.v()) == null || strV.length() == 0)) {
                String strY = resolvedRecipient.y();
                if (strY == null || strY.length() == 0) {
                    arrayList3.add(resolvedRecipient);
                } else {
                    arrayList2.add(resolvedRecipient);
                }
            } else {
                arrayList.add(resolvedRecipient);
            }
        }
        fcww fcwwVar = new fcww((byte[]) null);
        fcwwVar.addAll(fcva.al(arrayList, new cvyq()));
        fcwwVar.addAll(fcva.al(arrayList2, new cvyr()));
        fcwwVar.addAll(fcva.al(arrayList3, new cvys()));
        ekgb<ResolvedRecipient> ekgbVarA = ekfv.a(fcva.a(fcwwVar));
        boolean z = r2.e().h || r1.y();
        int size = ekgbVarA.size();
        if (((Boolean) uqo.a.e()).booleanValue()) {
            quantityString = qxq.b(cvyxVar.a, R.string.participant_list_count_title_icu, "count", Integer.valueOf(size));
        } else {
            quantityString = cvyxVar.a.getResources().getQuantityString(R.plurals.participant_list_count_title, size, Integer.valueOf(size));
            quantityString.getClass();
        }
        String string = (cvyxVar.l.a() && ekgbVarA.size() == 1) ? cvyxVar.a.getString(R.string.create_group) : cvyxVar.a.getString(R.string.add_people);
        string.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p((Iterable) r4, 10)), 16));
        for (aoer aoerVar : r4) {
            fcti fctiVar = new fcti(fdct.b(aoerVar.o()), aoerVar.q());
            linkedHashMap.put(fctiVar.a, fctiVar.b);
        }
        ArrayList arrayList4 = new ArrayList(fcva.p(ekgbVarA, 10));
        for (final ResolvedRecipient resolvedRecipient2 : ekgbVarA) {
            resolvedRecipient2.getClass();
            String str2 = (String) linkedHashMap.get(resolvedRecipient2.g());
            String strA = aqbw.a() ? cssf.a(cvyx.c(resolvedRecipient2)) : cvyx.c(resolvedRecipient2);
            strA.getClass();
            dkrk dkrkVar = new dkrk(((cphz) cvyxVar.e.b()).c(resolvedRecipient2), null, 0, 0, 0.0f, null, 62);
            fdap fdapVar = r1.c() == ajlj.GROUP ? new fdap() { // from class: cvyk
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj3) {
                    long j;
                    djyq djyqVar = (djyq) obj3;
                    cwdc cwdcVar = (cwdc) fdct.b(cvyxVar.k);
                    if (cwdcVar != null) {
                        if (djyqVar != null) {
                            j = (djyqVar.a << 32) | (djyqVar.b & 4294967295L);
                        } else {
                            j = 0;
                        }
                        cwdcVar.a(resolvedRecipient2, j, 3);
                    }
                    return fctx.a;
                }
            } : null;
            if (resolvedRecipient2.w() == null && resolvedRecipient2.v() == null) {
                String strY2 = resolvedRecipient2.y();
                if (strY2 != null) {
                    String strA2 = aqbw.a() ? cssf.a(strY2) : cvyxVar.b(strY2);
                    strA2.getClass();
                    strB = chsk.a(strA2);
                } else {
                    str = null;
                    fcww fcwwVar2 = new fcww((byte[]) null);
                    String string2 = resolvedRecipient2.A() ? cvyxVar.a.getString(R.string.add_contact_action) : cvyxVar.a.getString(R.string.edit_contact);
                    string2.getClass();
                    fcwwVar2.add(new dihq(string2, null, false, false, false, false, null, false, null, new fdae() { // from class: cvym
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            cvyx cvyxVar2 = cvyxVar;
                            auvw.k(cvyxVar2.b, null, null, new cvyv(cvyxVar2, resolvedRecipient2, null), 3);
                            return fctx.a;
                        }
                    }, 1022));
                    if (z) {
                        String string3 = cvyxVar.a.getString(R.string.verify_encryption);
                        string3.getClass();
                        fcwwVar2.add(new dihq(string3, null, false, false, false, false, null, false, null, new fdae() { // from class: cvyp
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                cvyx cvyxVar2 = cvyxVar;
                                auvw.k(cvyxVar2.b, null, null, new cvyw(cvyxVar2, resolvedRecipient2, null), 3);
                                return fctx.a;
                            }
                        }, 1022));
                    }
                    if (!r1.o()) {
                        String string4 = cvyxVar.a.getString(R.string.remove_from_group);
                        string4.getClass();
                        fcwwVar2.add(new dihq(string4, null, false, false, false, false, null, false, null, new fdae() { // from class: cvyl
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                cvyx cvyxVar2 = cvyxVar;
                                auvw.k(cvyxVar2.b, null, null, new cvyu(cvyxVar2, resolvedRecipient2, null), 3);
                                return fctx.a;
                            }
                        }, 1022));
                    }
                    arrayList4.add(new djyj(dkrkVar, strA, fcva.a(fcwwVar2), str, fcvo.a, str2, fdapVar, new djyo((byte[]) null)));
                }
            } else {
                strB = cvyxVar.b(resolvedRecipient2.g().G(true).toString());
            }
            str = strB;
            fcww fcwwVar22 = new fcww((byte[]) null);
            String string22 = resolvedRecipient2.A() ? cvyxVar.a.getString(R.string.add_contact_action) : cvyxVar.a.getString(R.string.edit_contact);
            string22.getClass();
            fcwwVar22.add(new dihq(string22, null, false, false, false, false, null, false, null, new fdae() { // from class: cvym
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    cvyx cvyxVar2 = cvyxVar;
                    auvw.k(cvyxVar2.b, null, null, new cvyv(cvyxVar2, resolvedRecipient2, null), 3);
                    return fctx.a;
                }
            }, 1022));
            if (z) {
            }
            if (!r1.o()) {
            }
            arrayList4.add(new djyj(dkrkVar, strA, fcva.a(fcwwVar22), str, fcvo.a, str2, fdapVar, new djyo((byte[]) null)));
        }
        return new cvyy(quantityString, string, ekfv.a(arrayList4), (dihq) obj2);
    }
}
