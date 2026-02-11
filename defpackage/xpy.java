package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xpy implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ xqi b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xpy(fdpm fdpmVar, xqi xqiVar) {
        this.a = fdpmVar;
        this.b = xqiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        xpx xpxVar;
        dlax dlaxVar;
        if (fcxyVar instanceof xpx) {
            xpxVar = (xpx) fcxyVar;
            int i = xpxVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                xpxVar.b = i - Integer.MIN_VALUE;
            } else {
                xpxVar = new xpx(this, fcxyVar);
            }
        }
        Object obj2 = xpxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xpxVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            if (((Boolean) obj).booleanValue()) {
                ekrw ekrwVarE = xqi.a.e();
                ekrwVarE.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/stickytoolstone/scam/PenpalScamAlertCardUiAdapterImpl$createUiData$$inlined$map$1$2", "emit", 105, "PenpalScamAlertCardUiAdapterImpl.kt")).q("Scam alert card created.");
                dlaxVar = (dlax) this.b.h.a();
            } else {
                ekrw ekrwVarE2 = xqi.a.e();
                ekrwVarE2.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/conversation2/bottomcontent/stickytoolstone/scam/PenpalScamAlertCardUiAdapterImpl$createUiData$$inlined$map$1$2", "emit", 108, "PenpalScamAlertCardUiAdapterImpl.kt")).q("Scam alert card not shown because not eligible.");
                dlaxVar = null;
            }
            xpxVar.b = 1;
            if (fdpmVar.fO(dlaxVar, xpxVar) == fcylVar) {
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
