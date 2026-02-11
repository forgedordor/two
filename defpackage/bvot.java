package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bvot implements bvos {
    public final fcsu a;
    public final egej b;
    public final fcsu c;
    public final fcsu d;
    public final cqce e;
    public final ekrg f;
    private final Context g;
    private final fdjx h;

    /* compiled from: PG */
    public interface a {
        bvmv aI();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bvot(Context context, fdjx fdjxVar, fcsu fcsuVar, egej egejVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        context.getClass();
        fdjxVar.getClass();
        fcsuVar.getClass();
        egejVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        this.g = context;
        this.h = fdjxVar;
        this.a = fcsuVar;
        this.b = egejVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
        this.e = cqce.g("BugleGDitto", "GaiaDevicePairingOptOutManagerImpl");
        this.f = ekrg.c("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingOptOutManagerImpl");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvos
    public final eiju a() {
        return auvw.c(this.h, fcyi.a, fdjz.a, new bvou(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvos
    public final eiju b(efwo efwoVar) {
        efwoVar.getClass();
        return auvw.c(this.h, fcyi.a, fdjz.a, new bvow(efwoVar, this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvos
    public final eiju c(egbv egbvVar) {
        return auvw.c(this.h, fcyi.a, fdjz.a, new bvoy(egbvVar, this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvos
    public final eiju d(efwo efwoVar) {
        return auvw.c(this.h, fcyi.a, fdjz.a, new bvpd(this, efwoVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final a e(efwo efwoVar) {
        Object objA = ehlh.a(this.g, a.class, efwoVar);
        objA.getClass();
        return (a) objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0078, code lost:
    
        if (r11.k(4, r10, true, r0) != r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(String str, fcxy fcxyVar) throws Throwable {
        bvoz bvozVar;
        if (fcxyVar instanceof bvoz) {
            bvozVar = (bvoz) fcxyVar;
            int i = bvozVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvozVar.c = i - Integer.MIN_VALUE;
            } else {
                bvozVar = new bvoz(this, fcxyVar);
            }
        }
        Object objA = bvozVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bvozVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            bvpo bvpoVar = bvpp.a;
            bvpa bvpaVar = new bvpa(this, null);
            bvozVar.d = str;
            bvozVar.c = 1;
            objA = bvpoVar.a(str, 3, bvpaVar, bvozVar);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 == 1) {
            str = bvozVar.d;
            fctl.b(objA);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objA);
                return fctx.a;
            }
            str = bvozVar.d;
            fctl.b(objA);
            bvmv bvmvVarAI = ((a) objA).aI();
            bvozVar.d = null;
            bvozVar.c = 3;
        }
        bvpo bvpoVar2 = bvpp.a;
        bvpb bvpbVar = new bvpb(this, null);
        bvozVar.d = str;
        bvozVar.c = 2;
        objA = bvpoVar2.a((efwo) objA, 4, bvpbVar, bvozVar);
        if (objA != fcylVar) {
            bvmv bvmvVarAI2 = ((a) objA).aI();
            bvozVar.d = null;
            bvozVar.c = 3;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(String str, bvpp bvppVar) {
        this.e.s("GaiaPairingOptOutException while opting out Gaia device pairing", bvppVar);
        fcsu fcsuVar = this.c;
        ((ains) fcsuVar.b()).e("Bugle.Gaia.Pairing.Disabled.Count", 2);
        ains ainsVar = (ains) fcsuVar.b();
        int i = bvppVar.b;
        if (i == 0) {
            throw null;
        }
        ainsVar.e(str, i - 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(String str, Throwable th) {
        this.e.s("Unknown error while opting out Gaia device pairing", th);
        fcsu fcsuVar = this.c;
        ((ains) fcsuVar.b()).e("Bugle.Gaia.Pairing.Disabled.Count", 2);
        ((ains) fcsuVar.b()).e(str, 0);
    }
}
