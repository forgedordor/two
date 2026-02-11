package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class eyzj extends fcmy {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eyzj(fbnd fbndVar, fbnc fbncVar) {
        super(fbndVar, fbncVar);
        fbncVar.getClass();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcrn
    public final /* bridge */ /* synthetic */ fcrn a(fbnd fbndVar, fbnc fbncVar) {
        return new eyzj(fbndVar, fbncVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ezjt ezjtVar, fbrg fbrgVar, fcxy fcxyVar) throws Throwable {
        eyzi eyziVar;
        if (fcxyVar instanceof eyzi) {
            eyziVar = (eyzi) fcxyVar;
            int i = eyziVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                eyziVar.c = i - Integer.MIN_VALUE;
            } else {
                eyziVar = new eyzi(this, fcxyVar);
            }
        }
        eyzi eyziVar2 = eyziVar;
        Object objB = eyziVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = eyziVar2.c;
        if (i2 == 0) {
            fctl.b(objB);
            fbnd fbndVar = this.a;
            fbnc fbncVar = this.b;
            fbrk fbrkVarB = eyzh.b();
            eyziVar2.c = 1;
            objB = fcnh.b(fbndVar, fbrkVarB, ezjtVar, fbncVar, fbrgVar, eyziVar2);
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

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0002: CONSTRUCTOR (r2v0 fbnd), (wrap:fbnc:0x0000: SGET  A[WRAPPED] (LINE:3) fbnc.a fbnc) A[MD:(fbnd, fbnc):void (m)] (LINE:4) call: eyzj.<init>(fbnd, fbnc):void type: THIS */
    public /* synthetic */ eyzj(fbnd fbndVar) {
        this(fbndVar, fbnc.a);
    }
}
