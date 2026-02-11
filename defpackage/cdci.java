package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class cdci extends fcyz implements fdat {
    int a;
    final /* synthetic */ cdcf b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cdci(cdcf cdcfVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = cdcfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cdci) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x004e, code lost:
    
        if (r9 == r0) goto L15;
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
            return (Void) obj;
        }
        cdcf cdcfVar = this.b;
        if (!((cdio) cdcfVar.d.b()).a()) {
            ekrw ekrwVarH = cdcf.a.h();
            ekrwVarH.X(eksq.a, "BugleGDitto");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/fcm/impl/GaiaDittoPingRefreshHandler$refreshRegistration$1", "invokeSuspend", 63, "GaiaDittoPingRefreshHandler.kt")).q("Skip refresh registration");
            return null;
        }
        ekrw ekrwVarH2 = cdcf.a.h();
        ekrwVarH2.X(eksq.a, "BugleGDitto");
        ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/fcm/impl/GaiaDittoPingRefreshHandler$refreshRegistration$1", "invokeSuspend", 60, "GaiaDittoPingRefreshHandler.kt")).q("Start refresh registration");
        this.a = 1;
        obj = cdcfVar.b(this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        this.a = 2;
        obj = fdxs.c((ListenableFuture) obj, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cdci(this.b, fcxyVar);
    }
}
