package defpackage;

import j$.util.DesugarCollections;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.logging.Level;

/* compiled from: PG */
/* loaded from: classes6.dex */
public abstract class fbow extends fbsk {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected fbow() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fbsj a() throws ClassNotFoundException {
        fbsu fbsuVar;
        fbsk fbskVarB = b();
        fbpl.b();
        ArrayList arrayList = new ArrayList();
        fcly fclyVar = (fcly) fbskVarB;
        fbsu fbsuVar2 = null;
        if (fclyVar.o) {
            try {
                Class<?> cls = Class.forName("fbxh");
                Class<?> cls2 = Boolean.TYPE;
                fbsuVar = (fbsu) cls.getDeclaredMethod("getServerStreamTracerFactory", cls2, cls2, cls2).invoke(null, Boolean.valueOf(((fcly) fbskVarB).p), Boolean.valueOf(((fcly) fbskVarB).q), false);
            } catch (ClassNotFoundException e) {
                fcly.a.logp(Level.FINE, "io.grpc.internal.ServerImplBuilder", "getTracerFactories", "Unable to apply census stats", (Throwable) e);
                fbsuVar = null;
                if (fbsuVar != null) {
                }
                if (fclyVar.r) {
                }
                fclw fclwVar = fclyVar.h;
                arrayList.addAll(fclyVar.g);
                arrayList.trimToSize();
                return new fclv(fclyVar, fclwVar.a(DesugarCollections.unmodifiableList(arrayList)), fbog.d);
            } catch (IllegalAccessException e2) {
                fcly.a.logp(Level.FINE, "io.grpc.internal.ServerImplBuilder", "getTracerFactories", "Unable to apply census stats", (Throwable) e2);
                fbsuVar = null;
                if (fbsuVar != null) {
                }
                if (fclyVar.r) {
                }
                fclw fclwVar2 = fclyVar.h;
                arrayList.addAll(fclyVar.g);
                arrayList.trimToSize();
                return new fclv(fclyVar, fclwVar2.a(DesugarCollections.unmodifiableList(arrayList)), fbog.d);
            } catch (NoSuchMethodException e3) {
                fcly.a.logp(Level.FINE, "io.grpc.internal.ServerImplBuilder", "getTracerFactories", "Unable to apply census stats", (Throwable) e3);
                fbsuVar = null;
                if (fbsuVar != null) {
                }
                if (fclyVar.r) {
                }
                fclw fclwVar22 = fclyVar.h;
                arrayList.addAll(fclyVar.g);
                arrayList.trimToSize();
                return new fclv(fclyVar, fclwVar22.a(DesugarCollections.unmodifiableList(arrayList)), fbog.d);
            } catch (InvocationTargetException e4) {
                fcly.a.logp(Level.FINE, "io.grpc.internal.ServerImplBuilder", "getTracerFactories", "Unable to apply census stats", (Throwable) e4);
                fbsuVar = null;
                if (fbsuVar != null) {
                }
                if (fclyVar.r) {
                }
                fclw fclwVar222 = fclyVar.h;
                arrayList.addAll(fclyVar.g);
                arrayList.trimToSize();
                return new fclv(fclyVar, fclwVar222.a(DesugarCollections.unmodifiableList(arrayList)), fbog.d);
            }
            if (fbsuVar != null) {
                arrayList.add(fbsuVar);
            }
        }
        if (fclyVar.r) {
            try {
                fbsuVar2 = (fbsu) Class.forName("fbxi").getDeclaredMethod("getServerStreamTracerFactory", null).invoke(null, null);
            } catch (ClassNotFoundException e5) {
                fcly.a.logp(Level.FINE, "io.grpc.internal.ServerImplBuilder", "getTracerFactories", "Unable to apply census stats", (Throwable) e5);
            } catch (IllegalAccessException e6) {
                fcly.a.logp(Level.FINE, "io.grpc.internal.ServerImplBuilder", "getTracerFactories", "Unable to apply census stats", (Throwable) e6);
            } catch (NoSuchMethodException e7) {
                fcly.a.logp(Level.FINE, "io.grpc.internal.ServerImplBuilder", "getTracerFactories", "Unable to apply census stats", (Throwable) e7);
            } catch (InvocationTargetException e8) {
                fcly.a.logp(Level.FINE, "io.grpc.internal.ServerImplBuilder", "getTracerFactories", "Unable to apply census stats", (Throwable) e8);
            }
            if (fbsuVar2 != null) {
                arrayList.add(fbsuVar2);
            }
        }
        fclw fclwVar2222 = fclyVar.h;
        arrayList.addAll(fclyVar.g);
        arrayList.trimToSize();
        return new fclv(fclyVar, fclwVar2222.a(DesugarCollections.unmodifiableList(arrayList)), fbog.d);
    }

    public abstract fbsk b();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbsk
    public final void c(fbso fbsoVar) {
        fbsk fbskVarB = b();
        fbsoVar.getClass();
        ((fcly) fbskVarB).f.add(fbsoVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(fbmx fbmxVar) {
        fbsk fbskVarB = b();
        fbmxVar.getClass();
        HashMap map = ((fcly) fbskVarB).d.a;
        fbst fbstVarN = fbmxVar.n();
        map.put(fbstVarN.a.a, fbstVarN);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(Executor executor) {
        ((fcly) b()).j = executor != null ? new fcdj(executor) : fcly.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(fbpc fbpcVar) {
        fbsk fbskVarB = b();
        if (fbpcVar == null) {
            fbpcVar = fcly.c;
        }
        ((fcly) fbskVarB).i = fbpcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        ejwf ejwfVarB = ejwg.b(this);
        ejwfVarB.b("delegate", b());
        return ejwfVarB.toString();
    }
}
