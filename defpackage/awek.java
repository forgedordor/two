package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class awek implements ehwh {
    private final eksp a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public awek(fdjx fdjxVar, byeq byeqVar, alrj alrjVar, fcsu fcsuVar) {
        fdjxVar.getClass();
        byeqVar.getClass();
        alrjVar.getClass();
        fcsuVar.getClass();
        this.a = eksp.c("BugleBCM");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehwh
    public final ListenableFuture a() {
        ((eksl) this.a.h()).q("ConversationDedupingSynclet skipping synclet run");
        eiju eijuVarE = eijx.e(null);
        eijuVarE.getClass();
        return eijuVarE;
    }
}
