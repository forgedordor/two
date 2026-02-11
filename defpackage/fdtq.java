package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fdtq implements fdpm {
    final /* synthetic */ fdci a;
    final /* synthetic */ fdau b;
    final /* synthetic */ fdpm c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdtq(fdci fdciVar, fdau fdauVar, fdpm fdpmVar) {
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
        fdtp fdtpVar;
        fdci fdciVar;
        if (fcxyVar instanceof fdtp) {
            fdtpVar = (fdtp) fcxyVar;
            int i = fdtpVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdtpVar.c = i - Integer.MIN_VALUE;
            } else {
                fdtpVar = new fdtp(this, fcxyVar);
            }
        }
        Object obj2 = fdtpVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fdtpVar.c;
        if (i2 == 0) {
            fctl.b(obj2);
            fdci fdciVar2 = this.a;
            fdau fdauVar = this.b;
            Object obj3 = fdciVar2.a;
            fdtpVar.d = fdciVar2;
            fdtpVar.c = 1;
            Object objA = fdauVar.a(obj3, obj, fdtpVar);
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
        fdciVar = fdtpVar.d;
        fctl.b(obj2);
        fdciVar.a = obj2;
        fdpm fdpmVar = this.c;
        Object obj4 = this.a.a;
        fdtpVar.d = null;
        fdtpVar.c = 2;
    }
}
