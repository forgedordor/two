package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dber extends fcmy {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dber(fbnd fbndVar, fbnc fbncVar) {
        super(fbndVar, fbncVar);
        fbncVar.getClass();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcrn
    public final /* bridge */ /* synthetic */ fcrn a(fbnd fbndVar, fbnc fbncVar) {
        return new dber(fbndVar, fbncVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(dbdj dbdjVar, fbrg fbrgVar, fcxy fcxyVar) throws Throwable {
        dbep dbepVar;
        if (fcxyVar instanceof dbep) {
            dbepVar = (dbep) fcxyVar;
            int i = dbepVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dbepVar.c = i - Integer.MIN_VALUE;
            } else {
                dbepVar = new dbep(this, fcxyVar);
            }
        }
        dbep dbepVar2 = dbepVar;
        Object objB = dbepVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dbepVar2.c;
        if (i2 == 0) {
            fctl.b(objB);
            fbnd fbndVar = this.a;
            fbrk fbrkVarA = dbeo.a;
            if (fbrkVarA == null) {
                synchronized (dbeo.class) {
                    fbrkVarA = dbeo.a;
                    if (fbrkVarA == null) {
                        fbrh fbrhVarA = fbrk.a();
                        fbrhVarA.c = fbrj.UNARY;
                        fbrhVarA.d = fbrk.c("stargate.SatelliteSessionStateService", "GetSatelliteSessionState");
                        fbrhVarA.b();
                        dbdj dbdjVar2 = dbdj.a;
                        evrr evrrVar = fcrj.a;
                        fbrhVarA.a = new fcrh(dbdjVar2);
                        fbrhVarA.b = new fcrh(dbdl.a);
                        fbrkVarA = fbrhVarA.a();
                        dbeo.a = fbrkVarA;
                    }
                }
            }
            fbnc fbncVar = this.b;
            dbepVar2.c = 1;
            objB = fcnh.b(fbndVar, fbrkVarA, dbdjVar, fbncVar, fbrgVar, dbepVar2);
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
    public final Object c(dbfc dbfcVar, fbrg fbrgVar, fcxy fcxyVar) throws Throwable {
        dbeq dbeqVar;
        if (fcxyVar instanceof dbeq) {
            dbeqVar = (dbeq) fcxyVar;
            int i = dbeqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dbeqVar.c = i - Integer.MIN_VALUE;
            } else {
                dbeqVar = new dbeq(this, fcxyVar);
            }
        }
        dbeq dbeqVar2 = dbeqVar;
        Object objB = dbeqVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dbeqVar2.c;
        if (i2 == 0) {
            fctl.b(objB);
            fbnd fbndVar = this.a;
            fbrk fbrkVarA = dbeo.b;
            if (fbrkVarA == null) {
                synchronized (dbeo.class) {
                    fbrkVarA = dbeo.b;
                    if (fbrkVarA == null) {
                        fbrh fbrhVarA = fbrk.a();
                        fbrhVarA.c = fbrj.UNARY;
                        fbrhVarA.d = fbrk.c("stargate.SatelliteSessionStateService", "StartSatelliteSession");
                        fbrhVarA.b();
                        dbfc dbfcVar2 = dbfc.a;
                        evrr evrrVar = fcrj.a;
                        fbrhVarA.a = new fcrh(dbfcVar2);
                        fbrhVarA.b = new fcrh(dbfe.a);
                        fbrkVarA = fbrhVarA.a();
                        dbeo.b = fbrkVarA;
                    }
                }
            }
            fbnc fbncVar = this.b;
            dbeqVar2.c = 1;
            objB = fcnh.b(fbndVar, fbrkVarA, dbfcVar, fbncVar, fbrgVar, dbeqVar2);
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
