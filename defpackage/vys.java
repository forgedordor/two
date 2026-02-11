package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vys implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vys(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vyr vyrVar;
        if (fcxyVar instanceof vyr) {
            vyrVar = (vyr) fcxyVar;
            int i = vyrVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vyrVar.b = i - Integer.MIN_VALUE;
            } else {
                vyrVar = new vyr(this, fcxyVar);
            }
        }
        Object obj2 = vyrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vyrVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Boolean boolValueOf = Boolean.valueOf(!((vvw) obj).b.isEmpty());
            vyrVar.b = 1;
            if (fdpmVar.fO(boolValueOf, vyrVar) == fcylVar) {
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
