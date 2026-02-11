package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdsh implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ fdat b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdsh(fdpm fdpmVar, fdat fdatVar) {
        this.a = fdpmVar;
        this.b = fdatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v6, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0055, code lost:
    
        if (r7.fO(r8, r0) == r1) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        fdsg fdsgVar;
        fdpm fdpmVar;
        if (fcxyVar instanceof fdsg) {
            fdsgVar = (fdsg) fcxyVar;
            int i = fdsgVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdsgVar.b = i - Integer.MIN_VALUE;
            } else {
                fdsgVar = new fdsg(this, fcxyVar);
            }
        }
        Object obj2 = fdsgVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fdsgVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar2 = this.a;
            fdat fdatVar = this.b;
            fdsgVar.c = fdpmVar2;
            fdsgVar.b = 1;
            Object objA = fdatVar.a(obj, fdsgVar);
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
            fctl.b(obj2);
            return fctx.a;
        }
        Object obj3 = fdsgVar.c;
        fctl.b(obj2);
        fdpmVar = obj3;
        fdsgVar.c = null;
        fdsgVar.b = 2;
    }
}
