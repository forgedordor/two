package defpackage;

import defpackage.bvot;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bvoy extends fcyz implements fdat {
    int a;
    final /* synthetic */ egbv b;
    final /* synthetic */ bvot c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bvoy(egbv egbvVar, bvot bvotVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = egbvVar;
        this.c = bvotVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bvoy) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0049, code lost:
    
        if (r9 == r0) goto L18;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
        } catch (bvpp e) {
            this.c.g("Bugle.Gaia.Pairing.Disabled.When.Removing.Account.Failure.Count", e);
        } catch (Throwable th) {
            this.c.h("Bugle.Gaia.Pairing.Disabled.When.Removing.Account.Failure.Count", th);
        }
        if (i == 0) {
            fctl.b(obj);
            bvpo bvpoVar = bvpp.a;
            efwo efwoVar = ((egdc) this.b).a;
            bvox bvoxVar = new bvox(this.c, null);
            this.a = 1;
            obj = bvpoVar.a(efwoVar, 4, bvoxVar, this);
            if (obj == fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            if (((Boolean) obj).booleanValue()) {
                bvot bvotVar = this.c;
                ((ains) bvotVar.c.b()).c("Bugle.Gaia.Pairing.Disabled.When.Removing.Account.Success.Count");
                ekrw ekrwVarH = bvotVar.f.h();
                ekrwVarH.X(eksq.a, "BugleGDitto");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingOptOutManagerImpl$optOutFromGaiaPairing$3", "invokeSuspend", 148, "GaiaDevicePairingOptOutManagerImpl.kt")).q("Successfully disabled Gaia device pairing");
            }
            return fctx.a;
        }
        fctl.b(obj);
        eiju eijuVarL = ((bvot.a) obj).aI().l(this.b);
        this.a = 2;
        obj = fdxs.c(eijuVarL, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new bvoy(this.b, this.c, fcxyVar);
    }
}
