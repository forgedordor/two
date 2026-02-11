package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class oqb implements fdpm {
    final /* synthetic */ fdci a;
    final /* synthetic */ fdau b;
    final /* synthetic */ fdpm c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public oqb(fdci fdciVar, fdau fdauVar, fdpm fdpmVar) {
        this.a = fdciVar;
        this.b = fdauVar;
        this.c = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005f, code lost:
    
        if (r8.fO(r9, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        oqa oqaVar;
        fdci fdciVar;
        if (fcxyVar instanceof oqa) {
            oqaVar = (oqa) fcxyVar;
            int i = oqaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                oqaVar.c = i - Integer.MIN_VALUE;
            } else {
                oqaVar = new oqa(this, fcxyVar);
            }
        }
        Object obj2 = oqaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = oqaVar.c;
        if (i2 == 0) {
            fctl.b(obj2);
            fdci fdciVar2 = this.a;
            fdau fdauVar = this.b;
            Object obj3 = fdciVar2.a;
            oqaVar.d = fdciVar2;
            oqaVar.c = 1;
            Object objA = fdauVar.a(obj3, obj, oqaVar);
            if (objA != fcylVar) {
                obj2 = objA;
                fdciVar = fdciVar2;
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
        fdciVar = oqaVar.d;
        fctl.b(obj2);
        fdciVar.a = obj2;
        fdpm fdpmVar = this.c;
        Object obj4 = this.a.a;
        oqaVar.d = null;
        oqaVar.c = 2;
    }
}
