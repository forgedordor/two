package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.os.IInterface;
import com.google.android.ims.util.common.RcsIntents;
import j$.util.Optional;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes5.dex */
public abstract class efaj<E> {
    public static final cczv a = cdag.p(160342172);
    public static final cczv b = cdag.p(184728843);
    private static final cczv h = cdag.p(181200999);
    public final Class c;
    public final Object d = new Object();
    public final Context e;
    public Object f;
    public fcsu g;
    private final efaq i;
    private final int j;
    private final efal k;
    private final dhip l;
    private ServiceConnection m;
    private final ServiceConnection n;

    /* compiled from: PG */
    public interface a {
        efan ea();

        fcsu gr();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public efaj(Class<E> cls, Context context, efaq efaqVar, int i, Optional<efal> optional) {
        efai efaiVar = new efai(this);
        this.n = efaiVar;
        cqaz.l(context);
        this.c = cls;
        this.e = context;
        this.i = efaqVar;
        this.j = i;
        this.k = optional.orElse(new efad());
        this.l = new dhip(String.format("JibeServiceBase<%s>", cls.getSimpleName()));
        try {
            a aVar = (a) ehli.a(context, a.class);
            eigp eigpVar = (eigp) aVar.ea().a.b();
            eigpVar.getClass();
            cls.getClass();
            this.m = new efam(eigpVar, cls, efaiVar);
            this.g = aVar.gr();
        } catch (Exception unused) {
            this.m = this.n;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void h() {
        this.f = null;
        try {
            this.e.unbindService(this.m);
        } catch (Exception e) {
            cqca.p("RcsClientLib", e, "Unexpected error when trying to unbind " + this.c.getCanonicalName() + ": " + e.getMessage());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: efaj<E> */
    /* JADX WARN: Multi-variable type inference failed */
    protected final Object a() throws efar {
        RuntimeException runtimeException = new RuntimeException();
        dhip dhipVar = this.l;
        dhja.t(runtimeException, dhipVar, "Actively accessing legacy Rcs services", new Object[0]);
        if (!((Boolean) h.e()).booleanValue()) {
            return this.f;
        }
        Object obj = this.f;
        if (!isConnected(obj)) {
            throw new efar(getClass().getSimpleName());
        }
        dhja.m(dhipVar, "JibeServiceBase#checkPreconditions(jibeServiceInterface) thread trace", new Object[0]);
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected void b() throws efar {
        if (!isConnected()) {
            throw new efar();
        }
        dhja.m(this.l, "JibeServiceBase#checkPreconditions thread trace", new Object[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean bindToJibeServiceInBugle() {
        Intent intentB = dhhj.b(this.c.getName());
        intentB.putExtra("expected_version", this.j);
        return this.e.bindService(intentB, this.m, 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void c(efap efapVar) {
        cqca.o("RcsClientLib", "Service failed to connect with reason: %s", efapVar);
        synchronized (this.d) {
            h();
        }
        this.i.d(getClass().getName(), efapVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean connect() {
        boolean zBindToJibeServiceInBugle;
        if (!dfog.L()) {
            throw new efak();
        }
        if (f()) {
            cqca.o("RcsClientLib", "Service is deprecated skipping connection attempt: %s", getClass().getSimpleName());
            return false;
        }
        cqca.j("RcsClientLib", "Connecting %s", getClass().getSimpleName());
        String rcsServiceClass = getRcsServiceClass();
        Context context = this.e;
        boolean zK = dhka.k(context);
        cqca.j("RcsClientLib", "shouldUseCarrierServicesJibeService: %b, CarrierServices rcs service found: %b", Boolean.valueOf(zK), Boolean.valueOf(rcsServiceClass != null));
        if (!zK) {
            if (dfog.y() && rcsServiceClass != null) {
                context.stopService(dhhj.a(rcsServiceClass, this.c.getName()));
            }
            if (!dhka.d(context)) {
                cqca.c("RcsClientLib", "Starting Bugle JibeService.");
                context.startService(dhhj.b(RcsIntents.START_RCS_SERVICE_INTENT));
            } else if (!dhka.e(context)) {
                cqca.n("RcsClientLib", "Can't start Bugle JibeService in the background.");
            }
            g(getServiceNameLoggingEnum(), 2);
            zBindToJibeServiceInBugle = bindToJibeServiceInBugle();
        } else if (rcsServiceClass != null) {
            Intent intentA = dhhj.a(rcsServiceClass, this.c.getName());
            intentA.putExtra("expected_version", this.j);
            g(getServiceNameLoggingEnum(), 2);
            zBindToJibeServiceInBugle = context.bindService(intentA, this.m, 1);
        } else {
            rcsServiceClass = null;
            if (dfog.y()) {
                context.stopService(dhhj.a(rcsServiceClass, this.c.getName()));
            }
            if (!dhka.d(context)) {
            }
            g(getServiceNameLoggingEnum(), 2);
            zBindToJibeServiceInBugle = bindToJibeServiceInBugle();
        }
        if (!zBindToJibeServiceInBugle) {
            this.i.d(getClass().getName(), efap.UNKNOWN);
        }
        return zBindToJibeServiceInBugle;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected void d(String str) {
        cqca.j("RcsClientLib", "%s connected", str);
        this.i.e(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void disconnect() {
        cqca.j("RcsClientLib", "Disconnecting %s", getClass().getSimpleName());
        synchronized (this.d) {
            h();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected void e(String str) {
        cqca.o("RcsClientLib", "%s disconnected", str);
        this.i.f(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected boolean f() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(ewee eweeVar, int i) {
        this.k.a(eweeVar, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String getRcsServiceClass() {
        Intent intent = new Intent("com.google.android.ims.START_RCS_ENGINE");
        intent.setPackage("com.google.android.ims");
        List<ResolveInfo> listQueryIntentServices = this.e.getPackageManager().queryIntentServices(intent, 128);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            cqca.n("RcsClientLib", "No CS.apk RCS service found. Is RCS running in Bugle?");
            return null;
        }
        if (listQueryIntentServices.size() == 1) {
            return listQueryIntentServices.get(0).serviceInfo.name;
        }
        cqca.g("RcsClientLib", "There should be one and only one RCS service. Number of services: %d", Integer.valueOf(listQueryIntentServices.size()));
        return null;
    }

    public abstract String getRcsServiceMetaDataKey();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ServiceConnection getServiceConnection() {
        return this.m;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public efaq getServiceListener() {
        return this.i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ewee getServiceNameLoggingEnum() {
        return ewee.UNKNOWN_SERVICE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean isConnected() {
        synchronized (this.d) {
            Object obj = this.f;
            if (obj == null) {
                return false;
            }
            boolean zPingBinder = ((IInterface) obj).asBinder().pingBinder();
            if (!zPingBinder) {
                cqca.j("RcsClientLib", "isConnected:binding is broken for %s", getClass().getSimpleName());
            }
            return zPingBinder;
        }
    }

    public boolean isConnected(E e) {
        synchronized (this.d) {
            if (e == null) {
                return false;
            }
            boolean zPingBinder = ((IInterface) e).asBinder().pingBinder();
            if (!zPingBinder) {
                cqca.o("RcsClientLib", "isConnected:binding is broken for %s", getClass().getSimpleName());
            }
            return zPingBinder;
        }
    }
}
