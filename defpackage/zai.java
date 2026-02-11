package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zai implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ zan b;
    final /* synthetic */ ajlt c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zai(fdpm fdpmVar, zan zanVar, ajlt ajltVar) {
        this.a = fdpmVar;
        this.b = zanVar;
        this.c = ajltVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v10, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0062, code lost:
    
        if (r8.fO(r9, r0) == r1) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        zah zahVar;
        fdpm fdpmVar;
        if (fcxyVar instanceof zah) {
            zahVar = (zah) fcxyVar;
            int i = zahVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                zahVar.b = i - Integer.MIN_VALUE;
            } else {
                zahVar = new zah(this, fcxyVar);
            }
        }
        Object obj2 = zahVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = zahVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar2 = this.a;
            if (((Boolean) obj).booleanValue()) {
                zan zanVar = this.b;
                ajlt ajltVar = this.c;
                zahVar.c = fdpmVar2;
                zahVar.b = 1;
                Object objC = zanVar.c(ajltVar, zahVar);
                if (objC != fcylVar) {
                    obj2 = objC;
                    fdpmVar = fdpmVar2;
                }
                return fcylVar;
            }
            fdpmVar = fdpmVar2;
            obj2 = null;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj2);
                return fctx.a;
            }
            Object obj3 = zahVar.c;
            fctl.b(obj2);
            fdpmVar = obj3;
        }
        zahVar.c = null;
        zahVar.b = 2;
    }
}
