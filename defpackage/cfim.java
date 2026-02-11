package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cfim extends fcyz implements fdat {
    int a;
    final /* synthetic */ cfik b;
    final /* synthetic */ Object c;
    final /* synthetic */ ezol d;
    final /* synthetic */ fdap e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cfim(fcxy fcxyVar, cfik cfikVar, Object obj, ezol ezolVar, fdap fdapVar) {
        super(2, fcxyVar);
        this.b = cfikVar;
        this.c = obj;
        this.d = ezolVar;
        this.e = fdapVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cfim) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00e5, code lost:
    
        if (r9 != r0) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a0  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ezol ezolVar;
        String str;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            eiju eijuVarJ = this.b.d.j();
            this.a = 1;
            obj = fdxs.c(eijuVarJ, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        fctl.b(obj);
        if (i != 1) {
            if (i == 2) {
            }
            fdap fdapVar = this.e;
            efwo efwoVar = (efwo) obj;
            efwoVar.getClass();
            return fdapVar.invoke(efwoVar);
        }
        ezolVar = this.d;
        str = (String) obj;
        if (ezolVar == null && !str.equals(ezolVar.c)) {
            ekrw ekrwVarH = this.b.g.h();
            ekrwVarH.X(eksq.a, "BugleGDitto");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/net/handler/bindhandler/GaiaDittoBindManagerImpl$doWorkIfChecksPassAsync$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 209, "GaiaDittoBindManagerImpl.kt")).q("Gaia pairing email and receiver id don't match for GDitto");
            eiju eijuVarE = eijx.e(this.c);
            eijuVarE.getClass();
            return eijuVarE;
        }
        if (ezolVar == null) {
            cfik cfikVar = this.b;
            if (!((bvkr) cfikVar.f.b()).p(Optional.of(str))) {
                ekrw ekrwVarH2 = cfikVar.g.h();
                ekrwVarH2.X(eksq.a, "BugleGDitto");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/net/handler/bindhandler/GaiaDittoBindManagerImpl$doWorkIfChecksPassAsync$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 215, "GaiaDittoBindManagerImpl.kt")).q("no pairings found for GDitto");
                eiju eijuVarE2 = eijx.e(this.c);
                eijuVarE2.getClass();
                return eijuVarE2;
            }
        }
        ListenableFuture listenableFutureC = this.b.e.c(str);
        this.a = 3;
        obj = fdxs.c(listenableFutureC, this);
        if (!((Boolean) obj).booleanValue()) {
            ekrw ekrwVarH3 = this.b.g.h();
            ekrwVarH3.X(eksq.a, "BugleGDitto");
            ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/net/handler/bindhandler/GaiaDittoBindManagerImpl$doWorkIfChecksPassAsync$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 204, "GaiaDittoBindManagerImpl.kt")).q("Gaia pairing not available for GDitto");
            eiju eijuVarE3 = eijx.e(this.c);
            eijuVarE3.getClass();
            return eijuVarE3;
        }
        eiju eijuVarE4 = this.b.d.e();
        this.a = 2;
        obj = fdxs.c(eijuVarE4, this);
        if (obj != fcylVar) {
            ezolVar = this.d;
            str = (String) obj;
            if (ezolVar == null) {
            }
            if (ezolVar == null) {
            }
            ListenableFuture listenableFutureC2 = this.b.e.c(str);
            this.a = 3;
            obj = fdxs.c(listenableFutureC2, this);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cfim cfimVar = new cfim(fcxyVar, this.b, this.c, this.d, this.e);
        cfimVar.f = obj;
        return cfimVar;
    }
}
