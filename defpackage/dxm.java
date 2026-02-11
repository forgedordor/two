package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class dxm implements iqp {
    public boolean a;
    private final dwx b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxm(dwx dwxVar, boolean z) {
        this.b = dwxVar;
        this.a = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iqp
    public final long a(long j, long j2, int i) {
        if (!this.a) {
            return 0L;
        }
        dyk dykVar = (dyk) this.b;
        if (dykVar.a.i()) {
            return 0L;
        }
        return dykVar.g(dykVar.b(dykVar.a.a(dykVar.b(dykVar.c(j2)))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iqp
    public final /* synthetic */ long b(long j, int i) {
        return 0L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.iqp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(long j, long j2, fcxy fcxyVar) throws Throwable {
        dxl dxlVar;
        long jC;
        if (fcxyVar instanceof dxl) {
            dxlVar = (dxl) fcxyVar;
            int i = dxlVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxlVar.d = i - Integer.MIN_VALUE;
            } else {
                dxlVar = new dxl(this, fcxyVar);
            }
        }
        Object objA = dxlVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dxlVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            jC = 0;
            if (this.a) {
                dwx dwxVar = this.b;
                if (!((dyk) dwxVar).h) {
                    dxlVar.a = j2;
                    dxlVar.d = 1;
                    objA = dwxVar.a(j2, dxlVar);
                    if (objA == fcylVar) {
                        return fcylVar;
                    }
                }
                jC = kjo.c(j2, jC);
            }
            return new kjo(jC);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j2 = dxlVar.a;
        fctl.b(objA);
        jC = ((kjo) objA).a;
        jC = kjo.c(j2, jC);
        return new kjo(jC);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iqp
    public final /* synthetic */ Object d(long j, fcxy fcxyVar) {
        return new kjo(0L);
    }
}
