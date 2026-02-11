package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class etqt extends fcmy {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public etqt(fbnd fbndVar, fbnc fbncVar) {
        super(fbndVar, fbncVar);
        fbncVar.getClass();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcrn
    public final /* bridge */ /* synthetic */ fcrn a(fbnd fbndVar, fbnc fbncVar) {
        return new etqt(fbndVar, fbncVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(etpy etpyVar, fbrg fbrgVar, fcxy fcxyVar) throws Throwable {
        etqs etqsVar;
        if (fcxyVar instanceof etqs) {
            etqsVar = (etqs) fcxyVar;
            int i = etqsVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                etqsVar.c = i - Integer.MIN_VALUE;
            } else {
                etqsVar = new etqs(this, fcxyVar);
            }
        }
        etqs etqsVar2 = etqsVar;
        Object objB = etqsVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = etqsVar2.c;
        if (i2 == 0) {
            fctl.b(objB);
            fbnd fbndVar = this.a;
            fbrk fbrkVarA = etqr.a;
            if (fbrkVarA == null) {
                synchronized (etqr.class) {
                    fbrkVarA = etqr.a;
                    if (fbrkVarA == null) {
                        fbrh fbrhVarA = fbrk.a();
                        fbrhVarA.c = fbrj.UNARY;
                        fbrhVarA.d = fbrk.c("google.internal.abuse.ondevicesafety.v1alpha.ProgramBlobService", "DownloadBlob");
                        fbrhVarA.b();
                        etpy etpyVar2 = etpy.a;
                        evrr evrrVar = fcrj.a;
                        fbrhVarA.a = new fcrh(etpyVar2);
                        fbrhVarA.b = new fcrh(etqc.a);
                        fbrkVarA = fbrhVarA.a();
                        etqr.a = fbrkVarA;
                    }
                }
            }
            fbnc fbncVar = this.b;
            etqsVar2.c = 1;
            objB = fcnh.b(fbndVar, fbrkVarA, etpyVar, fbncVar, fbrgVar, etqsVar2);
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
