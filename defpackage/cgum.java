package defpackage;

import android.location.Location;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cgum implements cgte {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/penpal/settings/PenpalSettingsDataServiceImpl");
    public static final egyj b = new egyb("GEMINI_ENTRY_POINT_SETTINGS_DATA_SERVICE_KEY");
    public final fdjx c;
    public final lkb d;
    public final fcsu e;
    private final fdjx f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final fcsu j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cgum(fdjx fdjxVar, fdjx fdjxVar2, lkb lkbVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5) {
        fdjxVar.getClass();
        fdjxVar2.getClass();
        lkbVar.getClass();
        fcsuVar.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        this.f = fdjxVar;
        this.c = fdjxVar2;
        this.d = lkbVar;
        this.g = fcsuVar;
        this.e = fcsuVar2;
        this.h = fcsuVar3;
        this.i = fcsuVar4;
        this.j = fcsuVar5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgte
    public final ehaw a() {
        return new cgtn(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgte
    public final eiju b() {
        return auvw.b(new cgto(this), this.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cgte
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        cgtg cgtgVar;
        int i;
        if (fcxyVar instanceof cgtg) {
            cgtgVar = (cgtg) fcxyVar;
            int i2 = cgtgVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cgtgVar.d = i2 - Integer.MIN_VALUE;
            } else {
                cgtgVar = new cgtg(this, fcxyVar);
            }
        }
        Object objA = cgtgVar.b;
        fcyl fcylVar = fcyl.a;
        int i3 = cgtgVar.d;
        if (i3 == 0) {
            fctl.b(objA);
            cgtgVar.d = 1;
            objA = fdin.a(eicg.a(this.f.hE()), new cgth(null, this), cgtgVar);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = cgtgVar.a;
            fctl.b(objA);
            objA.getClass();
            for (Object obj : (Iterable) objA) {
                if (((efwo) obj).a() == i) {
                    return obj;
                }
            }
            return null;
        }
        fctl.b(objA);
        Integer num = (Integer) objA;
        if (num != null) {
            fcsu fcsuVar = this.g;
            int iIntValue = num.intValue();
            ListenableFuture listenableFutureE = ((egbf) fcsuVar.b()).e();
            cgtgVar.a = iIntValue;
            cgtgVar.d = 2;
            Object objC = fdxs.c(listenableFutureE, cgtgVar);
            if (objC != fcylVar) {
                i = iIntValue;
                objA = objC;
                objA.getClass();
                while (r8.hasNext()) {
                }
            }
            return fcylVar;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgte
    public final Object d(fcxy fcxyVar) {
        return fdin.a(eicg.a(this.f.hE()), new cgti(null, this), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cgte
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        cgtk cgtkVar;
        Integer num;
        if (fcxyVar instanceof cgtk) {
            cgtkVar = (cgtk) fcxyVar;
            int i = cgtkVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgtkVar.c = i - Integer.MIN_VALUE;
            } else {
                cgtkVar = new cgtk(this, fcxyVar);
            }
        }
        Object objA = cgtkVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cgtkVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.f.hE());
            cgtj cgtjVar = new cgtj(null, this);
            cgtkVar.c = 1;
            objA = fdin.a(fcyhVarA, cgtjVar, cgtkVar);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            num = cgtkVar.d;
            fctl.b(objA);
            objA.getClass();
            for (Object obj : (Iterable) objA) {
                int iA = ((efwo) obj).a();
                if (num != null && iA == num.intValue()) {
                    return obj;
                }
            }
            return null;
        }
        fctl.b(objA);
        Integer num2 = (Integer) objA;
        ListenableFuture listenableFutureE = ((egbf) this.g.b()).e();
        cgtkVar.d = num2;
        cgtkVar.c = 2;
        Object objC = fdxs.c(listenableFutureE, cgtkVar);
        if (objC != fcylVar) {
            num = num2;
            objA = objC;
            objA.getClass();
            while (r8.hasNext()) {
            }
            return null;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgte
    public final Object f(fcxy fcxyVar) {
        return fdin.a(eicg.a(this.f.hE()), new cgtl(null, this), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgte
    public final Object g(fcxy fcxyVar) {
        return fdin.a(eicg.a(this.f.hE()), new cgtp(null, this), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgte
    public final Object h(efwo efwoVar, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.f.hE()), new cgtq(null, this, efwoVar), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgte
    public final Object i(String str, fcxy fcxyVar) {
        Object objA = this.d.a(new cgtz(str, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgte
    public final fdvc j(efwo efwoVar) {
        return fdtg.b(new cgtt(this.d.b(), efwoVar), this.c, fdur.a, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgte
    public final void k() {
        auvw.k(this.f, null, null, new cgty(this, null), 3);
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleGemini");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/penpal/settings/PenpalSettingsDataServiceImpl", "resetPenpalData", 210, "PenpalSettingsDataServiceImpl.kt")).q("Reset Penpal data");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgte
    public final void l(efwo efwoVar) {
        auvw.k(this.f, null, null, new cgub(this, efwoVar, null), 3);
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleGemini");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/penpal/settings/PenpalSettingsDataServiceImpl", "setActiveUser", 133, "PenpalSettingsDataServiceImpl.kt")).r("Setting active Penpal user to AccountId=%s", ((efwq) efwoVar).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgte
    public final void m(boolean z) {
        auvw.k(this.f, null, null, new cgue(z, this, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgte
    public final void n() {
        auvw.k(this.f, null, null, new cgug(this, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgte
    public final void o(efwo efwoVar) {
        auvw.k(this.f, null, null, new cgui(this, efwoVar, null), 3);
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleGemini");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/penpal/settings/PenpalSettingsDataServiceImpl", "setHasUserConsented", 104, "PenpalSettingsDataServiceImpl.kt")).r("User consented to Penpal chat v1 AccountId=%s", efwoVar.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgte
    public final void p(Location location) {
        auvw.k(this.f, null, null, new cguk(this, location, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgte
    public final void q() {
        auvw.k(this.f, null, null, new cgtw(this, null), 3);
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleGemini");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/penpal/settings/PenpalSettingsDataServiceImpl", "onUserSignOut", 153, "PenpalSettingsDataServiceImpl.kt")).t("User signed out, Penpal chat cleared AccountId=%s", null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        if (r6 != r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(fcxy fcxyVar) throws Throwable {
        cgtf cgtfVar;
        if (fcxyVar instanceof cgtf) {
            cgtfVar = (cgtf) fcxyVar;
            int i = cgtfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgtfVar.c = i - Integer.MIN_VALUE;
            } else {
                cgtfVar = new cgtf(this, fcxyVar);
            }
        }
        Object objS = cgtfVar.a;
        Object obj = fcyl.a;
        int i2 = cgtfVar.c;
        if (i2 == 0) {
            fctl.b(objS);
            cgtfVar.c = 1;
            objS = s(cgtfVar);
            if (objS != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objS);
            return fctx.a;
        }
        fctl.b(objS);
        ConversationId conversationId = (ConversationId) objS;
        if (conversationId != null) {
            eiju eijuVarD = ((ajln) this.h.b()).d(conversationId, elka.CONVERSATION_FROM_MORE_BUTTON);
            eijuVarD.getClass();
            cgtfVar.c = 2;
            objS = fdxs.c(eijuVarD, cgtfVar);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(fcxy fcxyVar) throws Throwable {
        cgtu cgtuVar;
        if (fcxyVar instanceof cgtu) {
            cgtuVar = (cgtu) fcxyVar;
            int i = cgtuVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgtuVar.c = i - Integer.MIN_VALUE;
            } else {
                cgtuVar = new cgtu(this, fcxyVar);
            }
        }
        Object objC = cgtuVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cgtuVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarJ = ((ajln) this.h.b()).j(ekgb.r(((anty) this.i.b()).h(((alrj) this.j.b()).v())));
            eijuVarJ.getClass();
            cgtuVar.c = 1;
            objC = fdxs.c(eijuVarJ, cgtuVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        return fdct.b((Optional) objC);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        if (r6 != r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(fcxy fcxyVar) throws Throwable {
        cgul cgulVar;
        if (fcxyVar instanceof cgul) {
            cgulVar = (cgul) fcxyVar;
            int i = cgulVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgulVar.c = i - Integer.MIN_VALUE;
            } else {
                cgulVar = new cgul(this, fcxyVar);
            }
        }
        Object objS = cgulVar.a;
        Object obj = fcyl.a;
        int i2 = cgulVar.c;
        if (i2 == 0) {
            fctl.b(objS);
            cgulVar.c = 1;
            objS = s(cgulVar);
            if (objS != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objS);
            return fctx.a;
        }
        fctl.b(objS);
        ConversationId conversationId = (ConversationId) objS;
        if (conversationId != null) {
            eiju eijuVarC = ((ajln) this.h.b()).C(conversationId, elka.CONVERSATION_FROM_MORE_BUTTON);
            eijuVarC.getClass();
            cgulVar.c = 2;
            objS = fdxs.c(eijuVarC, cgulVar);
        }
        return fctx.a;
    }
}
