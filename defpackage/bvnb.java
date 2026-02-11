package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bvnb extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ bvmw c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bvnb(bvmw bvmwVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = bvmwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bvnb) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009d  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        String str;
        Object obj2 = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            bvmw bvmwVar = this.c;
            ListenableFuture listenableFutureC = ((egbf) bvmwVar.b.b()).c(bvmwVar.a);
            this.b = 1;
            obj = fdxs.c(listenableFutureC, this);
            if (obj != obj2) {
            }
            return obj2;
        }
        if (i != 1) {
            obj2 = this.a;
            fctl.b(obj);
            str = (String) obj;
            if (str != null && str.length() > 0) {
                if (!fdbq.f(str, obj2)) {
                    bvmw bvmwVar2 = this.c;
                    ekrw ekrwVarH = bvmwVar2.l.h();
                    ekrwVarH.X(eksq.a, "BugleGDitto");
                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl$enablePairing$1", "invokeSuspend", 455, "GaiaDevicePairingManagerDelegateImpl.kt")).t("No need to enable the Gaia pairing, as it is already on, accountId = %s", bvmwVar2.a.toString());
                    return str;
                }
                bvmw bvmwVar3 = this.c;
                ekrw ekrwVarJ = bvmwVar3.l.j();
                ekrwVarJ.X(eksq.a, "BugleGDitto");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl$enablePairing$1", "invokeSuspend", 463, "GaiaDevicePairingManagerDelegateImpl.kt")).t("Enable the Gaia pairing for another account, accountId = %s", bvmwVar3.a.toString());
            }
            bvmw bvmwVar4 = this.c;
            ((bvll) bvmwVar4.c.b()).n((String) obj2);
            ekrw ekrwVarH2 = bvmwVar4.l.h();
            ekrwVarH2.X(eksq.a, "BugleGDitto");
            ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl$enablePairing$1", "invokeSuspend", 470, "GaiaDevicePairingManagerDelegateImpl.kt")).q("Gaia device pairing has been enabled");
            return obj2;
        }
        fctl.b(obj);
        egbe egbeVar = (egbe) obj;
        if (fdbq.f(egbeVar.b().k, "pseudonymous")) {
            return null;
        }
        String str2 = egbeVar.b().g;
        str2.getClass();
        eiju eijuVarE = ((bvll) this.c.c.b()).e();
        this.a = str2;
        this.b = 2;
        Object objC = fdxs.c(eijuVarE, this);
        if (objC != obj2) {
            obj2 = str2;
            obj = objC;
            str = (String) obj;
            if (str != null) {
                if (!fdbq.f(str, obj2)) {
                }
            }
            bvmw bvmwVar42 = this.c;
            ((bvll) bvmwVar42.c.b()).n((String) obj2);
            ekrw ekrwVarH22 = bvmwVar42.l.h();
            ekrwVarH22.X(eksq.a, "BugleGDitto");
            ((ekrd) ekrwVarH22.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl$enablePairing$1", "invokeSuspend", 470, "GaiaDevicePairingManagerDelegateImpl.kt")).q("Gaia device pairing has been enabled");
        }
        return obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new bvnb(this.c, fcxyVar);
    }
}
