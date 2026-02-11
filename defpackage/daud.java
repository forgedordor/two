package defpackage;

import android.content.Context;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class daud implements dauc {
    private static final ekrg f = ekrg.c("com/google/android/apps/messaging/welcome/v1/WelcomeFlowV1ClickHandlerImpl");
    private static final ekrg g = ekrg.c("com/google/android/apps/messaging/welcome/v1/WelcomeFlowV1ClickHandlerImpl");
    public final Context a;
    public final fcsu b;
    public final fcsu c;
    public final Optional d;
    public final fcsu e;
    private final fdjx h;
    private final fcsu i;
    private final fcsu j;
    private final fcsu k;
    private final Optional l;
    private final fcsu m;

    /* compiled from: PG */
    public interface a {
        egrv gi();

        Optional gr();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public daud(Context context, fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, Optional optional, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, Optional optional2, fcsu fcsuVar7) {
        context.getClass();
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        optional2.getClass();
        fcsuVar7.getClass();
        this.a = context;
        this.h = fdjxVar;
        this.i = fcsuVar;
        this.j = fcsuVar2;
        this.k = fcsuVar3;
        this.l = optional;
        this.m = fcsuVar4;
        this.b = fcsuVar5;
        this.c = fcsuVar6;
        this.d = optional2;
        this.e = fcsuVar7;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dauc
    public final void a(efwo efwoVar, String str, ctcj ctcjVar, chnc chncVar) {
        ctcjVar.getClass();
        chncVar.getClass();
        try {
            ekrw ekrwVarH = f.h();
            ekrwVarH.X(eksq.a, "BugleWelcome");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/welcome/v1/WelcomeFlowV1ClickHandlerImpl", "onContinueClickedInternal", 110, "WelcomeFlowV1ClickHandlerImpl.kt")).I("onContinueClicked. accountId: %s, tosMessageId: %s, flow: %s", efwoVar, str, ctcjVar);
            ((ctcm) this.i.b()).j(efwoVar, str, ctch.ACTION_ACCEPT_NOTICE, ctcjVar);
            davn davnVar = (davn) this.m.b();
            Object objB = davnVar.a.b();
            objB.getClass();
            auvw.k((fdjx) objB, null, null, new davl(davnVar, ctcjVar, null), 3);
            auvw.k(this.h, null, null, new daue(this, efwoVar, ctcjVar, chncVar, null), 3);
        } catch (Exception e) {
            ekrw ekrwVarI = f.i();
            ekrwVarI.X(eksq.a, "BugleWelcome");
            ((ekrd) ((ekrd) ekrwVarI).g(e).h("com/google/android/apps/messaging/welcome/v1/WelcomeFlowV1ClickHandlerImpl", "onContinueClicked", 74, "WelcomeFlowV1ClickHandlerImpl.kt")).q("Failed to successfully complete Welcome Flow onContinueClicked.");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dauc
    public final void b(efwo efwoVar, String str, ctcj ctcjVar) {
        ctcjVar.getClass();
        ekrw ekrwVarH = f.h();
        ekrwVarH.X(eksq.a, "BugleWelcome");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/welcome/v1/WelcomeFlowV1ClickHandlerImpl", "onUseWithoutAnAccountClicked", 85, "WelcomeFlowV1ClickHandlerImpl.kt")).I("onUseWithoutAnAccountClicked. accountId: %s, tosMessageId: %s, flow: %s", efwoVar, str, ctcjVar);
        ((ctcm) this.i.b()).j(efwoVar, str, ctch.ACTION_USE_WITHOUT_AN_ACCOUNT, ctcjVar);
        davn davnVar = (davn) this.m.b();
        Object objB = davnVar.a.b();
        objB.getClass();
        auvw.k((fdjx) objB, null, null, new davf(davnVar, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x010b, code lost:
    
        if (r15 != r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0172, code lost:
    
        if (r15 != r1) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0172 -> B:48:0x0174). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(efwo efwoVar, ctcj ctcjVar, fcxy fcxyVar) throws Throwable {
        dauf daufVar;
        ekgb ekgbVar;
        efwo efwoVar2;
        ekgb ekgbVar2;
        aoer aoerVar;
        ajmu ajmuVar;
        ajmu ajmuVar2;
        ajmu ajmuVar3;
        ekqg ekqgVar;
        if (fcxyVar instanceof dauf) {
            daufVar = (dauf) fcxyVar;
            int i = daufVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                daufVar.e = i - Integer.MIN_VALUE;
            } else {
                daufVar = new dauf(this, fcxyVar);
            }
        }
        Object objC = daufVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = daufVar.e;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = ((aofc) this.j.b()).a().b();
            eijuVarB.getClass();
            daufVar.a = efwoVar;
            daufVar.b = ctcjVar;
            daufVar.e = 1;
            objC = fdxs.c(eijuVarB, daufVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 == 1) {
            ctcjVar = (ctcj) daufVar.b;
            efwoVar = (efwo) daufVar.a;
            fctl.b(objC);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ekqgVar = (ekqg) daufVar.b;
                    ajmuVar3 = (ajmu) daufVar.a;
                    fctl.b(objC);
                    if (ekqgVar.hasNext()) {
                        aoer aoerVar2 = (aoer) ekqgVar.next();
                        ekrw ekrwVarH = g.h();
                        ekrwVarH.X(eksq.a, "BugleProfiles");
                        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/welcome/v1/WelcomeFlowV1ClickHandlerImpl", "updateProfileSharingStates", 182, "WelcomeFlowV1ClickHandlerImpl.kt")).t("Syncing profile token for selfIdentity=%s", aoerVar2.h());
                        aoerVar2.getClass();
                        daufVar.a = ajmuVar3;
                        daufVar.b = ekqgVar;
                        daufVar.e = 4;
                        objC = ajmuVar3.c(aoerVar2, false, daufVar);
                    }
                    return fctx.a;
                }
                ekgbVar2 = (ekgb) daufVar.b;
                efwoVar2 = (efwo) daufVar.a;
                fctl.b(objC);
                ekgbVar = ekgbVar2;
                efwoVar = efwoVar2;
                if (efwoVar == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                fcsu fcsuVar = (fcsu) fdct.b(((a) ehlh.a(this.a, a.class, efwoVar)).gr());
                if (fcsuVar != null && (ajmuVar2 = (ajmu) fcsuVar.b()) != null) {
                    ekqh it = ekgbVar.iterator();
                    it.getClass();
                    ajmuVar3 = ajmuVar2;
                    ekqgVar = it;
                    if (ekqgVar.hasNext()) {
                    }
                }
                return fctx.a;
            }
            ekgbVar2 = (ekgb) daufVar.b;
            efwoVar2 = (efwo) daufVar.a;
            fctl.b(objC);
            ekgbVar2.getClass();
            aoerVar = (aoer) fcva.P(ekgbVar2);
            if (aoerVar != null) {
                ekrw ekrwVarH2 = g.h();
                ekrwVarH2.X(eksq.a, "BugleProfiles");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/welcome/v1/WelcomeFlowV1ClickHandlerImpl", "updateProfileSharingStates", 169, "WelcomeFlowV1ClickHandlerImpl.kt")).q("Invalidating profile token for current account");
                fcsu fcsuVar2 = (fcsu) fdct.b(this.l);
                if (fcsuVar2 != null && (ajmuVar = (ajmu) fcsuVar2.b()) != null) {
                    daufVar.a = efwoVar2;
                    daufVar.b = ekgbVar2;
                    daufVar.e = 3;
                    objC = ajmuVar.c(aoerVar, true, daufVar);
                }
            }
            ekgbVar = ekgbVar2;
            efwoVar = efwoVar2;
            if (efwoVar == null) {
            }
        }
        ekgbVar = (ekgb) objC;
        if (ctcjVar == ctcj.WELCOME_FLOW_ACCOUNT_SWITCH) {
            ekrw ekrwVarH3 = g.h();
            ekrwVarH3.X(eksq.a, "BugleProfiles");
            ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/welcome/v1/WelcomeFlowV1ClickHandlerImpl", "updateProfileSharingStates", 162, "WelcomeFlowV1ClickHandlerImpl.kt")).q("Switching accounts, clearing profile sending state");
            eiju eijuVarK = ((anty) this.k.b()).K(2);
            eijuVarK.getClass();
            daufVar.a = efwoVar;
            daufVar.b = ekgbVar;
            daufVar.e = 2;
            if (fdxs.c(eijuVarK, daufVar) != fcylVar) {
                efwoVar2 = efwoVar;
                ekgbVar2 = ekgbVar;
                ekgbVar2.getClass();
                aoerVar = (aoer) fcva.P(ekgbVar2);
                if (aoerVar != null) {
                }
                ekgbVar = ekgbVar2;
                efwoVar = efwoVar2;
            }
            return fcylVar;
        }
        if (efwoVar == null) {
        }
    }
}
