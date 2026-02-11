package defpackage;

import com.google.android.ims.rcsservice.chatsession.ChatSessionMessageEvent;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccqk implements ccql {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/e2ee/mls/incoming/MlsOnImdnVerifiedHandler");
    public final ciwi a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccqk(ciwi ciwiVar) {
        ciwiVar.getClass();
        this.a = ciwiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ccql
    public final Object a(ChatSessionMessageEvent chatSessionMessageEvent, cbqz cbqzVar, basd basdVar, elpg elpgVar, fcxy fcxyVar) throws Throwable {
        Object objB = b(basdVar, cbqzVar.d(), new ccqi(this, chatSessionMessageEvent, cbqzVar, basdVar, elpgVar, null), fcxyVar);
        return objB == fcyl.a ? objB : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(basd basdVar, boolean z, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        ccqj ccqjVar;
        if (fcxyVar instanceof ccqj) {
            ccqjVar = (ccqj) fcxyVar;
            int i = ccqjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccqjVar.c = i - Integer.MIN_VALUE;
            } else {
                ccqjVar = new ccqj(this, fcxyVar);
            }
        }
        Object obj = ccqjVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ccqjVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            ekrw ekrwVarE = b.e();
            ekrwVarE.X(eksq.a, "BugleE2eeMls");
            ekrd ekrdVar = (ekrd) ekrwVarE;
            ekrdVar.X(cqnc.e, basdVar.f());
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/e2ee/mls/incoming/MlsOnImdnVerifiedHandler", "withImdnProcessingLogged", 53, "MlsOnImdnVerifiedHandler.kt")).t("Start processing receipt... The receipt was encrypted: %b", Boolean.valueOf(z));
            ccqjVar.d = basdVar;
            ccqjVar.c = 1;
            if (fdapVar.invoke(ccqjVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            basdVar = ccqjVar.d;
            fctl.b(obj);
        }
        ekrw ekrwVarE2 = b.e();
        ekrwVarE2.X(eksq.a, "BugleE2eeMls");
        ekrd ekrdVar2 = (ekrd) ekrwVarE2;
        ekrdVar2.X(cqnc.e, basdVar.f());
        ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/e2ee/mls/incoming/MlsOnImdnVerifiedHandler", "withImdnProcessingLogged", 58, "MlsOnImdnVerifiedHandler.kt")).q("Completed receipt processing.");
        return fctx.a;
    }
}
