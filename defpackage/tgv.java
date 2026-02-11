package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class tgv implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ tgz b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public tgv(fdpm fdpmVar, tgz tgzVar) {
        this.a = fdpmVar;
        this.b = tgzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v8, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0062, code lost:
    
        if (r7.fO(r2, r0) == r1) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        tgu tguVar;
        Object obj2;
        fdpm fdpmVar;
        if (fcxyVar instanceof tgu) {
            tguVar = (tgu) fcxyVar;
            int i = tguVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                tguVar.b = i - Integer.MIN_VALUE;
            } else {
                tguVar = new tgu(this, fcxyVar);
            }
        }
        Object obj3 = tguVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = tguVar.b;
        if (i2 == 0) {
            fctl.b(obj3);
            fdpm fdpmVar2 = this.a;
            Object obj4 = ((fctk) obj).a;
            tgz tgzVar = this.b;
            tguVar.c = fdpmVar2;
            tguVar.b = 1;
            Object objA = tgzVar.a(obj4, tguVar);
            if (objA != fcylVar) {
                obj2 = objA;
                fdpmVar = fdpmVar2;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj3);
            return fctx.a;
        }
        Object obj5 = tguVar.c;
        fctl.b(obj3);
        obj2 = ((fctk) obj3).a;
        fdpmVar = obj5;
        fctk fctkVar = new fctk(obj2);
        tguVar.c = null;
        tguVar.b = 2;
    }
}
