package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chkr implements chkk {
    public final cogw a;
    private final ecjh b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chkr(ecjh ecjhVar, cogw cogwVar) {
        ecjhVar.getClass();
        cogwVar.getClass();
        this.b = ecjhVar;
        this.a = cogwVar;
        new feaz();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.chkk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        chkn chknVar;
        if (fcxyVar instanceof chkn) {
            chknVar = (chkn) fcxyVar;
            int i = chknVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chknVar.c = i - Integer.MIN_VALUE;
            } else {
                chknVar = new chkn(this, fcxyVar);
            }
        }
        Object objE = chknVar.a;
        Object obj = fcyl.a;
        int i2 = chknVar.c;
        if (i2 == 0) {
            fctl.b(objE);
            chknVar.c = 1;
            objE = e(chknVar);
            if (objE == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objE);
        }
        return Boolean.valueOf(!((Boolean) objE).booleanValue());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.chkk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        chko chkoVar;
        if (fcxyVar instanceof chko) {
            chkoVar = (chko) fcxyVar;
            int i = chkoVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chkoVar.c = i - Integer.MIN_VALUE;
            } else {
                chkoVar = new chko(this, fcxyVar);
            }
        }
        Object objF = chkoVar.a;
        Object obj = fcyl.a;
        int i2 = chkoVar.c;
        if (i2 == 0) {
            fctl.b(objF);
            chkoVar.c = 1;
            objF = f(chkoVar);
            if (objF == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objF);
        }
        return Boolean.valueOf(!((Boolean) objF).booleanValue());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chkk
    public final Object c(fcxy fcxyVar) {
        Object objB = crrj.b(this.b, new fdap() { // from class: chkm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                chks chksVar = (chks) obj;
                long epochMilli = this.a.a.f().toEpochMilli();
                chksVar.copyOnWrite();
                chkt chktVar = (chkt) chksVar.instance;
                chkt chktVar2 = chkt.a;
                chktVar.b |= 1;
                chktVar.c = epochMilli;
                return fctx.a;
            }
        }, fcxyVar);
        return objB == fcyl.a ? objB : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chkk
    public final Object d(fcxy fcxyVar) {
        Object objB = crrj.b(this.b, new fdap() { // from class: chkl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                chks chksVar = (chks) obj;
                long epochMilli = this.a.a.f().toEpochMilli();
                chksVar.copyOnWrite();
                chkt chktVar = (chkt) chksVar.instance;
                chkt chktVar2 = chkt.a;
                chktVar.b |= 2;
                chktVar.d = epochMilli;
                return fctx.a;
            }
        }, fcxyVar);
        return objB == fcyl.a ? objB : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        chkp chkpVar;
        if (fcxyVar instanceof chkp) {
            chkpVar = (chkp) fcxyVar;
            int i = chkpVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chkpVar.c = i - Integer.MIN_VALUE;
            } else {
                chkpVar = new chkp(this, fcxyVar);
            }
        }
        Object objC = chkpVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chkpVar.c;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureA = this.b.a();
            listenableFutureA.getClass();
            chkpVar.c = 1;
            objC = fdxs.c(listenableFutureA, chkpVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        long j = ((chkt) objC).c;
        long epochMilli = this.a.f().toEpochMilli();
        if (j != chkt.a.c && epochMilli - j < 86400000) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fcxy fcxyVar) throws Throwable {
        chkq chkqVar;
        if (fcxyVar instanceof chkq) {
            chkqVar = (chkq) fcxyVar;
            int i = chkqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chkqVar.c = i - Integer.MIN_VALUE;
            } else {
                chkqVar = new chkq(this, fcxyVar);
            }
        }
        Object objC = chkqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chkqVar.c;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureA = this.b.a();
            listenableFutureA.getClass();
            chkqVar.c = 1;
            objC = fdxs.c(listenableFutureA, chkqVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        long j = ((chkt) objC).d;
        long epochMilli = this.a.f().toEpochMilli();
        if (j != chkt.a.d && epochMilli - j < 604800000) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
