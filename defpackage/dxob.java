package defpackage;

import android.os.Bundle;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxob implements dxml {
    private static final eksp b = eksp.c("GnpSdk");
    public final long a;
    private final fcsu c;
    private final dxgy d;
    private final dxmn e;
    private final String f;
    private final dxpd g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxob(fcsu fcsuVar, dxgy dxgyVar, dxpd dxpdVar, dxmn dxmnVar) {
        fcsuVar.getClass();
        dxmnVar.getClass();
        this.c = fcsuVar;
        this.d = dxgyVar;
        this.g = dxpdVar;
        this.e = dxmnVar;
        this.f = "GNP_PERIODIC_REGISTRATION";
        this.a = ((dxgw) dxgyVar).g * 86400 * 1000;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxml
    public final int a() {
        return 17;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxml
    public final long b() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxml
    public final Long c() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0073, code lost:
    
        if (r6.b(17, r5) == r0) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dxml
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Bundle bundle, fcxy fcxyVar) throws Throwable {
        dxoa dxoaVar;
        if (fcxyVar instanceof dxoa) {
            dxoaVar = (dxoa) fcxyVar;
            int i = dxoaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxoaVar.c = i - Integer.MIN_VALUE;
            } else {
                dxoaVar = new dxoa(this, fcxyVar);
            }
        }
        Object obj = dxoaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dxoaVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            b.o().q("Executing GnpPeriodicRegistrationJob");
            if (this.g.f() != 2 || ((dxgw) this.d).g == 0) {
                dxmn dxmnVar = this.e;
                dxoaVar.c = 1;
            } else {
                dxvy dxvyVar = (dxvy) this.c.b();
                evjz evjzVar = evjz.PERIODIC_REGISTRATION;
                dxoaVar.c = 2;
                Object objA = dxvyVar.a(evjzVar, dxoaVar);
                if (objA != fcylVar) {
                    return objA;
                }
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return obj;
        }
        fctl.b(obj);
        return new dxfx(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxml
    public final String e() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxml
    public final boolean f() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxml
    public final boolean g() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxml
    public final int h() {
        return 1;
    }
}
