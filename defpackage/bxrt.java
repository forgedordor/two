package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bxrt extends fcyz implements fdat {
    int a;
    final /* synthetic */ bxrv b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bxrt(fcxy fcxyVar, bxrv bxrvVar) {
        super(2, fcxyVar);
        this.b = bxrvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bxrt) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0059, code lost:
    
        if (defpackage.fdxs.c(r7, r6) == r0) goto L13;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return true;
        }
        ekrw ekrwVarH = bxrv.a.h();
        ekrwVarH.X(eksq.a, "BugleSearch");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/search/appsearch/AppSearchIndexerImpl$removeAll$$inlined$sequenceAsyncPropagatingLegacy$1", "invokeSuspend", 98, "AppSearchIndexerImpl.kt")).q("Remove all indexables from AppSearch database.");
        bxtq bxtqVar = (bxtq) this.b.b.b();
        this.a = 1;
        obj = bxtqVar.a(this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        ListenableFuture listenableFutureD = ((dvbf) obj).d(new agt().a());
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        bxrt bxrtVar = new bxrt(fcxyVar, this.b);
        bxrtVar.c = obj;
        return bxrtVar;
    }
}
