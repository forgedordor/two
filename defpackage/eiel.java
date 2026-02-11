package defpackage;

import android.app.Service;
import android.content.Intent;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eiel {
    eifp a;
    private final Service b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eiel(Service service) {
        this.b = service;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final eiez d() {
        return eidc.v() ? eiez.d(eigt.c(this.b)) : eiey.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final String e(String str) {
        return str + " " + this.b.getClass().getSimpleName();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eifp a(Intent intent) {
        eiez eiezVarD;
        eifp eifpVarA;
        Service service = this.b;
        if (intent != null) {
            long j = eiid.a;
            if (eiid.r(intent) != null) {
                eiezVarD = eiez.d(eigt.c(service));
                eiezVarD.getClass();
            } else {
                eiezVarD = eiey.a;
                eiezVarD.getClass();
            }
        }
        Class<?> cls = service.getClass();
        eifn eifnVarC = eidc.c();
        String strConcat = String.valueOf(cls.getName()).concat(".onBind");
        if (intent == null) {
            eifpVarA = eien.a(service, strConcat);
        } else {
            long j2 = eiid.a;
            eifn eifnVarR = eiid.r(intent);
            if (eifnVarR == null) {
                eifpVarA = eien.a(service, strConcat);
            } else {
                eidc.g(eifnVarR);
                eifpVarA = new eifp() { // from class: eiem
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eifp, java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                        ecem.c();
                        eidc.g(null);
                    }
                };
            }
        }
        return new eiei(eiiy.j(e("onBind"), eiezVarD), eifpVarA, eifnVarC);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: eiex */
    /* JADX WARN: Multi-variable type inference failed */
    public final eifp b() {
        final eieh eiehVarF;
        eiez eiezVarD = d();
        final eifn eifnVarC = eidc.c();
        if (eidc.v()) {
            eiehVarF = null;
        } else {
            eifn eifnVarF = eidc.f();
            if (eifnVarF != null) {
                eiek eiekVar = new eiek();
                eidc.g(eifnVarF);
                eiex eiexVarB = eiez.b();
                eiexVarB.a(eifh.c, eiekVar);
                this.a = eiiy.j("Creating ".concat(String.valueOf(this.b.getClass().getSimpleName())), ((eiez) eiexVarB).f());
                eiehVarF = eifnVarF;
            } else {
                Service service = this.b;
                eiehVarF = eigt.b(service).f("com/google/apps/tiktok/tracing/ServiceLifecycleTraceManager", "ensureServiceRootTrace", 173, "Creating ".concat(String.valueOf(service.getClass().getSimpleName())), eifh.b);
            }
        }
        final eieu eieuVarJ = eiiy.j(e("onCreate"), eiezVarD);
        return new eifp() { // from class: eiej
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eifp, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                eieuVarJ.close();
                eifp eifpVar = this.a.a;
                if (eifpVar != null) {
                    eifpVar.close();
                }
                eifp eifpVar2 = eiehVarF;
                if (eifpVar2 != null) {
                    eifpVar2.close();
                }
                eidc.g(eifnVarC);
            }
        };
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eifp c() {
        eieh eiehVarF;
        eiez eiezVarD = d();
        eifn eifnVarC = eidc.c();
        if (eidc.v()) {
            eiehVarF = null;
        } else {
            Service service = this.b;
            eiehVarF = eigt.b(service).f("com/google/apps/tiktok/tracing/ServiceLifecycleTraceManager", "ensureRootTrace", 187, "Destroying ".concat(String.valueOf(service.getClass().getSimpleName())), eifh.b);
        }
        return new eiei(eiiy.j(e("onDestroy"), eiezVarD), eiehVarF, eifnVarC);
    }
}
