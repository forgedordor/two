package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eucy extends fcmy {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eucy(fbnd fbndVar, fbnc fbncVar) {
        super(fbndVar, fbncVar);
        fbncVar.getClass();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcrn
    public final /* bridge */ /* synthetic */ fcrn a(fbnd fbndVar, fbnc fbncVar) {
        return new eucy(fbndVar, fbncVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(euck euckVar, fbrg fbrgVar, fcxy fcxyVar) throws Throwable {
        eucw eucwVar;
        if (fcxyVar instanceof eucw) {
            eucwVar = (eucw) fcxyVar;
            int i = eucwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                eucwVar.c = i - Integer.MIN_VALUE;
            } else {
                eucwVar = new eucw(this, fcxyVar);
            }
        }
        eucw eucwVar2 = eucwVar;
        Object objB = eucwVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = eucwVar2.c;
        if (i2 == 0) {
            fctl.b(objB);
            fbnd fbndVar = this.a;
            fbrk fbrkVarA = eucv.b;
            if (fbrkVarA == null) {
                synchronized (eucv.class) {
                    fbrkVarA = eucv.b;
                    if (fbrkVarA == null) {
                        fbrh fbrhVarA = fbrk.a();
                        fbrhVarA.c = fbrj.UNARY;
                        fbrhVarA.d = fbrk.c("google.internal.people.v2.InternalPeopleService", "GetMessagesProfileAccessToken");
                        fbrhVarA.b();
                        euck euckVar2 = euck.a;
                        evrr evrrVar = fcrj.a;
                        fbrhVarA.a = new fcrh(euckVar2);
                        fbrhVarA.b = new fcrh(eucq.a);
                        fbrkVarA = fbrhVarA.a();
                        eucv.b = fbrkVarA;
                    }
                }
            }
            fbnc fbncVar = this.b;
            eucwVar2.c = 1;
            objB = fcnh.b(fbndVar, fbrkVarA, euckVar, fbncVar, fbrgVar, eucwVar2);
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
    public final Object c(eucs eucsVar, fbrg fbrgVar, fcxy fcxyVar) throws Throwable {
        eucx eucxVar;
        if (fcxyVar instanceof eucx) {
            eucxVar = (eucx) fcxyVar;
            int i = eucxVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                eucxVar.c = i - Integer.MIN_VALUE;
            } else {
                eucxVar = new eucx(this, fcxyVar);
            }
        }
        eucx eucxVar2 = eucxVar;
        Object objB = eucxVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = eucxVar2.c;
        if (i2 == 0) {
            fctl.b(objB);
            fbnd fbndVar = this.a;
            fbrk fbrkVarA = eucv.a;
            if (fbrkVarA == null) {
                synchronized (eucv.class) {
                    fbrkVarA = eucv.a;
                    if (fbrkVarA == null) {
                        fbrh fbrhVarA = fbrk.a();
                        fbrhVarA.c = fbrj.UNARY;
                        fbrhVarA.d = fbrk.c("google.internal.people.v2.InternalPeopleService", "GetPeople");
                        fbrhVarA.b();
                        eucs eucsVar2 = eucs.a;
                        evrr evrrVar = fcrj.a;
                        fbrhVarA.a = new fcrh(eucsVar2);
                        fbrhVarA.b = new fcrh(eucu.a);
                        fbrkVarA = fbrhVarA.a();
                        eucv.a = fbrkVarA;
                    }
                }
            }
            fbnc fbncVar = this.b;
            eucxVar2.c = 1;
            objB = fcnh.b(fbndVar, fbrkVarA, eucsVar, fbncVar, fbrgVar, eucxVar2);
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
