package defpackage;

import android.view.MotionEvent;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cezj {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/net/droidguard/DroidguardHandleManager");
    private final String b;
    private final dcpn c;
    private final feav d = new feaz();
    private dcpo e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cezj(String str, dcpn dcpnVar) {
        this.b = str;
        this.c = dcpnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void c() {
        dcpo dcpoVar = this.e;
        if (dcpoVar != null && dcpoVar.c()) {
            dcpoVar.close();
            this.e = null;
        }
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleSpam");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/net/droidguard/DroidguardHandleManager", "closeDroidGuardHandle", 145, "DroidguardHandleManager.kt")).q("Automation Detection: Droidguard handle closed");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void d() {
        dcpo dcpoVar = this.e;
        if (dcpoVar == null || !dcpoVar.c()) {
            c();
            dcpn dcpnVar = this.c;
            String str = this.b;
            dcpy dcpyVar = dcpnVar.a;
            this.e = (dcpo) new dcps(dcpyVar, str).b(dcpyVar.b);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleSpam");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/net/droidguard/DroidguardHandleManager", "forceInitDroidGuardHandle", 134, "DroidguardHandleManager.kt")).q("Automation Detection: Droidguard handle init complete");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v9, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v3, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Map map, fcxy fcxyVar) throws Throwable {
        cezh cezhVar;
        eieu eieuVar;
        Map map2;
        feav feavVar;
        if (fcxyVar instanceof cezh) {
            cezhVar = (cezh) fcxyVar;
            int i = cezhVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cezhVar.d = i - Integer.MIN_VALUE;
            } else {
                cezhVar = new cezh(this, fcxyVar);
            }
        }
        Object obj = cezhVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cezhVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            if (!eicg.b(cezhVar.u())) {
                throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
            }
            eieu eieuVarH = eiiy.h("DroidguardHandleManager#getDroidguardResultToken");
            try {
                feav feavVar2 = this.d;
                cezhVar.a = map;
                cezhVar.e = eieuVarH;
                cezhVar.f = (feaz) feavVar2;
                cezhVar.d = 1;
                if (feavVar2.b(cezhVar) == fcylVar) {
                    return fcylVar;
                }
                map2 = map;
                eieuVar = eieuVarH;
                feavVar = feavVar2;
            } catch (Throwable th) {
                th = th;
                eieuVar = eieuVarH;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            feavVar = cezhVar.f;
            eieuVar = cezhVar.e;
            Object obj2 = cezhVar.a;
            try {
                fctl.b(obj);
                map2 = obj2;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(eieuVar, th);
                    throw th3;
                }
            }
        }
        try {
            d();
            cezn ceznVar = cezn.a;
            ekqh it = ceznVar.a().iterator();
            it.getClass();
            while (it.hasNext()) {
                MotionEvent motionEvent = (MotionEvent) it.next();
                motionEvent.getClass();
                dcpo dcpoVar = this.e;
                if (dcpoVar != null && dcpoVar.c()) {
                    dcpoVar.b(fcwa.c(new fcti("evt", motionEvent)));
                }
            }
            dcpo dcpoVar2 = this.e;
            String strA = (dcpoVar2 == null || !dcpoVar2.c()) ? null : dcpoVar2.a(map2);
            ceznVar.c();
            c();
            fczl.a(eieuVar, null);
            return strA;
        } finally {
            feavVar.d();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        cezi ceziVar;
        eieu eieuVar;
        Throwable th;
        feav feavVar;
        if (fcxyVar instanceof cezi) {
            ceziVar = (cezi) fcxyVar;
            int i = ceziVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ceziVar.c = i - Integer.MIN_VALUE;
            } else {
                ceziVar = new cezi(this, fcxyVar);
            }
        }
        Object obj = ceziVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ceziVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (!eicg.b(ceziVar.u())) {
                throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
            }
            eieu eieuVarH = eiiy.h("DroidguardHandleManager#initDroidGuardHandle");
            try {
                feav feavVar2 = this.d;
                ceziVar.d = eieuVarH;
                ceziVar.e = (feaz) feavVar2;
                ceziVar.c = 1;
                if (feavVar2.b(ceziVar) == fcylVar) {
                    return fcylVar;
                }
                eieuVar = eieuVarH;
                feavVar = feavVar2;
            } catch (Throwable th2) {
                eieuVar = eieuVarH;
                th = th2;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            feavVar = ceziVar.e;
            eieuVar = ceziVar.d;
            try {
                fctl.b(obj);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(eieuVar, th);
                    throw th4;
                }
            }
        }
        try {
            d();
            fczl.a(eieuVar, null);
            return fctx.a;
        } finally {
            feavVar.d();
        }
    }
}
