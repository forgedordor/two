package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vyp implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vyp(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vyo vyoVar;
        if (fcxyVar instanceof vyo) {
            vyoVar = (vyo) fcxyVar;
            int i = vyoVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vyoVar.b = i - Integer.MIN_VALUE;
            } else {
                vyoVar = new vyo(this, fcxyVar);
            }
        }
        Object obj2 = vyoVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vyoVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            vvw vvwVar = (vvw) obj;
            String str = vvwVar.c;
            boolean z = false;
            if (str != null && str.length() != 0) {
                z = true;
            }
            waf wafVar = new waf(z, vvwVar.d, !vvwVar.b.isEmpty());
            vyoVar.b = 1;
            if (fdpmVar.fO(wafVar, vyoVar) == fcylVar) {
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
