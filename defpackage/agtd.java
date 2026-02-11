package defpackage;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.google.android.apps.messaging.R;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class agtd implements agrx {
    public final Context a;
    public final fcsu b;
    public final fcsu c;
    public final cgte d;
    public final agwv e;
    public final fcsu f;
    public final agtg g;
    public final cgsa h;
    public final fcsu i;
    public final cgus j;
    public final agtf k;
    public final fdjx l;
    public final String m;
    private final fcsu n;
    private final ahax o;
    private final fcsu p;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public agtd(Context context, fcsu fcsuVar, fcsu fcsuVar2, cgte cgteVar, agwv agwvVar, fcsu fcsuVar3, fcsu fcsuVar4, ahax ahaxVar, agtg agtgVar, fcsu fcsuVar5, cgsa cgsaVar, fcsu fcsuVar6, cgus cgusVar, agtf agtfVar, fdjx fdjxVar) {
        context.getClass();
        fcsuVar2.getClass();
        cgteVar.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        ahaxVar.getClass();
        agtgVar.getClass();
        fcsuVar5.getClass();
        cgsaVar.getClass();
        fcsuVar6.getClass();
        agtfVar.getClass();
        fdjxVar.getClass();
        this.a = context;
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = cgteVar;
        this.e = agwvVar;
        this.f = fcsuVar3;
        this.n = fcsuVar4;
        this.o = ahaxVar;
        this.g = agtgVar;
        this.p = fcsuVar5;
        this.h = cgsaVar;
        this.i = fcsuVar6;
        this.j = cgusVar;
        this.k = agtfVar;
        this.l = fdjxVar;
        this.m = cgsaVar.s();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.agrx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fdae fdaeVar, fdae fdaeVar2, fcxy fcxyVar) throws Throwable {
        agtb agtbVar;
        final fdae fdaeVar3;
        final String str;
        if (fcxyVar instanceof agtb) {
            agtbVar = (agtb) fcxyVar;
            int i = agtbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                agtbVar.c = i - Integer.MIN_VALUE;
            } else {
                agtbVar = new agtb(this, fcxyVar);
            }
        }
        Object objC = agtbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = agtbVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureB = ((egej) this.n.b()).b((efwo) this.f.b());
            agtbVar.e = (agtt) fdaeVar;
            agtbVar.f = (agrw) fdaeVar2;
            agtbVar.c = 1;
            objC = fdxs.c(listenableFutureB, agtbVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str2 = agtbVar.d;
            fdaeVar2 = agtbVar.f;
            agtt agttVar = agtbVar.e;
            fctl.b(objC);
            str = str2;
            fdaeVar3 = agttVar;
            final fdae fdaeVar4 = fdaeVar2;
            final egbs egbsVarB = ((egbe) objC).b();
            final String str3 = egbsVarB.h;
            str3.getClass();
            ((agxn) this.i.b()).g();
            Log.d("PenpalOnboarding", "PenpalConsentServiceImpl - tos is showing to user.");
            this.o.b(new fdap() { // from class: agsj
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    ahat ahatVar;
                    fdae fdaeVar5;
                    fdae fdaeVar6;
                    int i3;
                    String str4;
                    String str5;
                    String str6;
                    int i4;
                    String str7;
                    List listG;
                    agsj agsjVar = this;
                    ahat ahatVar2 = (ahat) obj;
                    ahatVar2.getClass();
                    final String str8 = str;
                    str8.getClass();
                    final agtd agtdVar = agsjVar.a;
                    final egbs egbsVar = egbsVarB;
                    fdae fdaeVar7 = new fdae() { // from class: agry
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            agtd agtdVar2 = agtdVar;
                            auvw.m(agtdVar2.l, null, new agtc(agtdVar2, egbsVar, str8, null), 3);
                            return fctx.a;
                        }
                    };
                    fdae fdaeVar8 = fdaeVar3;
                    fdaeVar8.getClass();
                    fdaeVar4.getClass();
                    String str9 = agtdVar.m;
                    Context context = agtdVar.a;
                    String string = context.getString(R.string.gemini_eea_tos_title, str9);
                    string.getClass();
                    String string2 = context.getString(R.string.penpal_eea_tos_confirm_button);
                    string2.getClass();
                    int iO = fdgn.O(string, str9, 0, false, 6);
                    int length = str9.length() + iO;
                    String strI = agtdVar.h.i();
                    List list = fcvo.a;
                    ejxr ejxrVar = crbf.ax;
                    if (!((Boolean) ((cczi) ejxrVar.get()).e()).booleanValue()) {
                        ahatVar = ahatVar2;
                        fdaeVar5 = fdaeVar7;
                        fdaeVar6 = fdaeVar8;
                        i3 = length;
                        str4 = str8;
                        str5 = string;
                        str6 = string2;
                        i4 = iO;
                        str7 = strI;
                        String string3 = context.getString(R.string.penpal_tos_link_text);
                        string3.getClass();
                        String string4 = context.getString(R.string.penpal_ai_terms_link_text);
                        string4.getClass();
                        String string5 = context.getString(R.string.penpal_privacy_notice_link_text);
                        string5.getClass();
                        String string6 = context.getString(R.string.gemini_eea_activity_link_text);
                        string6.getClass();
                        String string7 = context.getString(R.string.gemini_tos_how_it_works);
                        string7.getClass();
                        String string8 = context.getString(R.string.gemini_tos_preamble);
                        string8.getClass();
                        String string9 = context.getString(R.string.gemini_tos_header1);
                        string9.getClass();
                        String strA = qxq.a(context.getString(R.string.gemini_tos_body1_extend, string6, string7), "3", 3, "72", 72);
                        String string10 = context.getString(R.string.penpal_eea_tos_confirm_button);
                        string10.getClass();
                        String string11 = context.getString(R.string.gemini_tos_footnote, string10, string3, string4, string5);
                        string11.getClass();
                        int iO2 = fdgn.O(strA, string7, 0, false, 6);
                        String string12 = context.getString(R.string.penpal_privacy_help_hub_link);
                        string12.getClass();
                        int iO3 = fdgn.O(string11, string5, 0, false, 6);
                        String string13 = context.getString(R.string.penpal_privacy_notice_link);
                        string13.getClass();
                        int iO4 = fdgn.O(strA, string6, 0, false, 6);
                        int iO5 = fdgn.O(strA, string6, iO4 + 1, false, 4);
                        String string14 = context.getString(R.string.penpal_activity_link);
                        string14.getClass();
                        int iO6 = fdgn.O(string11, string3, 0, false, 6);
                        String string15 = context.getString(R.string.penpal_tos_link);
                        string15.getClass();
                        int iO7 = fdgn.O(string11, string4, 0, false, 6);
                        String string16 = context.getString(R.string.penpal_ai_terms_link);
                        string16.getClass();
                        listG = fcva.g(new divb(null, null, new dkeg(string8, null, null, null, null, null, null, new fdae() { // from class: agsl
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 126), null, false, 27), new divb(djrr.ex, new dkeg(string9, null, null, null, null, null, null, new fdae() { // from class: agsm
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 126), null, new dkeg(strA, null, null, fcva.g(agtdVar.b(string14, iO4, string6.length()), agtdVar.b(string14, iO5, string6.length()), agtdVar.b(string12, iO2, string7.length())), null, null, null, new fdae() { // from class: agsn
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 118), false, 20), new divb(null, null, new dkeg(string11, null, null, fcva.g(agtdVar.b(string15, iO6, string3.length()), agtdVar.b(string16, iO7, string4.length()), agtdVar.b(string13, iO3, string5.length())), null, null, null, new fdae() { // from class: agso
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 118), null, true, 11));
                        agsjVar = this;
                    } else if (((Boolean) ((cczi) ejxrVar.get()).e()).booleanValue()) {
                        String string17 = context.getString(R.string.penpal_tos_link_text);
                        string17.getClass();
                        String string18 = context.getString(R.string.penpal_privacy_notice_link_text);
                        string18.getClass();
                        String string19 = context.getString(R.string.gemini_google_privacy_policy);
                        string19.getClass();
                        String string20 = context.getString(R.string.gemini_eea_activity_link_text);
                        string20.getClass();
                        i3 = length;
                        String string21 = context.getString(R.string.penpal_privacy_help_hub);
                        string21.getClass();
                        str4 = str8;
                        String string22 = context.getString(R.string.penpal_extensions_link_text);
                        string22.getClass();
                        str5 = string;
                        String string23 = context.getString(R.string.generative_ai_prohibited_use_policy_link_text);
                        string23.getClass();
                        i4 = iO;
                        String string24 = context.getString(R.string.gemini_eea_tos_body2_learn_more_text);
                        string24.getClass();
                        str7 = strI;
                        String string25 = context.getString(R.string.gemini_eea_tos_preamble);
                        string25.getClass();
                        String string26 = context.getString(R.string.gemini_eea_tos_header1);
                        string26.getClass();
                        String string27 = context.getString(R.string.gemini_eea_tos_header2);
                        string27.getClass();
                        String string28 = context.getString(R.string.gemini_eea_tos_header3);
                        string28.getClass();
                        String string29 = context.getString(R.string.gemini_eea_tos_header4);
                        string29.getClass();
                        String string30 = context.getString(R.string.gemini_eea_tos_header5);
                        string30.getClass();
                        String string31 = context.getString(R.string.gemini_eea_tos_header6);
                        string31.getClass();
                        String string32 = context.getString(R.string.gemini_eea_tos_header7);
                        string32.getClass();
                        String string33 = context.getString(R.string.gemini_eea_tos_body1);
                        string33.getClass();
                        String string34 = context.getString(R.string.gemini_eea_tos_body2);
                        string34.getClass();
                        fdaeVar6 = fdaeVar8;
                        String string35 = context.getString(R.string.gemini_eea_tos_body2_extend, string24);
                        string35.getClass();
                        ahatVar = ahatVar2;
                        str6 = string2;
                        String strA2 = qxq.a(context.getString(R.string.gemini_eea_tos_body3), "18", 18, "3", 3, "36", 36);
                        String string36 = context.getString(R.string.gemini_eea_tos_body4, string19, string18);
                        string36.getClass();
                        fdaeVar5 = fdaeVar7;
                        String strA3 = qxq.a(context.getString(R.string.gemini_eea_tos_body4_extend, string20), "3", 3);
                        String strA4 = qxq.a(context.getString(R.string.gemini_eea_tos_body5, string20, string21), "72", 72);
                        String string37 = context.getString(R.string.gemini_eea_tos_body6);
                        string37.getClass();
                        String string38 = context.getString(R.string.gemini_eea_tos_body7);
                        string38.getClass();
                        String string39 = context.getString(R.string.gemini_eea_tos_body7_extend, string22, string21);
                        string39.getClass();
                        String string40 = context.getString(R.string.gemini_eea_tos_footnote, string17, string23, string19, string18);
                        string40.getClass();
                        int iO8 = fdgn.O(string35, string24, 0, false, 6);
                        String string41 = context.getString(R.string.gemini_location_learn_more_link);
                        string41.getClass();
                        int iO9 = fdgn.O(string36, string19, 0, false, 6);
                        int iO10 = fdgn.O(string40, string19, 0, false, 6);
                        String string42 = context.getString(R.string.google_privacy_policy_link);
                        string42.getClass();
                        int iO11 = fdgn.O(string36, string18, 0, false, 6);
                        int iO12 = fdgn.O(string40, string18, 0, false, 6);
                        String string43 = context.getString(R.string.penpal_privacy_notice_link);
                        string43.getClass();
                        int iO13 = fdgn.O(strA4, string21, 0, false, 6);
                        int iO14 = fdgn.O(string39, string21, 0, false, 6);
                        String string44 = context.getString(R.string.penpal_privacy_help_hub_link);
                        string44.getClass();
                        int iO15 = fdgn.O(strA3, string20, 0, false, 6);
                        int iO16 = fdgn.O(strA4, string20, 0, false, 6);
                        int iO17 = fdgn.O(strA4, string20, iO13 + 1, false, 4);
                        String string45 = context.getString(R.string.penpal_activity_link);
                        string45.getClass();
                        int iO18 = fdgn.O(string40, string23, 0, false, 6);
                        String string46 = context.getString(R.string.generative_ai_prohibited_use_policy_link);
                        string46.getClass();
                        int iO19 = fdgn.O(string40, string17, 0, false, 6);
                        String string47 = context.getString(R.string.penpal_tos_link);
                        string47.getClass();
                        String language = kfv.a.a().a().a.getLanguage();
                        int iO20 = fdgn.O(string39, string22, 0, false, 6);
                        String string48 = context.getString(R.string.penpal_extensions_link, language);
                        string48.getClass();
                        List arrayList = new ArrayList();
                        agtdVar = agtdVar;
                        if (!agtdVar.g.b) {
                            arrayList.add(agtdVar.k.a());
                        }
                        djrr djrrVar = djrr.ex;
                        dkeg dkegVar = new dkeg(string29, null, null, null, null, null, null, new fdae() { // from class: agsi
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 126);
                        fcww fcwwVar = new fcww((byte[]) null);
                        fcwwVar.add(agtdVar.b(string42, iO9, string19.length()));
                        fcwwVar.add(agtdVar.b(string43, iO11, string18.length()));
                        arrayList.addAll(fcva.g(new divb(null, null, new dkeg(string25, null, null, null, null, null, null, new fdae() { // from class: agss
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 126), null, false, 27), new divb(djrr.eL, new dkeg(string26, null, null, null, null, null, null, new fdae() { // from class: agsb
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 126), new dkeg(string33, null, null, null, null, null, null, new fdae() { // from class: agsc
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 126), null, false, 24), new divb(djrr.H, new dkeg(string27, null, null, null, null, null, null, new fdae() { // from class: agsd
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 126), new dkeg(string34, null, null, list, null, null, null, new fdae() { // from class: agse
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 118), new dkeg(string35, null, null, fcva.b(agtdVar.b(string41, iO8, string24.length())), null, null, null, new fdae() { // from class: agsf
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 118), false, 16), new divb(djrr.R, new dkeg(string28, null, null, null, null, null, null, new fdae() { // from class: agsg
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 126), new dkeg(strA2, null, null, null, null, null, null, new fdae() { // from class: agsh
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 126), null, false, 24), new divb(djrrVar, dkegVar, new dkeg(string36, null, null, fcva.a(fcwwVar), null, null, null, new fdae() { // from class: agsk
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 118), new dkeg(strA3, null, null, fcva.b(agtdVar.b(string45, iO15, string20.length())), null, null, null, new fdae() { // from class: agst
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 118), false, 16), new divb(djrr.dG, new dkeg(string30, null, null, null, null, null, null, new fdae() { // from class: agsu
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 126), new dkeg(strA4, null, null, fcva.g(agtdVar.b(string45, iO16, string20.length()), agtdVar.b(string44, iO13, string21.length()), agtdVar.b(string45, iO17, string20.length())), null, null, null, new fdae() { // from class: agsv
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 118), null, false, 24), new divb(djrr.bg, new dkeg(string31, null, null, null, null, null, null, new fdae() { // from class: agsw
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 126), new dkeg(string37, null, null, null, null, null, null, new fdae() { // from class: agsx
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 126), null, false, 24), new divb(djrr.bf, new dkeg(string32, null, null, null, null, null, null, new fdae() { // from class: agsy
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 126), new dkeg(string38, null, null, list, null, null, null, new fdae() { // from class: agsz
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 118), new dkeg(string39, null, null, fcva.g(agtdVar.b(string48, iO20, string22.length()), agtdVar.b(string44, iO14, string21.length())), null, null, null, new fdae() { // from class: agrz
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 118), false, 16), new divb(null, null, new dkeg(string40, null, null, fcva.g(agtdVar.b(string47, iO19, string17.length()), agtdVar.b(string46, iO18, string23.length()), agtdVar.b(string42, iO10, string19.length()), agtdVar.b(string43, iO12, string18.length())), null, null, null, new fdae() { // from class: agsa
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 118), null, true, 11)));
                        agsjVar = this;
                        listG = arrayList;
                    } else {
                        ahatVar = ahatVar2;
                        fdaeVar5 = fdaeVar7;
                        fdaeVar6 = fdaeVar8;
                        i3 = length;
                        str4 = str8;
                        str5 = string;
                        str6 = string2;
                        i4 = iO;
                        str7 = strI;
                        listG = list;
                    }
                    String str10 = str3;
                    final ahat ahatVar3 = ahatVar;
                    final fdae fdaeVar9 = fdaeVar5;
                    dktq dktqVar = new dktq(str6, new fdae() { // from class: agsq
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            fdaeVar9.invoke();
                            agtd agtdVar2 = agtdVar;
                            ((agxn) agtdVar2.i.b()).f();
                            if (((Boolean) crbf.ap.e()).booleanValue()) {
                                agwv agwvVar = agtdVar2.e;
                                Object objB = agtdVar2.f.b();
                                objB.getClass();
                                agwvVar.a((efwo) objB);
                            }
                            ahatVar3.a();
                            return fctx.a;
                        }
                    });
                    String string49 = context.getString(R.string.penpal_tos_deny);
                    string49.getClass();
                    fdae fdaeVar10 = fdaeVar6;
                    return new diva(str5, Integer.valueOf(i4), Integer.valueOf(i3), str4, str10, str7, dktqVar, new dktq(string49, fdaeVar10), list, listG, list, ibw.j, new dlbr(context.getString(R.string.penpal_tos_scroll_to_bottom), (String) null, true, new fdae() { // from class: agsr
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            return fctx.a;
                        }
                    }, 4), new diuz(true), fdaeVar10);
                }
            });
            agtg agtgVar = this.g;
            agtgVar.a = false;
            agtgVar.b = false;
            return fctx.a;
        }
        fdaeVar2 = agtbVar.f;
        fdaeVar = agtbVar.e;
        fctl.b(objC);
        String str4 = (String) objC;
        ListenableFuture listenableFutureC = ((egbf) this.p.b()).c((efwo) this.f.b());
        agtbVar.e = (agtt) fdaeVar;
        agtbVar.f = (agrw) fdaeVar2;
        agtbVar.d = str4;
        agtbVar.c = 2;
        Object objC2 = fdxs.c(listenableFutureC, agtbVar);
        if (objC2 != fcylVar) {
            fdaeVar3 = fdaeVar;
            str = str4;
            objC = objC2;
            final fdae fdaeVar42 = fdaeVar2;
            final egbs egbsVarB2 = ((egbe) objC).b();
            final String str32 = egbsVarB2.h;
            str32.getClass();
            ((agxn) this.i.b()).g();
            Log.d("PenpalOnboarding", "PenpalConsentServiceImpl - tos is showing to user.");
            this.o.b(new fdap() { // from class: agsj
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    ahat ahatVar;
                    fdae fdaeVar5;
                    fdae fdaeVar6;
                    int i3;
                    String str42;
                    String str5;
                    String str6;
                    int i4;
                    String str7;
                    List listG;
                    agsj agsjVar = this;
                    ahat ahatVar2 = (ahat) obj;
                    ahatVar2.getClass();
                    final String str8 = str;
                    str8.getClass();
                    final agtd agtdVar = agsjVar.a;
                    final egbs egbsVar = egbsVarB2;
                    fdae fdaeVar7 = new fdae() { // from class: agry
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            agtd agtdVar2 = agtdVar;
                            auvw.m(agtdVar2.l, null, new agtc(agtdVar2, egbsVar, str8, null), 3);
                            return fctx.a;
                        }
                    };
                    fdae fdaeVar8 = fdaeVar3;
                    fdaeVar8.getClass();
                    fdaeVar42.getClass();
                    String str9 = agtdVar.m;
                    Context context = agtdVar.a;
                    String string = context.getString(R.string.gemini_eea_tos_title, str9);
                    string.getClass();
                    String string2 = context.getString(R.string.penpal_eea_tos_confirm_button);
                    string2.getClass();
                    int iO = fdgn.O(string, str9, 0, false, 6);
                    int length = str9.length() + iO;
                    String strI = agtdVar.h.i();
                    List list = fcvo.a;
                    ejxr ejxrVar = crbf.ax;
                    if (!((Boolean) ((cczi) ejxrVar.get()).e()).booleanValue()) {
                        ahatVar = ahatVar2;
                        fdaeVar5 = fdaeVar7;
                        fdaeVar6 = fdaeVar8;
                        i3 = length;
                        str42 = str8;
                        str5 = string;
                        str6 = string2;
                        i4 = iO;
                        str7 = strI;
                        String string3 = context.getString(R.string.penpal_tos_link_text);
                        string3.getClass();
                        String string4 = context.getString(R.string.penpal_ai_terms_link_text);
                        string4.getClass();
                        String string5 = context.getString(R.string.penpal_privacy_notice_link_text);
                        string5.getClass();
                        String string6 = context.getString(R.string.gemini_eea_activity_link_text);
                        string6.getClass();
                        String string7 = context.getString(R.string.gemini_tos_how_it_works);
                        string7.getClass();
                        String string8 = context.getString(R.string.gemini_tos_preamble);
                        string8.getClass();
                        String string9 = context.getString(R.string.gemini_tos_header1);
                        string9.getClass();
                        String strA = qxq.a(context.getString(R.string.gemini_tos_body1_extend, string6, string7), "3", 3, "72", 72);
                        String string10 = context.getString(R.string.penpal_eea_tos_confirm_button);
                        string10.getClass();
                        String string11 = context.getString(R.string.gemini_tos_footnote, string10, string3, string4, string5);
                        string11.getClass();
                        int iO2 = fdgn.O(strA, string7, 0, false, 6);
                        String string12 = context.getString(R.string.penpal_privacy_help_hub_link);
                        string12.getClass();
                        int iO3 = fdgn.O(string11, string5, 0, false, 6);
                        String string13 = context.getString(R.string.penpal_privacy_notice_link);
                        string13.getClass();
                        int iO4 = fdgn.O(strA, string6, 0, false, 6);
                        int iO5 = fdgn.O(strA, string6, iO4 + 1, false, 4);
                        String string14 = context.getString(R.string.penpal_activity_link);
                        string14.getClass();
                        int iO6 = fdgn.O(string11, string3, 0, false, 6);
                        String string15 = context.getString(R.string.penpal_tos_link);
                        string15.getClass();
                        int iO7 = fdgn.O(string11, string4, 0, false, 6);
                        String string16 = context.getString(R.string.penpal_ai_terms_link);
                        string16.getClass();
                        listG = fcva.g(new divb(null, null, new dkeg(string8, null, null, null, null, null, null, new fdae() { // from class: agsl
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 126), null, false, 27), new divb(djrr.ex, new dkeg(string9, null, null, null, null, null, null, new fdae() { // from class: agsm
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 126), null, new dkeg(strA, null, null, fcva.g(agtdVar.b(string14, iO4, string6.length()), agtdVar.b(string14, iO5, string6.length()), agtdVar.b(string12, iO2, string7.length())), null, null, null, new fdae() { // from class: agsn
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 118), false, 20), new divb(null, null, new dkeg(string11, null, null, fcva.g(agtdVar.b(string15, iO6, string3.length()), agtdVar.b(string16, iO7, string4.length()), agtdVar.b(string13, iO3, string5.length())), null, null, null, new fdae() { // from class: agso
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 118), null, true, 11));
                        agsjVar = this;
                    } else if (((Boolean) ((cczi) ejxrVar.get()).e()).booleanValue()) {
                        String string17 = context.getString(R.string.penpal_tos_link_text);
                        string17.getClass();
                        String string18 = context.getString(R.string.penpal_privacy_notice_link_text);
                        string18.getClass();
                        String string19 = context.getString(R.string.gemini_google_privacy_policy);
                        string19.getClass();
                        String string20 = context.getString(R.string.gemini_eea_activity_link_text);
                        string20.getClass();
                        i3 = length;
                        String string21 = context.getString(R.string.penpal_privacy_help_hub);
                        string21.getClass();
                        str42 = str8;
                        String string22 = context.getString(R.string.penpal_extensions_link_text);
                        string22.getClass();
                        str5 = string;
                        String string23 = context.getString(R.string.generative_ai_prohibited_use_policy_link_text);
                        string23.getClass();
                        i4 = iO;
                        String string24 = context.getString(R.string.gemini_eea_tos_body2_learn_more_text);
                        string24.getClass();
                        str7 = strI;
                        String string25 = context.getString(R.string.gemini_eea_tos_preamble);
                        string25.getClass();
                        String string26 = context.getString(R.string.gemini_eea_tos_header1);
                        string26.getClass();
                        String string27 = context.getString(R.string.gemini_eea_tos_header2);
                        string27.getClass();
                        String string28 = context.getString(R.string.gemini_eea_tos_header3);
                        string28.getClass();
                        String string29 = context.getString(R.string.gemini_eea_tos_header4);
                        string29.getClass();
                        String string30 = context.getString(R.string.gemini_eea_tos_header5);
                        string30.getClass();
                        String string31 = context.getString(R.string.gemini_eea_tos_header6);
                        string31.getClass();
                        String string32 = context.getString(R.string.gemini_eea_tos_header7);
                        string32.getClass();
                        String string33 = context.getString(R.string.gemini_eea_tos_body1);
                        string33.getClass();
                        String string34 = context.getString(R.string.gemini_eea_tos_body2);
                        string34.getClass();
                        fdaeVar6 = fdaeVar8;
                        String string35 = context.getString(R.string.gemini_eea_tos_body2_extend, string24);
                        string35.getClass();
                        ahatVar = ahatVar2;
                        str6 = string2;
                        String strA2 = qxq.a(context.getString(R.string.gemini_eea_tos_body3), "18", 18, "3", 3, "36", 36);
                        String string36 = context.getString(R.string.gemini_eea_tos_body4, string19, string18);
                        string36.getClass();
                        fdaeVar5 = fdaeVar7;
                        String strA3 = qxq.a(context.getString(R.string.gemini_eea_tos_body4_extend, string20), "3", 3);
                        String strA4 = qxq.a(context.getString(R.string.gemini_eea_tos_body5, string20, string21), "72", 72);
                        String string37 = context.getString(R.string.gemini_eea_tos_body6);
                        string37.getClass();
                        String string38 = context.getString(R.string.gemini_eea_tos_body7);
                        string38.getClass();
                        String string39 = context.getString(R.string.gemini_eea_tos_body7_extend, string22, string21);
                        string39.getClass();
                        String string40 = context.getString(R.string.gemini_eea_tos_footnote, string17, string23, string19, string18);
                        string40.getClass();
                        int iO8 = fdgn.O(string35, string24, 0, false, 6);
                        String string41 = context.getString(R.string.gemini_location_learn_more_link);
                        string41.getClass();
                        int iO9 = fdgn.O(string36, string19, 0, false, 6);
                        int iO10 = fdgn.O(string40, string19, 0, false, 6);
                        String string42 = context.getString(R.string.google_privacy_policy_link);
                        string42.getClass();
                        int iO11 = fdgn.O(string36, string18, 0, false, 6);
                        int iO12 = fdgn.O(string40, string18, 0, false, 6);
                        String string43 = context.getString(R.string.penpal_privacy_notice_link);
                        string43.getClass();
                        int iO13 = fdgn.O(strA4, string21, 0, false, 6);
                        int iO14 = fdgn.O(string39, string21, 0, false, 6);
                        String string44 = context.getString(R.string.penpal_privacy_help_hub_link);
                        string44.getClass();
                        int iO15 = fdgn.O(strA3, string20, 0, false, 6);
                        int iO16 = fdgn.O(strA4, string20, 0, false, 6);
                        int iO17 = fdgn.O(strA4, string20, iO13 + 1, false, 4);
                        String string45 = context.getString(R.string.penpal_activity_link);
                        string45.getClass();
                        int iO18 = fdgn.O(string40, string23, 0, false, 6);
                        String string46 = context.getString(R.string.generative_ai_prohibited_use_policy_link);
                        string46.getClass();
                        int iO19 = fdgn.O(string40, string17, 0, false, 6);
                        String string47 = context.getString(R.string.penpal_tos_link);
                        string47.getClass();
                        String language = kfv.a.a().a().a.getLanguage();
                        int iO20 = fdgn.O(string39, string22, 0, false, 6);
                        String string48 = context.getString(R.string.penpal_extensions_link, language);
                        string48.getClass();
                        List arrayList = new ArrayList();
                        agtdVar = agtdVar;
                        if (!agtdVar.g.b) {
                            arrayList.add(agtdVar.k.a());
                        }
                        djrr djrrVar = djrr.ex;
                        dkeg dkegVar = new dkeg(string29, null, null, null, null, null, null, new fdae() { // from class: agsi
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 126);
                        fcww fcwwVar = new fcww((byte[]) null);
                        fcwwVar.add(agtdVar.b(string42, iO9, string19.length()));
                        fcwwVar.add(agtdVar.b(string43, iO11, string18.length()));
                        arrayList.addAll(fcva.g(new divb(null, null, new dkeg(string25, null, null, null, null, null, null, new fdae() { // from class: agss
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 126), null, false, 27), new divb(djrr.eL, new dkeg(string26, null, null, null, null, null, null, new fdae() { // from class: agsb
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 126), new dkeg(string33, null, null, null, null, null, null, new fdae() { // from class: agsc
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 126), null, false, 24), new divb(djrr.H, new dkeg(string27, null, null, null, null, null, null, new fdae() { // from class: agsd
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 126), new dkeg(string34, null, null, list, null, null, null, new fdae() { // from class: agse
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 118), new dkeg(string35, null, null, fcva.b(agtdVar.b(string41, iO8, string24.length())), null, null, null, new fdae() { // from class: agsf
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 118), false, 16), new divb(djrr.R, new dkeg(string28, null, null, null, null, null, null, new fdae() { // from class: agsg
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 126), new dkeg(strA2, null, null, null, null, null, null, new fdae() { // from class: agsh
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 126), null, false, 24), new divb(djrrVar, dkegVar, new dkeg(string36, null, null, fcva.a(fcwwVar), null, null, null, new fdae() { // from class: agsk
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 118), new dkeg(strA3, null, null, fcva.b(agtdVar.b(string45, iO15, string20.length())), null, null, null, new fdae() { // from class: agst
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 118), false, 16), new divb(djrr.dG, new dkeg(string30, null, null, null, null, null, null, new fdae() { // from class: agsu
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 126), new dkeg(strA4, null, null, fcva.g(agtdVar.b(string45, iO16, string20.length()), agtdVar.b(string44, iO13, string21.length()), agtdVar.b(string45, iO17, string20.length())), null, null, null, new fdae() { // from class: agsv
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 118), null, false, 24), new divb(djrr.bg, new dkeg(string31, null, null, null, null, null, null, new fdae() { // from class: agsw
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 126), new dkeg(string37, null, null, null, null, null, null, new fdae() { // from class: agsx
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 126), null, false, 24), new divb(djrr.bf, new dkeg(string32, null, null, null, null, null, null, new fdae() { // from class: agsy
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 126), new dkeg(string38, null, null, list, null, null, null, new fdae() { // from class: agsz
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 118), new dkeg(string39, null, null, fcva.g(agtdVar.b(string48, iO20, string22.length()), agtdVar.b(string44, iO14, string21.length())), null, null, null, new fdae() { // from class: agrz
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 118), false, 16), new divb(null, null, new dkeg(string40, null, null, fcva.g(agtdVar.b(string47, iO19, string17.length()), agtdVar.b(string46, iO18, string23.length()), agtdVar.b(string42, iO10, string19.length()), agtdVar.b(string43, iO12, string18.length())), null, null, null, new fdae() { // from class: agsa
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }, 118), null, true, 11)));
                        agsjVar = this;
                        listG = arrayList;
                    } else {
                        ahatVar = ahatVar2;
                        fdaeVar5 = fdaeVar7;
                        fdaeVar6 = fdaeVar8;
                        i3 = length;
                        str42 = str8;
                        str5 = string;
                        str6 = string2;
                        i4 = iO;
                        str7 = strI;
                        listG = list;
                    }
                    String str10 = str32;
                    final ahat ahatVar3 = ahatVar;
                    final fdae fdaeVar9 = fdaeVar5;
                    dktq dktqVar = new dktq(str6, new fdae() { // from class: agsq
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            fdaeVar9.invoke();
                            agtd agtdVar2 = agtdVar;
                            ((agxn) agtdVar2.i.b()).f();
                            if (((Boolean) crbf.ap.e()).booleanValue()) {
                                agwv agwvVar = agtdVar2.e;
                                Object objB = agtdVar2.f.b();
                                objB.getClass();
                                agwvVar.a((efwo) objB);
                            }
                            ahatVar3.a();
                            return fctx.a;
                        }
                    });
                    String string49 = context.getString(R.string.penpal_tos_deny);
                    string49.getClass();
                    fdae fdaeVar10 = fdaeVar6;
                    return new diva(str5, Integer.valueOf(i4), Integer.valueOf(i3), str42, str10, str7, dktqVar, new dktq(string49, fdaeVar10), list, listG, list, ibw.j, new dlbr(context.getString(R.string.penpal_tos_scroll_to_bottom), (String) null, true, new fdae() { // from class: agsr
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            return fctx.a;
                        }
                    }, 4), new diuz(true), fdaeVar10);
                }
            });
            agtg agtgVar2 = this.g;
            agtgVar2.a = false;
            agtgVar2.b = false;
            return fctx.a;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dkdi b(final String str, int i, int i2) {
        return new dkdi(1, fcva.b(new diio(str, i, i + i2, new fdap() { // from class: agsp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                afzc afzcVar = (afzc) this.a.b.b();
                Uri uri = Uri.parse(str);
                uri.getClass();
                afzcVar.h(new agdi(uri));
                return true;
            }
        }, 24)));
    }
}
