package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class dxk {
    public static final fdap a = new fdap() { // from class: dxd
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdap
        public final Object invoke(Object obj) {
            return Boolean.valueOf(!ita.b(((ise) obj).i, 2));
        }
    };
    public static final dwy b = new dxf();
    public static final icv c = new dxe();
    public static final kio d = new dxg();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(dyk dykVar, long j, fcxy fcxyVar) throws Throwable {
        dxh dxhVar;
        fdcf fdcfVar;
        dyk dykVar2;
        if (fcxyVar instanceof dxh) {
            dxhVar = (dxh) fcxyVar;
            int i = dxhVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxhVar.b = i - Integer.MIN_VALUE;
            } else {
                dxhVar = new dxh(fcxyVar);
            }
        }
        Object obj = dxhVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dxhVar.b;
        if (i2 == 0) {
            fctl.b(obj);
            fdcfVar = new fdcf();
            dod dodVar = dod.a;
            dxj dxjVar = new dxj(dykVar, j, fdcfVar, null);
            dxhVar.c = dykVar;
            dxhVar.d = fdcfVar;
            dxhVar.b = 1;
            if (dykVar.i(dodVar, dxjVar, dxhVar) == fcylVar) {
                return fcylVar;
            }
            dykVar2 = dykVar;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdcf fdcfVar2 = dxhVar.d;
            dyk dykVar3 = dxhVar.c;
            fctl.b(obj);
            fdcfVar = fdcfVar2;
            dykVar2 = dykVar3;
        }
        return new ihs(dykVar2.g(fdcfVar.a));
    }
}
