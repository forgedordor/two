package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdsv implements fdpm {
    final /* synthetic */ fdat a;
    final /* synthetic */ fdci b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdsv(fdat fdatVar, fdci fdciVar) {
        this.a = fdatVar;
        this.b = fdciVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        fdsu fdsuVar;
        if (fcxyVar instanceof fdsu) {
            fdsuVar = (fdsu) fcxyVar;
            int i = fdsuVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdsuVar.b = i - Integer.MIN_VALUE;
            } else {
                fdsuVar = new fdsu(this, fcxyVar);
            }
        }
        Object objA = fdsuVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fdsuVar.b;
        if (i2 == 0) {
            fctl.b(objA);
            fdat fdatVar = this.a;
            fdsuVar.d = obj;
            fdsuVar.b = 1;
            objA = fdatVar.a(obj, fdsuVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = fdsuVar.d;
            fctl.b(objA);
        }
        if (!((Boolean) objA).booleanValue()) {
            return fctx.a;
        }
        this.b.a = obj;
        throw new fdvn(this);
    }
}
