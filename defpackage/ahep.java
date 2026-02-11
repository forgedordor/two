package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ahep implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ahep(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        aheo aheoVar;
        if (fcxyVar instanceof aheo) {
            aheoVar = (aheo) fcxyVar;
            int i = aheoVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                aheoVar.b = i - Integer.MIN_VALUE;
            } else {
                aheoVar = new aheo(this, fcxyVar);
            }
        }
        Object obj2 = aheoVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aheoVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            vvw vvwVar = (vvw) obj;
            String str = vvwVar.a;
            Boolean boolValueOf = Boolean.valueOf(((str == null || str.length() == 0) && vvwVar.b.isEmpty()) ? false : true);
            aheoVar.b = 1;
            if (fdpmVar.fO(boolValueOf, aheoVar) == fcylVar) {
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
