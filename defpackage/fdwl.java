package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fdwl implements fdpm {
    final /* synthetic */ fdoa a;
    final /* synthetic */ int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdwl(fdoa fdoaVar, int i) {
        this.a = fdoaVar;
        this.b = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
    
        if (defpackage.fdnh.a(r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        fdwk fdwkVar;
        if (fcxyVar instanceof fdwk) {
            fdwkVar = (fdwk) fcxyVar;
            int i = fdwkVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdwkVar.c = i - Integer.MIN_VALUE;
            } else {
                fdwkVar = new fdwk(this, fcxyVar);
            }
        }
        Object obj2 = fdwkVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fdwkVar.c;
        if (i2 == 0) {
            fctl.b(obj2);
            fdoa fdoaVar = this.a;
            fcvv fcvvVar = new fcvv(this.b, obj);
            fdwkVar.c = 1;
            if (fdoaVar.a(fcvvVar, fdwkVar) != fcylVar) {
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
        fctl.b(obj2);
        fdwkVar.c = 2;
    }
}
