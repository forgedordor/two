package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.util.Log;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ehlo {
    public final Context a;
    public final ebbw b;
    public final Map c;
    public final eosc d;
    public final eygg e;
    public final fcsu f;
    public final fcsu g;
    public final boolean h;
    public final Map i;
    private final Map j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ehlo(Context context, ebbw ebbwVar, Map map, Map map2, eosc eoscVar, eygg eyggVar, fcsu fcsuVar, fcsu fcsuVar2) {
        context.getClass();
        eoscVar.getClass();
        eyggVar.getClass();
        fcsuVar.getClass();
        this.a = context;
        this.b = ebbwVar;
        this.j = map;
        this.c = map2;
        this.d = eoscVar;
        this.e = eyggVar;
        this.f = fcsuVar;
        this.g = fcsuVar2;
        if (!fcva.as(((ekgp) map).keySet(), ((ekgp) map2).keySet()).isEmpty()) {
            Set setAs = fcva.as(((ekgp) map).keySet(), ((ekgp) map2).keySet());
            Objects.toString(setAs);
            throw new IllegalStateException("Don't provide both an unannotated and @AllProcessesStartupAfterPackageReplacedListener StartupAfterPackageReplacedListener provider for keys ".concat(setAs.toString()));
        }
        Boolean bool = false;
        bool.getClass();
        this.h = false;
        this.i = ebbwVar.a() ? fcwa.j(map, map2) : map2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int b(RandomAccessFile randomAccessFile) throws IOException {
        int i;
        try {
            i = randomAccessFile.readInt();
        } catch (EOFException unused) {
            i = -1;
        } catch (Throwable th) {
            randomAccessFile.seek(0L);
            throw th;
        }
        randomAccessFile.seek(0L);
        return i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final void a(final boolean z) throws IOException {
        eieu eieuVarH = eiiy.h("StartupAfterPackageReplaced");
        try {
            ListenableFuture listenableFutureI = eika.i(new eooy() { // from class: ehlk
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
                @Override // defpackage.eooy
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final ListenableFuture a() throws IOException {
                    String str;
                    Callable callable;
                    final ehlo ehloVar = this.a;
                    try {
                        Object objB = ehloVar.g.b();
                        objB.getClass();
                        PackageInfo packageInfo = (PackageInfo) objB;
                        final int i = packageInfo.versionCode;
                        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                        if (applicationInfo == null || (str = applicationInfo.dataDir) == null) {
                            throw new IllegalStateException("PackageInfo was invalid.");
                        }
                        File file = new File(new File(str, "files"), "tiktok");
                        file.mkdirs();
                        File file2 = new File(file, ehloVar.b.a() ? ehln.a(null) : ehln.a(ebbu.a(ehloVar.a)));
                        boolean zCreateNewFile = file2.createNewFile();
                        if (!file2.exists() || !file2.isFile()) {
                            throw new IOException("Something went wrong creating file to store package version. Will not run package replaced listeners. Will try again on next startup.");
                        }
                        final RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
                        if (!zCreateNewFile) {
                            try {
                                if (i != ehlo.b(randomAccessFile)) {
                                    ehln.b(randomAccessFile, -1);
                                    callable = new Callable() { // from class: ehlm
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                                        @Override // java.util.concurrent.Callable
                                        public final Object call() throws IOException {
                                            RandomAccessFile randomAccessFile2 = randomAccessFile;
                                            ehlo ehloVar2 = ehloVar;
                                            int i2 = i;
                                            try {
                                                ArrayList arrayList = new ArrayList();
                                                Iterator it = ehloVar2.i.values().iterator();
                                                while (it.hasNext()) {
                                                    Object objB2 = ((fcsu) it.next()).b();
                                                    objB2.getClass();
                                                    arrayList.add(objB2);
                                                }
                                                Iterator it2 = arrayList.iterator();
                                                while (it2.hasNext()) {
                                                    ((ehlj) it2.next()).a();
                                                }
                                                ehln.b(randomAccessFile2, i2);
                                                fczl.a(randomAccessFile2, null);
                                                return null;
                                            } finally {
                                            }
                                        }
                                    };
                                } else {
                                    callable = null;
                                }
                            } finally {
                                randomAccessFile.close();
                            }
                        }
                        if (callable == null) {
                            return eork.i(null);
                        }
                        egoc egocVar = (egoc) ehloVar.e.b();
                        ListenableFuture listenableFutureH = eika.h(callable, ehloVar.d);
                        egocVar.h(listenableFutureH);
                        return listenableFutureH;
                    } catch (IOException e) {
                        if (z) {
                            Context context = ehloVar.a;
                            if (!dqyw.h(context)) {
                                Log.w("StartupAfterPkgReplaced", "StartupAfterPackageReplaced failed, device was locked. Will reschedule.", e);
                            }
                            dqyw.c(context, new Runnable() { // from class: ehll
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                                @Override // java.lang.Runnable
                                public final void run() throws IOException {
                                    ehlo ehloVar2 = ehloVar;
                                    if (eidc.v()) {
                                        ehloVar2.a(false);
                                        return;
                                    }
                                    eieh eiehVarA = ((eigp) ehloVar2.f.b()).a("StartupAfterPackageReplacedUnlock");
                                    try {
                                        ehloVar2.a(false);
                                        fczl.a(eiehVarA, null);
                                    } finally {
                                    }
                                }
                            });
                        } else {
                            Log.e("StartupAfterPkgReplaced", "StartupAfterPackageReplaced failed, will try again next startup: ", e);
                        }
                        return eorv.a;
                    }
                }
            }, this.d);
            egoc egocVar = (egoc) this.e.b();
            eieuVarH.b(listenableFutureI);
            egocVar.f(listenableFutureI, 30L, TimeUnit.SECONDS);
            fczl.a(eieuVarH, null);
        } finally {
        }
    }
}
