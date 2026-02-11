package defpackage;

import com.google.android.apps.messaging.R;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class curo implements efzm {
    final /* synthetic */ curp a;
    private final fcsu b;
    private final fcsu c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public curo(curp curpVar, fcsu fcsuVar, fcsu fcsuVar2) {
        this.a = curpVar;
        this.b = fcsuVar;
        this.c = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efzm
    public final void a(efzk efzkVar) {
        auvw.k(lvk.a(this.a.a), null, null, new curm(this, efzkVar.a(), null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efzm
    public final void c(efyg efygVar) {
        ((abxv) this.b.b()).a(efygVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(efwo efwoVar, fcxy fcxyVar) {
        curl curlVar;
        if (fcxyVar instanceof curl) {
            curlVar = (curl) fcxyVar;
            int i = curlVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                curlVar.c = i - Integer.MIN_VALUE;
            } else {
                curlVar = new curl(this, fcxyVar);
            }
        }
        Object objC = curlVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = curlVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureC = ((egbf) this.c.b()).c(efwoVar);
            curlVar.c = 1;
            objC = fdxs.c(listenableFutureC, curlVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        egbe egbeVar = (egbe) objC;
        return Boolean.valueOf(egbeVar.c() == 2 && !fdbq.f(egbeVar.b().k, "pseudonymous"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v9, types: [gg] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(efwo efwoVar, fcxy fcxyVar) throws Throwable {
        curn curnVar;
        cg cgVar;
        curp curpVar;
        Object obj;
        Object obj2;
        Object obj3;
        dlsu dlsuVar;
        if (fcxyVar instanceof curn) {
            curnVar = (curn) fcxyVar;
            int i = curnVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                curnVar.g = i - Integer.MIN_VALUE;
            } else {
                curnVar = new curn(this, fcxyVar);
            }
        }
        Object objA = curnVar.e;
        fcyl fcylVar = fcyl.a;
        int i2 = curnVar.g;
        if (i2 == 0) {
            fctl.b(objA);
            curp curpVar2 = this.a;
            cgVar = new cg(curpVar2.a.a());
            curq curqVar = new curq();
            eyhj.e(curqVar);
            ehok.b(curqVar, efwoVar);
            cgVar.D(R.id.hqms_preference_fragment_container, curqVar);
            ListenableFuture listenableFutureB = ((egej) curpVar2.d.b()).b(efwoVar);
            curnVar.a = efwoVar;
            curnVar.b = curpVar2;
            curnVar.c = cgVar;
            curnVar.d = cgVar;
            curnVar.g = 1;
            Object objC = fdxs.c(listenableFutureB, curnVar);
            if (objC != fcylVar) {
                curpVar = curpVar2;
                objA = objC;
                obj = cgVar;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dlsuVar = (dlsu) curnVar.d;
            obj3 = curnVar.c;
            obj = (gg) curnVar.b;
            obj2 = curnVar.a;
            fctl.b(objA);
            if (objA != null) {
                dlsuVar = null;
            }
            if (dlsuVar != null) {
                cury curyVar = new cury();
                eyhj.e(curyVar);
                ehok.b(curyVar, (efwo) obj2);
                ((gg) obj3).D(R.id.hqms_settings_gaia_card_container, curyVar);
            }
            ((gg) obj).c();
            return fctx.a;
        }
        ?? r9 = (gg) curnVar.d;
        obj = curnVar.c;
        curpVar = (curp) curnVar.b;
        ?? r5 = curnVar.a;
        fctl.b(objA);
        cgVar = r9;
        efwoVar = r5;
        String str = (String) objA;
        if (str != null) {
            dlsu dlsuVar2 = new dlsu(str);
            dopm dopmVar = (dopm) curpVar.c.b();
            curnVar.a = efwoVar;
            curnVar.b = obj;
            curnVar.c = cgVar;
            curnVar.d = dlsuVar2;
            curnVar.g = 2;
            objA = dopmVar.a(dlsuVar2, curnVar);
            if (objA != fcylVar) {
                obj2 = efwoVar;
                obj3 = cgVar;
                dlsuVar = dlsuVar2;
                if (objA != null) {
                }
                if (dlsuVar != null) {
                }
            }
            return fcylVar;
        }
        ((gg) obj).c();
        return fctx.a;
    }

    @Override // defpackage.efzm
    public final /* synthetic */ void b() {
    }

    @Override // defpackage.efzm
    public final /* synthetic */ void d() {
    }
}
