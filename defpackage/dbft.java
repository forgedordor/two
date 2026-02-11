package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dbft extends fcmy {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dbft(fbnd fbndVar, fbnc fbncVar) {
        super(fbndVar, fbncVar);
        fbncVar.getClass();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcrn
    public final /* bridge */ /* synthetic */ fcrn a(fbnd fbndVar, fbnc fbncVar) {
        return new dbft(fbndVar, fbncVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(dbfm dbfmVar, fbrg fbrgVar, fcxy fcxyVar) throws Throwable {
        dbfs dbfsVar;
        if (fcxyVar instanceof dbfs) {
            dbfsVar = (dbfs) fcxyVar;
            int i = dbfsVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dbfsVar.c = i - Integer.MIN_VALUE;
            } else {
                dbfsVar = new dbfs(this, fcxyVar);
            }
        }
        dbfs dbfsVar2 = dbfsVar;
        Object objB = dbfsVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dbfsVar2.c;
        if (i2 == 0) {
            fctl.b(objB);
            fbnd fbndVar = this.a;
            fbrk fbrkVarA = dbfr.a;
            if (fbrkVarA == null) {
                synchronized (dbfr.class) {
                    fbrkVarA = dbfr.a;
                    if (fbrkVarA == null) {
                        fbrh fbrhVarA = fbrk.a();
                        fbrhVarA.c = fbrj.UNARY;
                        fbrhVarA.d = fbrk.c("tycho.messaging.grpc.proto.TychoMultiDeviceStatusService", "GetMultiDeviceIntegrationStatus");
                        fbrhVarA.b();
                        dbfm dbfmVar2 = dbfm.a;
                        evrr evrrVar = fcrj.a;
                        fbrhVarA.a = new fcrh(dbfmVar2);
                        fbrhVarA.b = new fcrh(dbfq.a);
                        fbrkVarA = fbrhVarA.a();
                        dbfr.a = fbrkVarA;
                    }
                }
            }
            fbnc fbncVar = this.b;
            dbfsVar2.c = 1;
            objB = fcnh.b(fbndVar, fbrkVarA, dbfmVar, fbncVar, fbrgVar, dbfsVar2);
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
