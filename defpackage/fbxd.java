package defpackage;

import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.UserHandle;
import io.grpc.Status;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fbxd implements ServiceConnection, fbux {
    private static final Logger a = Logger.getLogger(fbxd.class.getName());
    private final Intent b;
    private final int c;
    private final fbuw d;
    private final Executor e;
    private Context f;
    private int g;
    private int h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fbxd(Executor executor, Context context, Intent intent, int i, fbuw fbuwVar) {
        synchronized (this) {
            this.b = intent;
            this.c = i;
            this.d = fbuwVar;
            this.f = context;
            this.e = executor;
            this.g = 1;
            this.h = 1;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a7 A[Catch: all -> 0x00d2, TRY_LEAVE, TryCatch #0 {all -> 0x00d2, blocks: (B:19:0x0045, B:31:0x00a1, B:33:0x00a7, B:34:0x00a9, B:39:0x00bc, B:38:0x00af, B:13:0x002e, B:17:0x0041, B:27:0x0071, B:30:0x008a, B:47:0x00d0, B:14:0x0033, B:15:0x003a), top: B:51:0x0001, inners: #2 }] */
    @Override // defpackage.fbux
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void a() throws Throwable {
        fbxd fbxdVar;
        Status statusWithDescription;
        final Status status;
        int iOrdinal;
        boolean zBindService;
        try {
            try {
                if (this.g == 1) {
                    this.g = 2;
                    Context context = this.f;
                    Intent intent = this.b;
                    int i = this.c;
                    fbxc fbxcVar = fbxc.BIND_SERVICE;
                    try {
                        ejwl.m(true, "BindingChannelCredentials is expected to have null devicePolicyAdmin when targetUserHandle is not set");
                        iOrdinal = fbxcVar.ordinal();
                    } catch (SecurityException e) {
                        e = e;
                        fbxdVar = this;
                    } catch (RuntimeException e2) {
                        e = e2;
                        fbxdVar = this;
                    }
                    try {
                    } catch (SecurityException e3) {
                        e = e3;
                        statusWithDescription = Status.i.d(e).withDescription("SecurityException from ".concat(String.valueOf(fbxcVar.d)));
                        status = statusWithDescription;
                        if (!status.f()) {
                        }
                    } catch (RuntimeException e4) {
                        e = e4;
                        statusWithDescription = Status.o.d(e).withDescription("RuntimeException from ".concat(String.valueOf(fbxcVar.d)));
                        status = statusWithDescription;
                        if (!status.f()) {
                        }
                    }
                    if (iOrdinal == 0) {
                        fbxdVar = this;
                        zBindService = context.bindService(intent, this, i);
                    } else if (iOrdinal == 1) {
                        fbxdVar = this;
                        zBindService = context.bindServiceAsUser(intent, this, i, (UserHandle) null);
                    } else if (iOrdinal != 2) {
                        fbxdVar = this;
                        statusWithDescription = Status.n.withDescription(fbxcVar.d + "(" + String.valueOf(intent) + ") returned false");
                        status = statusWithDescription;
                        if (!status.f()) {
                            try {
                                fbxdVar.f.unbindService(this);
                            } catch (RuntimeException e5) {
                                a.logp(Level.FINE, "io.grpc.binder.internal.ServiceBinding", "handleBindServiceFailure", "Could not clean up after bindService() failure.", (Throwable) e5);
                            }
                            fbxdVar.g = 4;
                            fbxdVar.e.execute(new Runnable() { // from class: fbxa
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.a.b(status);
                                }
                            });
                            return;
                        }
                    } else {
                        fbxdVar = this;
                        zBindService = ((DevicePolicyManager) context.getSystemService("device_policy")).bindDeviceAdminServiceAsUser((ComponentName) null, intent, fbxdVar, i, (UserHandle) null);
                    }
                    if (zBindService) {
                        statusWithDescription = Status.b;
                    } else {
                        statusWithDescription = Status.n.withDescription(fbxcVar.d + "(" + String.valueOf(intent) + ") returned false");
                    }
                    status = statusWithDescription;
                    if (!status.f()) {
                    }
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(Status status) {
        Logger logger = a;
        logger.logp(Level.FINEST, "io.grpc.binder.internal.ServiceBinding", "notifyUnbound", "notify unbound ", status);
        this.f = null;
        if (this.h != 4) {
            this.h = 4;
            logger.logp(Level.FINEST, "io.grpc.binder.internal.ServiceBinding", "notifyUnbound", "notify unbound - notifying");
            this.d.b(status);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void c(final Status status) {
        Context context;
        synchronized (this) {
            int i = this.g;
            context = (i == 2 || i == 3) ? this.f : null;
            this.g = 4;
        }
        this.e.execute(new Runnable() { // from class: fbxb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b(status);
            }
        });
        if (context != null) {
            context.unbindService(this);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        c(Status.p.withDescription("onBindingDied: ".concat(String.valueOf(String.valueOf(componentName)))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        c(Status.n.withDescription("onNullBinding: ".concat(String.valueOf(String.valueOf(componentName)))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        boolean z;
        synchronized (this) {
            if (this.g == 2) {
                this.g = 3;
                z = true;
            } else {
                z = false;
            }
        }
        if (z && this.h == 1) {
            this.h = 3;
            a.logp(Level.FINEST, "io.grpc.binder.internal.ServiceBinding", "notifyBound", "notify bound - notifying");
            this.d.a(iBinder);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        c(Status.p.withDescription("onServiceDisconnected: ".concat(String.valueOf(String.valueOf(componentName)))));
    }
}
