package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bvok extends fcyz implements fdat {
    int a;
    final /* synthetic */ bvoq b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bvok(bvoq bvoqVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = bvoqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bvok) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x005b, code lost:
    
        if (r10 == r0) goto L17;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            bvoq bvoqVar = this.b;
            ekrw ekrwVarE = bvoqVar.i.e();
            ekrwVarE.X(eksq.a, "BugleGDitto");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerImpl$handleClickSwitchToGaia$1", "invokeSuspend", 81, "GaiaDevicePairingManagerImpl.kt")).q("re-enable auto-enable gaia pairing.");
            eiju eijuVarK = ((bvll) bvoqVar.c.b()).k(false);
            this.a = 1;
            if (fdxs.c(eijuVarK, this) != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
        }
        if (fdbq.f(((egbe) obj).b().k, "pseudonymous")) {
            ekrw ekrwVarH = this.b.i.h();
            ekrwVarH.X(eksq.a, "BugleGDitto");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerImpl$handleClickSwitchToGaia$1", "invokeSuspend", 86, "GaiaDevicePairingManagerImpl.kt")).q("No GAIA account is signed in.");
            return false;
        }
        ekrw ekrwVarH2 = this.b.i.h();
        ekrwVarH2.X(eksq.a, "BugleGDitto");
        ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerImpl$handleClickSwitchToGaia$1", "invokeSuspend", 89, "GaiaDevicePairingManagerImpl.kt")).q("GAIA account has signed in.");
        return true;
        bvoq bvoqVar2 = this.b;
        ListenableFuture listenableFutureC = ((egbf) bvoqVar2.b.b()).c(bvoqVar2.a);
        this.a = 2;
        obj = fdxs.c(listenableFutureC, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new bvok(this.b, fcxyVar);
    }
}
