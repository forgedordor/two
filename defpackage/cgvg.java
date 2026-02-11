package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cgvg {
    final /* synthetic */ cgvh a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cgvg(cgvh cgvhVar) {
        this.a = cgvhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0064, code lost:
    
        if (defpackage.fdxs.c(r6, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(eahv eahvVar, fcxy fcxyVar) throws Throwable {
        cgvf cgvfVar;
        if (fcxyVar instanceof cgvf) {
            cgvfVar = (cgvf) fcxyVar;
            int i = cgvfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgvfVar.c = i - Integer.MIN_VALUE;
            } else {
                cgvfVar = new cgvf(this, fcxyVar);
            }
        }
        Object objC = cgvfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cgvfVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = ((cazj) this.a.a.b()).b(cbcu.f("google_photos_api_callback", eahvVar));
            cgvfVar.c = 1;
            objC = fdxs.c(eijuVarB, cgvfVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return fctx.a;
        }
        fctl.b(objC);
        eiju eijuVarA = ((cazi) objC).a();
        eijuVarA.getClass();
        cgvfVar.c = 2;
    }
}
