package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.RemoteException;
import android.os.ext.SdkExtensions;
import com.google.android.finsky.externalreferrer.IGetInstallReferrerService;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qxn extends qxl {
    public int a = 0;
    public IGetInstallReferrerService b;
    private final Context c;
    private final String d;
    private ServiceConnection e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public qxn(Context context) {
        String packageName;
        this.c = context.getApplicationContext();
        int i = laa.a;
        if (Build.VERSION.SDK_INT >= 34) {
            packageName = (SdkExtensions.getExtensionVersion(34) < 8 || !Process.isSdkSandbox()) ? context.getPackageName() : mjm$$ExternalSyntheticApiModelOutline0.m(context.getSystemService(mjm$$ExternalSyntheticApiModelOutline0.m())).getClientPackageName();
        } else {
            if (Build.VERSION.SDK_INT >= 33) {
                String str = Build.VERSION.CODENAME;
                str.getClass();
                if (laa.a("UpsideDownCake", str)) {
                }
            }
            packageName = context.getPackageName();
        }
        this.d = packageName;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qxl
    public final qxo a() throws RemoteException {
        if (!d()) {
            throw new IllegalStateException("Service not connected. Please start a connection before using the service.");
        }
        Bundle bundle = new Bundle();
        bundle.putString("package_name", this.d);
        try {
            return new qxo(this.b.getInstallReferrer(bundle));
        } catch (RemoteException e) {
            qxp.b("RemoteException getting install referrer information");
            this.a = 0;
            throw e;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qxl
    public final void b() {
        this.a = 3;
        if (this.e != null) {
            qxp.a("Unbinding from service.");
            this.c.unbindService(this.e);
            this.e = null;
        }
        this.b = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qxl
    public final void c(aize aizeVar) {
        if (d()) {
            qxp.a("Service connection is valid. No need to re-initialize.");
            aizeVar.a(0);
            return;
        }
        int i = this.a;
        if (i == 1) {
            qxp.b("Client is already in the process of connecting to the service.");
            aizeVar.a(3);
            return;
        }
        if (i == 3) {
            qxp.b("Client was already closed and can't be reused. Please create another instance.");
            aizeVar.a(3);
            return;
        }
        qxp.a("Starting install referrer service setup.");
        Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        Context context = this.c;
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices != null && !listQueryIntentServices.isEmpty()) {
            ResolveInfo resolveInfo = listQueryIntentServices.get(0);
            if (resolveInfo.serviceInfo != null) {
                String str = resolveInfo.serviceInfo.packageName;
                String str2 = resolveInfo.serviceInfo.name;
                if ("com.android.vending".equals(str) && str2 != null) {
                    try {
                        if (context.getPackageManager().getPackageInfo("com.android.vending", 128).versionCode >= 80837300) {
                            Intent intent2 = new Intent(intent);
                            qxm qxmVar = new qxm(this, aizeVar);
                            this.e = qxmVar;
                            try {
                                if (this.c.bindService(intent2, qxmVar, 1)) {
                                    qxp.a("Service was bonded successfully.");
                                    return;
                                }
                                qxp.b("Connection to service is blocked.");
                                this.a = 0;
                                aizeVar.a(1);
                                return;
                            } catch (SecurityException unused) {
                                qxp.b("No permission to connect to service.");
                                this.a = 0;
                                aizeVar.a(4);
                                return;
                            }
                        }
                    } catch (PackageManager.NameNotFoundException unused2) {
                    }
                }
                qxp.b("Play Store missing or incompatible. Version 8.3.73 or later required.");
                this.a = 0;
                aizeVar.a(2);
                return;
            }
        }
        this.a = 0;
        qxp.a("Install Referrer service unavailable on device.");
        aizeVar.a(2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean d() {
        return (this.a != 2 || this.b == null || this.e == null) ? false : true;
    }
}
