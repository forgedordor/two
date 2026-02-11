package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wzx implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wzx(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        wzw wzwVar;
        if (fcxyVar instanceof wzw) {
            wzwVar = (wzw) fcxyVar;
            int i = wzwVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                wzwVar.b = i - Integer.MIN_VALUE;
            } else {
                wzwVar = new wzw(this, fcxyVar);
            }
        }
        Object obj2 = wzwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wzwVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            wab wabVar = (wab) obj;
            vzz vzzVarG = wabVar != null ? wabVar.g() : null;
            wzwVar.b = 1;
            if (fdpmVar.fO(vzzVarG, wzwVar) == fcylVar) {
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
