package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aftm implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ afto b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aftm(fdpm fdpmVar, afto aftoVar) {
        this.a = fdpmVar;
        this.b = aftoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r9v2, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b3, code lost:
    
        if (r9.fO(r4, r2) == r3) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        aftl aftlVar;
        long jLongValue;
        dzub dzubVar;
        fdpm fdpmVar;
        if (fcxyVar instanceof aftl) {
            aftlVar = (aftl) fcxyVar;
            int i = aftlVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                aftlVar.b = i - Integer.MIN_VALUE;
            } else {
                aftlVar = new aftl(this, fcxyVar);
            }
        }
        Object objC = aftlVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aftlVar.b;
        if (i2 == 0) {
            fctl.b(objC);
            fdpm fdpmVar2 = this.a;
            jLongValue = ((Number) obj).longValue();
            afto aftoVar = this.b;
            dzub dzubVarD = aftoVar.j.d();
            eiju eijuVarB = aftoVar.d.H((int) jLongValue).b();
            aftlVar.c = fdpmVar2;
            aftlVar.f = dzubVarD;
            aftlVar.e = jLongValue;
            aftlVar.b = 1;
            objC = fdxs.c(eijuVarB, aftlVar);
            if (objC != fcylVar) {
                dzubVar = dzubVarD;
                fdpmVar = fdpmVar2;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return fctx.a;
        }
        jLongValue = aftlVar.e;
        dzubVar = aftlVar.f;
        Object obj2 = aftlVar.c;
        fctl.b(objC);
        fdpmVar = obj2;
        afto aftoVar2 = this.b;
        ekgb ekgbVar = (ekgb) objC;
        aftoVar2.j.f(dzubVar, afxy.d, null, dzua.SUCCESS);
        ekgbVar.getClass();
        afti aftiVar = new afti(ekgbVar, true, ((long) ekgbVar.size()) >= ((Number) aftoVar2.b.b()).longValue(), ((long) ekgbVar.size()) >= jLongValue);
        aftlVar.c = null;
        aftlVar.f = null;
        aftlVar.b = 2;
    }
}
