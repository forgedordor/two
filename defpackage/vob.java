package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vob implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ vod b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vob(fdpm fdpmVar, vod vodVar) {
        this.a = fdpmVar;
        this.b = vodVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v7, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0057, code lost:
    
        if (r7.fO(r8, r0) == r1) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        voa voaVar;
        fdpm fdpmVar;
        if (fcxyVar instanceof voa) {
            voaVar = (voa) fcxyVar;
            int i = voaVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                voaVar.b = i - Integer.MIN_VALUE;
            } else {
                voaVar = new voa(this, fcxyVar);
            }
        }
        Object obj2 = voaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = voaVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar2 = this.a;
            vod vodVar = this.b;
            voaVar.c = fdpmVar2;
            voaVar.b = 1;
            Object objD = vodVar.d((ekgb) obj, voaVar);
            if (objD != fcylVar) {
                obj2 = objD;
                fdpmVar = fdpmVar2;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
            return fctx.a;
        }
        Object obj3 = voaVar.c;
        fctl.b(obj2);
        fdpmVar = obj3;
        voaVar.c = null;
        voaVar.b = 2;
    }
}
