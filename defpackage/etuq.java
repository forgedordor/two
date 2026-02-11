package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class etuq extends fcmy {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public etuq(fbnd fbndVar, fbnc fbncVar) {
        super(fbndVar, fbncVar);
        fbncVar.getClass();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcrn
    public final /* bridge */ /* synthetic */ fcrn a(fbnd fbndVar, fbnc fbncVar) {
        return new etuq(fbndVar, fbncVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(etvg etvgVar, fbrg fbrgVar, fcxy fcxyVar) throws Throwable {
        etup etupVar;
        if (fcxyVar instanceof etup) {
            etupVar = (etup) fcxyVar;
            int i = etupVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                etupVar.c = i - Integer.MIN_VALUE;
            } else {
                etupVar = new etup(this, fcxyVar);
            }
        }
        etup etupVar2 = etupVar;
        Object objB = etupVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = etupVar2.c;
        if (i2 == 0) {
            fctl.b(objB);
            fbnd fbndVar = this.a;
            fbnc fbncVar = this.b;
            fbrk fbrkVarB = etuo.b();
            etupVar2.c = 1;
            objB = fcnh.b(fbndVar, fbrkVarB, etvgVar, fbncVar, fbrgVar, etupVar2);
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
