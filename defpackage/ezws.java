package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ezws extends fcmy {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ezws(fbnd fbndVar, fbnc fbncVar) {
        super(fbndVar, fbncVar);
        fbncVar.getClass();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcrn
    public final /* bridge */ /* synthetic */ fcrn a(fbnd fbndVar, fbnc fbncVar) {
        return new ezws(fbndVar, fbncVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ezuy ezuyVar, fbrg fbrgVar, fcxy fcxyVar) throws Throwable {
        ezwq ezwqVar;
        if (fcxyVar instanceof ezwq) {
            ezwqVar = (ezwq) fcxyVar;
            int i = ezwqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ezwqVar.c = i - Integer.MIN_VALUE;
            } else {
                ezwqVar = new ezwq(this, fcxyVar);
            }
        }
        ezwq ezwqVar2 = ezwqVar;
        Object objB = ezwqVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ezwqVar2.c;
        if (i2 == 0) {
            fctl.b(objB);
            fbnd fbndVar = this.a;
            fbrk fbrkVarA = ezwp.b;
            if (fbrkVarA == null) {
                synchronized (ezwp.class) {
                    fbrkVarA = ezwp.b;
                    if (fbrkVarA == null) {
                        fbrh fbrhVarA = fbrk.a();
                        fbrhVarA.c = fbrj.UNARY;
                        fbrhVarA.d = fbrk.c("google.internal.communications.instantmessaging.v1.UserData", "GetOnlineStatus");
                        fbrhVarA.b();
                        ezuy ezuyVar2 = ezuy.a;
                        evrr evrrVar = fcrj.a;
                        fbrhVarA.a = new fcrh(ezuyVar2);
                        fbrhVarA.b = new fcrh(ezva.a);
                        fbrkVarA = fbrhVarA.a();
                        ezwp.b = fbrkVarA;
                    }
                }
            }
            fbnc fbncVar = this.b;
            ezwqVar2.c = 1;
            objB = fcnh.b(fbndVar, fbrkVarA, ezuyVar, fbncVar, fbrgVar, ezwqVar2);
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
    public final Object c(ezvu ezvuVar, fbrg fbrgVar, fcxy fcxyVar) throws Throwable {
        ezwr ezwrVar;
        if (fcxyVar instanceof ezwr) {
            ezwrVar = (ezwr) fcxyVar;
            int i = ezwrVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ezwrVar.c = i - Integer.MIN_VALUE;
            } else {
                ezwrVar = new ezwr(this, fcxyVar);
            }
        }
        ezwr ezwrVar2 = ezwrVar;
        Object objB = ezwrVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ezwrVar2.c;
        if (i2 == 0) {
            fctl.b(objB);
            fbnd fbndVar = this.a;
            fbrk fbrkVarA = ezwp.a;
            if (fbrkVarA == null) {
                synchronized (ezwp.class) {
                    fbrkVarA = ezwp.a;
                    if (fbrkVarA == null) {
                        fbrh fbrhVarA = fbrk.a();
                        fbrhVarA.c = fbrj.UNARY;
                        fbrhVarA.d = fbrk.c("google.internal.communications.instantmessaging.v1.UserData", "NetworkTransition");
                        fbrhVarA.b();
                        ezvu ezvuVar2 = ezvu.a;
                        evrr evrrVar = fcrj.a;
                        fbrhVarA.a = new fcrh(ezvuVar2);
                        fbrhVarA.b = new fcrh(ezvw.a);
                        fbrkVarA = fbrhVarA.a();
                        ezwp.a = fbrkVarA;
                    }
                }
            }
            fbnc fbncVar = this.b;
            ezwrVar2.c = 1;
            objB = fcnh.b(fbndVar, fbrkVarA, ezvuVar, fbncVar, fbrgVar, ezwrVar2);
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

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0002: CONSTRUCTOR (r2v0 fbnd), (wrap:fbnc:0x0000: SGET  A[WRAPPED] (LINE:3) fbnc.a fbnc) A[MD:(fbnd, fbnc):void (m)] (LINE:4) call: ezws.<init>(fbnd, fbnc):void type: THIS */
    public /* synthetic */ ezws(fbnd fbndVar) {
        this(fbndVar, fbnc.a);
    }
}
