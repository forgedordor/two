package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fdqh implements fdpm {
    final /* synthetic */ fdos a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdqh(fdos fdosVar) {
        this.a = fdosVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        fdqg fdqgVar;
        if (fcxyVar instanceof fdqg) {
            fdqgVar = (fdqg) fcxyVar;
            int i = fdqgVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdqgVar.c = i - Integer.MIN_VALUE;
            } else {
                fdqgVar = new fdqg(this, fcxyVar);
            }
        }
        Object obj2 = fdqgVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fdqgVar.c;
        if (i2 == 0) {
            fctl.b(obj2);
            fdos fdosVar = this.a;
            if (obj == null) {
                obj = fdwz.a;
            }
            fdqgVar.c = 1;
            if (fdosVar.a(obj, fdqgVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
        }
        return fctx.a;
    }
}
