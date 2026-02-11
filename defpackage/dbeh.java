package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dbeh extends fcmy {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dbeh(fbnd fbndVar, fbnc fbncVar) {
        super(fbndVar, fbncVar);
        fbncVar.getClass();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcrn
    public final /* bridge */ /* synthetic */ fcrn a(fbnd fbndVar, fbnc fbncVar) {
        return new dbeh(fbndVar, fbncVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(dbdf dbdfVar, fbrg fbrgVar, fcxy fcxyVar) throws Throwable {
        dbeg dbegVar;
        if (fcxyVar instanceof dbeg) {
            dbegVar = (dbeg) fcxyVar;
            int i = dbegVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dbegVar.c = i - Integer.MIN_VALUE;
            } else {
                dbegVar = new dbeg(this, fcxyVar);
            }
        }
        dbeg dbegVar2 = dbegVar;
        Object objB = dbegVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dbegVar2.c;
        if (i2 == 0) {
            fctl.b(objB);
            fbnd fbndVar = this.a;
            fbrk fbrkVarA = dbef.a;
            if (fbrkVarA == null) {
                synchronized (dbef.class) {
                    fbrkVarA = dbef.a;
                    if (fbrkVarA == null) {
                        fbrh fbrhVarA = fbrk.a();
                        fbrhVarA.c = fbrj.UNARY;
                        fbrhVarA.d = fbrk.c("stargate.QuestionnaireService", "GetQuestionnaire");
                        fbrhVarA.b();
                        dbdf dbdfVar2 = dbdf.a;
                        evrr evrrVar = fcrj.a;
                        fbrhVarA.a = new fcrh(dbdfVar2);
                        fbrhVarA.b = new fcrh(dbdh.a);
                        fbrkVarA = fbrhVarA.a();
                        dbef.a = fbrkVarA;
                    }
                }
            }
            fbnc fbncVar = this.b;
            dbegVar2.c = 1;
            objB = fcnh.b(fbndVar, fbrkVarA, dbdfVar, fbncVar, fbrgVar, dbegVar2);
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
