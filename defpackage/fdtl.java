package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdtl implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ fdat b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdtl(fdpm fdpmVar, fdat fdatVar) {
        this.a = fdpmVar;
        this.b = fdatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v5, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
    
        if (r6.fO(r2, r0) == r1) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        fdtk fdtkVar;
        Object obj2;
        fdpm fdpmVar;
        if (fcxyVar instanceof fdtk) {
            fdtkVar = (fdtk) fcxyVar;
            int i = fdtkVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdtkVar.b = i - Integer.MIN_VALUE;
            } else {
                fdtkVar = new fdtk(this, fcxyVar);
            }
        }
        Object obj3 = fdtkVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fdtkVar.b;
        if (i2 == 0) {
            fctl.b(obj3);
            fdpm fdpmVar2 = this.a;
            fdat fdatVar = this.b;
            fdtkVar.d = obj;
            fdtkVar.e = fdpmVar2;
            fdtkVar.b = 1;
            if (fdatVar.a(obj, fdtkVar) != fcylVar) {
                obj2 = obj;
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
        Object obj4 = fdtkVar.e;
        obj2 = fdtkVar.d;
        fctl.b(obj3);
        fdpmVar = obj4;
        fdtkVar.d = null;
        fdtkVar.e = null;
        fdtkVar.b = 2;
    }
}
