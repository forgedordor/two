package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vyd implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vyd(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vyc vycVar;
        if (fcxyVar instanceof vyc) {
            vycVar = (vyc) fcxyVar;
            int i = vycVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vycVar.b = i - Integer.MIN_VALUE;
            } else {
                vycVar = new vyc(this, fcxyVar);
            }
        }
        Object obj2 = vycVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vycVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            aokl aoklVarH = ((ajlh) obj).h();
            vycVar.b = 1;
            if (fdpmVar.fO(aoklVarH, vycVar) == fcylVar) {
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
