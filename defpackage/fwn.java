package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class fwn implements iqp {
    private final fdap a;
    private final fdat b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fwn(fdap fdapVar, fdat fdatVar) {
        this.a = fdapVar;
        this.b = fdatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iqp
    public final long a(long j, long j2, int i) {
        if (!ira.a(i, 1) || ihs.b(j2) <= 0.0f) {
            return 0L;
        }
        return iht.a(0.0f, ((Number) this.a.invoke(Float.valueOf(ihs.b(j2)))).floatValue());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iqp
    public final long b(long j, int i) {
        if (!ira.a(i, 1) || ihs.b(j) >= 0.0f) {
            return 0L;
        }
        return iht.a(0.0f, ((Number) this.a.invoke(Float.valueOf(ihs.b(j)))).floatValue());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iqp
    public final /* synthetic */ Object c(long j, long j2, fcxy fcxyVar) {
        return new kjo(0L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.iqp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(long j, fcxy fcxyVar) throws Throwable {
        fwm fwmVar;
        if (fcxyVar instanceof fwm) {
            fwmVar = (fwm) fcxyVar;
            int i = fwmVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                fwmVar.c = i - Integer.MIN_VALUE;
            } else {
                fwmVar = new fwm(this, fcxyVar);
            }
        }
        Object objA = fwmVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fwmVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fdat fdatVar = this.b;
            Float f = new Float(kjo.b(j));
            fwmVar.c = 1;
            objA = fdatVar.a(f, fwmVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return new kjo(kjp.a(0.0f, ((Number) objA).floatValue()));
    }
}
