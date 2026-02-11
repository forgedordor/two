package defpackage;

import android.content.Context;
import android.opengl.EGL14;
import android.util.Size;
import com.google.android.apps.messaging.R;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import com.google.mediapipe.framework.Compat;
import com.google.research.xeno.effect.Callbacks$StatusCallback;
import com.google.research.xeno.effect.Effect;
import j$.util.Optional;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dmrt {
    public static final ekrg a = ekrg.c("com/google/android/libraries/compose/cameragallery/ui/camera/inapp/effects/CameraEffectsManager");
    public static final bvc b = new bvc(bva.a, new bvd(new Size(1920, 1440), 4));
    public static final bxs c;
    public final dmra d;
    public final dmrm e;
    public final fduf f;
    public final fduf g;
    public final fduf h;
    public final dmrk i;
    public final dqiz j;
    public exls k;
    public boolean l;
    public final fdap m;
    public final fdvc n;
    private final Executor o;
    private final fdjx p;
    private final Context q;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        bxo bxoVar = bxo.c;
        int i = bxc.d;
        bwn bwnVar = new bwn(bxoVar, 4);
        lcg.j(bxoVar, "quality cannot be null");
        boolean zE = bxo.e(bxoVar);
        Objects.toString(bxoVar);
        lcg.b(zE, "Invalid quality: ".concat(String.valueOf(bxoVar)));
        c = new bxs(Collections.singletonList(bxoVar), bwnVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dmrt(Optional optional, dmra dmraVar, Executor executor, fdjx fdjxVar, Context context, dmrm dmrmVar) {
        dmraVar.getClass();
        executor.getClass();
        fdjxVar.getClass();
        context.getClass();
        this.d = dmraVar;
        this.o = executor;
        this.p = fdjxVar;
        this.q = context;
        this.e = dmrmVar;
        fduf fdufVarA = fdvf.a(null);
        this.f = fdufVarA;
        fduf fdufVarA2 = fdvf.a(false);
        this.g = fdufVarA2;
        fduf fdufVarA3 = fdvf.a(new LinkedHashSet());
        this.h = fdufVarA3;
        String string = context.getString(R.string.no_effect_display_name);
        string.getClass();
        this.i = new dmrk("no_effect", string, new dmry(R.drawable.gs_block_vd_theme_24, null));
        this.j = (dqiz) fdct.b(optional);
        this.m = new elge(new dmrr(this, null));
        this.n = fdtg.b(fdud.a(fdufVarA, fdufVarA3, fdufVarA2, new dmrq(this, null)), fdjxVar, fdur.b, new dmrw(null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v7, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00f1, code lost:
    
        if (r10.e(r4, r0, r6) != r7) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(dmrk dmrkVar, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        dmrs dmrsVar;
        final fdap fdapVar2;
        final dmrk dmrkVar2;
        Executor executor;
        int i;
        dmrt dmrtVar;
        dmrk dmrkVar3;
        fdap fdapVar3 = fdapVar;
        if (fcxyVar instanceof dmrs) {
            dmrsVar = (dmrs) fcxyVar;
            int i2 = dmrsVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dmrsVar.e = i2 - Integer.MIN_VALUE;
            } else {
                dmrsVar = new dmrs(this, fcxyVar);
            }
        }
        dmrs dmrsVar2 = dmrsVar;
        Object objA = dmrsVar2.c;
        fcyl fcylVar = fcyl.a;
        int i3 = dmrsVar2.e;
        if (i3 == 0) {
            fctl.b(objA);
            dqiz dqizVar = this.j;
            if (dqizVar == null) {
                ((ekrd) a.h().h("com/google/android/libraries/compose/cameragallery/ui/camera/inapp/effects/CameraEffectsManager", "setEffect", 123, "CameraEffectsManager.kt")).q("XenoManager not provided, ignoring setEffect.");
                return fctx.a;
            }
            this.f.f(dmrkVar);
            if (dmrkVar.a(this.i)) {
                b(null, "no_effect", fdapVar3, null);
                return fctx.a;
            }
            if (this.k == null) {
                executor = this.o;
                dmrsVar2.f = dmrkVar;
                dmrsVar2.h = (dmmu) fdapVar3;
                dmrsVar2.g = this;
                dmrsVar2.a = executor;
                i = 7;
                dmrsVar2.b = 7;
                dmrsVar2.e = 1;
                objA = dqjc.a(dqizVar, 1, new fdap() { // from class: dqja
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        EGLSurface eGLSurfaceF;
                        euxq euxqVar = (euxq) obj;
                        euxqVar.getClass();
                        exka exkaVarE = exkb.e();
                        if (euxqVar.d == 0) {
                            EGLContext eGLContextEglGetCurrentContext = euxqVar.a.eglGetCurrentContext();
                            EGLDisplay eGLDisplayEglGetCurrentDisplay = euxqVar.a.eglGetCurrentDisplay();
                            EGLSurface eGLSurfaceEglGetCurrentSurface = euxqVar.a.eglGetCurrentSurface(12377);
                            EGLSurface eGLSurfaceEglGetCurrentSurface2 = euxqVar.a.eglGetCurrentSurface(12378);
                            if (eGLContextEglGetCurrentContext != euxqVar.c) {
                                eGLSurfaceF = euxqVar.f();
                                euxqVar.b(eGLSurfaceF, eGLSurfaceF);
                            } else {
                                eGLSurfaceF = null;
                            }
                            euxqVar.d = Compat.getCurrentNativeEGLContext();
                            EGL14.eglGetCurrentContext();
                            if (eGLContextEglGetCurrentContext != euxqVar.c) {
                                euxqVar.a.eglMakeCurrent(eGLDisplayEglGetCurrentDisplay, eGLSurfaceEglGetCurrentSurface, eGLSurfaceEglGetCurrentSurface2, eGLContextEglGetCurrentContext);
                                euxqVar.e(eGLSurfaceF);
                            }
                        }
                        exkaVarE.b(euxqVar.d);
                        return exkaVarE.a();
                    }
                }, dmrsVar2);
                if (objA != fcylVar) {
                    dmrtVar = this;
                    dmrkVar3 = dmrkVar;
                }
                return fcylVar;
            }
            fdapVar2 = fdapVar3;
            dmrkVar2 = dmrkVar;
            dzub dzubVarD = this.e.c.a.d();
            dzubVarD.getClass();
            final String str = dmrkVar2.a;
            final dmrv dmrvVar = new dmrv(dzubVarD, str);
            ((Set) this.h.c()).add(str);
            dqiz dqizVar2 = this.j;
            fdap fdapVar4 = new fdap() { // from class: dmro
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    dbgm dbgmVar = (dbgm) obj;
                    dbgmVar.getClass();
                    dmrt dmrtVar2 = this.a;
                    Set set = (Set) dmrtVar2.h.c();
                    dmrk dmrkVar4 = dmrkVar2;
                    set.remove(dmrkVar4.a);
                    dbgk dbgkVar = ((dbgg) dbgmVar.e).a;
                    fdap fdapVar5 = fdapVar2;
                    dmrv dmrvVar2 = dmrvVar;
                    if (dbgkVar != dbgk.SUCCESS) {
                        dmrtVar2.e.c.a(dmrvVar2, dzua.ERROR);
                        dbgg dbggVar = (dbgg) dbgmVar.e;
                        fdapVar5.invoke(new dmrl("Effect loading state: " + dbggVar.a + ". " + dbggVar.b));
                        return fctx.a;
                    }
                    if (!dmrkVar4.a((dmrk) dmrtVar2.f.c())) {
                        dmrtVar2.e.c.a(dmrvVar2, dzua.CANCEL);
                        return fctx.a;
                    }
                    if (!dmrtVar2.l) {
                        dmra dmraVar = dmrtVar2.d;
                        dmraVar.l(dmrt.b);
                        dmraVar.n(dmrt.c);
                        dmrtVar2.l = true;
                    }
                    dmrtVar2.g.f(true);
                    dmra dmraVar2 = dmrtVar2.d;
                    exls exlsVar = dmrtVar2.k;
                    if (exlsVar == null) {
                        fdbq.c("xenoEffect");
                        exlsVar = null;
                    }
                    String str2 = str;
                    dmraVar2.h(fcwm.b(exlsVar));
                    dmrtVar2.b(dbgmVar.d, str2, fdapVar5, dmrvVar2);
                    return fctx.a;
                }
            };
            dmrsVar2.f = null;
            dmrsVar2.h = null;
            dmrsVar2.g = null;
            dmrsVar2.a = null;
            dmrsVar2.e = 2;
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objA);
                return fctx.a;
            }
            int i4 = dmrsVar2.b;
            Object obj = dmrsVar2.a;
            dmrt dmrtVar2 = dmrsVar2.g;
            dmmu dmmuVar = dmrsVar2.h;
            dmrk dmrkVar4 = dmrsVar2.f;
            fctl.b(objA);
            i = i4;
            dmrkVar3 = dmrkVar4;
            executor = obj;
            fdapVar3 = dmmuVar;
            dmrtVar = dmrtVar2;
        }
        dmrtVar.k = new exls(i, executor, (exlx) objA, new lbz() { // from class: dmrn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.lbz
            public final void accept(Object obj2) {
                ((ekrd) ((ekrd) dmrt.a.j()).g((Throwable) obj2).h("com/google/android/libraries/compose/cameragallery/ui/camera/inapp/effects/CameraEffectsManager", "setEffect$lambda$1", 142, "CameraEffectsManager.kt")).o();
                this.a.d.f();
            }
        });
        fdapVar2 = fdapVar3;
        dmrkVar2 = dmrkVar3;
        dzub dzubVarD2 = this.e.c.a.d();
        dzubVarD2.getClass();
        final String str2 = dmrkVar2.a;
        final dmrv dmrvVar2 = new dmrv(dzubVarD2, str2);
        ((Set) this.h.c()).add(str2);
        dqiz dqizVar22 = this.j;
        fdap fdapVar42 = new fdap() { // from class: dmro
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj2) {
                dbgm dbgmVar = (dbgm) obj2;
                dbgmVar.getClass();
                dmrt dmrtVar22 = this.a;
                Set set = (Set) dmrtVar22.h.c();
                dmrk dmrkVar42 = dmrkVar2;
                set.remove(dmrkVar42.a);
                dbgk dbgkVar = ((dbgg) dbgmVar.e).a;
                fdap fdapVar5 = fdapVar2;
                dmrv dmrvVar22 = dmrvVar2;
                if (dbgkVar != dbgk.SUCCESS) {
                    dmrtVar22.e.c.a(dmrvVar22, dzua.ERROR);
                    dbgg dbggVar = (dbgg) dbgmVar.e;
                    fdapVar5.invoke(new dmrl("Effect loading state: " + dbggVar.a + ". " + dbggVar.b));
                    return fctx.a;
                }
                if (!dmrkVar42.a((dmrk) dmrtVar22.f.c())) {
                    dmrtVar22.e.c.a(dmrvVar22, dzua.CANCEL);
                    return fctx.a;
                }
                if (!dmrtVar22.l) {
                    dmra dmraVar = dmrtVar22.d;
                    dmraVar.l(dmrt.b);
                    dmraVar.n(dmrt.c);
                    dmrtVar22.l = true;
                }
                dmrtVar22.g.f(true);
                dmra dmraVar2 = dmrtVar22.d;
                exls exlsVar = dmrtVar22.k;
                if (exlsVar == null) {
                    fdbq.c("xenoEffect");
                    exlsVar = null;
                }
                String str22 = str2;
                dmraVar2.h(fcwm.b(exlsVar));
                dmrtVar22.b(dbgmVar.d, str22, fdapVar5, dmrvVar22);
                return fctx.a;
            }
        };
        dmrsVar2.f = null;
        dmrsVar2.h = null;
        dmrsVar2.g = null;
        dmrsVar2.a = null;
        dmrsVar2.e = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(Effect effect, final String str, final fdap fdapVar, final dmrv dmrvVar) {
        exls exlsVar = this.k;
        if (exlsVar == null) {
            return;
        }
        exlsVar.d.d.b(effect, new Callbacks$StatusCallback() { // from class: dmrp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // com.google.research.xeno.effect.NativeCallbacks$StatusCallback
            public final void onCompletion(boolean z, String str2) {
                dmrt dmrtVar = this.a;
                dmrtVar.g.f(false);
                String str3 = str;
                dmrv dmrvVar2 = dmrvVar;
                if (z) {
                    ((ekrd) dmrt.a.h().h("com/google/android/libraries/compose/cameragallery/ui/camera/inapp/effects/CameraEffectsManager", "setProcessorEffect$lambda$4", BasePaymentResult.ERROR_REQUEST_FAILED, "CameraEffectsManager.kt")).t("Set camera effect: %s", str3);
                    if (dmrvVar2 != null) {
                        dmrtVar.e.c.a(dmrvVar2, dzua.SUCCESS);
                        return;
                    }
                    return;
                }
                ((ekrd) dmrt.a.j().h("com/google/android/libraries/compose/cameragallery/ui/camera/inapp/effects/CameraEffectsManager", "setProcessorEffect$lambda$4", 205, "CameraEffectsManager.kt")).D("Failed to set camera effect: %s, error: %s", str3, str2);
                if (dmrvVar2 != null) {
                    dmrtVar.e.c.a(dmrvVar2, dzua.ERROR);
                }
                if (fdbq.f(str2, "xeno::effect::EffectWasReconfiguredStatus()")) {
                    return;
                }
                fdapVar.invoke(new dmrl(str2));
            }
        });
    }
}
