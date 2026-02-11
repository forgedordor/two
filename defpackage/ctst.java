package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctst implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ ctsy b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctst(fdpm fdpmVar, ctsy ctsyVar) {
        this.a = fdpmVar;
        this.b = ctsyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        ctss ctssVar;
        if (fcxyVar instanceof ctss) {
            ctssVar = (ctss) fcxyVar;
            int i = ctssVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctssVar.b = i - Integer.MIN_VALUE;
            } else {
                ctssVar = new ctss(this, fcxyVar);
            }
        }
        Object obj2 = ctssVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ctssVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            ctsy ctsyVar = this.b;
            boolean z = false;
            if (ctsyVar.r.a() && !ctsyVar.d.b && zBooleanValue) {
                z = true;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            ctssVar.b = 1;
            if (fdpmVar.fO(boolValueOf, ctssVar) == fcylVar) {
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
