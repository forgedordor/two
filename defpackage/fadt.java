package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fadt extends fcmy {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fadt(fbnd fbndVar, fbnc fbncVar) {
        super(fbndVar, fbncVar);
        fbncVar.getClass();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcrn
    public final /* bridge */ /* synthetic */ fcrn a(fbnd fbndVar, fbnc fbncVar) {
        return new fadt(fbndVar, fbncVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(facy facyVar, fbrg fbrgVar, fcxy fcxyVar) throws Throwable {
        fads fadsVar;
        if (fcxyVar instanceof fads) {
            fadsVar = (fads) fcxyVar;
            int i = fadsVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                fadsVar.c = i - Integer.MIN_VALUE;
            } else {
                fadsVar = new fads(this, fcxyVar);
            }
        }
        fads fadsVar2 = fadsVar;
        Object objB = fadsVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fadsVar2.c;
        if (i2 == 0) {
            fctl.b(objB);
            fbnd fbndVar = this.a;
            fbrk fbrkVarA = fadr.a;
            if (fbrkVarA == null) {
                synchronized (fadr.class) {
                    fbrkVarA = fadr.a;
                    if (fbrkVarA == null) {
                        fbrh fbrhVarA = fbrk.a();
                        fbrhVarA.c = fbrj.UNARY;
                        fbrhVarA.d = fbrk.c("google.internal.communications.mls.KdsCertificate", "CreateCertificate");
                        fbrhVarA.b();
                        facy facyVar2 = facy.a;
                        evrr evrrVar = fcrj.a;
                        fbrhVarA.a = new fcrh(facyVar2);
                        fbrhVarA.b = new fcrh(fada.a);
                        fbrkVarA = fbrhVarA.a();
                        fadr.a = fbrkVarA;
                    }
                }
            }
            fbnc fbncVar = this.b;
            fadsVar2.c = 1;
            objB = fcnh.b(fbndVar, fbrkVarA, facyVar, fbncVar, fbrgVar, fadsVar2);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
        }
        objB.getClass();
        return objB;
    }
}
