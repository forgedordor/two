package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import android.util.Log;
import androidx.car.app.model.Alert;
import com.android.vcard.VCardConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes4.dex */
public abstract class dzzh {
    public static final /* synthetic */ int e = 0;
    private static volatile dzzg f = null;
    private static volatile boolean g = false;
    final dzzf b;
    final String c;
    public volatile int d = -1;
    private Object k;
    private volatile Object l;
    private final boolean m;
    private volatile boolean n;
    private static final Object a = new Object();
    private static final AtomicReference h = new AtomicReference();
    private static final eaag i = new eaag();
    private static final AtomicInteger j = new AtomicInteger();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dzzh(dzzf dzzfVar, String str, Object obj, boolean z) {
        String str2 = dzzfVar.a;
        if (str2 == null && dzzfVar.b == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        if (str2 != null && dzzfVar.b != null) {
            throw new IllegalArgumentException("Must pass one of SharedPreferences file name or ContentProvider URI");
        }
        this.b = dzzfVar;
        this.c = str;
        this.k = obj;
        this.m = z;
        this.n = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void e() {
        j.incrementAndGet();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void f(final Context context) {
        if (f != null || context == null) {
            return;
        }
        Object obj = a;
        synchronized (obj) {
            if (f == null) {
                synchronized (obj) {
                    dzzg dzzgVar = f;
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                    if (dzzgVar == null || ((dzxo) dzzgVar).a != context) {
                        if (dzzgVar != null) {
                            dzxr.b();
                            dzzm.b();
                            dzxz.c();
                        }
                        f = new dzxo(context, ejxx.a(new ejxr() { // from class: dzyu
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejxr
                            public final Object get() {
                                int i2 = dzzh.e;
                                return dzya.a(context);
                            }
                        }));
                        e();
                    }
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final String h(String str) {
        return str.isEmpty() ? this.c : str.concat(String.valueOf(this.c));
    }

    public abstract Object a(Object obj);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0051 A[PHI: r3
      0x0051: PHI (r3v1 ejwi) = (r3v0 ejwi), (r3v0 ejwi), (r3v4 ejwi) binds: [B:11:0x0027, B:13:0x002e, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0063 A[Catch: all -> 0x0266, TryCatch #6 {, blocks: (B:8:0x001e, B:10:0x0022, B:12:0x0029, B:14:0x0030, B:16:0x003c, B:22:0x0058, B:24:0x0063, B:26:0x007a, B:89:0x01be, B:91:0x01c8, B:94:0x01d0, B:96:0x01d6, B:97:0x01dc, B:117:0x0225, B:122:0x0235, B:124:0x023b, B:120:0x022d, B:128:0x0242, B:130:0x0245, B:132:0x024b, B:135:0x0253, B:136:0x0258, B:137:0x025c, B:27:0x008b, B:29:0x0093, B:56:0x010f, B:58:0x0115, B:59:0x0135, B:30:0x00a0, B:31:0x00a2, B:54:0x0101, B:63:0x0148, B:64:0x0149, B:71:0x016a, B:141:0x0263, B:67:0x0160, B:142:0x0264, B:98:0x01dd, B:100:0x01e1, B:102:0x01e9, B:104:0x01f4, B:103:0x01ef, B:105:0x01f6, B:107:0x01fa, B:109:0x01fe, B:111:0x0202, B:114:0x0218, B:115:0x021f, B:116:0x0224, B:72:0x016b, B:74:0x0175, B:78:0x0193, B:82:0x019e, B:84:0x01b6, B:85:0x01b9, B:87:0x01bb, B:75:0x017b, B:77:0x0183, B:80:0x0197, B:32:0x00a3, B:34:0x00ab, B:35:0x00b7, B:37:0x00b9, B:39:0x00c5, B:43:0x00d5, B:45:0x00db, B:52:0x00f6, B:53:0x0100, B:47:0x00e5, B:48:0x00e9, B:49:0x00ef), top: B:159:0x001e, inners: #0, #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e5 A[Catch: all -> 0x0146, TRY_LEAVE, TryCatch #4 {, blocks: (B:32:0x00a3, B:34:0x00ab, B:35:0x00b7, B:37:0x00b9, B:39:0x00c5, B:43:0x00d5, B:45:0x00db, B:52:0x00f6, B:53:0x0100, B:47:0x00e5, B:48:0x00e9, B:49:0x00ef), top: B:156:0x00a3, outer: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0149 A[Catch: all -> 0x0266, TryCatch #6 {, blocks: (B:8:0x001e, B:10:0x0022, B:12:0x0029, B:14:0x0030, B:16:0x003c, B:22:0x0058, B:24:0x0063, B:26:0x007a, B:89:0x01be, B:91:0x01c8, B:94:0x01d0, B:96:0x01d6, B:97:0x01dc, B:117:0x0225, B:122:0x0235, B:124:0x023b, B:120:0x022d, B:128:0x0242, B:130:0x0245, B:132:0x024b, B:135:0x0253, B:136:0x0258, B:137:0x025c, B:27:0x008b, B:29:0x0093, B:56:0x010f, B:58:0x0115, B:59:0x0135, B:30:0x00a0, B:31:0x00a2, B:54:0x0101, B:63:0x0148, B:64:0x0149, B:71:0x016a, B:141:0x0263, B:67:0x0160, B:142:0x0264, B:98:0x01dd, B:100:0x01e1, B:102:0x01e9, B:104:0x01f4, B:103:0x01ef, B:105:0x01f6, B:107:0x01fa, B:109:0x01fe, B:111:0x0202, B:114:0x0218, B:115:0x021f, B:116:0x0224, B:72:0x016b, B:74:0x0175, B:78:0x0193, B:82:0x019e, B:84:0x01b6, B:85:0x01b9, B:87:0x01bb, B:75:0x017b, B:77:0x0183, B:80:0x0197, B:32:0x00a3, B:34:0x00ab, B:35:0x00b7, B:37:0x00b9, B:39:0x00c5, B:43:0x00d5, B:45:0x00db, B:52:0x00f6, B:53:0x0100, B:47:0x00e5, B:48:0x00e9, B:49:0x00ef), top: B:159:0x001e, inners: #0, #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01be A[Catch: all -> 0x0266, TRY_ENTER, TryCatch #6 {, blocks: (B:8:0x001e, B:10:0x0022, B:12:0x0029, B:14:0x0030, B:16:0x003c, B:22:0x0058, B:24:0x0063, B:26:0x007a, B:89:0x01be, B:91:0x01c8, B:94:0x01d0, B:96:0x01d6, B:97:0x01dc, B:117:0x0225, B:122:0x0235, B:124:0x023b, B:120:0x022d, B:128:0x0242, B:130:0x0245, B:132:0x024b, B:135:0x0253, B:136:0x0258, B:137:0x025c, B:27:0x008b, B:29:0x0093, B:56:0x010f, B:58:0x0115, B:59:0x0135, B:30:0x00a0, B:31:0x00a2, B:54:0x0101, B:63:0x0148, B:64:0x0149, B:71:0x016a, B:141:0x0263, B:67:0x0160, B:142:0x0264, B:98:0x01dd, B:100:0x01e1, B:102:0x01e9, B:104:0x01f4, B:103:0x01ef, B:105:0x01f6, B:107:0x01fa, B:109:0x01fe, B:111:0x0202, B:114:0x0218, B:115:0x021f, B:116:0x0224, B:72:0x016b, B:74:0x0175, B:78:0x0193, B:82:0x019e, B:84:0x01b6, B:85:0x01b9, B:87:0x01bb, B:75:0x017b, B:77:0x0183, B:80:0x0197, B:32:0x00a3, B:34:0x00ab, B:35:0x00b7, B:37:0x00b9, B:39:0x00c5, B:43:0x00d5, B:45:0x00db, B:52:0x00f6, B:53:0x0100, B:47:0x00e5, B:48:0x00e9, B:49:0x00ef), top: B:159:0x001e, inners: #0, #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01d0 A[Catch: all -> 0x0266, TryCatch #6 {, blocks: (B:8:0x001e, B:10:0x0022, B:12:0x0029, B:14:0x0030, B:16:0x003c, B:22:0x0058, B:24:0x0063, B:26:0x007a, B:89:0x01be, B:91:0x01c8, B:94:0x01d0, B:96:0x01d6, B:97:0x01dc, B:117:0x0225, B:122:0x0235, B:124:0x023b, B:120:0x022d, B:128:0x0242, B:130:0x0245, B:132:0x024b, B:135:0x0253, B:136:0x0258, B:137:0x025c, B:27:0x008b, B:29:0x0093, B:56:0x010f, B:58:0x0115, B:59:0x0135, B:30:0x00a0, B:31:0x00a2, B:54:0x0101, B:63:0x0148, B:64:0x0149, B:71:0x016a, B:141:0x0263, B:67:0x0160, B:142:0x0264, B:98:0x01dd, B:100:0x01e1, B:102:0x01e9, B:104:0x01f4, B:103:0x01ef, B:105:0x01f6, B:107:0x01fa, B:109:0x01fe, B:111:0x0202, B:114:0x0218, B:115:0x021f, B:116:0x0224, B:72:0x016b, B:74:0x0175, B:78:0x0193, B:82:0x019e, B:84:0x01b6, B:85:0x01b9, B:87:0x01bb, B:75:0x017b, B:77:0x0183, B:80:0x0197, B:32:0x00a3, B:34:0x00ab, B:35:0x00b7, B:37:0x00b9, B:39:0x00c5, B:43:0x00d5, B:45:0x00db, B:52:0x00f6, B:53:0x0100, B:47:0x00e5, B:48:0x00e9, B:49:0x00ef), top: B:159:0x001e, inners: #0, #1, #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b() {
        String strA;
        dzzf dzzfVar;
        dzxw dzxwVarD;
        SharedPreferences sharedPreferencesA;
        Object objA;
        dzxz dzxzVar;
        String strB;
        Object objA2;
        boolean zBooleanValue;
        ejxr ejxrVar;
        if (!this.m) {
            String str = this.c;
            eaag eaagVar = i;
            str.getClass();
            boolean z = eaagVar.a;
            ejwl.m(true, "Attempt to access PhenotypeFlag not via codegen. All new PhenotypeFlags must be accessed through codegen APIs. If you believe you are seeing this error by mistake, you can add your flag to the exemption list located at //java/com/google/android/libraries/phenotype/client/lockdown/flags.textproto. Send the addition CL to ph-reviews@. See go/phenotype-android-codegen for information about generated code. See go/ph-lockdown for more information about this error.");
        }
        int i2 = j.get();
        if (this.d < i2) {
            synchronized (this) {
                if (this.d < i2) {
                    dzzg dzzgVar = f;
                    ejwi ejwiVar = ejud.a;
                    Object objA3 = null;
                    if (dzzgVar == null || (ejxrVar = ((dzxo) dzzgVar).b) == null) {
                        strA = null;
                        boolean z2 = false;
                        ejwl.m(dzzgVar == null, "Must call PhenotypeFlagInitializer.maybeInit() first");
                        dzzfVar = this.b;
                        if (dzzfVar.b == null) {
                            Context context = ((dzxo) dzzgVar).a;
                            Uri uri = this.b.b;
                            Object obj = dzyb.b;
                            String authority = uri.getAuthority();
                            if ("com.google.android.gms.phenotype".equals(authority)) {
                                if (dzyb.a.g()) {
                                    zBooleanValue = ((Boolean) dzyb.a.c()).booleanValue();
                                } else {
                                    synchronized (dzyb.b) {
                                        if (dzyb.a.g()) {
                                            zBooleanValue = ((Boolean) dzyb.a.c()).booleanValue();
                                        } else if (!"com.google.android.gms".equals(context.getPackageName())) {
                                            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.phenotype", Build.VERSION.SDK_INT < 29 ? 0 : VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES);
                                            if (providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                                                try {
                                                    if ((context.getPackageManager().getApplicationInfo("com.google.android.gms", 0).flags & 129) != 0) {
                                                        z2 = true;
                                                    }
                                                } catch (PackageManager.NameNotFoundException unused) {
                                                }
                                            }
                                            dzyb.a = ejwi.j(Boolean.valueOf(z2));
                                            zBooleanValue = ((Boolean) dzyb.a.c()).booleanValue();
                                        }
                                    }
                                }
                                if (zBooleanValue) {
                                    dzzf dzzfVar2 = this.b;
                                    if (dzzfVar2.g) {
                                        Context context2 = ((dzxo) dzzgVar).a;
                                        ContentResolver contentResolver = context2.getContentResolver();
                                        String lastPathSegment = dzzfVar2.b.getLastPathSegment();
                                        lastPathSegment.getClass();
                                        dzxwVarD = dzxr.d(contentResolver, dzyc.a(dzyc.c(context2, lastPathSegment)));
                                    } else {
                                        dzxwVarD = dzxr.d(((dzxo) dzzgVar).a.getContentResolver(), dzzfVar2.b);
                                    }
                                }
                                objA = (dzxwVarD == null || (objA2 = dzxwVarD.a(d())) == null) ? null : a(objA2);
                                if (objA == null) {
                                    if (!this.b.e) {
                                        Context context3 = ((dzxo) dzzgVar).a;
                                        synchronized (dzxz.class) {
                                            if (dzxz.a == null) {
                                                dzxz.a = kya.b(context3, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new dzxz(context3) : new dzxz();
                                            }
                                            dzxz dzxzVar2 = dzxz.a;
                                            if (dzxzVar2 == null || dzxzVar2.c == null || dzxzVar2.d) {
                                                dzxzVar = dzxz.a;
                                                dzxzVar.getClass();
                                            } else {
                                                try {
                                                    context3.getContentResolver().registerContentObserver(deve.a, true, dzxz.a.c);
                                                    dzxz dzxzVar3 = dzxz.a;
                                                    dzxzVar3.getClass();
                                                    dzxzVar3.d = true;
                                                } catch (SecurityException e2) {
                                                    Log.e("GservicesLoader", "Unable to register Gservices content observer", e2);
                                                }
                                                dzxzVar = dzxz.a;
                                                dzxzVar.getClass();
                                            }
                                        }
                                        dzzf dzzfVar3 = this.b;
                                        String strH = dzzfVar3.e ? null : h(dzzfVar3.c);
                                        if (strH != null && (strB = dzxzVar.a(strH)) != null) {
                                            objA3 = a(strB);
                                        }
                                    }
                                    objA = objA3 == null ? c() : objA3;
                                }
                                if (ejwiVar.g()) {
                                    objA = strA == null ? c() : a(strA);
                                }
                                this.l = objA;
                                this.d = i2;
                            } else {
                                Log.e("PhenotypeClientHelper", String.valueOf(authority).concat(" is an unsupported authority. Only com.google.android.gms.phenotype authority is supported."));
                            }
                            dzxwVarD = null;
                            if (dzxwVarD == null) {
                                if (objA == null) {
                                }
                                if (ejwiVar.g()) {
                                }
                                this.l = objA;
                                this.d = i2;
                            }
                        } else {
                            Context context4 = ((dzxo) dzzgVar).a;
                            String str2 = dzzfVar.a;
                            str2.getClass();
                            Map map = dzzm.a;
                            int i3 = dqyw.a;
                            if (str2.startsWith("direct_boot:") || dqyw.h(context4)) {
                                synchronized (dzzm.class) {
                                    final dzzm dzzmVar = (dzzm) dzzm.a.get(str2);
                                    if (dzzmVar == null) {
                                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                                        try {
                                            if (str2.startsWith("direct_boot:")) {
                                                Context contextCreateDeviceProtectedStorageContext = context4.createDeviceProtectedStorageContext();
                                                String strSubstring = str2.substring(12);
                                                int i4 = ddlq.a;
                                                sharedPreferencesA = ddlu.a(contextCreateDeviceProtectedStorageContext, strSubstring);
                                            } else {
                                                int i5 = ddlq.a;
                                                sharedPreferencesA = ddlu.a(context4, str2);
                                            }
                                            dzzmVar = new dzzm(sharedPreferencesA);
                                            dzzmVar.c = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: dzzl
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                                public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str3) {
                                                    dzzm dzzmVar2 = dzzmVar;
                                                    synchronized (dzzmVar2.d) {
                                                        dzzmVar2.e = null;
                                                        dzzh.e();
                                                    }
                                                    synchronized (dzzmVar2) {
                                                        Iterator it = dzzmVar2.f.iterator();
                                                        while (it.hasNext()) {
                                                            ((dzxs) it.next()).a();
                                                        }
                                                    }
                                                }
                                            };
                                            dzzmVar.b.registerOnSharedPreferenceChangeListener(dzzmVar.c);
                                            dzzm.a.put(str2, dzzmVar);
                                        } finally {
                                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                        }
                                    }
                                    dzxwVarD = dzzmVar;
                                }
                            } else {
                                dzxwVarD = null;
                            }
                            if (dzxwVarD == null) {
                            }
                        }
                    } else {
                        ejwiVar = (ejwi) ejxrVar.get();
                        if (ejwiVar.g()) {
                            dzxt dzxtVar = (dzxt) ejwiVar.c();
                            dzzf dzzfVar4 = this.b;
                            strA = dzxtVar.a(dzzfVar4.b, dzzfVar4.a, dzzfVar4.d, this.c);
                        }
                        boolean z22 = false;
                        ejwl.m(dzzgVar == null, "Must call PhenotypeFlagInitializer.maybeInit() first");
                        dzzfVar = this.b;
                        if (dzzfVar.b == null) {
                        }
                    }
                }
            }
        }
        return this.l;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object c() {
        if (this.n) {
            synchronized (this) {
                if (this.n) {
                    Object objA = a(this.k);
                    objA.getClass();
                    this.k = objA;
                    this.n = false;
                }
            }
        }
        return this.k;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String d() {
        return h(this.b.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(Object obj) {
        this.l = obj;
        this.d = Alert.DURATION_SHOW_INDEFINITELY;
        AtomicReference atomicReference = h;
        if (atomicReference.get() == null) {
            ArrayList arrayList = new ArrayList();
            while (!atomicReference.compareAndSet(null, arrayList) && atomicReference.get() == null) {
            }
        }
        Collection collection = (Collection) atomicReference.get();
        collection.getClass();
        collection.add(this);
    }

    public dzzh(dzzf dzzfVar, String str, String str2) {
        String str3 = dzzfVar.a;
        if (str3 == null && dzzfVar.b == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        if (str3 != null && dzzfVar.b != null) {
            throw new IllegalArgumentException("Must pass one of SharedPreferences file name or ContentProvider URI");
        }
        this.b = dzzfVar;
        this.c = str;
        this.k = str2;
        this.m = true;
        this.n = true;
    }
}
