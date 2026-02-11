package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cenl extends fcyz implements fdat {
    int a;
    final /* synthetic */ ceno b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cenl(fcxy fcxyVar, ceno cenoVar) {
        super(2, fcxyVar);
        this.b = cenoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cenl) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0063, code lost:
    
        if (r7 == r0) goto L15;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2 = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return fctx.a;
        }
        ekrw ekrwVarH = ceno.a.h();
        ekrwVarH.X(eksq.a, "BugleNetwork");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/net/TachyonTachygramBindDelegate$bindTachygramChannels$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 45, "TachyonTachygramBindDelegate.kt")).q("Start tachygram channels binding.");
        ListenableFuture listenableFutureG = ((dggw) this.b.e.b()).g();
        listenableFutureG.getClass();
        this.a = 1;
        if (fdxs.c(listenableFutureG, this) != obj2) {
        }
        return obj2;
        ceno cenoVar = this.b;
        this.a = 2;
        Object objA = fdin.a(eicg.a(cenoVar.d), new cenk(null, cenoVar), this);
        if (objA != obj2) {
            objA = fctx.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cenl cenlVar = new cenl(fcxyVar, this.b);
        cenlVar.c = obj;
        return cenlVar;
    }
}
