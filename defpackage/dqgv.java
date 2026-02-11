package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dqgv implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dqgv(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        dqgu dqguVar;
        if (fcxyVar instanceof dqgu) {
            dqguVar = (dqgu) fcxyVar;
            int i = dqguVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                dqguVar.b = i - Integer.MIN_VALUE;
            } else {
                dqguVar = new dqgu(this, fcxyVar);
            }
        }
        Object obj2 = dqguVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dqguVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            int i3 = ((dqcd) obj).a;
            diph.a(i3);
            diph diphVar = new diph(i3);
            dqguVar.b = 1;
            if (fdpmVar.fO(diphVar, dqguVar) == fcylVar) {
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
