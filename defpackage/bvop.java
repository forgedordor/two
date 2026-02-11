package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bvop extends fcyz implements fdat {
    int a;
    final /* synthetic */ bvoq b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bvop(bvoq bvoqVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = bvoqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bvop) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0100, code lost:
    
        if (defpackage.fdxs.c(r15, r14) == r0) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00cb  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        eiju eijuVarC;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
            if (i == 0) {
                fctl.b(obj);
                bvoq bvoqVar = this.b;
                ListenableFuture listenableFutureC = ((egbf) bvoqVar.b.b()).c(bvoqVar.a);
                this.a = 1;
                obj = fdxs.c(listenableFutureC, this);
                if (obj != fcylVar) {
                }
                return fcylVar;
            }
            if (i == 1) {
                fctl.b(obj);
            } else {
                if (i == 2) {
                    fctl.b(obj);
                    fcsu fcsuVar = this.b.g;
                    ((ains) fcsuVar.b()).e("Bugle.Gaia.Pairing.Disabled.Count", 1);
                    ((ains) fcsuVar.b()).c("Bugle.Gaia.Pairing.Disabled.When.Resetting.Primary.Device.Success.Count");
                    eijuVarC = ((bvll) this.b.c.b()).c();
                    this.a = 3;
                    if (fdxs.c(eijuVarC, this) != fcylVar) {
                    }
                    return fcylVar;
                }
                fctl.b(obj);
                if (i != 3) {
                    if (i == 4) {
                    }
                    ekrw ekrwVarH = this.b.i.h();
                    ekrwVarH.X(eksq.a, "BugleGDitto");
                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerImpl$resetPrimaryDevice$1", "invokeSuspend", 270, "GaiaDevicePairingManagerImpl.kt")).q("Successfully bind to Tachyon");
                    return fctx.a;
                }
                bvoq bvoqVar2 = this.b;
                ekrw ekrwVarH2 = bvoqVar2.i.h();
                ekrwVarH2.X(eksq.a, "BugleGDitto");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerImpl$resetPrimaryDevice$1", "invokeSuspend", 261, "GaiaDevicePairingManagerImpl.kt")).q("Local stored TachyonRegistrationTimestamp has been cleared out successfully");
                bvpe bvpeVar = bvpe.d;
                this.a = 4;
                if (bvoqVar2.f.g(true, bvpeVar, this) != fcylVar) {
                }
                return fcylVar;
                eiju eijuVarA = this.b.f.a();
                this.a = 5;
            }
            egbe egbeVar = (egbe) obj;
            if (fdbq.f(egbeVar.b().k, "pseudonymous")) {
                ekrw ekrwVarH3 = this.b.i.h();
                ekrwVarH3.X(eksq.a, "BugleGDitto");
                ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerImpl$resetPrimaryDevice$1", "invokeSuspend", 221, "GaiaDevicePairingManagerImpl.kt")).q("Cannot reset Gaia device pairing for pseudonymous account");
                return fctx.a;
            }
            bvoq bvoqVar3 = this.b;
            ((ains) bvoqVar3.g.b()).e("Bugle.Gaia.Pairing.Disabled.Count.By.Reasons", 6);
            String str = egbeVar.b().g;
            str.getClass();
            this.a = 2;
            if (bvoqVar3.i(str, this) != fcylVar) {
                fcsu fcsuVar2 = this.b.g;
                ((ains) fcsuVar2.b()).e("Bugle.Gaia.Pairing.Disabled.Count", 1);
                ((ains) fcsuVar2.b()).c("Bugle.Gaia.Pairing.Disabled.When.Resetting.Primary.Device.Success.Count");
                eijuVarC = ((bvll) this.b.c.b()).c();
                this.a = 3;
                if (fdxs.c(eijuVarC, this) != fcylVar) {
                }
            }
            return fcylVar;
        } catch (bvpp e) {
            this.b.j("Bugle.Gaia.Pairing.Disabled.When.Resetting.Primary.Device.Failure.Count", e);
            throw e;
        } catch (Throwable th) {
            this.b.k("Bugle.Gaia.Pairing.Disabled.When.Resetting.Primary.Device.Failure.Count", th);
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new bvop(this.b, fcxyVar);
    }
}
