package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class coaf {
    final /* synthetic */ coaw a;
    private final fctc b;
    private final feav c = new feaz();
    private cnza d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public coaf(final fcsu fcsuVar, coaw coawVar) {
        this.a = coawVar;
        this.b = fctd.a(new fdae() { // from class: cnzz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                cmgk cmgkVar = (cmgk) fcsuVar.b();
                cmgg cmggVarC = cmgh.c();
                cmggVarC.d(cmfn.FORWARD_SYNC_WORK_ORGANIZER);
                cmggVarC.f(cnza.a);
                return cmgkVar.a(cmggVarC.a());
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cmfo a() {
        return (cmfo) this.b.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) {
        coaa coaaVar;
        feav feavVar;
        coaw coawVar;
        feav feavVar2;
        Throwable th;
        cnza cnzaVar;
        if (fcxyVar instanceof coaa) {
            coaaVar = (coaa) fcxyVar;
            int i = coaaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                coaaVar.c = i - Integer.MIN_VALUE;
            } else {
                coaaVar = new coaa(this, fcxyVar);
            }
        }
        Object obj = coaaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = coaaVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                feavVar = this.c;
                coawVar = this.a;
                coaaVar.e = (feaz) feavVar;
                coaaVar.d = coawVar;
                coaaVar.c = 1;
                if (feavVar.b(coaaVar) != fcylVar) {
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                feavVar2 = coaaVar.e;
                try {
                    fctl.b(obj);
                    cnzaVar = (cnza) obj;
                    this.d = cnzaVar;
                    obj.getClass();
                    feavVar = feavVar2;
                    feavVar.d();
                    return cnzaVar;
                } catch (Throwable th2) {
                    th = th2;
                    feavVar2.d();
                    throw th;
                }
            }
            coawVar = coaaVar.d;
            feaz feazVar = coaaVar.e;
            fctl.b(obj);
            feavVar = feazVar;
            cnzaVar = this.d;
            if (cnzaVar == null) {
                fcyh fcyhVarA = eicg.a(coawVar.c);
                coab coabVar = new coab(null, this);
                coaaVar.e = (feaz) feavVar;
                coaaVar.d = null;
                coaaVar.c = 2;
                Object objA = fdin.a(fcyhVarA, coabVar, coaaVar);
                if (objA != fcylVar) {
                    feavVar2 = feavVar;
                    obj = objA;
                    cnzaVar = (cnza) obj;
                    this.d = cnzaVar;
                    obj.getClass();
                    feavVar = feavVar2;
                }
                return fcylVar;
            }
            feavVar.d();
            return cnzaVar;
        } catch (Throwable th3) {
            feavVar2 = feavVar;
            th = th3;
            feavVar2.d();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fdap fdapVar, fcxy fcxyVar) {
        coac coacVar;
        feav feavVar;
        fdap fdapVar2;
        coaw coawVar;
        Throwable th;
        feav feavVar2;
        if (fcxyVar instanceof coac) {
            coacVar = (coac) fcxyVar;
            int i = coacVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                coacVar.d = i - Integer.MIN_VALUE;
            } else {
                coacVar = new coac(this, fcxyVar);
            }
        }
        Object obj = coacVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = coacVar.d;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                feavVar = this.c;
                coaw coawVar2 = this.a;
                coacVar.a = fdapVar;
                coacVar.f = (feaz) feavVar;
                coacVar.e = coawVar2;
                coacVar.d = 1;
                if (feavVar.b(coacVar) != fcylVar) {
                    fdapVar2 = fdapVar;
                    coawVar = coawVar2;
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                feavVar2 = (feav) coacVar.a;
                try {
                    fctl.b(obj);
                    cnza cnzaVar = (cnza) obj;
                    this.d = cnzaVar;
                    feavVar2.d();
                    cnzaVar.getClass();
                    return cnzaVar;
                } catch (Throwable th2) {
                    th = th2;
                    feavVar2.d();
                    throw th;
                }
            }
            coawVar = coacVar.e;
            feaz feazVar = coacVar.f;
            fdapVar2 = (fdap) coacVar.a;
            fctl.b(obj);
            feavVar = feazVar;
            fcyh fcyhVarA = eicg.a(coawVar.c);
            coae coaeVar = new coae(null, this, fdapVar2);
            coacVar.a = feavVar;
            coacVar.f = null;
            coacVar.e = null;
            coacVar.d = 2;
            Object objA = fdin.a(fcyhVarA, coaeVar, coacVar);
            if (objA != fcylVar) {
                feav feavVar3 = feavVar;
                obj = objA;
                feavVar2 = feavVar3;
                cnza cnzaVar2 = (cnza) obj;
                this.d = cnzaVar2;
                feavVar2.d();
                cnzaVar2.getClass();
                return cnzaVar2;
            }
            return fcylVar;
        } catch (Throwable th3) {
            feav feavVar4 = feavVar;
            th = th3;
            feavVar2 = feavVar4;
            feavVar2.d();
            throw th;
        }
    }
}
