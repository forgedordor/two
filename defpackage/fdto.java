package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdto implements fdpl {
    final /* synthetic */ Object a;
    final /* synthetic */ fdpl b;
    final /* synthetic */ fdau c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdto(Object obj, fdpl fdplVar, fdau fdauVar) {
        this.a = obj;
        this.b = fdplVar;
        this.c = fdauVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v6, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006a, code lost:
    
        if (r8.a(r5, r0) == r1) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fdpm fdpmVar, fcxy fcxyVar) throws Throwable {
        fdtn fdtnVar;
        fdpm fdpmVar2;
        fdci fdciVar;
        if (fcxyVar instanceof fdtn) {
            fdtnVar = (fdtn) fcxyVar;
            int i = fdtnVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdtnVar.b = i - Integer.MIN_VALUE;
            } else {
                fdtnVar = new fdtn(this, fcxyVar);
            }
        }
        Object obj = fdtnVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fdtnVar.b;
        if (i2 == 0) {
            fctl.b(obj);
            fdci fdciVar2 = new fdci();
            fdciVar2.a = this.a;
            Object obj2 = fdciVar2.a;
            fdtnVar.d = fdpmVar;
            fdtnVar.e = fdciVar2;
            fdtnVar.b = 1;
            if (fdpmVar.fO(obj2, fdtnVar) != fcylVar) {
                fdpmVar2 = fdpmVar;
                fdciVar = fdciVar2;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return fctx.a;
        }
        fdciVar = fdtnVar.e;
        Object obj3 = fdtnVar.d;
        fctl.b(obj);
        fdpmVar2 = obj3;
        fdpl fdplVar = this.b;
        fdtq fdtqVar = new fdtq(fdciVar, this.c, fdpmVar2);
        fdtnVar.d = null;
        fdtnVar.e = null;
        fdtnVar.b = 2;
    }
}
