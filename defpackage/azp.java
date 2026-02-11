package defpackage;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.util.SparseArray;
import androidx.camera.camera2.Camera2Config$DefaultProvider;
import androidx.camera.core.impl.MetadataHolderService;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class azp {
    public static final Object a = new Object();
    public static final SparseArray b = new SparseArray();
    public final bjb c;
    public final Object d;
    public final azr e;
    public final Executor f;
    public final Handler g;
    public final HandlerThread h;
    public biq i;
    public bnm j;
    public brh k;
    public final bcl l;
    public final ListenableFuture m;
    public ListenableFuture n;
    public final Integer o;
    public int p;
    public apm q;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public azp(final Context context) throws PackageManager.NameNotFoundException {
        ListenableFuture listenableFutureA;
        blx blxVar = new blx();
        this.c = new bjb();
        Object obj = new Object();
        this.d = obj;
        boolean z = true;
        this.p = 1;
        this.n = bqk.b(null);
        Camera2Config$DefaultProvider camera2Config$DefaultProviderF = f(context);
        if (camera2Config$DefaultProviderF == null) {
            throw new IllegalStateException("CameraX is not configured properly. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
        }
        azr cameraXConfig = camera2Config$DefaultProviderF.getCameraXConfig();
        this.e = cameraXConfig;
        Object objA = (blt) cameraXConfig.l.n(azr.j, null);
        if (objA != null) {
            Objects.toString(objA);
            bbs.a("CameraX", "QuirkSettings from CameraXConfig: ".concat(objA.toString()));
        } else {
            objA = blxVar.a(context);
            Objects.toString(objA);
            bbs.a("CameraX", "QuirkSettings from app metadata: ".concat(String.valueOf(objA)));
        }
        if (objA == null) {
            objA = blv.a;
            Objects.toString(objA);
            bbs.a("CameraX", "QuirkSettings by default: ".concat(String.valueOf(objA)));
        }
        blv.b.c.e(objA);
        ((Integer) cameraXConfig.l.n(azr.k, -1)).intValue();
        Executor executor = (Executor) cameraXConfig.l.n(azr.d, null);
        Handler handler = (Handler) cameraXConfig.l.n(azr.e, null);
        this.f = executor == null ? new azb() : executor;
        if (handler == null) {
            HandlerThread handlerThread = new HandlerThread("CameraX-scheduler", 10);
            this.h = handlerThread;
            handlerThread.start();
            this.g = laf.a(handlerThread.getLooper());
        } else {
            this.h = null;
            this.g = handler;
        }
        Integer num = (Integer) blz.c(cameraXConfig, azr.f, null);
        this.o = num;
        synchronized (a) {
            if (num != null) {
                lcg.f(num.intValue(), 3, 6, "minLogLevel");
                SparseArray sparseArray = b;
                sparseArray.put(num.intValue(), Integer.valueOf(sparseArray.get(num.intValue()) != null ? ((Integer) sparseArray.get(num.intValue())).intValue() + 1 : 1));
                d();
            }
        }
        bcl bclVar = (bcl) cameraXConfig.l.n(azr.i, bcl.a);
        bclVar.getClass();
        this.l = bclVar instanceof bmb ? ((bmb) bclVar).b() : new bmz(bclVar);
        synchronized (obj) {
            if (this.p != 1) {
                z = false;
            }
            lcg.d(z, "CameraX.initInternal() should only be called once per instance");
            this.p = 2;
            listenableFutureA = kol.a(new koi() { // from class: azn
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.koi
                public final Object a(kog kogVar) {
                    azp azpVar = this.a;
                    azpVar.b(azpVar.f, SystemClock.elapsedRealtime(), 1, context, kogVar);
                    return "CameraX initInternal";
                }
            });
        }
        this.m = listenableFutureA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void d() {
        SparseArray sparseArray = b;
        if (sparseArray.size() == 0) {
            bbs.a = 3;
            return;
        }
        if (sparseArray.get(3) != null) {
            bbs.a = 3;
            return;
        }
        if (sparseArray.get(4) != null) {
            bbs.a = 4;
        } else if (sparseArray.get(5) != null) {
            bbs.a = 5;
        } else if (sparseArray.get(6) != null) {
            bbs.a = 6;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void e(biv bivVar) {
        if (plm.c()) {
            plm.b("CX:CameraProvider-RetryStatus", bivVar != null ? bivVar.a : -1);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static Camera2Config$DefaultProvider f(Context context) throws PackageManager.NameNotFoundException {
        Context contextA = bnw.a(context);
        while (true) {
            if (!(contextA instanceof ContextWrapper)) {
                break;
            }
            if (contextA instanceof Application) {
                break;
            }
            contextA = ((ContextWrapper) contextA).getBaseContext();
        }
        try {
            Context contextA2 = bnw.a(context);
            ServiceInfo serviceInfo = contextA2.getPackageManager().getServiceInfo(new ComponentName(contextA2, (Class<?>) MetadataHolderService.class), 640);
            String string = serviceInfo.metaData != null ? serviceInfo.metaData.getString("androidx.camera.core.impl.MetadataHolderService.DEFAULT_CONFIG_PROVIDER") : null;
            if (string != null) {
                return (Camera2Config$DefaultProvider) Class.forName(string).getDeclaredConstructor(null).newInstance(null);
            }
            bbs.c("CameraX", "No default CameraXConfig.Provider specified in meta-data. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
            return null;
        } catch (PackageManager.NameNotFoundException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | NullPointerException | InvocationTargetException e) {
            bbs.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final biq a() {
        biq biqVar = this.i;
        if (biqVar != null) {
            return biqVar;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(final Executor executor, final long j, final int i, final Context context, final kog kogVar) {
        executor.execute(new Runnable() { // from class: azm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:126:0x02fc  */
            /* JADX WARN: Removed duplicated region for block: B:132:0x0347 A[Catch: all -> 0x02e0, TryCatch #0 {all -> 0x02e0, blocks: (B:3:0x0018, B:5:0x0026, B:7:0x0054, B:9:0x006c, B:11:0x007d, B:13:0x009e, B:14:0x00a8, B:20:0x00ba, B:24:0x00cf, B:25:0x00d0, B:26:0x00d6, B:97:0x02a4, B:41:0x0178, B:43:0x0181, B:45:0x0187, B:47:0x0191, B:85:0x026b, B:86:0x026e, B:48:0x01bd, B:49:0x01c5, B:51:0x01c8, B:53:0x01ce, B:59:0x01e4, B:60:0x0208, B:63:0x0212, B:65:0x0219, B:70:0x022d, B:73:0x0237, B:75:0x023d, B:79:0x0251, B:87:0x0277, B:88:0x0294, B:78:0x024a, B:69:0x0226, B:57:0x01db, B:124:0x02ea, B:128:0x0301, B:130:0x0337, B:131:0x033d, B:132:0x0347, B:133:0x034a, B:137:0x034f, B:139:0x0353, B:140:0x035b, B:142:0x035f, B:143:0x0388, B:145:0x038c, B:146:0x0390, B:151:0x039e, B:98:0x02a5, B:99:0x02b3, B:106:0x02bc, B:107:0x02ca, B:108:0x02cb, B:109:0x02d9, B:135:0x034c, B:136:0x034e), top: B:155:0x0018, inners: #17 }] */
            /* JADX WARN: Removed duplicated region for block: B:134:0x034b  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                Context context2;
                bck bckVarA;
                blo bloVar;
                bip bipVar;
                bio bioVar;
                Integer num;
                ThreadPoolExecutor threadPoolExecutor;
                plm.a("CX:initAndRetryRecursively");
                Context context3 = context;
                final int i2 = i;
                Context contextA = bnw.a(context3);
                final azp azpVar = this.a;
                final Executor executor2 = executor;
                final long j2 = j;
                final kog kogVar2 = kogVar;
                try {
                    try {
                        bloVar = azpVar.e.l;
                        bipVar = (bip) bloVar.n(azr.a, null);
                        try {
                        } catch (bbq e) {
                            e = e;
                        } catch (bjg e2) {
                            e = e2;
                        } catch (RuntimeException e3) {
                            e = e3;
                        }
                    } finally {
                        Trace.endSection();
                    }
                } catch (bbq | bjg | RuntimeException e4) {
                    e = e4;
                    context2 = contextA;
                }
                if (bipVar == null) {
                    throw new bbq(new IllegalArgumentException("Invalid app configuration provided. Missing CameraFactory."));
                }
                bhc bhcVar = new bhc(azpVar.f, azpVar.g);
                azg azgVar = (azg) bloVar.n(azr.g, null);
                long jLongValue = ((Long) bloVar.n(azr.h, -1L)).longValue();
                bnl bnlVar = (bnl) bloVar.n(azr.c, null);
                if (bnlVar == null) {
                    throw new bbq(new IllegalArgumentException("Invalid app configuration provided. Missing UseCaseConfigFactory."));
                }
                azpVar.j = bnlVar.a(contextA);
                azpVar.k = new bri(azpVar.j);
                Context context4 = contextA;
                try {
                    azpVar.i = bipVar.a(context4, bhcVar, azgVar, jLongValue, azpVar.k);
                    bioVar = (bio) bloVar.n(azr.b, null);
                } catch (bbq e5) {
                    e = e5;
                    context2 = context4;
                    biv bivVar = new biv(j2, e);
                    bckVarA = azpVar.l.a(bivVar);
                    azp.e(bivVar);
                    if (!bckVarA.e || i2 >= Integer.MAX_VALUE) {
                        synchronized (azpVar.d) {
                            azpVar.p = 3;
                        }
                        if (bckVarA.f) {
                            azpVar.c();
                            kogVar2.b(null);
                        } else if (e instanceof bjg) {
                            String str = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((bjg) e).a;
                            bbs.d("CameraX", str, e);
                            kogVar2.c(new bbq(new azj(str)));
                        } else if (e instanceof bbq) {
                            kogVar2.c(e);
                        } else {
                            kogVar2.c(new bbq(e));
                        }
                    } else {
                        bbs.g("CameraX", "Retry init. Start time " + j2 + " current time " + SystemClock.elapsedRealtime(), e);
                        Handler handler = azpVar.g;
                        final Context context5 = context2;
                        Runnable runnable = new Runnable() { // from class: azl
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.lang.Runnable
                            public final void run() {
                                azpVar.b(executor2, j2, i2 + 1, context5, kogVar2);
                            }
                        };
                        long j3 = bckVarA.d;
                        if (Build.VERSION.SDK_INT >= 28) {
                            handler.postDelayed(runnable, "retry_token", j3);
                        } else {
                            Message messageObtain = Message.obtain(handler, runnable);
                            messageObtain.obj = "retry_token";
                            handler.sendMessageDelayed(messageObtain, j3);
                        }
                    }
                } catch (bjg e6) {
                    e = e6;
                    context2 = context4;
                    biv bivVar2 = new biv(j2, e);
                    bckVarA = azpVar.l.a(bivVar2);
                    azp.e(bivVar2);
                    if (bckVarA.e) {
                        synchronized (azpVar.d) {
                        }
                    }
                } catch (RuntimeException e7) {
                    e = e7;
                    context2 = context4;
                    biv bivVar22 = new biv(j2, e);
                    bckVarA = azpVar.l.a(bivVar22);
                    azp.e(bivVar22);
                    if (bckVarA.e) {
                    }
                }
                if (bioVar == null) {
                    throw new bbq(new IllegalArgumentException("Invalid app configuration provided. Missing CameraDeviceSurfaceManager."));
                }
                biq biqVar = azpVar.i;
                azpVar.q = bioVar.a(context4, ((amc) biqVar).e, biqVar.b());
                brh brhVar = azpVar.k;
                apm apmVar = azpVar.q;
                apmVar.getClass();
                ((bri) brhVar).b = apmVar;
                if (executor2 instanceof azb) {
                    azb azbVar = (azb) executor2;
                    biq biqVar2 = azpVar.i;
                    lcg.i(biqVar2);
                    synchronized (azbVar.a) {
                        if (azbVar.b.isShutdown()) {
                            azbVar.b = azb.a();
                        }
                        threadPoolExecutor = azbVar.b;
                    }
                    int iMax = Math.max(1, biqVar2.b().size());
                    threadPoolExecutor.setMaximumPoolSize(iMax);
                    threadPoolExecutor.setCorePoolSize(iMax);
                }
                bjb bjbVar = azpVar.c;
                biq biqVar3 = azpVar.i;
                try {
                    synchronized (bjbVar.a) {
                        try {
                        } catch (azj e8) {
                            e = e8;
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                        for (String str2 : biqVar3.b()) {
                            bbs.a("CameraRepository", a.v(str2, "Added camera: "));
                            Map map = bjbVar.b;
                            if (!((amc) biqVar3).f.contains(str2)) {
                                throw new IllegalArgumentException("The given camera id is not on the available camera id list.");
                            }
                            Context context6 = ((amc) biqVar3).a;
                            avp avpVar = ((amc) biqVar3).e;
                            ann annVarA = ((amc) biqVar3).a(str2);
                            bdx bdxVar = ((amc) biqVar3).b;
                            bje bjeVar = ((amc) biqVar3).d;
                            bjf bjfVar = ((amc) biqVar3).c;
                            Context context7 = context4;
                            bjb bjbVar2 = bjbVar;
                            try {
                                map.put(str2, new anm(context6, avpVar, str2, annVarA, bdxVar, bjeVar, ((bhc) bjfVar).a, ((bhc) bjfVar).b, ((amc) biqVar3).g, ((amc) biqVar3).h));
                                context4 = context7;
                                bjbVar = bjbVar2;
                            } catch (azj e9) {
                                e = e9;
                            }
                            e = e9;
                            throw new bbq(e);
                        }
                        Context context8 = context4;
                        bjb bjbVar3 = bjbVar;
                        azg azgVar2 = bjh.a;
                        int i3 = 0;
                        if (Build.VERSION.SDK_INT < 34 || context8.getDeviceId() == 0) {
                            if (azgVar != null) {
                                try {
                                    Integer numB = azgVar.b();
                                    if (numB == null) {
                                        bbs.f("CameraValidator", "No lens facing info in the availableCamerasSelector, don't verify the camera lens facing.");
                                    } else {
                                        num = numB;
                                    }
                                } catch (IllegalStateException e10) {
                                    bbs.d("CameraValidator", "Cannot get lens facing from the availableCamerasSelector don't verify the camera lens facing.", e10);
                                }
                            } else {
                                num = null;
                            }
                            bbs.a("CameraValidator", "Verifying camera lens facing on " + Build.DEVICE + ", lensFacingInteger: " + num);
                            PackageManager packageManager = context8.getPackageManager();
                            try {
                                if (packageManager.hasSystemFeature("android.hardware.camera") && (azgVar == null || num.intValue() == 1)) {
                                    azg.b.a(bjbVar3.a());
                                    i3 = 1;
                                }
                                e = null;
                            } catch (IllegalArgumentException e11) {
                                e = e11;
                                bbs.g("CameraValidator", "Camera LENS_FACING_BACK verification failed", e);
                            }
                            try {
                                if (packageManager.hasSystemFeature("android.hardware.camera.front") && (azgVar == null || num.intValue() == 0)) {
                                    azg.a.a(bjbVar3.a());
                                    i3++;
                                }
                            } catch (IllegalArgumentException e12) {
                                e = e12;
                                bbs.g("CameraValidator", "Camera LENS_FACING_FRONT verification failed", e);
                            }
                            try {
                                bjh.a.a(bjbVar3.a());
                                bbs.a("CameraValidator", "Found a LENS_FACING_EXTERNAL camera");
                                i3++;
                            } catch (IllegalArgumentException unused) {
                            }
                            if (e != null) {
                                LinkedHashSet linkedHashSetA = bjbVar3.a();
                                Objects.toString(linkedHashSetA);
                                bbs.c("CameraValidator", "Camera LensFacing verification failed, existing cameras: ".concat(linkedHashSetA.toString()));
                                throw new bjg("Expected camera missing from device.", i3, e);
                            }
                        } else {
                            LinkedHashSet linkedHashSetA2 = bjbVar3.a();
                            if (linkedHashSetA2.isEmpty()) {
                                throw new bjg("No cameras available", 0, null);
                            }
                            bbs.a("CameraValidator", "Virtual device with ID: " + context8.getDeviceId() + " has " + linkedHashSetA2.size() + " cameras. Skipping validation.");
                        }
                        if (i2 > 1) {
                            azp.e(null);
                        }
                        azpVar.c();
                        kogVar2.b(null);
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        synchronized (this.d) {
            this.p = 4;
        }
    }
}
