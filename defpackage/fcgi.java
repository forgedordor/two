package defpackage;

import io.grpc.Status;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fcgi extends fbrq {
    final fcgf a;
    final fbru b;
    final /* synthetic */ fcgx c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcgi(fcgx fcgxVar, fcgf fcgfVar, fbru fbruVar) {
        this.c = fcgxVar;
        this.a = fcgfVar;
        fbruVar.getClass();
        this.b = fbruVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01dd  */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, java.util.List] */
    @Override // defpackage.fbrq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Status a(fbrs fbrsVar) throws fbzt {
        fchk fchkVar;
        Object obj;
        fcgx fcgxVar = this.c;
        fcgxVar.m.d();
        if (fcgxVar.s != this.b) {
            return Status.b;
        }
        fbte fbteVar = fbrsVar.a;
        if (!fbteVar.d()) {
            d(fbteVar.a());
            return fbteVar.a();
        }
        Object objC = fbteVar.c();
        fbnf fbnfVar = fcgxVar.H;
        fbmw fbmwVar = fbrsVar.b;
        fbnfVar.b(1, "Resolved address: {0}, config={1}", objC, fbmwVar);
        if (fcgxVar.U != 2) {
            fbnfVar.b(2, "Address resolved: {0}", objC);
            fcgxVar.U = 2;
        }
        fbro fbroVar = fbrsVar.c;
        fbpk fbpkVar = (fbpk) fbmwVar.a(fbpk.a);
        fchk fchkVar2 = (fbroVar == null || (obj = fbroVar.b) == null) ? null : (fchk) obj;
        Status status = fbroVar != null ? fbroVar.a : null;
        if (fcgxVar.N) {
            if (fchkVar2 == null) {
                fchkVar2 = fcgxVar.L;
                if (fchkVar2 != null) {
                    fcgxVar.J.d(fchkVar2.a());
                    fbnfVar.a(2, "Received no service config, using default service config");
                } else if (status == null) {
                    fcgr fcgrVar = fcgxVar.J;
                    fchkVar2 = fcgx.d;
                    fcgrVar.d(null);
                } else {
                    if (!fcgxVar.M) {
                        fbnfVar.a(2, "Fallback to error due to invalid first service config without default config");
                        Status status2 = fbroVar.a;
                        b(status2);
                        return status2;
                    }
                    fchkVar2 = fcgxVar.K;
                }
            } else if (fbpkVar != null) {
                fcgxVar.J.d(fbpkVar);
                if (fchkVar2.a() != null) {
                    fbnfVar.a(1, "Method configs in service config will be discarded due to presence ofconfig-selector");
                }
            } else {
                fcgxVar.J.d(fchkVar2.a());
            }
            if (!fchkVar2.equals(fcgxVar.K)) {
                fbnfVar.b(2, "Service config changed{0}", fchkVar2 == fcgx.d ? " to empty" : "");
                fcgxVar.K = fchkVar2;
                fcgxVar.T.a = fchkVar2.a;
            }
            try {
                fcgxVar.M = true;
            } catch (RuntimeException e) {
                fbpn fbpnVar = this.c.h;
                fcgx.a.logp(Level.WARNING, "io.grpc.internal.ManagedChannelImpl$NameResolverListener", "onResult2", "[" + String.valueOf(fbpnVar) + "] Unexpected exception from parsing service config", (Throwable) e);
            }
            fchkVar = fchkVar2;
        } else {
            if (fchkVar2 != null) {
                fbnfVar.a(2, "Service config from name resolver discarded by channel settings");
            }
            fchkVar = fcgxVar.L;
            if (fchkVar == null) {
                fchkVar = fcgx.d;
            }
            if (fbpkVar != null) {
                fbnfVar.a(2, "Config selector from name resolver discarded by channel settings");
            }
            fcgxVar.J.d(fchkVar.a());
        }
        fbmw fbmwVar2 = fbrsVar.b;
        fcgf fcgfVar = this.a;
        if (fcgfVar != this.c.u) {
            return Status.b;
        }
        fbmu fbmuVar = new fbmu(fbmwVar2);
        fbmv fbmvVar = fbpk.a;
        if (fbmuVar.a.b.containsKey(fbmvVar)) {
            IdentityHashMap identityHashMap = new IdentityHashMap(fbmuVar.a.b);
            identityHashMap.remove(fbmvVar);
            fbmuVar.a = new fbmw(identityHashMap);
        }
        IdentityHashMap identityHashMap2 = fbmuVar.b;
        if (identityHashMap2 != null) {
            identityHashMap2.remove(fbmvVar);
        }
        Map map = fchkVar.c;
        if (map != null) {
            fbmuVar.b(fbqi.a, map);
            fbmuVar.a();
        }
        fbmw fbmwVarA = fbmuVar.a();
        ?? C = fbteVar.c();
        Object obj2 = fchkVar.b;
        fbzp fbzpVar = fcgfVar.a;
        fbqe fbqeVar = new fbqe(C, fbmwVarA, obj2);
        fcmf fcmfVar = (fcmf) fbqeVar.c;
        if (fcmfVar == null) {
            try {
                fbzu fbzuVar = fbzpVar.d;
                String str = fbzuVar.b;
                fbqj fbqjVarA = fbzuVar.a.a(str);
                if (fbqjVarA == null) {
                    throw new fbzt(a.d("using default policy", str, "Trying to load '", "' because ", ", but it's unavailable"));
                }
                fcmfVar = new fcmf(fbqjVarA, null);
            } catch (fbzt e2) {
                fbzpVar.a.f(fbnv.TRANSIENT_FAILURE, new fbzr(Status.o.withDescription(e2.getMessage())));
                fbzpVar.b.d();
                fbzpVar.c = null;
                fbzpVar.b = new fbzs();
                return Status.b;
            }
        }
        fbqj fbqjVar = fbzpVar.c;
        if (fbqjVar != null) {
            if (!fcmfVar.a.c().equals(fbqjVar.c())) {
                fbqa fbqaVar = fbzpVar.a;
                fbqaVar.f(fbnv.CONNECTING, new fbzq());
                fbzpVar.b.d();
                fbzpVar.c = fcmfVar.a;
                fbqi fbqiVar = fbzpVar.b;
                fbzpVar.b = fbzpVar.c.a(fbqaVar);
                fbqaVar.a().b(2, "Load balancer changed from {0} to {1}", fbqiVar.getClass().getSimpleName(), fbzpVar.b.getClass().getSimpleName());
            }
        }
        Object obj3 = fcmfVar.b;
        if (obj3 != null) {
            fbzpVar.a.a().b(1, "Load-balancing config: {0}", obj3);
        }
        return fbzpVar.b.a(new fbqe(fbqeVar.a, fbqeVar.b, obj3));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbrq
    public final void b(Status status) {
        ejwl.b(!status.f(), "the error status must not be OK");
        this.c.m.execute(new fcgg(this, status));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbrq
    public final void c(fbrs fbrsVar) {
        this.c.m.execute(new fcgh(this, fbrsVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(Status status) {
        Logger logger = fcgx.a;
        Level level = Level.WARNING;
        fcgx fcgxVar = this.c;
        logger.logp(level, "io.grpc.internal.ManagedChannelImpl$NameResolverListener", "handleErrorInSyncContext", "[{0}] Failed to resolve name. status={1}", new Object[]{fcgxVar.h, status});
        fcgr fcgrVar = fcgxVar.J;
        if (fcgrVar.a.get() == fcgx.e) {
            fcgx fcgxVar2 = fcgrVar.c;
            fchk fchkVar = fcgxVar2.L;
            if (fchkVar != null) {
                fcgrVar.d(fchkVar.a());
                fcgxVar2.K = fchkVar;
                fcgxVar2.H.a(4, "Initial Name Resolution error, using default service config");
            } else {
                fcgrVar.d(null);
            }
        }
        if (fcgxVar.U != 3) {
            fcgxVar.H.b(3, "Failed to resolve name: {0}", status);
            fcgxVar.U = 3;
        }
        fcgf fcgfVar = this.a;
        if (fcgfVar != fcgxVar.u) {
            return;
        }
        fcgfVar.a.b.b(status);
    }
}
