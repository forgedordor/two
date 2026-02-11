package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class agtx implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ agua b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public agtx(fdpm fdpmVar, agua aguaVar) {
        this.a = fdpmVar;
        this.b = aguaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        agtw agtwVar;
        if (fcxyVar instanceof agtw) {
            agtwVar = (agtw) fcxyVar;
            int i = agtwVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                agtwVar.b = i - Integer.MIN_VALUE;
            } else {
                agtwVar = new agtw(this, fcxyVar);
            }
        }
        Object obj2 = agtwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = agtwVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            agti agtiVar = (agti) obj;
            if (agtiVar != null) {
                if (!agtiVar.e) {
                    agtg agtgVar = (agtg) this.b.i.b();
                    if (agtgVar.a && agtgVar.b) {
                        if (agtiVar.f && (agtiVar.a || agtiVar.b || agtiVar.c || agtiVar.d)) {
                            agtwVar.b = 1;
                            if (fdpmVar.fO(obj, agtwVar) == fcylVar) {
                                return fcylVar;
                            }
                        }
                    }
                }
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
