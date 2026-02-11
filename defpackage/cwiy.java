package defpackage;

import android.content.Context;
import android.net.Uri;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.conversation.penpal.PenpalBotConversationId;
import j$.util.Optional;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cwiy extends fcyz implements fdaz {
    int a;
    /* synthetic */ int b;
    /* synthetic */ Object c;
    /* synthetic */ Object d;
    /* synthetic */ Object e;
    /* synthetic */ Object f;
    /* synthetic */ Object g;
    final /* synthetic */ cwje h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cwiy(cwje cwjeVar, fcxy fcxyVar) {
        super(8, fcxyVar);
        this.h = cwjeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x028c  */
    /* JADX WARN: Type inference failed for: r14v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r1v24, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v32, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.util.List] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        final cwje cwjeVar;
        fcww fcwwVar;
        dkdk dkdkVar;
        fcww fcwwVar2;
        eyyt eyytVar;
        final cwje cwjeVar2;
        Object objF;
        cwje cwjeVar3;
        fcww fcwwVar3;
        int iA;
        String string;
        int iA2;
        int i;
        String string2;
        ?? r14;
        int iA3;
        fcyl fcylVar = fcyl.a;
        if (this.a == 0) {
            fctl.b(obj);
            int i2 = this.b;
            alzc alzcVar = (alzc) this.c;
            Integer num = (Integer) this.d;
            final dihq dihqVar = (dihq) this.e;
            Object obj2 = this.f;
            Object obj3 = this.g;
            fdev fdevVarL = fdey.l(fdey.j(fdey.j(fcva.ax(alzcVar.b), new fdap() { // from class: cwir
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj4) {
                    ajmz ajmzVar = (ajmz) obj4;
                    ajmzVar.getClass();
                    return ((ajmj) ajmzVar).a;
                }
            }), new fdap() { // from class: cwis
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj4) {
                    return ((amvy) obj4).e();
                }
            }), 10);
            final cwje cwjeVar4 = this.h;
            ekgb ekgbVarB = ekfv.b(fdey.j(fdevVarL, new fdap() { // from class: cwit
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj4) {
                    final cwje cwjeVar5 = cwjeVar4;
                    String string3 = cwjeVar5.a.getString(R.string.shared_image);
                    final dihq dihqVar2 = dihqVar;
                    return new dizc((Uri) obj4, string3, new fdae() { // from class: cwix
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            dihqVar2.k.invoke();
                            ((cwbr) cwjeVar5.e.b()).b();
                            return fctx.a;
                        }
                    });
                }
            }));
            fcww fcwwVar4 = new fcww((byte[]) null);
            int i3 = alzcVar.a;
            if (i3 > 0) {
                String str = dihqVar.a;
                djrr djrrVar = dihqVar.b;
                djrrVar.getClass();
                fcwwVar4.add(new cwim(new dkeg(str, null, null, null, new Integer(i3), new dkdk(djrrVar), new dkdk(djrr.aj), new fdae() { // from class: cwiu
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        dihqVar.k.invoke();
                        ((cwbr) cwjeVar4.e.b()).b();
                        return fctx.a;
                    }
                }, 14), new dizj(ekgbVarB)));
            }
            if (i2 > 0 && obj2 != null) {
                String string3 = cwjeVar4.a.getString(R.string.videos_links_and_more);
                string3.getClass();
                final dihq dihqVar2 = (dihq) obj2;
                fcwwVar4.add(new cwim(new dkeg(string3, null, null, null, null, new dkdk(djrr.cb), new dkdk(djrr.aj), new fdae() { // from class: cwiv
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        dihqVar2.k.invoke();
                        ((cwbr) cwjeVar4.e.b()).a.e("Bugle.ContactDetailsPage.Open.Count", 4);
                        return fctx.a;
                    }
                }, 30)));
            }
            if (num.intValue() <= 0 || obj3 == null) {
                cwjeVar = cwjeVar4;
                fcwwVar = fcwwVar4;
            } else {
                final dihq dihqVar3 = (dihq) obj3;
                djrr djrrVar2 = dihqVar3.b;
                djrrVar2.getClass();
                fcwwVar = fcwwVar4;
                cwjeVar = cwjeVar4;
                fcwwVar.add(new cwim(new dkeg(dihqVar3.a, null, null, null, num, new dkdk(djrrVar2), new dkdk(djrr.aj), new fdae() { // from class: cwiw
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        dihqVar3.k.invoke();
                        ((cwbr) cwjeVar4.e.b()).a.e("Bugle.ContactDetailsPage.Open.Count", 3);
                        return fctx.a;
                    }
                }, 14)));
            }
            if (cwjeVar.b instanceof PenpalBotConversationId) {
                Context context = cwjeVar.a;
                String string4 = context.getString(R.string.penpal_extension_item_title);
                string4.getClass();
                dkdk dkdkVar2 = new dkdk(djrr.bf);
                djrr djrrVar3 = djrr.aj;
                fcwwVar.add(new cwim(new dkeg(string4, null, null, null, null, dkdkVar2, new dkdk(djrrVar3), new fdae() { // from class: cwio
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        cwje cwjeVar5 = cwjeVar;
                        String language = craf.c(cwjeVar5.a).getLanguage();
                        language.getClass();
                        afzc afzcVar = (afzc) cwjeVar5.d.b();
                        Uri uri = Uri.parse("https://bard.google.com/extensions?hl=".concat(language));
                        uri.getClass();
                        afzcVar.h(new agdi(uri));
                        return fctx.a;
                    }
                }, 30)));
                String string5 = context.getString(R.string.penpal_activity_item_title);
                string5.getClass();
                fcwwVar.add(new cwim(new dkeg(string5, null, null, null, null, new dkdk(djrr.bQ), new dkdk(djrrVar3), new fdae() { // from class: cwip
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        afzc afzcVar = (afzc) cwjeVar.d.b();
                        Uri uri = Uri.parse("https://myactivity.google.com/product/gemini");
                        uri.getClass();
                        afzcVar.h(new agdi(uri));
                        return fctx.a;
                    }
                }, 30)));
                if (((Boolean) ((cczi) crbf.av.get()).e()).booleanValue()) {
                    if (cwjeVar.f) {
                        fcsu fcsuVar = cwjeVar.c;
                        if (((Optional) fcsuVar.b()).isPresent()) {
                            cgus cgusVar = (cgus) ((Optional) fcsuVar.b()).get();
                            this.c = cwjeVar;
                            this.d = fcwwVar;
                            this.e = fcwwVar;
                            dkdkVar = null;
                            this.f = null;
                            this.g = null;
                            this.a = 1;
                            objF = cgusVar.f(this);
                            if (objF == fcylVar) {
                                return fcylVar;
                            }
                            cwjeVar3 = cwjeVar;
                            fcwwVar3 = fcwwVar;
                        }
                    }
                    dkdkVar = null;
                    fcwwVar2 = fcwwVar;
                    eyytVar = null;
                    cwjeVar2 = cwjeVar;
                    if (eyytVar == null) {
                        iA = eyys.a(eyytVar.c);
                        if (iA == 0) {
                            iA = 1;
                        }
                    } else {
                        iA = 0;
                    }
                    if (iA != 0) {
                        string = cwjeVar2.a.getString(R.string.penpal_location_setting_pending);
                    } else {
                        int i4 = iA - 2;
                        if (i4 == 2) {
                            Context context2 = cwjeVar2.a;
                            string = context2.getString(R.string.penpal_location_setting_body, context2.getString(R.string.penpal_location_setting_coarse));
                        } else if (i4 == 3 || i4 == 4) {
                            Context context3 = cwjeVar2.a;
                            string = context3.getString(R.string.penpal_location_setting_body, context3.getString(R.string.penpal_location_setting_estimated));
                        } else {
                            string = cwjeVar2.a.getString(R.string.penpal_location_setting_no_location);
                        }
                    }
                    String str2 = string;
                    str2.getClass();
                    if (eyytVar == null) {
                        iA2 = eyys.a(eyytVar.c);
                        if (iA2 == 0) {
                            iA2 = 1;
                        }
                    } else {
                        iA2 = 0;
                    }
                    if (iA2 != 0) {
                        int i5 = iA2 - 2;
                        if (i5 != 2) {
                            if (i5 == 3 || i5 == 4) {
                                i = 1;
                                string2 = cwjeVar2.a.getString(R.string.penpal_location_from_places, eyytVar.b);
                            }
                            r14 = dkdkVar;
                            i = 1;
                            if (eyytVar != null) {
                                iA3 = eyys.a(eyytVar.c);
                                if (iA3 == 0) {
                                    iA3 = i;
                                }
                            } else {
                                iA3 = 0;
                            }
                            if (iA3 != 0) {
                                int i6 = iA3 - 2;
                                final String str3 = i6 != 2 ? (i6 == 3 || i6 == 4) ? "https://myaccount.google.com/personal-info#addresses" : dkdkVar : "https://support.google.com/gemini?p=gim_location";
                                dkdk dkdkVar3 = new dkdk(djrr.ci);
                                if (str3 != 0) {
                                    dkdkVar = new dkdk(djrr.aj);
                                }
                                fcwwVar2.add(new cwim(new dkeg(str2, r14, null, null, null, dkdkVar3, dkdkVar, new fdae() { // from class: cwiq
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdae
                                    public final Object invoke() {
                                        String str4 = str3;
                                        if (str4 != null) {
                                            afzc afzcVar = (afzc) cwjeVar2.d.b();
                                            Uri uri = Uri.parse(str4);
                                            uri.getClass();
                                            afzcVar.h(new agdi(uri));
                                        }
                                        return fctx.a;
                                    }
                                }, 28)));
                            }
                        } else {
                            i = 1;
                            string2 = cwjeVar2.a.getString(R.string.penpal_location_from_ip, eyytVar.b);
                        }
                        r14 = string2;
                        if (eyytVar != null) {
                        }
                        if (iA3 != 0) {
                        }
                    } else {
                        r14 = dkdkVar;
                        i = 1;
                        if (eyytVar != null) {
                        }
                        if (iA3 != 0) {
                        }
                    }
                }
            }
            return new cwjf(ekfv.a(fcva.a(fcwwVar)));
        }
        ?? r1 = (List) this.e;
        ?? r2 = (List) this.d;
        cwjeVar3 = (cwje) this.c;
        fctl.b(obj);
        dkdkVar = null;
        fcwwVar3 = r2;
        fcwwVar = r1;
        objF = obj;
        eyytVar = (eyyt) objF;
        fcwwVar2 = fcwwVar;
        fcwwVar = fcwwVar3;
        cwjeVar2 = cwjeVar3;
        if (eyytVar == null) {
        }
        if (iA != 0) {
        }
        String str22 = string;
        str22.getClass();
        if (eyytVar == null) {
        }
        if (iA2 != 0) {
        }
        return new cwjf(ekfv.a(fcva.a(fcwwVar)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdaz
    public final /* bridge */ /* synthetic */ Object j(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        int iIntValue = ((Number) obj).intValue();
        cwiy cwiyVar = new cwiy(this.h, (fcxy) obj8);
        cwiyVar.b = iIntValue;
        cwiyVar.c = (alzc) obj2;
        cwiyVar.d = (Integer) obj3;
        cwiyVar.e = (dihq) obj4;
        cwiyVar.f = (dihq) obj5;
        cwiyVar.g = (dihq) obj6;
        return cwiyVar.b(fctx.a);
    }
}
