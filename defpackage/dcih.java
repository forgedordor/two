package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.IAccountAccessor;
import java.util.Collections;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dcih implements ServiceConnection, dcfc {
    public final dcgy a;
    public IBinder b;
    private final String d;
    private final String e;
    private final ComponentName f;
    private final Context g;
    private final Handler h;
    private final dcii i;
    public boolean c = false;
    private String j = null;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
    
        if (r6 != null) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dcih(Context context, Looper looper, String str, String str2, ComponentName componentName, dcgy dcgyVar, dcii dciiVar) {
        this.g = context;
        this.h = new ddmy(looper);
        this.a = dcgyVar;
        this.i = dciiVar;
        if (str != null && str2 != null) {
            if (componentName == null) {
                componentName = null;
                this.d = str;
                this.e = str2;
                this.f = componentName;
                return;
            }
            throw new AssertionError("Must specify either package or component, but not both");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void d() {
        if (Thread.currentThread() != this.h.getLooper().getThread()) {
            throw new IllegalStateException("This method should only run on the NonGmsServiceBrokerClient's handler thread.");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dcfc
    public final int a() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final IBinder b() {
        d();
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        String.valueOf(this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dcfc
    public final boolean h() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dcfc
    public final String j() {
        return this.j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dcfc
    public final Set k() {
        return Collections.EMPTY_SET;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dcfc
    public final void l(dcjw dcjwVar) {
        d();
        c();
        if (p()) {
            try {
                n("connect() called when already connected");
            } catch (Exception unused) {
            }
        }
        try {
            Intent intent = new Intent();
            ComponentName componentName = this.f;
            if (componentName != null) {
                intent.setComponent(componentName);
            } else {
                intent.setPackage(this.d).setAction(this.e);
            }
            boolean zBindService = this.g.bindService(intent, this, dckq.a);
            this.c = zBindService;
            if (!zBindService) {
                this.b = null;
                this.i.onConnectionFailed(new ConnectionResult(16));
            }
            c();
        } catch (SecurityException e) {
            this.c = false;
            this.b = null;
            throw e;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dcfc
    public final void m() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dcfc
    public final void n(String str) {
        d();
        this.j = str;
        d();
        c();
        try {
            this.g.unbindService(this);
        } catch (IllegalArgumentException unused) {
        }
        this.c = false;
        this.b = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        this.h.post(new Runnable() { // from class: dcig
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                dcih dcihVar = this.a;
                dcihVar.c = false;
                dcihVar.b = iBinder;
                dcihVar.c();
                dcihVar.a.onConnected(new Bundle());
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.h.post(new Runnable() { // from class: dcif
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                dcih dcihVar = this.a;
                dcihVar.c = false;
                dcihVar.b = null;
                dcihVar.c();
                dcihVar.a.onConnectionSuspended(1);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dcfc
    public final boolean p() {
        d();
        return this.b != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dcfc
    public final boolean q() {
        d();
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dcfc
    public final boolean r() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dcfc
    public final Feature[] s() {
        return new Feature[0];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dcfc
    public final void u() {
        if (this.d != null) {
            return;
        }
        ComponentName componentName = this.f;
        dclh.m(componentName);
        componentName.getPackageName();
    }

    @Override // defpackage.dcfc
    public final void t(dchk dchkVar) {
    }

    @Override // defpackage.dcfc
    public final void o(IAccountAccessor iAccountAccessor, Set set) {
    }
}
