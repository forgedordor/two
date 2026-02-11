package defpackage;

import android.content.Context;
import android.util.Log;
import android.view.View;
import com.google.android.gms.common.Feature;
import com.google.android.gms.inappreach.internal.IInAppReachService;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dykq extends dyko {
    private final ddfp h;
    private final ddfr i;
    private final ejwi j;
    private String k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dykq(Context context, dxxk dxxkVar, ejwi ejwiVar) {
        ddhi ddhiVar = new ddhi(context);
        super(dxxkVar);
        this.h = ddhiVar;
        this.j = ejwiVar;
        this.i = new ddfr() { // from class: dykp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:76:0x015b  */
            /* JADX WARN: Removed duplicated region for block: B:91:0x015e A[SYNTHETIC] */
            @Override // defpackage.ddfr
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void a(Map map) {
                Iterator it;
                Map.Entry entry;
                ekgb ekgbVarG;
                Iterator it2;
                Map.Entry entry2;
                ddfb ddfbVar;
                dyai dyaiVar;
                eomr eomrVar;
                ddfb ddfbVar2;
                int i;
                ekgi ekgiVar = new ekgi();
                Iterator it3 = map.entrySet().iterator();
                while (it3.hasNext()) {
                    Map.Entry entry3 = (Map.Entry) it3.next();
                    ddfb ddfbVar3 = (ddfb) entry3.getValue();
                    if (ddfbVar3 == null || ddfbVar3.c.isEmpty()) {
                        it = it3;
                        entry = entry3;
                        int i2 = ekgb.d;
                        ekgbVarG = ekoe.a;
                    } else {
                        ekfw ekfwVar = new ekfw();
                        for (ddfo ddfoVar : ddfbVar3.c) {
                            String str = ddfbVar3.b;
                            ddfm ddfmVar = ddfoVar.i;
                            if (ddfmVar == null) {
                                ddfmVar = ddfm.a;
                            }
                            int i3 = ddfmVar.b;
                            char c = i3 != 0 ? i3 != 1 ? (char) 0 : (char) 3 : (char) 2;
                            if (c != 0 && c == 3) {
                                eomp eompVarA = eomo.a(ddfmVar.c);
                                if (eompVarA.c == null) {
                                    String str2 = eompVarA.a;
                                    if (str2 == null) {
                                        eomrVar = eomr.a;
                                        it2 = it3;
                                        entry2 = entry3;
                                        ddfbVar = ddfbVar3;
                                    } else {
                                        Charset charset = eompVarA.b;
                                        charset.getClass();
                                        eomr eomrVar2 = new eomr(new ekjn(12));
                                        if (!str2.isEmpty()) {
                                            String strName = charset.name();
                                            int length = strName.length();
                                            boolean z = (length >= 9 && strName.regionMatches(true, length + (-9), "SHIFT_JIS", 0, 9)) || (length >= 11 && strName.regionMatches(true, length + (-11), "WINDOWS-31J", 0, 11));
                                            int i4 = 0;
                                            while (i4 <= str2.length()) {
                                                int iIndexOf = str2.indexOf(38, i4);
                                                Iterator it4 = it3;
                                                if (iIndexOf == -1) {
                                                    iIndexOf = str2.length();
                                                }
                                                int iIndexOf2 = str2.indexOf(61, i4);
                                                if (iIndexOf2 > iIndexOf) {
                                                    iIndexOf2 = -1;
                                                }
                                                Map.Entry entry4 = entry3;
                                                if (iIndexOf2 == -1) {
                                                    ddfbVar2 = ddfbVar3;
                                                    i = iIndexOf;
                                                } else {
                                                    ddfbVar2 = ddfbVar3;
                                                    i = iIndexOf2;
                                                }
                                                eomrVar2.t(eomr.f(str2, i4, i, charset, z), iIndexOf2 == -1 ? "" : eomr.f(str2, iIndexOf2 + 1, iIndexOf, charset, z));
                                                i4 = iIndexOf + 1;
                                                it3 = it4;
                                                entry3 = entry4;
                                                ddfbVar3 = ddfbVar2;
                                            }
                                        }
                                        it2 = it3;
                                        entry2 = entry3;
                                        ddfbVar = ddfbVar3;
                                        eomrVar = new eomr(new eknd(eomrVar2.b));
                                    }
                                    eompVarA.c = eomrVar;
                                } else {
                                    it2 = it3;
                                    entry2 = entry3;
                                    ddfbVar = ddfbVar3;
                                }
                                eomr eomrVar3 = eompVarA.c;
                                String strF = dyal.f(eomrVar3, "rfn");
                                String strF2 = dyal.f(eomrVar3, "rfnc");
                                String strF3 = dyal.f(eomrVar3, "eid");
                                if (strF == null || strF2 == null || strF3 == null) {
                                    Log.e("OneGoogle", "Critical alert URL data is not valid.");
                                } else {
                                    dyaiVar = new dyai(str, ddfoVar, strF, strF2, strF3);
                                    if (dyaiVar == null) {
                                        ekfwVar.h(dyaiVar);
                                    }
                                    it3 = it2;
                                    entry3 = entry2;
                                    ddfbVar3 = ddfbVar;
                                }
                            } else {
                                it2 = it3;
                                entry2 = entry3;
                                ddfbVar = ddfbVar3;
                                Log.e("OneGoogle", "Target type of Critical alert data is not of type Octarine.");
                            }
                            dyaiVar = null;
                            if (dyaiVar == null) {
                            }
                            it3 = it2;
                            entry3 = entry2;
                            ddfbVar3 = ddfbVar;
                        }
                        it = it3;
                        entry = entry3;
                        ekgbVarG = ekfwVar.g();
                    }
                    if (!ekgbVarG.isEmpty()) {
                        ekgiVar.i((String) entry.getKey(), ekgbVarG);
                    }
                    it3 = it;
                }
                dykq dykqVar = this.a;
                ((dyko) dykqVar).a = ekgiVar.c();
                dyqj.a(dykqVar, ejud.a);
            }
        };
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lvv
    protected final void h() {
        Object obj = this.h;
        final ddhi ddhiVar = (ddhi) obj;
        ddgn.b.b(this.i, new ejvr() { // from class: ddgg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj2) {
                final ddfr ddfrVar = (ddfr) obj2;
                ddgm ddgmVar = ddgn.a;
                final ddhi ddhiVar2 = ddhiVar;
                dcib dcibVarG = ddhiVar2.g(ddgmVar, "accountHealthListener");
                final ddgj ddgjVar = new ddgj(dcibVarG);
                dcir dcirVar = new dcir() { // from class: ddfw
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.dcir
                    public final void a(Object obj3, Object obj4) {
                        ddhg ddhgVar = (ddhg) obj3;
                        ddgm ddgmVar2 = ddgn.a;
                        ddgl ddglVar = new ddgl((defr) obj4);
                        IInAppReachService iInAppReachService = (IInAppReachService) ddhgVar.w();
                        Context context = ddhgVar.c;
                        iInAppReachService.registerAccountHealthAlertsListener(ddglVar, ddhiVar2.c.getPackageName(), ddgjVar, ddlh.a());
                    }
                };
                dcir dcirVar2 = new dcir() { // from class: ddfz
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.dcir
                    public final void a(Object obj3, Object obj4) {
                        ddhg ddhgVar = (ddhg) obj3;
                        ddgm ddgmVar2 = ddgn.a;
                        ddgk ddgkVar = new ddgk((defr) obj4);
                        IInAppReachService iInAppReachService = (IInAppReachService) ddhgVar.w();
                        Context context = ddhgVar.c;
                        iInAppReachService.unregisterAccountHealthAlertsListener(ddgkVar, ddhiVar2.c.getPackageName(), ddlh.a());
                    }
                };
                dcip dcipVar = new dcip();
                dcipVar.c = dcibVarG;
                dcipVar.d = new Feature[]{ddeu.a};
                dcipVar.a = dcirVar;
                dcipVar.b = dcirVar2;
                dcipVar.e = 28001;
                defn defnVarK = ddhiVar2.k(dcipVar.a());
                defnVarK.t(new defe() { // from class: ddga
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.defe
                    public final void d(Exception exc) {
                        ddgn.b.c(ddfrVar, new ejvr() { // from class: ddgf
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejvr
                            public final Object apply(Object obj3) {
                                ddgm ddgmVar2 = ddgn.a;
                                return degc.c(true);
                            }
                        });
                    }
                });
                defnVarK.r(new deey() { // from class: ddgb
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.deey
                    public final void a() {
                        ddgn.b.c(ddfrVar, new ejvr() { // from class: ddgc
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejvr
                            public final Object apply(Object obj3) {
                                ddgm ddgmVar2 = ddgn.a;
                                return degc.c(true);
                            }
                        });
                    }
                });
                return defnVarK;
            }
        });
        dciz dcizVar = new dciz();
        Feature feature = ddeu.a;
        dcizVar.b = new Feature[]{feature};
        dcizVar.a = new dcir() { // from class: ddfy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.dcir
            public final void a(Object obj2, Object obj3) {
                ddhg ddhgVar = (ddhg) obj2;
                ddgm ddgmVar = ddgn.a;
                ddgl ddglVar = new ddgl((defr) obj3);
                IInAppReachService iInAppReachService = (IInAppReachService) ddhgVar.w();
                Context context = ddhgVar.c;
                iInAppReachService.refreshAccountHealthAlerts(ddglVar, ddlh.a());
            }
        };
        dcizVar.c = 28003;
        dcfm dcfmVar = (dcfm) obj;
        dcfmVar.j(dcizVar.a());
        final String str = this.k;
        if (str != null) {
            dciz dcizVar2 = new dciz();
            dcizVar2.b = new Feature[]{feature};
            dcizVar2.a = new dcir() { // from class: ddge
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.dcir
                public final void a(Object obj2, Object obj3) {
                    ddhg ddhgVar = (ddhg) obj2;
                    ddgm ddgmVar = ddgn.a;
                    ddgl ddglVar = new ddgl((defr) obj3);
                    IInAppReachService iInAppReachService = (IInAppReachService) ddhgVar.w();
                    Context context = ddhgVar.c;
                    iInAppReachService.fetchLatestThreads(ddglVar, str, ddlh.a());
                }
            };
            dcizVar2.c = 28006;
            dcfmVar.j(dcizVar2.a());
            this.k = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lvv
    protected final void i() {
        ddfp ddfpVar = this.h;
        final ddhi ddhiVar = (ddhi) ddfpVar;
        ddgn.b.c(this.i, new ejvr() { // from class: ddgd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return ddhiVar.l(dcic.a(ddgn.a, "accountHealthListener"), 28002);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyko
    public final void s(final String str, ddfo ddfoVar) {
        final String str2 = ddfoVar.b;
        ddgm ddgmVar = ddgn.a;
        dciz dcizVar = new dciz();
        dcizVar.b = new Feature[]{ddeu.a};
        dcizVar.a = new dcir() { // from class: ddgh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.dcir
            public final void a(Object obj, Object obj2) {
                ddhg ddhgVar = (ddhg) obj;
                ddgm ddgmVar2 = ddgn.a;
                ddgl ddglVar = new ddgl((defr) obj2);
                IInAppReachService iInAppReachService = (IInAppReachService) ddhgVar.w();
                Context context = ddhgVar.c;
                iInAppReachService.markAlertAsSeen(ddglVar, str, str2, ddlh.a());
            }
        };
        dcizVar.c = 28004;
        ((dcfm) this.h).j(dcizVar.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyko
    protected final void t(dyal dyalVar, View view, boolean z) {
        etzr etzrVar = (etzr) etzt.a.createBuilder();
        int i = etzq.SECURITY_RECENT_SECURITY_EVENTS_SCREEN.rz;
        etzrVar.copyOnWrite();
        etzt etztVar = (etzt) etzrVar.instance;
        etztVar.b |= 1;
        etztVar.c = i;
        etzrVar.a(ekgp.q("rfn", dyalVar.c(), "rfnc", dyalVar.d(), "security-event-id", dyalVar.e(), "sa", String.valueOf(z), "ve", String.valueOf(dyku.a(z)), "origin", "8"));
        etzt etztVar2 = (etzt) etzrVar.build();
        String strB = dyalVar.b();
        this.k = strB;
        dyat.b(view, strB, etztVar2);
    }
}
