package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.common.GoogleCertificatesLookupQuery;
import com.google.android.gms.common.GoogleCertificatesLookupResponse;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Arrays;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dcer {
    private static dcer b;
    private static volatile Set c;
    private static volatile Set d;
    public final Context a;
    private volatile String e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dcer(Context context) {
        this.a = context.getApplicationContext();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dcer c(Context context) {
        dclh.m(context);
        synchronized (dcer.class) {
            if (b == null) {
                dceg.c(context);
                b = new dcer(context);
            }
        }
        return b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v3, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r8v1, resolved type: E */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00c6, code lost:
    
        r5 = r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean e(PackageInfo packageInfo, boolean z) {
        ekgb ekgbVarG;
        if (packageInfo == null) {
            return false;
        }
        if (z && ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName))) {
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            z = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
        }
        try {
            ekgb ekgbVar = z ? dcef.c : dcef.b;
            int i = dcmu.a;
            if (Build.VERSION.SDK_INT < 28) {
                byte[] byteArray = null;
                if (packageInfo.signatures != null && packageInfo.signatures.length == 1) {
                    byteArray = packageInfo.signatures[0].toByteArray();
                }
                if (byteArray != null) {
                    ekgbVarG = ekgb.r(byteArray);
                } else {
                    int i2 = ekgb.d;
                    ekgbVarG = ekoe.a;
                }
            } else {
                ejwl.l(Build.VERSION.SDK_INT >= 28);
                SigningInfo signingInfo = packageInfo.signingInfo;
                if (signingInfo == null || signingInfo.hasMultipleSigners() || signingInfo.getSigningCertificateHistory() == null) {
                    int i3 = ekgb.d;
                    ekgbVarG = ekoe.a;
                } else {
                    int i4 = ekgb.d;
                    ekfw ekfwVar = new ekfw();
                    for (Signature signature : signingInfo.getSigningCertificateHistory()) {
                        ekfwVar.h(signature.toByteArray());
                    }
                    ekgbVarG = ekfwVar.g();
                }
            }
            if (ekgbVarG.isEmpty()) {
                throw new IllegalArgumentException("Unable to obtain package certificate history.");
            }
            ekgb ekgbVarA = ekgbVarG.a();
            int size = ekgbVarA.size();
            int i5 = 0;
            while (i5 < size) {
                byte[] bArr = (byte[]) ekgbVarA.get(i5);
                ekqh it = ekgbVar.iterator();
                do {
                    int i6 = i5 + 1;
                    if (it.hasNext()) {
                    }
                } while (!Arrays.equals(bArr, (byte[]) it.next()));
                return true;
            }
            return false;
        } catch (IllegalArgumentException unused) {
            Log.i("GoogleSignatureVerifier", "package info is not set correctly");
            return (z ? f(packageInfo, dcef.a) : f(packageInfo, dcef.a[0])) != null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static dcec f(PackageInfo packageInfo, dcec... dcecVarArr) {
        if (packageInfo.signatures != null) {
            if (packageInfo.signatures.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            dced dcedVar = new dced(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < dcecVarArr.length; i++) {
                if (dcecVarArr[i].equals(dcedVar)) {
                    return dcecVarArr[i];
                }
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:84:0x0026 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: android.os.StrictMode$ThreadPolicy */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r6v2, types: [android.os.IBinder, com.google.android.gms.dynamic.IObjectWrapper] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dcel a(String str) throws PackageManager.NameNotFoundException {
        StrictMode.ThreadPolicy threadPolicy;
        dcel dcelVar;
        dcel dcelVar2;
        if (str == null) {
            return new dcel(false, "null pkg", null);
        }
        if (str.equals(this.e)) {
            return dcel.a;
        }
        Context context = dceg.h;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            try {
                dceg.d();
            } catch (Throwable th) {
                StrictMode.setThreadPolicy(threadPolicy);
                throw th;
            }
        } catch (RemoteException | dcvv e) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
        }
        if (dceg.g.isPackageGoogleOrPlatformSignedAvailable()) {
            boolean zE = dceq.e(this.a);
            Boolean bool = true;
            Boolean.valueOf(zE).getClass();
            bool.getClass();
            threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
            try {
                dclh.m(dceg.h);
                try {
                    dceg.d();
                    dclh.m(dceg.h);
                    try {
                        GoogleCertificatesLookupResponse googleCertificatesLookupResponseIsPackageGoogleOrPlatformSigned = dceg.g.isPackageGoogleOrPlatformSigned(new GoogleCertificatesLookupQuery(str, zE, false, ObjectWrapper.wrap(dceg.h), false, true, false));
                        if (googleCertificatesLookupResponseIsPackageGoogleOrPlatformSigned.a) {
                            googleCertificatesLookupResponseIsPackageGoogleOrPlatformSigned.b();
                            long j = googleCertificatesLookupResponseIsPackageGoogleOrPlatformSigned.e;
                            dcelVar = new dcel(true, null, null);
                        } else {
                            String str2 = googleCertificatesLookupResponseIsPackageGoogleOrPlatformSigned.b;
                            PackageManager.NameNotFoundException nameNotFoundException = googleCertificatesLookupResponseIsPackageGoogleOrPlatformSigned.a() == 4 ? new PackageManager.NameNotFoundException() : null;
                            if (str2 == null) {
                                str2 = "error checking package certificate";
                            }
                            googleCertificatesLookupResponseIsPackageGoogleOrPlatformSigned.b();
                            googleCertificatesLookupResponseIsPackageGoogleOrPlatformSigned.a();
                            dcelVar = new dcel(false, str2, nameNotFoundException);
                        }
                    } catch (RemoteException e2) {
                        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                        dcelVar2 = new dcel(false, "module call", e2);
                        dcelVar = dcelVar2;
                        if (dcelVar.b) {
                        }
                    }
                } catch (dcvv e3) {
                    Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
                    dcelVar2 = new dcel(false, "module init: ".concat(String.valueOf(e3.getMessage())), e3);
                }
            } finally {
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            }
        } else {
            threadPolicy = 28;
            try {
                PackageInfo packageInfo = this.a.getPackageManager().getPackageInfo(str, Build.VERSION.SDK_INT >= 28 ? 134217792 : 64);
                boolean zE2 = dceq.e(this.a);
                if (packageInfo == null) {
                    dcelVar = new dcel(false, "null pkg", null);
                } else if (packageInfo.signatures == null || packageInfo.signatures.length != 1) {
                    dcelVar = new dcel(false, "single cert required", null);
                } else {
                    dced dcedVar = new dced(packageInfo.signatures[0].toByteArray());
                    String str3 = packageInfo.packageName;
                    dcel dcelVarA = dceg.a(str3, dcedVar, zE2, false);
                    dcelVar = (!dcelVarA.b || packageInfo.applicationInfo == null || (packageInfo.applicationInfo.flags & 2) == 0 || !dceg.a(str3, dcedVar, false, true).b) ? dcelVarA : new dcel(false, "debuggable release cert app rejected", null);
                }
            } catch (PackageManager.NameNotFoundException e4) {
                return new dcel(false, "no pkg ".concat(str), e4);
            }
        }
        if (dcelVar.b) {
            return dcelVar;
        }
        this.e = str;
        return dcelVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dcel b(int i) throws PackageManager.NameNotFoundException {
        String[] packagesForUid = this.a.getPackageManager().getPackagesForUid(i);
        dcel dcelVarA = null;
        if (packagesForUid == null || (packagesForUid.length) == 0) {
            return new dcel(false, "no pkgs", null);
        }
        for (String str : packagesForUid) {
            dcelVarA = a(str);
            if (dcelVarA.b) {
                return dcelVarA;
            }
        }
        dclh.m(dcelVarA);
        return dcelVarA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean d(int i) throws PackageManager.NameNotFoundException {
        dcel dcelVarB = b(i);
        dcelVarB.b();
        return dcelVarB.b;
    }
}
