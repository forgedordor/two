package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final /* synthetic */ class phx {
    public static final /* synthetic */ int a = 0;
    private static final ThreadLocal b = new ThreadLocal();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Object a(pex pexVar, boolean z, fcxy fcxyVar) {
        if (!pexVar.r()) {
            return ((fdxz) pexVar.k()).a;
        }
        if (((pfp) fcxyVar.u().get(pfp.a)) == null) {
            return z ? pexVar.j() : pexVar.i();
        }
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Object b(pex pexVar, boolean z, boolean z2, fdap fdapVar) {
        pexVar.l();
        pexVar.m();
        fcyh fcyhVar = (fcyh) b.get();
        if (fcyhVar == null) {
            fcyhVar = fcyi.a;
        }
        return pgy.a(new phs(fcyhVar, pexVar, z2, z, fdapVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v5, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v3, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(pex pexVar, boolean z, boolean z2, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        phu phuVar;
        boolean z3;
        fdap fdapVar2;
        if (fcxyVar instanceof phu) {
            phuVar = (phu) fcxyVar;
            int i = phuVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                phuVar.f = i - Integer.MIN_VALUE;
            } else {
                phuVar = new phu(fcxyVar);
            }
        }
        phu phuVar2 = phuVar;
        Object obj = phuVar2.e;
        fcyl fcylVar = fcyl.a;
        int i2 = phuVar2.f;
        if (i2 == 0) {
            fctl.b(obj);
            if (pexVar.r() && pexVar.t() && pexVar.s()) {
                phw phwVar = new phw(z2, z, pexVar, null, fdapVar);
                phuVar2.f = 1;
                Object objW = pexVar.w(phwVar, phuVar2);
                if (objW != fcylVar) {
                    return objW;
                }
            } else {
                phuVar2.a = pexVar;
                phuVar2.b = fdapVar;
                phuVar2.c = z;
                phuVar2.d = z2;
                phuVar2.f = 2;
                Object objA = a(pexVar, z2, phuVar2);
                if (objA != fcylVar) {
                    obj = objA;
                    z3 = z2;
                    fdapVar2 = fdapVar;
                }
            }
        }
        if (i2 == 1) {
            fctl.b(obj);
            return obj;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return obj;
        }
        boolean z4 = phuVar2.d;
        z = phuVar2.c;
        Object obj2 = phuVar2.b;
        Object obj3 = phuVar2.a;
        fctl.b(obj);
        z3 = z4;
        fdapVar2 = obj2;
        pexVar = obj3;
        pht phtVar = new pht(null, pexVar, z, z3, fdapVar2);
        phuVar2.a = null;
        phuVar2.b = null;
        phuVar2.f = 3;
        Object objA2 = fdin.a((fcyh) obj, phtVar, phuVar2);
        return objA2 == fcylVar ? fcylVar : objA2;
    }
}
