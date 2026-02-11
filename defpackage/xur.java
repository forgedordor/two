package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xur implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xur(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        xuq xuqVar;
        if (fcxyVar instanceof xuq) {
            xuqVar = (xuq) fcxyVar;
            int i = xuqVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                xuqVar.b = i - Integer.MIN_VALUE;
            } else {
                xuqVar = new xuq(this, fcxyVar);
            }
        }
        Object obj2 = xuqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xuqVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            ajlk ajlkVar = (ajlk) obj;
            boolean z = false;
            if ((ajlkVar instanceof ajts) && ((ajts) ajlkVar).j().e()) {
                z = true;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            xuqVar.b = 1;
            if (fdpmVar.fO(boolValueOf, xuqVar) == fcylVar) {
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
