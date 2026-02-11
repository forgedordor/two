package defpackage;

import j$.time.Duration;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cnyh {
    public final fcsu a;
    private final cogw b;
    private final fdjx c;
    private final fctc d;
    private final fduj e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cnyh(fcsu fcsuVar, cogw cogwVar, fdjx fdjxVar) {
        fcsuVar.getClass();
        cogwVar.getClass();
        fdjxVar.getClass();
        this.a = fcsuVar;
        this.b = cogwVar;
        this.c = fdjxVar;
        this.d = fctd.a(new fdae() { // from class: cnya
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                cmgk cmgkVar = (cmgk) this.a.a.b();
                cmgg cmggVarC = cmgh.c();
                cmggVarC.d(cmfn.FORWARD_SYNC_WORK_ORGANIZER);
                cmggVarC.f(cnza.a);
                return cmgkVar.a(cmggVarC.a());
            }
        });
        this.e = fdtg.a(a().e(), fdjxVar, fdur.b, 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cmfo a() {
        return (cmfo) this.d.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cnza b(cnza cnzaVar, boolean z, AtomicBoolean atomicBoolean) {
        cnze cnzeVarA = cnzd.a((cnyl) cnzaVar.toBuilder());
        cnyl cnylVar = cnzeVarA.a;
        atomicBoolean.set(((cnza) cnylVar.instance).f != z);
        cnylVar.copyOnWrite();
        ((cnza) cnylVar.instance).f = z;
        if (z) {
            evvp evvpVarC = evxc.c(this.b.f().toEpochMilli());
            evvpVarC.getClass();
            cnylVar.copyOnWrite();
            cnza cnzaVar2 = (cnza) cnylVar.instance;
            cnzaVar2.g = evvpVarC;
            cnzaVar2.b |= 4;
        }
        return cnzeVarA.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        cnyb cnybVar;
        if (fcxyVar instanceof cnyb) {
            cnybVar = (cnyb) fcxyVar;
            int i = cnybVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cnybVar.c = i - Integer.MIN_VALUE;
            } else {
                cnybVar = new cnyb(this, fcxyVar);
            }
        }
        Object objA = cnybVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cnybVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fduj fdujVar = this.e;
            cnybVar.c = 1;
            objA = fdtc.a(fdujVar, cnybVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return Boolean.valueOf(((cnza) objA).f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0053, code lost:
    
        if (r6 != r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        cnyc cnycVar;
        if (fcxyVar instanceof cnyc) {
            cnycVar = (cnyc) fcxyVar;
            int i = cnycVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cnycVar.c = i - Integer.MIN_VALUE;
            } else {
                cnycVar = new cnyc(this, fcxyVar);
            }
        }
        Object objC = cnycVar.a;
        Object obj = fcyl.a;
        int i2 = cnycVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            cnycVar.c = 1;
            objC = c(cnycVar);
            if (objC != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            evvp evvpVar = ((cnza) objC).g;
            if (evvpVar == null) {
                evvpVar = evvp.a;
            }
            evvpVar.getClass();
            return Duration.between(evxd.d(evvpVar), this.b.f());
        }
        fctl.b(objC);
        if (!((Boolean) objC).booleanValue()) {
            return null;
        }
        fduj fdujVar = this.e;
        cnycVar.c = 2;
        objC = fdtc.a(fdujVar, cnycVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(final boolean z, fcxy fcxyVar) throws Throwable {
        cnyg cnygVar;
        final fdci fdciVar;
        Object objD;
        fdci fdciVar2;
        if (fcxyVar instanceof cnyg) {
            cnygVar = (cnyg) fcxyVar;
            int i = cnygVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cnygVar.d = i - Integer.MIN_VALUE;
            } else {
                cnygVar = new cnyg(this, fcxyVar);
            }
        }
        Object obj = cnygVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cnygVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            fdciVar = new fdci();
            fdciVar.a = new AtomicBoolean(false);
            cmfo cmfoVarA = a();
            fdap fdapVar = new fdap() { // from class: cnxy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    cnza cnzaVar = (cnza) obj2;
                    cnzaVar.getClass();
                    return this.a.b(cnzaVar, z, (AtomicBoolean) fdciVar.a);
                }
            };
            cnygVar.e = fdciVar;
            cnygVar.a = z;
            cnygVar.d = 1;
            objD = cmfoVarA.d(fdapVar, cnygVar);
            if (objD != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdciVar2 = cnygVar.e;
            fctl.b(obj);
            return Boolean.valueOf(((AtomicBoolean) fdciVar2.a).get());
        }
        z = cnygVar.a;
        fdci fdciVar3 = cnygVar.e;
        fctl.b(obj);
        objD = obj;
        fdciVar = fdciVar3;
        cnyf cnyfVar = new cnyf(this.e, z);
        cnygVar.e = fdciVar;
        cnygVar.d = 2;
        if (fdtc.a(cnyfVar, cnygVar) != fcylVar) {
            fdciVar2 = fdciVar;
            return Boolean.valueOf(((AtomicBoolean) fdciVar2.a).get());
        }
        return fcylVar;
    }
}
