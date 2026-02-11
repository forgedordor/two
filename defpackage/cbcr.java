package defpackage;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import java.util.Iterator;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbcr {
    public static final cczv a = cdag.k(cdag.b, "network_callback_no_network_timeout_millis", 400);
    public final askl b;
    public final fduf c;
    public final fdue d;
    private final cbcq e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cbcr(ConnectivityManager connectivityManager, askl asklVar, fdjx fdjxVar) {
        connectivityManager.getClass();
        fdjxVar.getClass();
        this.b = asklVar;
        this.c = fdvf.a(fcvp.a);
        this.d = fdun.e(1, 0, 0, 6);
        cbcq cbcqVar = new cbcq(this, connectivityManager);
        this.e = cbcqVar;
        connectivityManager.registerDefaultNetworkCallback(cbcqVar);
        auvw.k(fdjxVar, null, null, new cbcm(this, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        if (r6 == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        cbcn cbcnVar;
        if (fcxyVar instanceof cbcn) {
            cbcnVar = (cbcn) fcxyVar;
            int i = cbcnVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbcnVar.c = i - Integer.MIN_VALUE;
            } else {
                cbcnVar = new cbcn(this, fcxyVar);
            }
        }
        Object objA = cbcnVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cbcnVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fdue fdueVar = this.d;
            cbcnVar.c = 1;
            if (fdtc.a(fdueVar, cbcnVar) != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            return Boolean.valueOf(!((Map) objA).isEmpty());
        }
        fctl.b(objA);
        fduf fdufVar = this.c;
        cbcnVar.c = 2;
        objA = fdtc.a(fdufVar, cbcnVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        if (r6 != r1) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        cbco cbcoVar;
        if (fcxyVar instanceof cbco) {
            cbcoVar = (cbco) fcxyVar;
            int i = cbcoVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbcoVar.c = i - Integer.MIN_VALUE;
            } else {
                cbcoVar = new cbco(this, fcxyVar);
            }
        }
        Object objA = cbcoVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cbcoVar.c;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objA);
            fdue fdueVar = this.d;
            cbcoVar.c = 1;
            if (fdtc.a(fdueVar, cbcoVar) != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            Map map = (Map) objA;
            if (map.isEmpty()) {
                z = false;
            } else {
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    if (((NetworkCapabilities) ((Map.Entry) it.next()).getValue()).hasCapability(18)) {
                        break;
                    }
                }
                z = false;
            }
            return Boolean.valueOf(z);
        }
        fctl.b(objA);
        fduf fdufVar = this.c;
        cbcoVar.c = 2;
        objA = fdtc.a(fdufVar, cbcoVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        if (r6 != r1) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        cbcp cbcpVar;
        if (fcxyVar instanceof cbcp) {
            cbcpVar = (cbcp) fcxyVar;
            int i = cbcpVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbcpVar.c = i - Integer.MIN_VALUE;
            } else {
                cbcpVar = new cbcp(this, fcxyVar);
            }
        }
        Object objA = cbcpVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cbcpVar.c;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objA);
            fdue fdueVar = this.d;
            cbcpVar.c = 1;
            if (fdtc.a(fdueVar, cbcpVar) != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            Map map = (Map) objA;
            if (map.isEmpty()) {
                z = false;
            } else {
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    if (((NetworkCapabilities) ((Map.Entry) it.next()).getValue()).hasCapability(11)) {
                        break;
                    }
                }
                z = false;
            }
            return Boolean.valueOf(z);
        }
        fctl.b(objA);
        fduf fdufVar = this.c;
        cbcpVar.c = 2;
        objA = fdtc.a(fdufVar, cbcpVar);
    }
}
