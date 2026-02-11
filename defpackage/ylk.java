package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ylk implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ ylw b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ylk(fdpm fdpmVar, ylw ylwVar) {
        this.a = fdpmVar;
        this.b = ylwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        ylj yljVar;
        zap zapVar;
        if (fcxyVar instanceof ylj) {
            yljVar = (ylj) fcxyVar;
            int i = yljVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                yljVar.b = i - Integer.MIN_VALUE;
            } else {
                yljVar = new ylj(this, fcxyVar);
            }
        }
        Object obj2 = yljVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = yljVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            zap zapVar2 = (zap) obj;
            if (zapVar2 != null) {
                final ylm ylmVar = new ylm(this.b);
                final fdap fdapVar = zapVar2.a;
                zapVar = new zap(new fdap() { // from class: ylx
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj3) {
                        dkkn dkknVar = (dkkn) obj3;
                        dkknVar.getClass();
                        if (!((Boolean) ylmVar.invoke()).booleanValue()) {
                            fdapVar.invoke(dkknVar);
                        }
                        return fctx.a;
                    }
                }, zapVar2.b);
            } else {
                zapVar = null;
            }
            yljVar.b = 1;
            if (fdpmVar.fO(zapVar, yljVar) == fcylVar) {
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
