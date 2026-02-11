package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bvol extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ bvoq c;
    final /* synthetic */ efwo d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bvol(bvoq bvoqVar, efwo efwoVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = bvoqVar;
        this.d = efwoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bvol) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:51:0x0135 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:52:0x0012 */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0112, code lost:
    
        if (r14.g(false, r4, r13) == r0) goto L49;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0103 A[Catch: all -> 0x0029, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0029, blocks: (B:12:0x0024, B:43:0x0103), top: B:52:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0148 A[RETURN] */
    /* JADX WARN: Type inference failed for: r14v24, types: [bvoq] */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6, types: [egbe, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        fcyl fcylVar = fcyl.a;
        ?? r1 = this.b;
        try {
        } catch (Throwable th) {
            ekrw ekrwVarJ = this.c.i.j();
            ekrwVarJ.X(eksq.a, "BugleGDitto");
            ((ekrd) ((ekrd) ekrwVarJ).g(th).h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerImpl$optInAndFetchPairingSettings$1$loadData$1", "invokeSuspend", 144, "GaiaDevicePairingManagerImpl.kt")).q("Error when opting in Gaia device pairing");
        }
        if (r1 == 0) {
            fctl.b(obj);
            ListenableFuture listenableFutureC = ((egbf) this.c.b.b()).c(this.d);
            this.b = 1;
            obj = fdxs.c(listenableFutureC, this);
            if (obj != fcylVar) {
            }
        }
        if (r1 != 1) {
            if (r1 == 2) {
                fctl.b(obj);
                return obj;
            }
            if (r1 != 3) {
                if (r1 == 4) {
                    fctl.b(obj);
                    return obj;
                }
                if (r1 != 5) {
                    fctl.b(obj);
                    return obj;
                }
                Object obj3 = this.a;
                fctl.b(obj);
                r1 = obj3;
                bvoq bvoqVar = this.c;
                r1.getClass();
                this.a = null;
                this.b = 6;
                Object objG = bvoqVar.g((egbe) r1, this);
                return objG != fcylVar ? fcylVar : objG;
            }
            Object obj4 = this.a;
            fctl.b(obj);
            obj2 = obj4;
            if (((Boolean) obj).booleanValue()) {
                bvmv bvmvVar = this.c.f;
                bvpe bvpeVar = bvpe.c;
                this.a = obj2;
                this.b = 5;
                r1 = obj2;
            } else {
                bvoq bvoqVar2 = this.c;
                ekrw ekrwVarH = bvoqVar2.i.h();
                ekrwVarH.X(eksq.a, "BugleGDitto");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerImpl$optInAndFetchPairingSettings$1$loadData$1", "invokeSuspend", 135, "GaiaDevicePairingManagerImpl.kt")).q("No need to re-enable Gaia pairing.");
                obj2.getClass();
                this.a = null;
                this.b = 4;
                Object objG2 = bvoqVar2.g((egbe) obj2, this);
                if (objG2 != fcylVar) {
                    return objG2;
                }
            }
        }
        fctl.b(obj);
        r1 = (egbe) obj;
        if (fdbq.f(r1.b().k, "pseudonymous")) {
            ?? r14 = this.c;
            ekrw ekrwVarH2 = r14.i.h();
            ekrwVarH2.X(eksq.a, "BugleGDitto");
            ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerImpl$optInAndFetchPairingSettings$1$loadData$1", "invokeSuspend", 124, "GaiaDevicePairingManagerImpl.kt")).q("No need to enable Gaia pairing for the pseudonymous account.");
            r1.getClass();
            this.b = 2;
            Object objG3 = r14.g(r1, this);
            if (objG3 != fcylVar) {
                return objG3;
            }
        } else {
            bvoq bvoqVar3 = this.c;
            if (bvoqVar3.j.getAndSet(true)) {
                ekrw ekrwVarH3 = bvoqVar3.i.h();
                ekrwVarH3.X(eksq.a, "BugleGDitto");
                ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerImpl$optInAndFetchPairingSettings$1$loadData$1", "invokeSuspend", 130, "GaiaDevicePairingManagerImpl.kt")).q("Skipping opting in Gaia device pairing as it has been executed before");
                bvoq bvoqVar4 = this.c;
                r1.getClass();
                this.a = null;
                this.b = 6;
                Object objG4 = bvoqVar4.g((egbe) r1, this);
                if (objG4 != fcylVar) {
                }
            } else {
                String str = r1.b().g;
                str.getClass();
                this.a = r1;
                this.b = 3;
                obj = bvoqVar3.f.f(str, this);
                obj2 = r1;
                if (obj != fcylVar) {
                    if (((Boolean) obj).booleanValue()) {
                    }
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new bvol(this.c, this.d, fcxyVar);
    }
}
