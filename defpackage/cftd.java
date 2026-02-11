package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cftd extends fcmy {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cftd(fbnd fbndVar, fbnc fbncVar) {
        super(fbndVar, fbncVar);
        fbncVar.getClass();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcrn
    public final /* bridge */ /* synthetic */ fcrn a(fbnd fbndVar, fbnc fbncVar) {
        return new cftd(fbndVar, fbncVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(cfsl cfslVar, fbrg fbrgVar, fcxy fcxyVar) throws Throwable {
        cftb cftbVar;
        if (fcxyVar instanceof cftb) {
            cftbVar = (cftb) fcxyVar;
            int i = cftbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cftbVar.c = i - Integer.MIN_VALUE;
            } else {
                cftbVar = new cftb(this, fcxyVar);
            }
        }
        cftb cftbVar2 = cftbVar;
        Object objB = cftbVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cftbVar2.c;
        if (i2 == 0) {
            fctl.b(objB);
            fbnd fbndVar = this.a;
            fbnc fbncVar = this.b;
            fbrk fbrkVarA = cfsx.a();
            cftbVar2.c = 1;
            objB = fcnh.b(fbndVar, fbrkVarA, cfslVar, fbncVar, fbrgVar, cftbVar2);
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
    public final Object c(cfsp cfspVar, fbrg fbrgVar, fcxy fcxyVar) throws Throwable {
        cftc cftcVar;
        if (fcxyVar instanceof cftc) {
            cftcVar = (cftc) fcxyVar;
            int i = cftcVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cftcVar.c = i - Integer.MIN_VALUE;
            } else {
                cftcVar = new cftc(this, fcxyVar);
            }
        }
        cftc cftcVar2 = cftcVar;
        Object objB = cftcVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cftcVar2.c;
        if (i2 == 0) {
            fctl.b(objB);
            fbnd fbndVar = this.a;
            fbnc fbncVar = this.b;
            fbrk fbrkVarB = cfsx.b();
            cftcVar2.c = 1;
            objB = fcnh.b(fbndVar, fbrkVarB, cfspVar, fbncVar, fbrgVar, cftcVar2);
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
