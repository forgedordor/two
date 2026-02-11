package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.os.Build;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class pbc {
    private static final String a = "/data/misc/profiles/cur/" + pbe.a() + "/";
    private static final kop b = new kop();
    private static final Object c = new Object();
    private static pbb d = null;

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION, THROW, IF] complete} */
    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 3, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:142:0x014b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x00ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x002c A[Catch: all -> 0x003d, IOException -> 0x0040, TRY_ENTER, TRY_LEAVE, TryCatch #7 {IOException -> 0x0040, blocks: (B:13:0x0015, B:20:0x002c, B:29:0x003c, B:28:0x0039), top: B:140:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a3 A[Catch: all -> 0x003d, NameNotFoundException -> 0x0180, TryCatch #6 {NameNotFoundException -> 0x0180, blocks: (B:50:0x0095, B:52:0x00a3, B:53:0x00b2), top: B:139:0x0095, outer: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b2 A[Catch: all -> 0x003d, NameNotFoundException -> 0x0180, TRY_LEAVE, TryCatch #6 {NameNotFoundException -> 0x0180, blocks: (B:50:0x0095, B:52:0x00a3, B:53:0x00b2), top: B:139:0x0095, outer: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x013c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void a(Context context, boolean z) {
        int i;
        boolean z2;
        long length;
        File file;
        pba pbaVar;
        pba pbaVar2;
        int i2;
        pba pbaVar3;
        int i3;
        AssetFileDescriptor assetFileDescriptorOpenFd;
        if (z || d == null) {
            synchronized (c) {
                if (z) {
                    i = 0;
                    assetFileDescriptorOpenFd = context.getAssets().openFd("dexopt/baseline.prof");
                    if (assetFileDescriptorOpenFd.getLength() <= 0) {
                    }
                    if (assetFileDescriptorOpenFd != null) {
                    }
                    if (Build.VERSION.SDK_INT >= 28) {
                        File file2 = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                        long length2 = file2.length();
                        if (file2.exists()) {
                            File file3 = new File(new File(a, context.getPackageName()), "primary.prof");
                            length = file3.length();
                            if (file3.exists()) {
                                PackageManager packageManager = context.getApplicationContext().getPackageManager();
                                long j = Build.VERSION.SDK_INT < 33 ? packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L)).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
                                file = new File(context.getFilesDir(), "profileInstalled");
                                if (file.exists()) {
                                }
                                pbaVar2 = pbaVar;
                                if (pbaVar2 == null) {
                                    if (z2) {
                                    }
                                }
                                if (z) {
                                    if (i == 1) {
                                    }
                                }
                                if (pbaVar2 == null) {
                                    i2 = i;
                                }
                                pbaVar3 = new pba(1, i2, j, length);
                                if (pbaVar2 != null) {
                                    file.delete();
                                    DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
                                    dataOutputStream.writeInt(pbaVar3.a);
                                    dataOutputStream.writeInt(pbaVar3.b);
                                    dataOutputStream.writeLong(pbaVar3.c);
                                    dataOutputStream.writeLong(pbaVar3.d);
                                    dataOutputStream.close();
                                }
                                b();
                                return;
                            }
                        }
                    }
                    b();
                    return;
                }
                if (d != null) {
                    return;
                }
                i = 0;
                try {
                    assetFileDescriptorOpenFd = context.getAssets().openFd("dexopt/baseline.prof");
                    try {
                        z2 = assetFileDescriptorOpenFd.getLength() <= 0;
                        if (assetFileDescriptorOpenFd != null) {
                            assetFileDescriptorOpenFd.close();
                        }
                    } finally {
                    }
                } catch (IOException unused) {
                    z2 = false;
                }
                if (Build.VERSION.SDK_INT >= 28 && Build.VERSION.SDK_INT != 30) {
                    File file22 = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                    long length22 = file22.length();
                    boolean z3 = !file22.exists() && length22 > 0;
                    File file32 = new File(new File(a, context.getPackageName()), "primary.prof");
                    length = file32.length();
                    boolean z4 = !file32.exists() && length > 0;
                    try {
                        PackageManager packageManager2 = context.getApplicationContext().getPackageManager();
                        long j2 = Build.VERSION.SDK_INT < 33 ? packageManager2.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L)).lastUpdateTime : packageManager2.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
                        file = new File(context.getFilesDir(), "profileInstalled");
                        if (file.exists()) {
                            pbaVar = null;
                        } else {
                            try {
                                DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                                try {
                                    pbaVar = new pba(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
                                    dataInputStream.close();
                                } finally {
                                }
                            } catch (IOException unused2) {
                                b();
                                return;
                            }
                        }
                        pbaVar2 = pbaVar;
                        if (pbaVar2 == null && pbaVar2.c == j2 && (i3 = pbaVar2.b) != 2) {
                            i = i3;
                        } else if (z2) {
                            i = 327680;
                        } else if (z3) {
                            i = 1;
                        } else if (z4) {
                            i = 2;
                        }
                        if (z && z4) {
                            i = i == 1 ? 2 : 1;
                        }
                        if (pbaVar2 == null && pbaVar2.b == 2 && i == 1) {
                            i2 = length22 < pbaVar2.d ? 3 : 1;
                        } else {
                            i2 = i;
                        }
                        pbaVar3 = new pba(1, i2, j2, length);
                        if (pbaVar2 != null || !pbaVar2.equals(pbaVar3)) {
                            try {
                                file.delete();
                                DataOutputStream dataOutputStream2 = new DataOutputStream(new FileOutputStream(file));
                                try {
                                    dataOutputStream2.writeInt(pbaVar3.a);
                                    dataOutputStream2.writeInt(pbaVar3.b);
                                    dataOutputStream2.writeLong(pbaVar3.c);
                                    dataOutputStream2.writeLong(pbaVar3.d);
                                    dataOutputStream2.close();
                                } finally {
                                }
                            } catch (IOException unused3) {
                            }
                        }
                        b();
                        return;
                    } catch (PackageManager.NameNotFoundException unused4) {
                        b();
                        return;
                    }
                }
                b();
                return;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void b() {
        pbb pbbVar = new pbb();
        d = pbbVar;
        b.g(pbbVar);
    }
}
