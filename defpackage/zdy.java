package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zdy implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ dkod b;
    final /* synthetic */ dkoc c;
    final /* synthetic */ boolean d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zdy(fdpm fdpmVar, dkod dkodVar, dkoc dkocVar, boolean z) {
        this.a = fdpmVar;
        this.b = dkodVar;
        this.c = dkocVar;
        this.d = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        zdx zdxVar;
        if (fcxyVar instanceof zdx) {
            zdxVar = (zdx) fcxyVar;
            int i = zdxVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                zdxVar.b = i - Integer.MIN_VALUE;
            } else {
                zdxVar = new zdx(this, fcxyVar);
            }
        }
        Object obj2 = zdxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = zdxVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            dkol dkolVarA = zea.a(this.b, this.c, (dkob) obj, this.d);
            zdxVar.b = 1;
            if (fdpmVar.fO(dkolVarA, zdxVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
        }
        return fctx.a;
    }
}
