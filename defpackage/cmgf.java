package defpackage;

import j$.util.Map;
import j$.util.Optional;
import j$.util.concurrent.ConcurrentHashMap;
import j$.util.function.Consumer$CC;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmgf implements cmfo {
    public static final /* synthetic */ int d = 0;
    private static final eksp e = eksp.c("Bugle");
    public final String a;
    public final AtomicBoolean b;
    public final ConcurrentHashMap c;
    private final cmfo f;
    private final cmfn g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cmgf(cmfo cmfoVar, cmgh cmghVar, cmgn cmgnVar) {
        this.f = cmfoVar;
        cmfm cmfmVar = (cmfm) cmghVar;
        this.g = cmfmVar.a;
        this.a = (String) cmfmVar.b.orElse("");
        this.b = cmgnVar.a;
        this.c = cmgnVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmfo
    public final evuh a(fdap fdapVar) {
        ConcurrentHashMap concurrentHashMap = this.c;
        String str = this.a;
        evuh evuhVarA = this.f.a(fdapVar);
        concurrentHashMap.put(str, evuhVarA);
        return evuhVarA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cmfo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        cmgc cmgcVar;
        if (fcxyVar instanceof cmgc) {
            cmgcVar = (cmgc) fcxyVar;
            int i = cmgcVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cmgcVar.c = i - Integer.MIN_VALUE;
            } else {
                cmgcVar = new cmgc(this, fcxyVar);
            }
        }
        Object obj = cmgcVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cmgcVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            cmfo cmfoVar = this.f;
            cmgcVar.c = 1;
            if (cmfoVar.b(cmgcVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        this.c.remove(this.a);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cmfo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        cmgd cmgdVar;
        if (fcxyVar instanceof cmgd) {
            cmgdVar = (cmgd) fcxyVar;
            int i = cmgdVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cmgdVar.c = i - Integer.MIN_VALUE;
            } else {
                cmgdVar = new cmgd(this, fcxyVar);
            }
        }
        Object objC = cmgdVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cmgdVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ConcurrentHashMap concurrentHashMap = this.c;
            String str = this.a;
            evuh evuhVar = (evuh) concurrentHashMap.get(str);
            if (evuhVar != null) {
                e.n().D("Reading from cache. key = %s, subkey = %s", this.g, cqcv.e(str));
                return evuhVar;
            }
            cmfo cmfoVar = this.f;
            cmgdVar.c = 1;
            objC = cmfoVar.c(cmgdVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        this.c.put(this.a, (evuh) objC);
        return objC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cmfo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fdap fdapVar, fcxy fcxyVar) throws Throwable {
        cmge cmgeVar;
        if (fcxyVar instanceof cmge) {
            cmgeVar = (cmge) fcxyVar;
            int i = cmgeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cmgeVar.c = i - Integer.MIN_VALUE;
            } else {
                cmgeVar = new cmge(this, fcxyVar);
            }
        }
        Object objD = cmgeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cmgeVar.c;
        if (i2 == 0) {
            fctl.b(objD);
            cmfo cmfoVar = this.f;
            cmgeVar.c = 1;
            objD = cmfoVar.d(fdapVar, cmgeVar);
            if (objD == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
        }
        this.c.put(this.a, (evuh) objD);
        return objD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmfo
    public final fdpl e() {
        return this.f.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmip
    public final eiju f() {
        eiju eijuVarF = this.f.f();
        final fdap fdapVar = new fdap() { // from class: cmfp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                cmgf cmgfVar = this.a;
                Void r3 = (Void) obj;
                cmgfVar.c.remove(cmgfVar.a);
                return r3;
            }
        };
        return eijuVarF.h(new ejvr() { // from class: cmft
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                int i = cmgf.d;
                return fdapVar.invoke(obj);
            }
        }, eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmip
    public final eiju g() {
        if (!this.b.get()) {
            eiju eijuVarG = this.f.g();
            final fdap fdapVar = new fdap() { // from class: cmfr
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    cmgf cmgfVar = this.a;
                    ekgp ekgpVar = (ekgp) obj;
                    cmgfVar.c.putAll(ekgpVar);
                    cmgfVar.b.set(true);
                    return ekgpVar;
                }
            };
            return eijuVarG.h(new ejvr() { // from class: cmfs
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    int i = cmgf.d;
                    return fdapVar.invoke(obj);
                }
            }, eoqg.a);
        }
        e.n().D("Reading all data from cache. key = %s, subkey = %s", this.g, cqcv.e(this.a));
        eiju eijuVarE = eijx.e(ekfv.e(this.c));
        eijuVarE.getClass();
        return eijuVarE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmip
    public final eiju h() {
        ConcurrentHashMap concurrentHashMap = this.c;
        String str = this.a;
        evuh evuhVar = (evuh) concurrentHashMap.get(str);
        if (evuhVar == null) {
            eiju eijuVarH = this.f.h();
            final fdap fdapVar = new fdap() { // from class: cmfu
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    cmgf cmgfVar = this.a;
                    evuh evuhVar2 = (evuh) obj;
                    cmgfVar.c.put(cmgfVar.a, evuhVar2);
                    return evuhVar2;
                }
            };
            return eijuVarH.h(new ejvr() { // from class: cmfv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    int i = cmgf.d;
                    return fdapVar.invoke(obj);
                }
            }, eoqg.a);
        }
        e.n().D("Reading from cache. key = %s, subkey = %s", this.g, cqcv.e(str));
        eiju eijuVarE = eijx.e(evuhVar);
        eijuVarE.getClass();
        return eijuVarE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmip
    public final eiju i(final String str) {
        eiju eijuVarI = this.f.i(str);
        final fdap fdapVar = new fdap() { // from class: cmgb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                Optional optional = (Optional) obj;
                final cmgf cmgfVar = this.a;
                final fdap fdapVar2 = new fdap() { // from class: cmfy
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        cmgf cmgfVar2 = cmgfVar;
                        cmgfVar2.c.put(cmgfVar2.a, (evuh) obj2);
                        return fctx.a;
                    }
                };
                optional.ifPresentOrElse(new Consumer() { // from class: cmfz
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj2) {
                        int i = cmgf.d;
                        fdapVar2.invoke(obj2);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                }, new Runnable() { // from class: cmga
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        cmgf cmgfVar2 = cmgfVar;
                        cmgfVar2.c.remove(cmgfVar2.a);
                    }
                });
                Object objOrElse = optional.orElse(null);
                ConcurrentHashMap concurrentHashMap = cmgfVar.c;
                fdcm.g(concurrentHashMap);
                Map.EL.remove(concurrentHashMap, str, objOrElse);
                return optional;
            }
        };
        return eijuVarI.h(new ejvr() { // from class: cmfq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                int i = cmgf.d;
                return fdapVar.invoke(obj);
            }
        }, eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmip
    public final eiju j(ejvr ejvrVar) {
        eiju eijuVarJ = this.f.j(ejvrVar);
        final fdap fdapVar = new fdap() { // from class: cmfw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                cmgf cmgfVar = this.a;
                evuh evuhVar = (evuh) obj;
                cmgfVar.c.put(cmgfVar.a, evuhVar);
                return evuhVar;
            }
        };
        return eijuVarJ.h(new ejvr() { // from class: cmfx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                int i = cmgf.d;
                return fdapVar.invoke(obj);
            }
        }, eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmip
    public final ekgp k() {
        AtomicBoolean atomicBoolean = this.b;
        if (atomicBoolean.get()) {
            e.n().D("Reading all data from cache. key = %s, subkey = %s", this.g, cqcv.e(this.a));
            return ekfv.e(this.c);
        }
        cmfo cmfoVar = this.f;
        ConcurrentHashMap concurrentHashMap = this.c;
        ekgp ekgpVarK = cmfoVar.k();
        concurrentHashMap.putAll(ekgpVarK);
        atomicBoolean.set(true);
        return ekgpVarK;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmip
    public final evuh l() {
        ConcurrentHashMap concurrentHashMap = this.c;
        String str = this.a;
        evuh evuhVar = (evuh) concurrentHashMap.get(str);
        if (evuhVar != null) {
            e.n().D("Reading from cache. key = %s, subkey = %s", this.g, cqcv.e(str));
            return evuhVar;
        }
        evuh evuhVarL = this.f.l();
        concurrentHashMap.put(str, evuhVarL);
        return evuhVarL;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmip
    public final evuh m(ejvr ejvrVar) {
        ConcurrentHashMap concurrentHashMap = this.c;
        String str = this.a;
        evuh evuhVarM = this.f.m(ejvrVar);
        concurrentHashMap.put(str, evuhVarM);
        return evuhVarM;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmip
    public final void n() {
        this.f.n();
        this.c.remove(this.a);
    }
}
