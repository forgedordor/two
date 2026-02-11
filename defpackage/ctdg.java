package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctdg implements ctcm {
    public final cmfo a;
    public final fcsu b;
    public final fcsu c;
    private final fcyh d;
    private final fdjx e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctdg(cmfo cmfoVar, fcyh fcyhVar, fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2) {
        fcyhVar.getClass();
        fdjxVar.getClass();
        fcsuVar2.getClass();
        this.a = cmfoVar;
        this.d = fcyhVar;
        this.e = fdjxVar;
        this.b = fcsuVar;
        this.c = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ctcm
    public final Object a(fcxy fcxyVar) {
        return fdin.a(eicg.a(this.d), new ctco(null, this), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.ctcm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        ctcq ctcqVar;
        if (fcxyVar instanceof ctcq) {
            ctcqVar = (ctcq) fcxyVar;
            int i = ctcqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctcqVar.c = i - Integer.MIN_VALUE;
            } else {
                ctcqVar = new ctcq(this, fcxyVar);
            }
        }
        Object objA = ctcqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ctcqVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.d);
            ctcp ctcpVar = new ctcp(null, this);
            ctcqVar.c = 1;
            objA = fdin.a(fcyhVarA, ctcpVar, ctcqVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ctcm
    public final Object c(fcxy fcxyVar) {
        return fdin.a(eicg.a(this.d), new ctcr(null, this), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ctcm
    public final Object d(fcxy fcxyVar) {
        return fdin.a(eicg.a(this.d), new ctcs(null, this), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ctcm
    public final Object e(fcxy fcxyVar) {
        return fdin.a(eicg.a(this.d), new ctct(null, this), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ctcm
    public final Object f(fcxy fcxyVar) {
        return fdin.a(eicg.a(this.d), new ctcu(null, this), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.ctcm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(fcxy fcxyVar) throws Throwable {
        ctcw ctcwVar;
        if (fcxyVar instanceof ctcw) {
            ctcwVar = (ctcw) fcxyVar;
            int i = ctcwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctcwVar.c = i - Integer.MIN_VALUE;
            } else {
                ctcwVar = new ctcw(this, fcxyVar);
            }
        }
        Object objA = ctcwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ctcwVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.d);
            ctcv ctcvVar = new ctcv(null, this);
            ctcwVar.c = 1;
            objA = fdin.a(fcyhVarA, ctcvVar, ctcwVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ctcm
    public final Object h(Instant instant, fcxy fcxyVar) {
        Object objA = fdin.a(eicg.a(this.d), new ctdc(null, this, instant), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ctcm
    public final Object i(ekhx ekhxVar, Instant instant, fcxy fcxyVar) {
        Object objA = fdin.a(eicg.a(this.d), new ctde(null, this, instant, ekhxVar), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ctcm
    public final void j(efwo efwoVar, String str, ctch ctchVar, ctcj ctcjVar) {
        ctchVar.getClass();
        auvw.k(this.e, null, null, new ctcz(this, str, ctchVar, ctcjVar, efwoVar, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ctcm
    public final void k() {
        auvw.k(this.e, null, null, new ctdb(this, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egbw
    public final ListenableFuture l(egbv egbvVar) {
        return auvw.c(this.e, fcyi.a, fdjz.a, new ctcx(this, egbvVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object m(fcxy fcxyVar) {
        Object objD = this.a.d(new fdap() { // from class: ctcn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                ctcl ctclVar = (ctcl) obj;
                ctclVar.getClass();
                ctck ctckVar = (ctck) ctclVar.toBuilder();
                ctckVar.copyOnWrite();
                ctcl ctclVar2 = (ctcl) ctckVar.instance;
                ctclVar2.b &= -2;
                ctclVar2.c = 0;
                evsn evsnVarBuild = ctckVar.build();
                evsnVarBuild.getClass();
                return (ctcl) evsnVarBuild;
            }
        }, fcxyVar);
        return objD == fcyl.a ? objD : fctx.a;
    }
}
