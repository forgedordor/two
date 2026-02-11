package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.accessibility.AccessibilityManager;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dmdo implements dmgo {
    public static final ekrg a = ekrg.c("com/google/android/libraries/compose/cameragallery/popupcamera/PopupCameraController");
    private static final dmbu m = dmbu.c;
    public final fdjx b;
    public final fdjx c;
    public final dnhq d;
    public final dmcd e;
    public final dqbu f;
    public final fduf g;
    public final dpzv h;
    public final fdpl i;
    public dojw j;
    public boolean k;
    public final xfy l;
    private final Context n;
    private final fctc o;
    private fdlr p;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dmdo(Context context, final fcsu fcsuVar, fdjx fdjxVar, fdjx fdjxVar2, fcsu fcsuVar2, dnhq dnhqVar, dmcd dmcdVar, Optional optional, dqbu dqbuVar) {
        context.getClass();
        fcsuVar.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        dnhqVar.getClass();
        this.n = context;
        this.b = fdjxVar;
        this.c = fdjxVar2;
        this.d = dnhqVar;
        this.e = dmcdVar;
        this.f = dqbuVar;
        this.l = (xfy) fdct.b(optional);
        fduf fdufVarA = fdvf.a(dmcf.a);
        this.g = fdufVarA;
        Object objB = fcsuVar2.b();
        objB.getClass();
        dpzv dpzvVar = (dpzv) objB;
        this.h = dpzvVar;
        this.i = new fdua(fdufVarA, dpzvVar.d, new dmdn(this, null));
        this.o = fctd.a(new fdae() { // from class: dmce
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                Object objB2 = fcsuVar.b();
                objB2.getClass();
                return (dmlz) objB2;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void m() {
        if (this.j != null) {
            fdil.d(this.c, null, null, new dmco(this, null), 3);
        }
        this.k = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void n() {
        dojw dojwVar = this.j;
        if (dojwVar == null) {
            this.k = true;
            return;
        }
        if (!(dojwVar instanceof dojr)) {
            ((ekrd) a.j().h("com/google/android/libraries/compose/cameragallery/popupcamera/PopupCameraController", "sendMedia", 182, "PopupCameraController.kt")).q("Captured media is not the expected type");
            l(0);
            return;
        }
        this.d.f((dojr) dojwVar);
        xfy xfyVar = this.l;
        if (xfyVar != null) {
            xfyVar.a();
        }
        this.j = null;
        g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dmlz a() {
        return (dmlz) this.o.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object b(lvj lvjVar, jfw jfwVar, fcxy fcxyVar) {
        Object objC = a().c(lvjVar, jfwVar, fcxyVar);
        return objC == fcyl.a ? objC : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object c(fcxy fcxyVar) {
        g();
        Object objD = a().d(fcxyVar);
        return objD == fcyl.a ? objD : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dmgo
    public final Object d(fcxy fcxyVar) {
        m();
        h();
        xfy xfyVar = this.l;
        if (xfyVar != null) {
            ((ains) xfyVar.a.b()).c("Bugle.SelfieGif.Recording.Restarted.Count");
        }
        this.g.f(dmcj.a);
        Object objD = a().d(fcxyVar);
        return objD == fcyl.a ? objD : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dmgo
    public final Object e(fcxy fcxyVar) {
        this.h.c();
        if (this.p == null) {
            this.p = fdil.d(this.b, null, null, new dmct(this, null), 3);
        }
        int iIntValue = ((Number) this.e.b.invoke()).intValue();
        ((ekrd) a.h().h("com/google/android/libraries/compose/cameragallery/popupcamera/PopupCameraController", "startRecording", 135, "PopupCameraController.kt")).r("Starting popup camera recording with size %d", iIntValue);
        Object objQ = a().q(m, new dnzg(iIntValue), fcxyVar);
        return objQ == fcyl.a ? objQ : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dmgo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fcxy fcxyVar) throws Throwable {
        dmcu dmcuVar;
        if (fcxyVar instanceof dmcu) {
            dmcuVar = (dmcu) fcxyVar;
            int i = dmcuVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dmcuVar.c = i - Integer.MIN_VALUE;
            } else {
                dmcuVar = new dmcu(this, fcxyVar);
            }
        }
        Object obj = dmcuVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dmcuVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            dmck dmckVar = (dmck) this.g.c();
            if (dmckVar instanceof dmcg) {
                n();
            } else if (dmckVar instanceof dmci) {
                dmlz dmlzVarA = a();
                dmbu dmbuVar = m;
                dmcuVar.c = 1;
                if (dmlzVarA.h(dmbuVar, dmcuVar) == fcylVar) {
                    return fcylVar;
                }
            } else {
                ((ekrd) a.j().h("com/google/android/libraries/compose/cameragallery/popupcamera/PopupCameraController", "submit", 159, "PopupCameraController.kt")).q("Attempted to send popup camera gif in invalid state.");
                l(0);
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(obj);
        n();
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g() {
        h();
        m();
        this.g.f(dmcf.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h() {
        dpzv dpzvVar = this.h;
        dpzvVar.c();
        dpzvVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(lvj lvjVar) {
        a().p(lvjVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(long j, int i) {
        Context context = this.n;
        if (((AudioManager) context.getSystemService(AudioManager.class)).getRingerMode() != 0 || ((AccessibilityManager) context.getSystemService(AccessibilityManager.class)).isEnabled()) {
            ((Vibrator) context.getSystemService(Vibrator.class)).vibrate(VibrationEffect.createOneShot(j, i));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l(int i) {
        m();
        h();
        xfy xfyVar = this.l;
        if (xfyVar != null && i != 0) {
            ellg ellgVar = (ellg) ellh.a.createBuilder();
            ellgVar.getClass();
            elgr.g(ellf.SELFIE_GIF_EVENT, ellgVar);
            eoam eoamVar = (eoam) eoaq.a.createBuilder();
            eoamVar.getClass();
            eoan eoanVar = (eoan) eoap.a.createBuilder();
            eoanVar.getClass();
            int i2 = i - 1;
            int i3 = i2 != 0 ? i2 != 1 ? 4 : 3 : 2;
            eoanVar.copyOnWrite();
            eoap eoapVar = (eoap) eoanVar.instance;
            eoapVar.c = i3 - 1;
            eoapVar.b |= 1;
            evsn evsnVarBuild = eoanVar.build();
            evsnVarBuild.getClass();
            eoamVar.copyOnWrite();
            eoaq eoaqVar = (eoaq) eoamVar.instance;
            eoaqVar.c = (eoap) evsnVarBuild;
            eoaqVar.b = 1;
            evsn evsnVarBuild2 = eoamVar.build();
            evsnVarBuild2.getClass();
            ellgVar.copyOnWrite();
            ellh ellhVar = (ellh) ellgVar.instance;
            ellhVar.cd = (eoaq) evsnVarBuild2;
            ellhVar.h |= 16384;
            evsf builder = elgr.a(ellgVar).toBuilder();
            builder.getClass();
            ((aimb) xfyVar.b.b()).a().j((ellg) builder, aioj.LOG_SPEC_SELFIE_GIF_EVENTS);
        }
        fdil.d(this.b, null, null, new dmcr(this, null), 3);
    }
}
