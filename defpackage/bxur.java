package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.datamodel.search.common.SearchQuery;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bxur implements bxun {
    public final fcsu a;
    private final fcsu b;
    private final fdjx c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bxur(fcsu fcsuVar, fcsu fcsuVar2, fdjx fdjxVar) {
        fcsuVar2.getClass();
        fdjxVar.getClass();
        this.b = fcsuVar;
        this.a = fcsuVar2;
        this.c = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0086, code lost:
    
        if (r9 == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.bxun
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ConversationId conversationId, String str, fcxy fcxyVar) throws Throwable {
        bxuq bxuqVar;
        if (fcxyVar instanceof bxuq) {
            bxuqVar = (bxuq) fcxyVar;
            int i = bxuqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bxuqVar.c = i - Integer.MIN_VALUE;
            } else {
                bxuqVar = new bxuq(this, fcxyVar);
            }
        }
        Object objC = bxuqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bxuqVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureA = ((bxwy) this.b.b()).a(SearchQuery.d(ekgb.s(new SearchQuery.FreeTextSearchFilter(str), new SearchQuery.ConversationSearchFilter(barn.b(conversationId.b())))));
            listenableFutureA.getClass();
            bxuqVar.c = 1;
            objC = fdxs.c(listenableFutureA, bxuqVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            objC.getClass();
            return objC;
        }
        fctl.b(objC);
        fdjx fdjxVar = this.c;
        fcyi fcyiVar = fcyi.a;
        fdkf fdkfVarB = fdin.b(fdjxVar, eicg.a(fcyiVar), fdjz.a, new bxup(null, this, (bxwf) objC));
        bxuqVar.c = 2;
        objC = fdkfVarB.c(bxuqVar);
    }
}
