package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fadx extends fcmy {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fadx(fbnd fbndVar, fbnc fbncVar) {
        super(fbndVar, fbncVar);
        fbncVar.getClass();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcrn
    public final /* bridge */ /* synthetic */ fcrn a(fbnd fbndVar, fbnc fbncVar) {
        return new fadx(fbndVar, fbncVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(facu facuVar, fbrg fbrgVar, fcxy fcxyVar) throws Throwable {
        fadv fadvVar;
        if (fcxyVar instanceof fadv) {
            fadvVar = (fadv) fcxyVar;
            int i = fadvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                fadvVar.c = i - Integer.MIN_VALUE;
            } else {
                fadvVar = new fadv(this, fcxyVar);
            }
        }
        fadv fadvVar2 = fadvVar;
        Object objB = fadvVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fadvVar2.c;
        if (i2 == 0) {
            fctl.b(objB);
            fbnd fbndVar = this.a;
            fbrk fbrkVarA = fadu.b;
            if (fbrkVarA == null) {
                synchronized (fadu.class) {
                    fbrkVarA = fadu.b;
                    if (fbrkVarA == null) {
                        fbrh fbrhVarA = fbrk.a();
                        fbrhVarA.c = fbrj.UNARY;
                        fbrhVarA.d = fbrk.c("google.internal.communications.mls.KeyDelivery", "ClaimKeyPackages");
                        fbrhVarA.b();
                        facu facuVar2 = facu.a;
                        evrr evrrVar = fcrj.a;
                        fbrhVarA.a = new fcrh(facuVar2);
                        fbrhVarA.b = new fcrh(facw.a);
                        fbrkVarA = fbrhVarA.a();
                        fadu.b = fbrkVarA;
                    }
                }
            }
            fbnc fbncVar = this.b;
            fadvVar2.c = 1;
            objB = fcnh.b(fbndVar, fbrkVarA, facuVar, fbncVar, fbrgVar, fadvVar2);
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

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fado fadoVar, fbrg fbrgVar, fcxy fcxyVar) throws Throwable {
        fadw fadwVar;
        if (fcxyVar instanceof fadw) {
            fadwVar = (fadw) fcxyVar;
            int i = fadwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                fadwVar.c = i - Integer.MIN_VALUE;
            } else {
                fadwVar = new fadw(this, fcxyVar);
            }
        }
        fadw fadwVar2 = fadwVar;
        Object objB = fadwVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fadwVar2.c;
        if (i2 == 0) {
            fctl.b(objB);
            fbnd fbndVar = this.a;
            fbrk fbrkVarA = fadu.a;
            if (fbrkVarA == null) {
                synchronized (fadu.class) {
                    fbrkVarA = fadu.a;
                    if (fbrkVarA == null) {
                        fbrh fbrhVarA = fbrk.a();
                        fbrhVarA.c = fbrj.UNARY;
                        fbrhVarA.d = fbrk.c("google.internal.communications.mls.KeyDelivery", "UploadKeyPackages");
                        fbrhVarA.b();
                        fado fadoVar2 = fado.a;
                        evrr evrrVar = fcrj.a;
                        fbrhVarA.a = new fcrh(fadoVar2);
                        fbrhVarA.b = new fcrh(fadq.a);
                        fbrkVarA = fbrhVarA.a();
                        fadu.a = fbrkVarA;
                    }
                }
            }
            fbnc fbncVar = this.b;
            fadwVar2.c = 1;
            objB = fcnh.b(fbndVar, fbrkVarA, fadoVar, fbncVar, fbrgVar, fadwVar2);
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
