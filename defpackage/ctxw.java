package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctxw {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/startchat/starter/rbm/RbmStarterDelegate");
    private final fcsu b;
    private final fcsu c;
    private final fcsu d;
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final fcsu j;
    private final fcsu k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctxw(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10) {
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        fcsuVar9.getClass();
        fcsuVar10.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
        this.e = fcsuVar4;
        this.f = fcsuVar5;
        this.g = fcsuVar6;
        this.h = fcsuVar7;
        this.i = fcsuVar8;
        this.j = fcsuVar9;
        this.k = fcsuVar10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't wrap try/catch for region: R(20:20|(1:22)(1:23)|(1:28)(1:27)|29|(1:31)(1:32)|33|(1:37)(1:36)|38|(1:40)(1:41)|42|(9:(1:45)|56|91|57|58|85|59|(5:61|87|62|72|(0)(0))|84)|(2:54|55)|56|91|57|58|85|59|(0)|84) */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x016f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0171, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0172, code lost:
    
        r5 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0174, code lost:
    
        r12 = r25;
        r13 = r5;
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0237  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(alqm alqmVar, aoer aoerVar, fdau fdauVar, fcxy fcxyVar) throws Throwable {
        ctxv ctxvVar;
        boolean z;
        Optional optionalEmpty;
        fdau fdauVar2;
        aoer aoerVar2;
        Integer numG;
        Optional optional;
        Optional optional2;
        String str;
        if (fcxyVar instanceof ctxv) {
            ctxvVar = (ctxv) fcxyVar;
            int i = ctxvVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctxvVar.d = i - Integer.MIN_VALUE;
            } else {
                ctxvVar = new ctxv(this, fcxyVar);
            }
        }
        Object objC = ctxvVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = ctxvVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            String strJ = alqmVar.j();
            int length = strJ != null ? strJ.length() : 0;
            int iIntValue = (strJ == null || (numG = fdgn.g(strJ)) == null) ? 0 : numG.intValue();
            long j = length;
            boolean z2 = j <= ((Number) this.j.b()).longValue();
            boolean z3 = j <= ((Number) this.k.b()).longValue() && iIntValue > 0;
            ekrg ekrgVar = a;
            ekrw ekrwVarH = ekrgVar.h();
            ekrz ekrzVar = eksq.a;
            ekrwVarH.X(ekrzVar, "BugleContacts");
            z = false;
            ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/startchat/starter/rbm/RbmStarterDelegate", "isEligibleForRbmShortcodeConversation", 107, "RbmStarterDelegate.kt");
            String strC = cqcv.c(alqmVar);
            String strJ2 = alqmVar.j();
            ekrdVar.K("Check eligibility for RBM shortcode, MSISDN: %s, local destination length: %d, destinationType: %s, isPossibleShortCodeDe: %s, isPossibleNumericShortCode: %s", strC, Integer.valueOf(strJ2 != null ? strJ2.length() : 0), alqmVar.a(), Boolean.valueOf(z2), Boolean.valueOf(z3));
            boolean zA = ((aqam) this.f.b()).a();
            boolean zA2 = ((aqan) this.g.b()).a();
            boolean zA3 = ((aqao) this.h.b()).a();
            boolean zA4 = ((aqap) this.i.b()).a();
            if (zA) {
                if (!z2) {
                    z2 = false;
                }
                optionalEmpty = Optional.empty();
                ekrw ekrwVarH2 = ekrgVar.h();
                ekrwVarH2.X(ekrzVar, "BugleContacts");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/startchat/starter/rbm/RbmStarterDelegate", "maybeStartRbmChat", 56, "RbmStarterDelegate.kt")).q("Fetching BotChatEndpoint for shortcode.");
                eiju eijuVarA = ((chtw) this.b.b()).a(alqmVar);
                eijuVarA.getClass();
                aoer aoerVar3 = aoerVar;
                ctxvVar.a = aoerVar3;
                ctxvVar.f = (ctxl) fdauVar;
                ctxvVar.e = optionalEmpty;
                ctxvVar.d = 1;
                objC = fdxs.c(eijuVarA, ctxvVar);
                if (objC != fcylVar) {
                    fdauVar2 = fdauVar;
                    aoerVar2 = aoerVar3;
                    objC.getClass();
                    optional = (Optional) objC;
                    if (optional.isEmpty()) {
                    }
                }
                return fcylVar;
            }
            if (((!zA2 && !zA3) || !z2) && (!zA4 || (!alqmVar.C() && !z3))) {
                return false;
            }
            optionalEmpty = Optional.empty();
            ekrw ekrwVarH22 = ekrgVar.h();
            ekrwVarH22.X(ekrzVar, "BugleContacts");
            ((ekrd) ekrwVarH22.h("com/google/android/apps/messaging/startchat/starter/rbm/RbmStarterDelegate", "maybeStartRbmChat", 56, "RbmStarterDelegate.kt")).q("Fetching BotChatEndpoint for shortcode.");
            eiju eijuVarA2 = ((chtw) this.b.b()).a(alqmVar);
            eijuVarA2.getClass();
            aoer aoerVar32 = aoerVar;
            ctxvVar.a = aoerVar32;
            ctxvVar.f = (ctxl) fdauVar;
            ctxvVar.e = optionalEmpty;
            ctxvVar.d = 1;
            objC = fdxs.c(eijuVarA2, ctxvVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            optional2 = (Optional) ctxvVar.a;
            fctl.b(objC);
            aspz aspzVar = (aspz) this.e.b();
            str = ((aubq) optional2.get()).d;
            enfd enfdVar = (enfd) enff.a.createBuilder();
            enfdVar.copyOnWrite();
            enff enffVar = (enff) enfdVar.instance;
            enffVar.c = 1;
            enffVar.b |= 1;
            enff enffVar2 = (enff) enfdVar.build();
            enfb enfbVar = (enfb) enfc.a.createBuilder();
            enfbVar.copyOnWrite();
            enfc enfcVar = (enfc) enfbVar.instance;
            enffVar2.getClass();
            enfcVar.d = enffVar2;
            enfcVar.c = 13;
            if (str != null) {
                String strA = aspz.a(str);
                enfbVar.copyOnWrite();
                enfc enfcVar2 = (enfc) enfbVar.instance;
                strA.getClass();
                enfcVar2.b |= 1;
                enfcVar2.e = strA;
            }
            aspzVar.f((enfc) enfbVar.build());
            return true;
        }
        optionalEmpty = ctxvVar.e;
        fdauVar2 = ctxvVar.f;
        aoerVar2 = (aoer) ctxvVar.a;
        try {
            fctl.b(objC);
            z = false;
            try {
                objC.getClass();
                optional = (Optional) objC;
            } catch (Exception e) {
                e = e;
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleContacts");
                ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/startchat/starter/rbm/RbmStarterDelegate", "maybeStartRbmChat", 64, "RbmStarterDelegate.kt")).q("Fetching RCS capabilities and resolving bot id for the recipients failed");
                optional = optionalEmpty;
                if (optional.isEmpty()) {
                }
            }
        } catch (Exception e2) {
            e = e2;
            z = false;
            ekrw ekrwVarJ2 = a.j();
            ekrwVarJ2.X(eksq.a, "BugleContacts");
            ((ekrd) ((ekrd) ekrwVarJ2).g(e).h("com/google/android/apps/messaging/startchat/starter/rbm/RbmStarterDelegate", "maybeStartRbmChat", 64, "RbmStarterDelegate.kt")).q("Fetching RCS capabilities and resolving bot id for the recipients failed");
            optional = optionalEmpty;
            if (optional.isEmpty()) {
            }
        }
        if (optional.isEmpty()) {
            return Boolean.valueOf(z);
        }
        ekrw ekrwVarH3 = a.h();
        ekrwVarH3.X(eksq.a, "BugleContacts");
        ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/startchat/starter/rbm/RbmStarterDelegate", "maybeStartRbmChat", 70, "RbmStarterDelegate.kt")).q("Starting a 1-1 RBM conversation");
        ekgb ekgbVarR = ekgb.r(((anty) this.d.b()).h(((alrj) this.c.b()).a(((aubq) optional.get()).d)));
        ekgbVarR.getClass();
        ctxvVar.a = optional;
        ctxvVar.f = null;
        ctxvVar.e = null;
        ctxvVar.d = 2;
        if (fdauVar2.a(ekgbVarR, aoerVar2, ctxvVar) != fcylVar) {
            optional2 = optional;
            aspz aspzVar2 = (aspz) this.e.b();
            str = ((aubq) optional2.get()).d;
            enfd enfdVar2 = (enfd) enff.a.createBuilder();
            enfdVar2.copyOnWrite();
            enff enffVar3 = (enff) enfdVar2.instance;
            enffVar3.c = 1;
            enffVar3.b |= 1;
            enff enffVar22 = (enff) enfdVar2.build();
            enfb enfbVar2 = (enfb) enfc.a.createBuilder();
            enfbVar2.copyOnWrite();
            enfc enfcVar3 = (enfc) enfbVar2.instance;
            enffVar22.getClass();
            enfcVar3.d = enffVar22;
            enfcVar3.c = 13;
            if (str != null) {
            }
            aspzVar2.f((enfc) enfbVar2.build());
            return true;
        }
        return fcylVar;
    }
}
