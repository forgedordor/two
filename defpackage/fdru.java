package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fdru implements fdpm {
    final /* synthetic */ fdcg a;
    final /* synthetic */ int b;
    final /* synthetic */ fdpm c;
    final /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdru(fdcg fdcgVar, int i, fdpm fdpmVar, Object obj) {
        this.a = fdcgVar;
        this.b = i;
        this.c = fdpmVar;
        this.d = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
    
        if (r7.fO(r6, r0) == r1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0056, code lost:
    
        if (defpackage.fdsc.a(r7, r6, r2, r0) == r1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0058, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        fdrt fdrtVar;
        if (fcxyVar instanceof fdrt) {
            fdrtVar = (fdrt) fcxyVar;
            int i = fdrtVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdrtVar.c = i - Integer.MIN_VALUE;
            } else {
                fdrtVar = new fdrt(this, fcxyVar);
            }
        }
        Object obj2 = fdrtVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fdrtVar.c;
        if (i2 == 0) {
            fctl.b(obj2);
            fdcg fdcgVar = this.a;
            int i3 = fdcgVar.a + 1;
            fdcgVar.a = i3;
            if (i3 < this.b) {
                fdpm fdpmVar = this.c;
                fdrtVar.c = 1;
            } else {
                fdpm fdpmVar2 = this.c;
                Object obj3 = this.d;
                fdrtVar.c = 2;
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
        }
        return fctx.a;
    }
}
