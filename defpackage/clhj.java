package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class clhj implements clhd {
    public final fcsu a;
    private final clhc b;
    private final fdjx c;
    private final fctc d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public clhj(fcsu fcsuVar, clhc clhcVar, fdjx fdjxVar) {
        fcsuVar.getClass();
        clhcVar.getClass();
        fdjxVar.getClass();
        this.a = fcsuVar;
        this.b = clhcVar;
        this.c = fdjxVar;
        this.d = fctd.a(new fdae() { // from class: clhe
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                ecem.b();
                cmgk cmgkVar = (cmgk) this.a.a.b();
                cmgg cmggVarC = cmgh.c();
                cmggVarC.d(cmfn.SATELLITE_SETTINGS);
                clhk clhkVar = (clhk) clhl.a.createBuilder();
                clhkVar.getClass();
                evsn evsnVarBuild = clhkVar.build();
                evsnVarBuild.getClass();
                cmggVarC.f((clhl) evsnVarBuild);
                return cmgkVar.a(cmggVarC.a());
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final cmfo d() {
        return (cmfo) this.d.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.clhd
    public final eiju a() {
        return auvw.c(this.c, fcyi.a, fdjz.a, new clhi(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0064, code lost:
    
        if (r7 == r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.clhd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        clhg clhgVar;
        int i;
        if (fcxyVar instanceof clhg) {
            clhgVar = (clhg) fcxyVar;
            int i2 = clhgVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                clhgVar.c = i2 - Integer.MIN_VALUE;
            } else {
                clhgVar = new clhg(this, fcxyVar);
            }
        }
        Object objC = clhgVar.a;
        Object obj = fcyl.a;
        int i3 = clhgVar.c;
        if (i3 == 0) {
            fctl.b(objC);
            cmfo cmfoVarD = d();
            clhgVar.c = 1;
            objC = cmfoVarD.c(clhgVar);
            if (objC != obj) {
            }
            return obj;
        }
        if (i3 == 1) {
            fctl.b(objC);
        } else {
            if (i3 != 2) {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
                i = ((clhl) objC).c;
                return new Integer(i);
            }
            fctl.b(objC);
            cmfo cmfoVarD2 = d();
            clhgVar.c = 3;
            objC = cmfoVarD2.c(clhgVar);
        }
        i = ((clhl) objC).c;
        if (i <= 0) {
            clhgVar.c = 2;
            if (c(clhgVar) != obj) {
                cmfo cmfoVarD22 = d();
                clhgVar.c = 3;
                objC = cmfoVarD22.c(clhgVar);
            }
            return obj;
        }
        return new Integer(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0056, code lost:
    
        if (r2.d(r4, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        clhh clhhVar;
        if (fcxyVar instanceof clhh) {
            clhhVar = (clhh) fcxyVar;
            int i = clhhVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                clhhVar.c = i - Integer.MIN_VALUE;
            } else {
                clhhVar = new clhh(this, fcxyVar);
            }
        }
        Object objA = clhhVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = clhhVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            clhc clhcVar = this.b;
            clhhVar.c = 1;
            objA = clhcVar.a(clhhVar);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            return fctx.a;
        }
        fctl.b(objA);
        final int i3 = ((clna) objA).d;
        cmfo cmfoVarD = d();
        fdap fdapVar = new fdap() { // from class: clhf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                clhk clhkVar = (clhk) ((clhl) obj).toBuilder();
                clhkVar.copyOnWrite();
                clhl clhlVar = (clhl) clhkVar.instance;
                clhlVar.b |= 1;
                clhlVar.c = i3;
                return (clhl) clhkVar.build();
            }
        };
        clhhVar.c = 2;
    }
}
