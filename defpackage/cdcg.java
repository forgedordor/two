package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cdcg extends fcyz implements fdat {
    int a;
    final /* synthetic */ cdcf b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cdcg(fcxy fcxyVar, cdcf cdcfVar) {
        super(2, fcxyVar);
        this.b = cdcfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cdcg) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009d A[Catch: egdj -> 0x0022, PHI: r11
      0x009d: PHI (r11v27 java.lang.Object) = (r11v26 java.lang.Object), (r11v0 java.lang.Object) binds: [B:24:0x009a, B:8:0x001d] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {egdj -> 0x0022, blocks: (B:7:0x0018, B:29:0x00ae, B:8:0x001d, B:26:0x009d, B:23:0x0086), top: B:35:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ad  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        bvll bvllVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
        } catch (egdj e) {
            ekrw ekrwVarJ = cdcf.a.j();
            ekrwVarJ.X(eksq.a, "BugleGDitto");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/fcm/impl/GaiaDittoPingRefreshHandler$refresh$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 82, "GaiaDittoPingRefreshHandler.kt")).q("Skip refresh registration for GDitto");
        }
        if (i == 0) {
            fctl.b(obj);
            bvllVar = (bvll) this.b.b.b();
            eiju eijuVarJ = bvllVar.j();
            this.c = bvllVar;
            this.a = 1;
            obj = fdxs.c(eijuVarJ, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i == 2) {
                fctl.b(obj);
                ListenableFuture listenableFutureC = ((egej) this.b.c.b()).c((String) obj);
                this.a = 3;
                obj = fdxs.c(listenableFutureC, this);
                if (obj == fcylVar) {
                    efwo efwoVar = (efwo) obj;
                    cdcf cdcfVar = this.b;
                    efwoVar.getClass();
                    this.a = 4;
                    obj = cdcfVar.c(efwoVar, this);
                    if (obj == fcylVar) {
                    }
                    ekrw ekrwVarH = cdcf.a.h();
                    ekrwVarH.X(eksq.a, "BugleGDitto");
                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/fcm/impl/GaiaDittoPingRefreshHandler$refresh$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 80, "GaiaDittoPingRefreshHandler.kt")).q("Refreshed registration for GDitto");
                    return eijx.e(null);
                }
                return fcylVar;
            }
            if (i != 3) {
                fctl.b(obj);
                ekrw ekrwVarH2 = cdcf.a.h();
                ekrwVarH2.X(eksq.a, "BugleGDitto");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/fcm/impl/GaiaDittoPingRefreshHandler$refresh$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 80, "GaiaDittoPingRefreshHandler.kt")).q("Refreshed registration for GDitto");
                return eijx.e(null);
            }
            fctl.b(obj);
            efwo efwoVar2 = (efwo) obj;
            cdcf cdcfVar2 = this.b;
            efwoVar2.getClass();
            this.a = 4;
            obj = cdcfVar2.c(efwoVar2, this);
            if (obj == fcylVar) {
                return fcylVar;
            }
            ekrw ekrwVarH22 = cdcf.a.h();
            ekrwVarH22.X(eksq.a, "BugleGDitto");
            ((ekrd) ekrwVarH22.h("com/google/android/apps/messaging/shared/fcm/impl/GaiaDittoPingRefreshHandler$refresh$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 80, "GaiaDittoPingRefreshHandler.kt")).q("Refreshed registration for GDitto");
            return eijx.e(null);
        }
        bvllVar = (bvll) this.c;
        fctl.b(obj);
        if (!((Boolean) obj).booleanValue()) {
            ekrw ekrwVarH3 = cdcf.a.h();
            ekrwVarH3.X(eksq.a, "BugleGDitto");
            ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/fcm/impl/GaiaDittoPingRefreshHandler$refresh$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 73, "GaiaDittoPingRefreshHandler.kt")).q("Gaia pairing not available for GDitto");
            return eijx.e(null);
        }
        eiju eijuVarE = bvllVar.e();
        this.c = null;
        this.a = 2;
        obj = fdxs.c(eijuVarE, this);
        if (obj != fcylVar) {
            ListenableFuture listenableFutureC2 = ((egej) this.b.c.b()).c((String) obj);
            this.a = 3;
            obj = fdxs.c(listenableFutureC2, this);
            if (obj == fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cdcg cdcgVar = new cdcg(fcxyVar, this.b);
        cdcgVar.c = obj;
        return cdcgVar;
    }
}
