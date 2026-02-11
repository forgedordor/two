package org.chromium.net.impl;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.os.Trace;
import defpackage.a;
import defpackage.evqs;
import defpackage.evub;
import defpackage.ffxr;
import defpackage.ffxu;
import defpackage.ffyc;
import defpackage.ffyu;
import defpackage.fgak;
import defpackage.fgal;
import defpackage.fgam;
import defpackage.fgao;
import defpackage.fgaq;
import defpackage.fgay;
import defpackage.fgaz;
import defpackage.fgba;
import defpackage.fgcn;
import defpackage.fgct;
import defpackage.fgcu;
import defpackage.fggm;
import internal.J.N;
import j$.util.DesugarCollections;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.chromium.base.BuildInfo;
import org.chromium.net.impl.CronetLibraryLoader;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class CronetLibraryLoader {
    public static fgba d;
    public static fgct e;
    private static boolean g;
    private static final Object f = new Object();
    private static final String h = "cronet.".concat(ImplVersion.getCronetVersion());
    public static final String a = "CronetLibraryLoader";
    private static final HandlerThread i = new HandlerThread("CronetInit");
    public static final ConditionVariable b = new ConditionVariable();
    public static final ConditionVariable c = new ConditionVariable();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static fgba a() {
        if (d == null) {
            new ffyu("CronetLibraryLoader#getHttpFlags waiting for HTTP flags load");
            try {
                c.block();
                Trace.endSection();
            } catch (Throwable th) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } else {
            c.block();
        }
        return d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b(Runnable runnable) {
        HandlerThread handlerThread = i;
        if (handlerThread.getLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            new Handler(handlerThread.getLooper()).post(runnable);
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040 A[Catch: all -> 0x00f1, TRY_LEAVE, TryCatch #1 {, blocks: (B:5:0x000a, B:7:0x000f, B:10:0x0014, B:12:0x001e, B:14:0x0030, B:21:0x003d, B:20:0x003a, B:23:0x0040, B:28:0x005c, B:35:0x0069, B:34:0x0066, B:36:0x006a, B:38:0x0074, B:40:0x0089, B:43:0x0091, B:45:0x00a1, B:51:0x00c2, B:52:0x00c5, B:53:0x00cc, B:48:0x00b8, B:56:0x00d1, B:57:0x00e6, B:42:0x008f, B:63:0x00f0, B:62:0x00ed, B:24:0x0047, B:26:0x004d, B:27:0x0057, B:13:0x0025, B:31:0x0061, B:37:0x0071, B:17:0x0035, B:59:0x00e8), top: B:74:0x000a, outer: #3, inners: #0, #2, #4, #5, #7, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006a A[Catch: all -> 0x00f1, TRY_LEAVE, TryCatch #1 {, blocks: (B:5:0x000a, B:7:0x000f, B:10:0x0014, B:12:0x001e, B:14:0x0030, B:21:0x003d, B:20:0x003a, B:23:0x0040, B:28:0x005c, B:35:0x0069, B:34:0x0066, B:36:0x006a, B:38:0x0074, B:40:0x0089, B:43:0x0091, B:45:0x00a1, B:51:0x00c2, B:52:0x00c5, B:53:0x00cc, B:48:0x00b8, B:56:0x00d1, B:57:0x00e6, B:42:0x008f, B:63:0x00f0, B:62:0x00ed, B:24:0x0047, B:26:0x004d, B:27:0x0057, B:13:0x0025, B:31:0x0061, B:37:0x0071, B:17:0x0035, B:59:0x00e8), top: B:74:0x000a, outer: #3, inners: #0, #2, #4, #5, #7, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008f A[Catch: all -> 0x00f1, TryCatch #1 {, blocks: (B:5:0x000a, B:7:0x000f, B:10:0x0014, B:12:0x001e, B:14:0x0030, B:21:0x003d, B:20:0x003a, B:23:0x0040, B:28:0x005c, B:35:0x0069, B:34:0x0066, B:36:0x006a, B:38:0x0074, B:40:0x0089, B:43:0x0091, B:45:0x00a1, B:51:0x00c2, B:52:0x00c5, B:53:0x00cc, B:48:0x00b8, B:56:0x00d1, B:57:0x00e6, B:42:0x008f, B:63:0x00f0, B:62:0x00ed, B:24:0x0047, B:26:0x004d, B:27:0x0057, B:13:0x0025, B:31:0x0061, B:37:0x0071, B:17:0x0035, B:59:0x00e8), top: B:74:0x000a, outer: #3, inners: #0, #2, #4, #5, #7, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a1 A[Catch: all -> 0x00f1, TryCatch #1 {, blocks: (B:5:0x000a, B:7:0x000f, B:10:0x0014, B:12:0x001e, B:14:0x0030, B:21:0x003d, B:20:0x003a, B:23:0x0040, B:28:0x005c, B:35:0x0069, B:34:0x0066, B:36:0x006a, B:38:0x0074, B:40:0x0089, B:43:0x0091, B:45:0x00a1, B:51:0x00c2, B:52:0x00c5, B:53:0x00cc, B:48:0x00b8, B:56:0x00d1, B:57:0x00e6, B:42:0x008f, B:63:0x00f0, B:62:0x00ed, B:24:0x0047, B:26:0x004d, B:27:0x0057, B:13:0x0025, B:31:0x0061, B:37:0x0071, B:17:0x0035, B:59:0x00e8), top: B:74:0x000a, outer: #3, inners: #0, #2, #4, #5, #7, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d1 A[Catch: all -> 0x00f1, TRY_ENTER, TryCatch #1 {, blocks: (B:5:0x000a, B:7:0x000f, B:10:0x0014, B:12:0x001e, B:14:0x0030, B:21:0x003d, B:20:0x003a, B:23:0x0040, B:28:0x005c, B:35:0x0069, B:34:0x0066, B:36:0x006a, B:38:0x0074, B:40:0x0089, B:43:0x0091, B:45:0x00a1, B:51:0x00c2, B:52:0x00c5, B:53:0x00cc, B:48:0x00b8, B:56:0x00d1, B:57:0x00e6, B:42:0x008f, B:63:0x00f0, B:62:0x00ed, B:24:0x0047, B:26:0x004d, B:27:0x0057, B:13:0x0025, B:31:0x0061, B:37:0x0071, B:17:0x0035, B:59:0x00e8), top: B:74:0x000a, outer: #3, inners: #0, #2, #4, #5, #7, #8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean c(Context context, fgcn fgcnVar, boolean z) {
        fgaz fgazVar;
        String cronetVersion;
        int i2;
        new ffyu("CronetLibraryLoader#ensureInitialized");
        try {
            synchronized (f) {
                if (g) {
                    Trace.endSection();
                    return false;
                }
                ffxu.a = context;
                HandlerThread handlerThread = i;
                if (!handlerThread.isAlive()) {
                    new ffyu("CronetLibraryLoader#ensureInitialized starting init thread");
                    try {
                        handlerThread.start();
                        b(new Runnable() { // from class: fgcr
                            /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                            /* JADX WARN: Code restructure failed: missing block: B:162:0x0283, code lost:
                            
                                r0 = new defpackage.fgba(r8);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:163:0x0288, code lost:
                            
                                android.os.Trace.endSection();
                                org.chromium.net.impl.CronetLibraryLoader.d = r0;
                                org.chromium.net.impl.CronetLibraryLoader.e.a = (int) (android.os.SystemClock.uptimeMillis() - r2);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:164:0x0297, code lost:
                            
                                android.os.Trace.endSection();
                                org.chromium.net.impl.CronetLibraryLoader.c.open();
                                r0 = (defpackage.fgaz) org.chromium.net.impl.CronetLibraryLoader.d.a().get("Cronet_log_me");
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:165:0x02ad, code lost:
                            
                                if (r0 == null) goto L167;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:166:0x02af, code lost:
                            
                                defpackage.ffyc.f(org.chromium.net.impl.CronetLibraryLoader.a, "HTTP flags log line: %s", r0.d());
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:167:0x02ba, code lost:
                            
                                r0 = new java.util.ArrayList();
                                r1 = org.chromium.net.impl.CronetLibraryLoader.d.a().entrySet().iterator();
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:169:0x02d1, code lost:
                            
                                if (r1.hasNext() == false) goto L280;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:170:0x02d3, code lost:
                            
                                r2 = (java.util.Map.Entry) r1.next();
                                r4 = java.lang.Long.valueOf(defpackage.fggw.a((java.lang.String) r2.getKey()));
                                r2 = (defpackage.fgaz) r2.getValue();
                                r5 = r2.f() - 1;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:171:0x02f5, code lost:
                            
                                if (r5 == 0) goto L180;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:172:0x02f7, code lost:
                            
                                if (r5 == 1) goto L179;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:174:0x02fa, code lost:
                            
                                if (r5 == 2) goto L178;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:175:0x02fc, code lost:
                            
                                if (r5 == 3) goto L177;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:176:0x02fe, code lost:
                            
                                r8 = defpackage.fggw.b(r2.c().I());
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:177:0x030b, code lost:
                            
                                r8 = defpackage.fggw.a(r2.d());
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:178:0x0314, code lost:
                            
                                r8 = java.lang.Math.round(r2.a() * 1.0E9d);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:179:0x0324, code lost:
                            
                                r8 = r2.b();
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:181:0x032f, code lost:
                            
                                if (r2.e() == false) goto L183;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:182:0x0331, code lost:
                            
                                r8 = 1;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:183:0x0334, code lost:
                            
                                r8 = 0;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:184:0x0336, code lost:
                            
                                r0.add(new android.util.Pair(r4, java.lang.Long.valueOf(r8)));
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:185:0x0341, code lost:
                            
                                java.util.Collections.sort(r0, new defpackage.fgcs());
                                org.chromium.net.impl.CronetLibraryLoader.e.c = new java.util.ArrayList();
                                org.chromium.net.impl.CronetLibraryLoader.e.d = new java.util.ArrayList();
                                r1 = r0.size();
                                r2 = 0;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:186:0x0360, code lost:
                            
                                if (r2 >= r1) goto L287;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:187:0x0362, code lost:
                            
                                r3 = (android.util.Pair) r0.get(r2);
                                org.chromium.net.impl.CronetLibraryLoader.e.c.add((java.lang.Long) r3.first);
                                org.chromium.net.impl.CronetLibraryLoader.e.d.add((java.lang.Long) r3.second);
                                r2 = r2 + 1;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:188:0x0381, code lost:
                            
                                org.chromium.net.NetworkChangeNotifier.init();
                                r0 = (defpackage.fgaz) org.chromium.net.impl.CronetLibraryLoader.a().a().get("Cronet_UpdateNetworkStateOnlyOnceOnStartup");
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:189:0x0394, code lost:
                            
                                if (r0 == null) goto L193;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:191:0x039a, code lost:
                            
                                if (r0.e() == false) goto L193;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:192:0x039c, code lost:
                            
                                r7 = true;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:193:0x039e, code lost:
                            
                                r7 = false;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:194:0x039f, code lost:
                            
                                r1 = !r7;
                                org.chromium.net.NetworkChangeNotifier.setAutoDetectConnectivityState(new org.chromium.net.RegistrationPolicyAlwaysRegister(), r1);
                                new defpackage.ffyu("CronetLibraryLoader#initializeOnInitThread waiting on library load");
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:195:0x03b0, code lost:
                            
                                org.chromium.net.impl.CronetLibraryLoader.b.block();
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:196:0x03b5, code lost:
                            
                                android.os.Trace.endSection();
                                new defpackage.ffyu("CronetLibraryLoader#ensureInitialized calling cronetInitOnInitThread");
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:197:0x03bf, code lost:
                            
                                internal.J.N.MROCxiBo(r1);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:198:0x03c2, code lost:
                            
                                android.os.Trace.endSection();
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:199:0x03c5, code lost:
                            
                                android.os.Trace.endSection();
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:200:0x03c8, code lost:
                            
                                return;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:201:0x03c9, code lost:
                            
                                r0 = move-exception;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:208:0x03d4, code lost:
                            
                                r0 = move-exception;
                             */
                            /* JADX WARN: Removed duplicated region for block: B:157:0x0254 A[Catch: RuntimeException -> 0x0260, all -> 0x03df, TRY_LEAVE, TryCatch #19 {all -> 0x03df, blocks: (B:65:0x0128, B:66:0x013f, B:68:0x0147, B:69:0x014d, B:70:0x0159, B:72:0x015f, B:74:0x016c, B:76:0x0174, B:78:0x0179, B:79:0x017f, B:82:0x0189, B:85:0x018f, B:90:0x0198, B:92:0x019f, B:106:0x01be, B:115:0x01cf, B:127:0x01ec, B:128:0x01f5, B:157:0x0254, B:129:0x01f6, B:131:0x01fb, B:133:0x0202, B:132:0x0200, B:134:0x0206, B:136:0x020d, B:137:0x0212, B:138:0x0216, B:140:0x021a, B:142:0x0224, B:143:0x0228, B:145:0x022c, B:147:0x0237, B:148:0x023b, B:150:0x023f, B:152:0x0249, B:153:0x024d, B:160:0x0261, B:161:0x0282, B:162:0x0283), top: B:264:0x0128, outer: #4, inners: #15 }] */
                            /* JADX WARN: Removed duplicated region for block: B:269:0x025d A[SYNTHETIC] */
                            /* JADX WARN: Removed duplicated region for block: B:59:0x0102  */
                            /* JADX WARN: Removed duplicated region for block: B:60:0x0104  */
                            @Override // java.lang.Runnable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final void run() {
                                int i3;
                                fgax fgaxVarBuild;
                                ApplicationInfo applicationInfo;
                                String packageName;
                                fgaz fgazVar2;
                                fgaz fgazVar3;
                                String str = CronetLibraryLoader.a;
                                new ffyu("CronetLibraryLoader#initializeOnInitThread");
                                try {
                                    CronetLibraryLoader.e = new fgct();
                                    new ffyu("CronetLibraryLoader#initializeOnInitThread loading HTTP flags");
                                    try {
                                        long jUptimeMillis = SystemClock.uptimeMillis();
                                        Context context2 = ffxu.a;
                                        i3 = 0;
                                        if (fgdd.a(context2).getBoolean("android.net.http.ReadHttpFlags", true)) {
                                            try {
                                                new ffyu("HttpFlagsLoader#getProviderApplicationInfo");
                                            } catch (RuntimeException e2) {
                                                ffyc.g("HttpFlagsLoader", "Unable to load HTTP flags file", e2);
                                            }
                                            try {
                                                ResolveInfo resolveInfoResolveService = context2.getPackageManager().resolveService(new Intent("android.net.http.FLAGS_FILE_PROVIDER"), 1048576);
                                                if (resolveInfoResolveService == null) {
                                                    ffyc.e("HttpFlagsLoader", "Unable to resolve the HTTP flags file provider package. This is expected if the host system is not set up to provide HTTP flags.");
                                                    Trace.endSection();
                                                    applicationInfo = null;
                                                } else {
                                                    applicationInfo = resolveInfoResolveService.serviceInfo.applicationInfo;
                                                    Trace.endSection();
                                                }
                                                if (applicationInfo != null) {
                                                    ffyc.b("HttpFlagsLoader", "Found application exporting HTTP flags: %s", applicationInfo.packageName);
                                                    File file = new File(new File(new File(applicationInfo.deviceProtectedDataDir), "app_httpflags"), "flags.binarypb");
                                                    ffyc.b("HttpFlagsLoader", "HTTP flags file path: %s", file.getAbsolutePath());
                                                    new ffyu("HttpFlagsLoader#loadFlagsFile");
                                                    try {
                                                        try {
                                                            FileInputStream fileInputStream = new FileInputStream(file);
                                                            try {
                                                                fgaxVarBuild = (fgax) fgax.parseDelimitedFrom(fgax.DEFAULT_INSTANCE, fileInputStream);
                                                                fileInputStream.close();
                                                                Trace.endSection();
                                                            } finally {
                                                            }
                                                        } finally {
                                                        }
                                                    } catch (FileNotFoundException unused) {
                                                        ffyc.f("HttpFlagsLoader", "HTTP flags file `%s` is missing. This is expected if HTTP flags functionality is currently disabled in the host system.", file.getPath());
                                                        Trace.endSection();
                                                        fgaxVarBuild = null;
                                                    } catch (IOException e3) {
                                                        throw new RuntimeException("Unable to read HTTP flags file", e3);
                                                    }
                                                    if (fgaxVarBuild != null) {
                                                        ffyc.b("HttpFlagsLoader", "Successfully loaded HTTP flags: %s", fgaxVarBuild);
                                                        CronetLibraryLoader.e.b = Boolean.valueOf(fgaxVarBuild == null);
                                                    }
                                                }
                                                fgaxVarBuild = null;
                                                CronetLibraryLoader.e.b = Boolean.valueOf(fgaxVarBuild == null);
                                            } finally {
                                            }
                                        } else {
                                            ffyc.b(CronetLibraryLoader.a, "Not loading HTTP flags because they are disabled in the manifest", new Object[0]);
                                            fgaxVarBuild = null;
                                        }
                                        if (fgaxVarBuild == null) {
                                            fgaxVarBuild = ((fgav) fgax.DEFAULT_INSTANCE.createBuilder()).build();
                                        }
                                        packageName = context2.getPackageName();
                                        new ffyu("Cronet ResolvedFlags#resolve");
                                    } finally {
                                        try {
                                            Trace.endSection();
                                            throw th;
                                        } catch (Throwable th) {
                                            th.addSuppressed(th);
                                        }
                                    }
                                } finally {
                                }
                                try {
                                    int[] iArrB = fgba.b("136.0.7091.2");
                                    HashMap map = new HashMap();
                                    Iterator it = DesugarCollections.unmodifiableMap(fgaxVarBuild.flags_).entrySet().iterator();
                                    while (true) {
                                        int i4 = 2;
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        Map.Entry entry = (Map.Entry) it.next();
                                        try {
                                            for (fgat fgatVar : ((fgau) entry.getValue()).constrainedValues_) {
                                                fgazVar2 = null;
                                                if ((fgatVar.bitField0_ & 1) == 0 || fgatVar.appId_.equals(packageName)) {
                                                    if ((fgatVar.bitField0_ & i4) != 0) {
                                                        int[] iArrB2 = fgba.b(fgatVar.minVersion_);
                                                        while (true) {
                                                            int length = iArrB.length;
                                                            int length2 = iArrB2.length;
                                                            if (i3 >= Math.max(length, length2)) {
                                                                break;
                                                            }
                                                            int i5 = i3 < length ? iArrB[i3] : 0;
                                                            int i6 = i3 < length2 ? iArrB2[i3] : 0;
                                                            if (i5 > i6) {
                                                                break;
                                                            }
                                                            if (i5 < i6) {
                                                                i3 = 0;
                                                                i4 = 2;
                                                                break;
                                                            }
                                                            i3++;
                                                        }
                                                    }
                                                    int i7 = fgatVar.valueCase_;
                                                    int i8 = i7 != 0 ? i7 != 3 ? i7 != 4 ? i7 != 5 ? i7 != 6 ? i7 != 7 ? 0 : 5 : 4 : 3 : 2 : 1 : 6;
                                                    int i9 = i8 - 1;
                                                    if (i8 == 0) {
                                                        throw null;
                                                    }
                                                    if (i9 == 0) {
                                                        fgazVar3 = new fgaz(i7 == 3 ? ((Boolean) fgatVar.value_).booleanValue() : false);
                                                    } else if (i9 == 1) {
                                                        fgazVar3 = new fgaz(i7 == 4 ? ((Long) fgatVar.value_).longValue() : 0L);
                                                    } else if (i9 == 2) {
                                                        fgazVar3 = new fgaz(i7 == 5 ? ((Float) fgatVar.value_).floatValue() : 0.0f);
                                                    } else if (i9 == 3) {
                                                        fgazVar3 = new fgaz(i7 == 6 ? (String) fgatVar.value_ : "");
                                                    } else if (i9 != 4) {
                                                        if (i9 != 5) {
                                                            throw new IllegalArgumentException("Flag value uses unknown value type ".concat(i8 != 1 ? i8 != 2 ? i8 != 3 ? i8 != 4 ? i8 != 5 ? "VALUE_NOT_SET" : "BYTES_VALUE" : "STRING_VALUE" : "FLOAT_VALUE" : "INT_VALUE" : "BOOL_VALUE"));
                                                        }
                                                        fgazVar3 = fgazVar2;
                                                    } else {
                                                        fgazVar3 = new fgaz(i7 == 7 ? (evqs) fgatVar.value_ : evqs.b);
                                                    }
                                                    if (fgazVar3 == null) {
                                                        map.put((String) entry.getKey(), fgazVar3);
                                                    }
                                                    i3 = 0;
                                                }
                                            }
                                            fgazVar2 = null;
                                            fgazVar3 = fgazVar2;
                                            if (fgazVar3 == null) {
                                            }
                                            i3 = 0;
                                        } catch (RuntimeException e4) {
                                            throw new IllegalArgumentException("Unable to resolve HTTP flag `" + ((String) entry.getKey()) + "`", e4);
                                        }
                                        try {
                                            Trace.endSection();
                                            throw th;
                                        } catch (Throwable th2) {
                                            th.addSuppressed(th2);
                                        }
                                    }
                                } finally {
                                }
                            }
                        });
                        Trace.endSection();
                        if (z) {
                            new ffyu("CronetLibraryLoader#ensureInitialized loading native library");
                            try {
                                if (fgcnVar.e() != null) {
                                    fgcnVar.e().loadLibrary(h);
                                } else {
                                    System.loadLibrary(h);
                                }
                                Trace.endSection();
                                new ffyu("CronetLibraryLoader#ensureInitialized calling nativeInit");
                                try {
                                    N.MAuYp$hS();
                                    Trace.endSection();
                                    fgazVar = (fgaz) a().a().get("Cronet_InitializeBuildInfoOnStartup");
                                    if (fgazVar != null || fgazVar.e()) {
                                        BuildInfo buildInfo = ffxr.a;
                                    }
                                    cronetVersion = ImplVersion.getCronetVersion();
                                    if (cronetVersion.equals(fgcu.a())) {
                                        throw new RuntimeException(String.format("Expected Cronet version number %s, actual version number %s.", cronetVersion, fgcu.a()));
                                    }
                                    ffyc.h(a, "Cronet version: %s, arch: %s", cronetVersion, System.getProperty("os.arch"));
                                    if (!ffyc.k("chromium", 2)) {
                                        i2 = ffyc.k("chromium", 3) ? -1 : -2;
                                        b.open();
                                        g = true;
                                        Trace.endSection();
                                        return true;
                                    }
                                    N.Mrxu2pQS(i2);
                                    b.open();
                                    g = true;
                                    Trace.endSection();
                                    return true;
                                } finally {
                                    try {
                                        Trace.endSection();
                                    } catch (Throwable th) {
                                        th.addSuppressed(th);
                                    }
                                }
                            } finally {
                            }
                        }
                        new ffyu("CronetLibraryLoader#ensureInitialized calling nativeInit");
                        N.MAuYp$hS();
                        Trace.endSection();
                        fgazVar = (fgaz) a().a().get("Cronet_InitializeBuildInfoOnStartup");
                        if (fgazVar != null) {
                            BuildInfo buildInfo2 = ffxr.a;
                        }
                        cronetVersion = ImplVersion.getCronetVersion();
                        if (cronetVersion.equals(fgcu.a())) {
                        }
                    } finally {
                    }
                } else if (z) {
                }
            }
        } catch (Throwable th2) {
            try {
                Trace.endSection();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void ensureInitializedFromNative() {
        c(ffxu.a, null, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static byte[] getBaseFeatureOverrides() {
        fgak fgakVar;
        fgba fgbaVarA = a();
        HashMap map = new HashMap();
        for (Map.Entry entry : fgbaVarA.a().entrySet()) {
            try {
                String str = (String) entry.getKey();
                fgaz fgazVar = (fgaz) entry.getValue();
                if (str.startsWith("ChromiumBaseFeature_")) {
                    String strSubstring = str.substring(20);
                    fgak fgakVar2 = new fgak();
                    int iIndexOf = strSubstring.indexOf("_PARAM_");
                    if (iIndexOf < 0) {
                        fgakVar2.a = strSubstring;
                    } else {
                        fgakVar2.a = strSubstring.substring(0, iIndexOf);
                        fgakVar2.b = strSubstring.substring(iIndexOf + 7);
                    }
                    fgakVar = fgakVar2;
                } else {
                    fgakVar = null;
                }
                if (fgakVar != null) {
                    fgam fgamVar = (fgam) map.get(fgakVar.a);
                    if (fgamVar == null) {
                        fgamVar = (fgam) fgao.DEFAULT_INSTANCE.createBuilder();
                        map.put(fgakVar.a, fgamVar);
                    }
                    String str2 = fgakVar.b;
                    if (str2 == null) {
                        int iF = fgazVar.f();
                        if (iF != 1) {
                            throw new IllegalArgumentException("HTTP flag has type " + fgay.a(iF) + ", but only boolean flags are supported as base::Feature overrides");
                        }
                        boolean zE = fgazVar.e();
                        fgamVar.copyOnWrite();
                        fgao fgaoVar = (fgao) fgamVar.instance;
                        int i2 = fgao.ENABLED_FIELD_NUMBER;
                        fgaoVar.bitField0_ |= 1;
                        fgaoVar.enabled_ = zE;
                    } else {
                        int iF2 = fgazVar.f() - 1;
                        evqs evqsVarC = iF2 != 0 ? iF2 != 1 ? iF2 != 2 ? iF2 != 3 ? fgazVar.c() : evqs.y(fgazVar.d(), StandardCharsets.UTF_8) : evqs.y(Float.toString(fgazVar.a()), StandardCharsets.UTF_8) : evqs.y(Long.toString(fgazVar.b(), 10), StandardCharsets.UTF_8) : evqs.y(true != fgazVar.e() ? "false" : "true", StandardCharsets.UTF_8);
                        evqsVarC.getClass();
                        fgamVar.copyOnWrite();
                        fgao fgaoVar2 = (fgao) fgamVar.instance;
                        int i3 = fgao.ENABLED_FIELD_NUMBER;
                        evub<String, evqs> evubVar = fgaoVar2.params_;
                        if (!evubVar.b) {
                            fgaoVar2.params_ = evubVar.a();
                        }
                        fgaoVar2.params_.put(str2, evqsVarC);
                    }
                }
            } catch (RuntimeException e2) {
                throw new IllegalArgumentException("Could not parse HTTP flag `" + ((String) entry.getKey()) + "` as a base::Feature override", e2);
            }
        }
        fgal fgalVar = (fgal) fgaq.DEFAULT_INSTANCE.createBuilder();
        for (Map.Entry entry2 : map.entrySet()) {
            String str3 = (String) entry2.getKey();
            fgao fgaoVarBuild = ((fgam) entry2.getValue()).build();
            str3.getClass();
            fgaoVarBuild.getClass();
            fgalVar.copyOnWrite();
            fgaq fgaqVar = (fgaq) fgalVar.instance;
            evub<String, fgao> evubVar2 = fgaqVar.featureStates_;
            if (!evubVar2.b) {
                fgaqVar.featureStates_ = evubVar2.a();
            }
            fgaqVar.featureStates_.put(str3, fgaoVarBuild);
        }
        return fgalVar.build().toByteArray();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String getDefaultUserAgent() {
        return fggm.a(ffxu.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void setNetworkThreadPriorityOnNetworkThread(int i2) throws SecurityException, IllegalArgumentException {
        ffyc.b(a, a.g(i2, "Setting network thread priority to "), new Object[0]);
        Process.setThreadPriority(i2);
    }
}
