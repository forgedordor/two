package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dbfa extends fcmy {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dbfa(fbnd fbndVar, fbnc fbncVar) {
        super(fbndVar, fbncVar);
        fbncVar.getClass();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcrn
    public final /* bridge */ /* synthetic */ fcrn a(fbnd fbndVar, fbnc fbncVar) {
        return new dbfa(fbndVar, fbncVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(dbdb dbdbVar, fbrg fbrgVar, fcxy fcxyVar) throws Throwable {
        dbey dbeyVar;
        if (fcxyVar instanceof dbey) {
            dbeyVar = (dbey) fcxyVar;
            int i = dbeyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dbeyVar.c = i - Integer.MIN_VALUE;
            } else {
                dbeyVar = new dbey(this, fcxyVar);
            }
        }
        dbey dbeyVar2 = dbeyVar;
        Object objB = dbeyVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dbeyVar2.c;
        if (i2 == 0) {
            fctl.b(objB);
            fbnd fbndVar = this.a;
            fbrk fbrkVarA = dbex.b;
            if (fbrkVarA == null) {
                synchronized (dbex.class) {
                    fbrkVarA = dbex.b;
                    if (fbrkVarA == null) {
                        fbrh fbrhVarA = fbrk.a();
                        fbrhVarA.c = fbrj.UNARY;
                        fbrhVarA.d = fbrk.c("stargate.SendDatagramService", "GetDatagramCapabilities");
                        fbrhVarA.b();
                        dbdb dbdbVar2 = dbdb.a;
                        evrr evrrVar = fcrj.a;
                        fbrhVarA.a = new fcrh(dbdbVar2);
                        fbrhVarA.b = new fcrh(dbdd.a);
                        fbrkVarA = fbrhVarA.a();
                        dbex.b = fbrkVarA;
                    }
                }
            }
            fbnc fbncVar = this.b;
            dbeyVar2.c = 1;
            objB = fcnh.b(fbndVar, fbrkVarA, dbdbVar, fbncVar, fbrgVar, dbeyVar2);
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
    public final Object c(dbeu dbeuVar, fbrg fbrgVar, fcxy fcxyVar) throws Throwable {
        dbez dbezVar;
        if (fcxyVar instanceof dbez) {
            dbezVar = (dbez) fcxyVar;
            int i = dbezVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dbezVar.c = i - Integer.MIN_VALUE;
            } else {
                dbezVar = new dbez(this, fcxyVar);
            }
        }
        dbez dbezVar2 = dbezVar;
        Object objB = dbezVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dbezVar2.c;
        if (i2 == 0) {
            fctl.b(objB);
            fbnd fbndVar = this.a;
            fbrk fbrkVarA = dbex.a;
            if (fbrkVarA == null) {
                synchronized (dbex.class) {
                    fbrkVarA = dbex.a;
                    if (fbrkVarA == null) {
                        fbrh fbrhVarA = fbrk.a();
                        fbrhVarA.c = fbrj.UNARY;
                        fbrhVarA.d = fbrk.c("stargate.SendDatagramService", "SendDatagram");
                        fbrhVarA.b();
                        dbeu dbeuVar2 = dbeu.a;
                        evrr evrrVar = fcrj.a;
                        fbrhVarA.a = new fcrh(dbeuVar2);
                        fbrhVarA.b = new fcrh(dbew.a);
                        fbrkVarA = fbrhVarA.a();
                        dbex.a = fbrkVarA;
                    }
                }
            }
            fbnc fbncVar = this.b;
            dbezVar2.c = 1;
            objB = fcnh.b(fbndVar, fbrkVarA, dbeuVar, fbncVar, fbrgVar, dbezVar2);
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
