package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.os.Build;
import android.util.Log;
import j$.nio.channels.DesugarChannels;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class pay {
    private static final String c = "/data/misc/profiles/cur/" + pbe.a();
    public static final pax a = new pav();
    static final pax b = new paw();

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } finally {
            }
        } catch (IOException unused) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b(Executor executor, final pax paxVar, final int i, final Object obj) {
        executor.execute(new Runnable() { // from class: pat
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                pax paxVar2 = pay.a;
                paxVar.a(i, obj);
            }
        });
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION, THROW, IF] complete} */
    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:146:0x02b8 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:375:0x067c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:403:0x0725 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:416:0x0751 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:429:0x077d */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:475:0x089f */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:485:0x08ae */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:487:0x08b0 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:563:0x097a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:657:0x0682 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:674:0x04e7 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:675:0x04d4 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:701:0x060f */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:710:0x0888 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 3, expect 1 */
    /* JADX WARN: Can't wrap try/catch for region: R(3:(3:630|324|325)|322|620) */
    /* JADX WARN: Code restructure failed: missing block: B:418:0x0753, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:419:0x0754, code lost:
    
        r23 = r11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x08ca  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x08d2  */
    /* JADX WARN: Removed duplicated region for block: B:568:0x0985  */
    /* JADX WARN: Removed duplicated region for block: B:669:0x0111 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:671:0x0325 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v92, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r1v38, types: [int] */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r23v10 */
    /* JADX WARN: Type inference failed for: r23v11 */
    /* JADX WARN: Type inference failed for: r23v12 */
    /* JADX WARN: Type inference failed for: r23v14 */
    /* JADX WARN: Type inference failed for: r23v15 */
    /* JADX WARN: Type inference failed for: r23v16 */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r23v21 */
    /* JADX WARN: Type inference failed for: r23v25 */
    /* JADX WARN: Type inference failed for: r23v29 */
    /* JADX WARN: Type inference failed for: r23v36 */
    /* JADX WARN: Type inference failed for: r23v37 */
    /* JADX WARN: Type inference failed for: r23v38 */
    /* JADX WARN: Type inference failed for: r23v40 */
    /* JADX WARN: Type inference failed for: r23v41 */
    /* JADX WARN: Type inference failed for: r23v42 */
    /* JADX WARN: Type inference failed for: r23v7 */
    /* JADX WARN: Type inference failed for: r23v8 */
    /* JADX WARN: Type inference failed for: r23v9 */
    /* JADX WARN: Type inference failed for: r32v0, types: [java.util.concurrent.Executor] */
    /* JADX WARN: Type inference failed for: r32v1 */
    /* JADX WARN: Type inference failed for: r32v2 */
    /* JADX WARN: Type inference failed for: r32v5 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28, types: [byte[], pao[]] */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22, types: [int] */
    /* JADX WARN: Type inference failed for: r9v42 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void c(Context context, Executor executor, pax paxVar, boolean z) throws Throwable {
        Object obj;
        int i;
        boolean z2;
        FileInputStream fileInputStreamCreateInputStream;
        PackageInfo packageInfo;
        pax paxVar2;
        int i2;
        pao[] paoVarArr;
        byte[] bArrF;
        String str;
        byte[] bArrO;
        Throwable th;
        int iA;
        pax paxVar3;
        int iA2;
        int i3;
        ?? r23;
        pao[] paoVarArr2;
        pao[] paoVarArr3;
        File file;
        byte[] bArr;
        ?? r3;
        byte[] bArr2;
        File file2;
        byte[] bArr3;
        File file3;
        File file4;
        Throwable th2;
        Throwable th3;
        File file5;
        Throwable th4;
        ?? r1;
        pan panVar;
        FileInputStream fileInputStreamCreateInputStream2;
        pao paoVar;
        Context context2 = context;
        Context applicationContext = context2.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo2 = context2.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context2.getFilesDir();
            if (!z) {
                File file6 = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file6.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file6));
                        try {
                            long j = dataInputStream.readLong();
                            dataInputStream.close();
                            if (j == packageInfo2.lastUpdateTime) {
                                paxVar.a(2, null);
                                Log.d("ProfileInstaller", "Skipping profile installation for ".concat(String.valueOf(context2.getPackageName())));
                                pbc.a(context2, false);
                                return;
                            }
                        } finally {
                        }
                    } catch (IOException unused) {
                    }
                }
            }
            Log.d("ProfileInstaller", "Installing profile for ".concat(String.valueOf(context2.getPackageName())));
            pan panVar2 = new pan(assets, executor, paxVar, name, new File(new File(c, packageName), "primary.prof"));
            if (panVar2.c != null) {
                File file7 = panVar2.d;
                if (file7.exists()) {
                    if (!file7.canWrite()) {
                        panVar2.b(4, null);
                    }
                    int i4 = 1;
                    panVar2.h = true;
                    panVar2.a();
                    try {
                        try {
                            fileInputStreamCreateInputStream = panVar2.a.openFd(panVar2.f).createInputStream();
                        } catch (FileNotFoundException e) {
                            String message = e.getMessage();
                            if (message == null || !message.contains("compressed")) {
                                panVar2.b.a(6, e);
                            } else {
                                panVar2.b.b();
                            }
                            fileInputStreamCreateInputStream = null;
                            if (fileInputStreamCreateInputStream == null) {
                            }
                            paoVarArr2 = panVar2.i;
                            if (paoVarArr2 != null) {
                            }
                            paoVarArr3 = panVar2.i;
                            if (paoVarArr3 != null) {
                            }
                            pbc.a(context2, z2);
                        } catch (IOException e2) {
                            panVar2.b.a(7, e2);
                            fileInputStreamCreateInputStream = null;
                            if (fileInputStreamCreateInputStream == null) {
                            }
                            paoVarArr2 = panVar2.i;
                            if (paoVarArr2 != null) {
                            }
                            paoVarArr3 = panVar2.i;
                            if (paoVarArr3 != null) {
                            }
                            pbc.a(context2, z2);
                        }
                        if (fileInputStreamCreateInputStream == null) {
                            try {
                                try {
                                    try {
                                        bArrF = paz.f(fileInputStreamCreateInputStream, paz.a);
                                        str = panVar2.e;
                                        try {
                                        } catch (IOException e3) {
                                            e = e3;
                                        } catch (IllegalStateException e4) {
                                            e = e4;
                                        }
                                    } catch (IOException e5) {
                                        e = e5;
                                        packageInfo = packageInfo2;
                                        paxVar = 2;
                                    }
                                } catch (IOException e6) {
                                    e = e6;
                                    packageInfo = packageInfo2;
                                    paxVar = 2;
                                }
                            } catch (IllegalStateException e7) {
                                e = e7;
                                packageInfo = packageInfo2;
                                paxVar = 2;
                            }
                            if (!Arrays.equals(bArrF, pbd.b)) {
                                throw new IllegalStateException("Unsupported version");
                            }
                            int iB = pap.b(fileInputStreamCreateInputStream);
                            pax paxVar4 = 2;
                            try {
                                packageInfo = packageInfo2;
                                executor = 8;
                            } catch (IOException e8) {
                                e = e8;
                                packageInfo = packageInfo2;
                                paxVar = 2;
                                i2 = 7;
                                panVar2.b.a(7, e);
                                try {
                                    fileInputStreamCreateInputStream.close();
                                } catch (IOException e9) {
                                    e = e9;
                                    paxVar2 = panVar2.b;
                                    paxVar2.a(i2, e);
                                    paoVarArr = null;
                                    panVar2.i = paoVarArr;
                                    paoVarArr2 = panVar2.i;
                                    if (paoVarArr2 != null) {
                                    }
                                    paoVarArr3 = panVar2.i;
                                    if (paoVarArr3 != null) {
                                    }
                                    pbc.a(context2, z2);
                                }
                                paoVarArr = null;
                                panVar2.i = paoVarArr;
                                paoVarArr2 = panVar2.i;
                                if (paoVarArr2 != null) {
                                }
                                paoVarArr3 = panVar2.i;
                                if (paoVarArr3 != null) {
                                }
                                pbc.a(context2, z2);
                            } catch (IllegalStateException e10) {
                                e = e10;
                                packageInfo = packageInfo2;
                                paxVar = 2;
                                executor = 8;
                                try {
                                    panVar2.b.a(executor, e);
                                    try {
                                        fileInputStreamCreateInputStream.close();
                                    } catch (IOException e11) {
                                        e = e11;
                                        paxVar2 = panVar2.b;
                                        i2 = 7;
                                        paxVar2.a(i2, e);
                                        paoVarArr = null;
                                        panVar2.i = paoVarArr;
                                        paoVarArr2 = panVar2.i;
                                        if (paoVarArr2 != null) {
                                        }
                                        paoVarArr3 = panVar2.i;
                                        if (paoVarArr3 != null) {
                                        }
                                        pbc.a(context2, z2);
                                    }
                                    paoVarArr = null;
                                    panVar2.i = paoVarArr;
                                    paoVarArr2 = panVar2.i;
                                    if (paoVarArr2 != null) {
                                    }
                                    paoVarArr3 = panVar2.i;
                                    if (paoVarArr3 != null) {
                                    }
                                    pbc.a(context2, z2);
                                } catch (Throwable th5) {
                                    th = th5;
                                    Throwable th6 = th;
                                    try {
                                        fileInputStreamCreateInputStream.close();
                                        throw th6;
                                    } catch (IOException e12) {
                                        panVar2.b.a(7, e12);
                                        throw th6;
                                    }
                                }
                            }
                            try {
                                bArrO = pap.o(fileInputStreamCreateInputStream, (int) pap.e(fileInputStreamCreateInputStream), (int) pap.e(fileInputStreamCreateInputStream));
                            } catch (IOException e13) {
                                e = e13;
                                paxVar = 2;
                                i2 = 7;
                                panVar2.b.a(7, e);
                                fileInputStreamCreateInputStream.close();
                                paoVarArr = null;
                                panVar2.i = paoVarArr;
                                paoVarArr2 = panVar2.i;
                                if (paoVarArr2 != null) {
                                }
                                paoVarArr3 = panVar2.i;
                                if (paoVarArr3 != null) {
                                }
                                pbc.a(context2, z2);
                            } catch (IllegalStateException e14) {
                                e = e14;
                                paxVar = 2;
                                panVar2.b.a(executor, e);
                                fileInputStreamCreateInputStream.close();
                                paoVarArr = null;
                                panVar2.i = paoVarArr;
                                paoVarArr2 = panVar2.i;
                                if (paoVarArr2 != null) {
                                }
                                paoVarArr3 = panVar2.i;
                                if (paoVarArr3 != null) {
                                }
                                pbc.a(context2, z2);
                            }
                            if (fileInputStreamCreateInputStream.read() > 0) {
                                throw new IllegalStateException("Content found after the end of file");
                            }
                            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrO);
                            try {
                                if (byteArrayInputStream.available() == 0) {
                                    try {
                                        paoVarArr = new pao[0];
                                        paxVar = 2;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        try {
                                            byteArrayInputStream.close();
                                            throw th;
                                        } catch (Throwable th8) {
                                            th.addSuppressed(th8);
                                            throw th;
                                        }
                                    }
                                } else {
                                    paoVarArr = new pao[iB];
                                    int i5 = 0;
                                    while (i5 < iB) {
                                        try {
                                            iA = pap.a(byteArrayInputStream);
                                            paxVar3 = paxVar4;
                                            try {
                                                iA2 = pap.a(byteArrayInputStream);
                                                i3 = i4;
                                            } catch (Throwable th9) {
                                                th = th9;
                                                th = th;
                                                byteArrayInputStream.close();
                                                throw th;
                                            }
                                        } catch (Throwable th10) {
                                            th = th10;
                                            th = th;
                                            byteArrayInputStream.close();
                                            throw th;
                                        }
                                        try {
                                            String str2 = str;
                                            r23 = iA2;
                                            paoVarArr[i5] = new pao(str2, pap.f(byteArrayInputStream, iA), pap.e(byteArrayInputStream), r23 == true ? 1 : 0, (int) pap.e(byteArrayInputStream), (int) pap.e(byteArrayInputStream), new int[iA2], new TreeMap());
                                            i5++;
                                            paxVar4 = paxVar3;
                                            str = str2;
                                            i4 = i3;
                                        } catch (Throwable th11) {
                                            th = th11;
                                            th = th;
                                            byteArrayInputStream.close();
                                            throw th;
                                        }
                                    }
                                    int i6 = i4;
                                    paxVar = paxVar4;
                                    int i7 = 0;
                                    while (i7 < iB) {
                                        pao paoVar2 = paoVarArr[i7];
                                        int iAvailable = byteArrayInputStream.available() - paoVar2.f;
                                        int iA3 = 0;
                                        while (byteArrayInputStream.available() > iAvailable) {
                                            iA3 += pap.a(byteArrayInputStream);
                                            paoVar2.i.put(Integer.valueOf(iA3), Integer.valueOf(i6));
                                            for (int iA4 = pap.a(byteArrayInputStream); iA4 > 0; iA4--) {
                                                pap.a(byteArrayInputStream);
                                                int iB2 = pap.b(byteArrayInputStream);
                                                if (iB2 != 6 && iB2 != 7) {
                                                    while (iB2 > 0) {
                                                        pap.b(byteArrayInputStream);
                                                        for (int iB3 = pap.b(byteArrayInputStream); iB3 > 0; iB3--) {
                                                            pap.a(byteArrayInputStream);
                                                        }
                                                        iB2--;
                                                    }
                                                }
                                            }
                                        }
                                        if (byteArrayInputStream.available() != iAvailable) {
                                            throw new IllegalStateException("Read too much data during profile line parse");
                                        }
                                        paoVar2.h = paz.g(byteArrayInputStream, paoVar2.e);
                                        int i8 = paoVar2.g;
                                        BitSet bitSetValueOf = BitSet.valueOf(pap.n(byteArrayInputStream, (((i8 + i8) + 7) & (-8)) / 8));
                                        int i9 = 0;
                                        while (i9 < i8) {
                                            ?? r13 = i6 != bitSetValueOf.get(i9) ? 0 : paxVar;
                                            int i10 = r13;
                                            if (bitSetValueOf.get(i9 + i8)) {
                                                i10 = (r13 == true ? 1 : 0) | 4;
                                            }
                                            if (i10 != 0) {
                                                TreeMap treeMap = paoVar2.i;
                                                Integer numValueOf = Integer.valueOf(i9);
                                                Integer num = (Integer) treeMap.get(numValueOf);
                                                if (num == null) {
                                                    num = 0;
                                                }
                                                treeMap.put(numValueOf, Integer.valueOf(num.intValue() | i10));
                                            }
                                            i9++;
                                            i6 = 1;
                                        }
                                        i7++;
                                        i6 = 1;
                                    }
                                }
                                byteArrayInputStream.close();
                                try {
                                    fileInputStreamCreateInputStream.close();
                                } catch (IOException e15) {
                                    panVar2.b.a(7, e15);
                                }
                                panVar2.i = paoVarArr;
                            } catch (Throwable th12) {
                                th = th12;
                            }
                        } else {
                            packageInfo = packageInfo2;
                            paxVar = 2;
                        }
                        paoVarArr2 = panVar2.i;
                        if (paoVarArr2 != null && Build.VERSION.SDK_INT >= 31) {
                            byte[] bArr4 = panVar2.c;
                            try {
                                fileInputStreamCreateInputStream2 = panVar2.a.openFd(panVar2.g).createInputStream();
                            } catch (FileNotFoundException e16) {
                                panVar2.b.a(9, e16);
                            } catch (IOException e17) {
                                panVar2.b.a(7, e17);
                            } catch (IllegalStateException e18) {
                                panVar2.i = null;
                                panVar2.b.a(8, e18);
                            }
                            if (fileInputStreamCreateInputStream2 == null) {
                                try {
                                    byte[] bArrF2 = paz.f(fileInputStreamCreateInputStream2, paz.b);
                                    byte[] bArr5 = pbd.f;
                                    if (Arrays.equals(bArrF2, bArr5)) {
                                        if (Arrays.equals(pbd.a, bArr4)) {
                                            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
                                        }
                                        if (!Arrays.equals(bArrF2, bArr5)) {
                                            throw new IllegalStateException("Unsupported meta version");
                                        }
                                        int iB4 = pap.b(fileInputStreamCreateInputStream2);
                                        byte[] bArrO2 = pap.o(fileInputStreamCreateInputStream2, (int) pap.e(fileInputStreamCreateInputStream2), (int) pap.e(fileInputStreamCreateInputStream2));
                                        if (fileInputStreamCreateInputStream2.read() > 0) {
                                            throw new IllegalStateException("Content found after the end of file");
                                        }
                                        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrO2);
                                        try {
                                            if (byteArrayInputStream2.available() == 0) {
                                                paoVarArr2 = new pao[0];
                                            } else {
                                                if (iB4 != paoVarArr2.length) {
                                                    throw new IllegalStateException("Mismatched number of dex files found in metadata");
                                                }
                                                String[] strArr = new String[iB4];
                                                int[] iArr = new int[iB4];
                                                for (int i11 = 0; i11 < iB4; i11++) {
                                                    int iA5 = pap.a(byteArrayInputStream2);
                                                    iArr[i11] = pap.a(byteArrayInputStream2);
                                                    strArr[i11] = pap.f(byteArrayInputStream2, iA5);
                                                }
                                                for (int i12 = 0; i12 < iB4; i12++) {
                                                    pao paoVar3 = paoVarArr2[i12];
                                                    if (!paoVar3.b.equals(strArr[i12])) {
                                                        throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
                                                    }
                                                    int i13 = iArr[i12];
                                                    paoVar3.e = i13;
                                                    paoVar3.h = paz.g(byteArrayInputStream2, i13);
                                                }
                                            }
                                            byteArrayInputStream2.close();
                                        } finally {
                                        }
                                    } else {
                                        if (!Arrays.equals(bArrF2, pbd.g)) {
                                            throw new IllegalStateException("Unsupported meta version");
                                        }
                                        int iA6 = pap.a(fileInputStreamCreateInputStream2);
                                        byte[] bArrO3 = pap.o(fileInputStreamCreateInputStream2, (int) pap.e(fileInputStreamCreateInputStream2), (int) pap.e(fileInputStreamCreateInputStream2));
                                        if (fileInputStreamCreateInputStream2.read() > 0) {
                                            throw new IllegalStateException("Content found after the end of file");
                                        }
                                        ByteArrayInputStream byteArrayInputStream3 = new ByteArrayInputStream(bArrO3);
                                        try {
                                            if (byteArrayInputStream3.available() == 0) {
                                                paoVarArr2 = new pao[0];
                                            } else {
                                                if (iA6 != paoVarArr2.length) {
                                                    throw new IllegalStateException("Mismatched number of dex files found in metadata");
                                                }
                                                for (int i14 = 0; i14 < iA6; i14++) {
                                                    pap.a(byteArrayInputStream3);
                                                    String strF = pap.f(byteArrayInputStream3, pap.a(byteArrayInputStream3));
                                                    long jE = pap.e(byteArrayInputStream3);
                                                    int iA7 = pap.a(byteArrayInputStream3);
                                                    if (paoVarArr2.length > 0) {
                                                        int iIndexOf = strF.indexOf("!");
                                                        if (iIndexOf < 0) {
                                                            iIndexOf = strF.indexOf(":");
                                                        }
                                                        String strSubstring = iIndexOf > 0 ? strF.substring(iIndexOf + 1) : strF;
                                                        for (int i15 = 0; i15 < paoVarArr2.length; i15++) {
                                                            if (paoVarArr2[i15].b.equals(strSubstring)) {
                                                                paoVar = paoVarArr2[i15];
                                                                break;
                                                            }
                                                        }
                                                        paoVar = null;
                                                    } else {
                                                        paoVar = null;
                                                    }
                                                    if (paoVar == null) {
                                                        throw new IllegalStateException("Missing profile key: ".concat(strF));
                                                    }
                                                    paoVar.d = jE;
                                                    int[] iArrG = paz.g(byteArrayInputStream3, iA7);
                                                    if (Arrays.equals(bArr4, pbd.e)) {
                                                        paoVar.e = iA7;
                                                        paoVar.h = iArrG;
                                                    }
                                                }
                                            }
                                            byteArrayInputStream3.close();
                                        } finally {
                                        }
                                    }
                                    panVar2.i = paoVarArr2;
                                    fileInputStreamCreateInputStream2.close();
                                    panVar = panVar2;
                                } finally {
                                }
                            } else {
                                panVar = null;
                            }
                            if (panVar != null) {
                                panVar2 = panVar;
                            }
                        }
                        paoVarArr3 = panVar2.i;
                        if (paoVarArr3 != null || (bArr2 = panVar2.c) == null) {
                            file = filesDir;
                        } else {
                            panVar2.a();
                            try {
                                try {
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    try {
                                        byteArrayOutputStream.write(paz.a);
                                        byteArrayOutputStream.write(bArr2);
                                        bArr3 = pbd.a;
                                    } catch (Throwable th13) {
                                        th = th13;
                                        r23 = filesDir;
                                    }
                                    try {
                                        if (Arrays.equals(bArr2, bArr3)) {
                                            ArrayList arrayList = new ArrayList(3);
                                            ArrayList arrayList2 = new ArrayList(3);
                                            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                            try {
                                                pap.j(byteArrayOutputStream2, paoVarArr3.length);
                                                ?? r9 = paxVar;
                                                int i16 = 0;
                                                while (i16 < paoVarArr3.length) {
                                                    try {
                                                        pao paoVar4 = paoVarArr3[i16];
                                                        pap.k(byteArrayOutputStream2, paoVar4.c);
                                                        pap.k(byteArrayOutputStream2, paoVar4.d);
                                                        pap.k(byteArrayOutputStream2, paoVar4.g);
                                                        String strB = paz.b(paoVar4.a, paoVar4.b, bArr3);
                                                        int iC = pap.c(strB);
                                                        pap.j(byteArrayOutputStream2, iC);
                                                        int i17 = r9 + 14 + iC;
                                                        pap.h(byteArrayOutputStream2, strB);
                                                        i16++;
                                                        r9 = i17;
                                                    } catch (Throwable th14) {
                                                        th2 = th14;
                                                        r23 = filesDir;
                                                        try {
                                                            byteArrayOutputStream2.close();
                                                            throw th2;
                                                        } catch (Throwable th15) {
                                                            th2.addSuppressed(th15);
                                                            throw th2;
                                                        }
                                                    }
                                                }
                                                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                                                int length = byteArray.length;
                                                if (r9 != length) {
                                                    file4 = filesDir;
                                                    try {
                                                        throw new IllegalStateException("Expected size " + r9 + ", does not match actual size " + length);
                                                    } catch (Throwable th16) {
                                                        th = th16;
                                                        th2 = th;
                                                        r23 = file4;
                                                        byteArrayOutputStream2.close();
                                                        throw th2;
                                                    }
                                                }
                                                pbf pbfVar = new pbf(paq.DEX_FILES, byteArray, false);
                                                byteArrayOutputStream2.close();
                                                arrayList.add(pbfVar);
                                                ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                                                int i18 = 0;
                                                for (int i19 = 0; i19 < paoVarArr3.length; i19++) {
                                                    try {
                                                        pao paoVar5 = paoVarArr3[i19];
                                                        pap.j(byteArrayOutputStream3, i19);
                                                        pap.j(byteArrayOutputStream3, paoVar5.e);
                                                        int i20 = paoVar5.e;
                                                        i18 = i18 + 4 + i20 + i20;
                                                        paz.c(byteArrayOutputStream3, paoVar5);
                                                    } catch (Throwable th17) {
                                                        th3 = th17;
                                                        r23 = filesDir;
                                                        try {
                                                            byteArrayOutputStream3.close();
                                                            throw th3;
                                                        } catch (Throwable th18) {
                                                            th3.addSuppressed(th18);
                                                            throw th3;
                                                        }
                                                    }
                                                }
                                                byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
                                                int length2 = byteArray2.length;
                                                if (i18 != length2) {
                                                    File file8 = filesDir;
                                                    try {
                                                        throw new IllegalStateException("Expected size " + i18 + ", does not match actual size " + length2);
                                                    } catch (Throwable th19) {
                                                        th = th19;
                                                        th3 = th;
                                                        r23 = file8;
                                                        byteArrayOutputStream3.close();
                                                        throw th3;
                                                    }
                                                }
                                                pbf pbfVar2 = new pbf(paq.CLASSES, byteArray2, true);
                                                byteArrayOutputStream3.close();
                                                arrayList.add(pbfVar2);
                                                ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                                                int i21 = 0;
                                                int i22 = 0;
                                                while (i21 < paoVarArr3.length) {
                                                    try {
                                                        pao paoVar6 = paoVarArr3[i21];
                                                        TreeMap treeMap2 = paoVar6.i;
                                                        Iterator it = treeMap2.entrySet().iterator();
                                                        int iIntValue = 0;
                                                        while (it.hasNext()) {
                                                            try {
                                                                iIntValue |= ((Integer) ((Map.Entry) it.next()).getValue()).intValue();
                                                            } catch (Throwable th20) {
                                                                th4 = th20;
                                                                r23 = filesDir;
                                                                try {
                                                                    byteArrayOutputStream4.close();
                                                                    throw th4;
                                                                } catch (Throwable th21) {
                                                                    th4.addSuppressed(th21);
                                                                    throw th4;
                                                                }
                                                            }
                                                        }
                                                        ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                                                        try {
                                                            int i23 = paoVar6.g;
                                                            byte[] bArr6 = new byte[paz.a(Integer.bitCount(iIntValue & (-2)) * i23) / 8];
                                                            for (Map.Entry entry : treeMap2.entrySet()) {
                                                                int iIntValue2 = ((Integer) entry.getKey()).intValue();
                                                                int iIntValue3 = ((Integer) entry.getValue()).intValue();
                                                                file5 = filesDir;
                                                                char c2 = 1;
                                                                char c3 = 4;
                                                                int i24 = 0;
                                                                while (c2 <= c3) {
                                                                    if (c2 == 1) {
                                                                        r1 = paxVar;
                                                                    } else {
                                                                        if ((c2 & iIntValue) != 0) {
                                                                            if ((c2 & iIntValue3) == c2) {
                                                                                int i25 = iIntValue2 + (i24 * i23);
                                                                                try {
                                                                                    int i26 = i25 / 8;
                                                                                    bArr6[i26] = (byte) (bArr6[i26] | (1 << (i25 % 8)));
                                                                                } catch (Throwable th22) {
                                                                                    th = th22;
                                                                                    Throwable th23 = th;
                                                                                    try {
                                                                                        byteArrayOutputStream5.close();
                                                                                        throw th23;
                                                                                    } catch (Throwable th24) {
                                                                                        th23.addSuppressed(th24);
                                                                                        throw th23;
                                                                                    }
                                                                                }
                                                                            }
                                                                            i24++;
                                                                        }
                                                                        r1 = c2 + c2;
                                                                    }
                                                                    c3 = 4;
                                                                    c2 = r1;
                                                                }
                                                                filesDir = file5;
                                                            }
                                                            file5 = filesDir;
                                                            byteArrayOutputStream5.write(bArr6);
                                                            byte[] byteArray3 = byteArrayOutputStream5.toByteArray();
                                                            try {
                                                                byteArrayOutputStream5.close();
                                                                ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                                                                try {
                                                                    paz.d(byteArrayOutputStream6, paoVar6);
                                                                    byte[] byteArray4 = byteArrayOutputStream6.toByteArray();
                                                                    byteArrayOutputStream6.close();
                                                                    pap.j(byteArrayOutputStream4, i21);
                                                                    int length3 = byteArray3.length + 2 + byteArray4.length;
                                                                    int i27 = i22 + 6;
                                                                    pap.k(byteArrayOutputStream4, length3);
                                                                    pap.j(byteArrayOutputStream4, iIntValue);
                                                                    byteArrayOutputStream4.write(byteArray3);
                                                                    byteArrayOutputStream4.write(byteArray4);
                                                                    i22 = i27 + length3;
                                                                    i21++;
                                                                    filesDir = file5;
                                                                } finally {
                                                                }
                                                            } catch (Throwable th25) {
                                                                th = th25;
                                                                th4 = th;
                                                                r23 = file5;
                                                                byteArrayOutputStream4.close();
                                                                throw th4;
                                                            }
                                                        } catch (Throwable th26) {
                                                            th = th26;
                                                            file5 = filesDir;
                                                        }
                                                    } catch (Throwable th27) {
                                                        th = th27;
                                                        file5 = filesDir;
                                                    }
                                                }
                                                file3 = filesDir;
                                                byte[] byteArray5 = byteArrayOutputStream4.toByteArray();
                                                int length4 = byteArray5.length;
                                                if (i22 != length4) {
                                                    throw new IllegalStateException("Expected size " + i22 + ", does not match actual size " + length4);
                                                }
                                                pbf pbfVar3 = new pbf(paq.METHODS, byteArray5, true);
                                                byteArrayOutputStream4.close();
                                                arrayList.add(pbfVar3);
                                                int size = arrayList.size() * 16;
                                                pap.k(byteArrayOutputStream, arrayList.size());
                                                long j2 = size + 12;
                                                for (int i28 = 0; i28 < arrayList.size(); i28++) {
                                                    pbf pbfVar4 = (pbf) arrayList.get(i28);
                                                    pap.k(byteArrayOutputStream, pbfVar4.a.f);
                                                    pap.k(byteArrayOutputStream, j2);
                                                    if (pbfVar4.c) {
                                                        byte[] bArr7 = pbfVar4.b;
                                                        long length5 = bArr7.length;
                                                        byte[] bArrM = pap.m(bArr7);
                                                        arrayList2.add(bArrM);
                                                        long length6 = bArrM.length;
                                                        pap.k(byteArrayOutputStream, length6);
                                                        pap.k(byteArrayOutputStream, length5);
                                                        j2 += length6;
                                                    } else {
                                                        byte[] bArr8 = pbfVar4.b;
                                                        arrayList2.add(bArr8);
                                                        long length7 = bArr8.length;
                                                        pap.k(byteArrayOutputStream, length7);
                                                        pap.k(byteArrayOutputStream, 0L);
                                                        j2 += length7;
                                                    }
                                                }
                                                for (int i29 = 0; i29 < arrayList2.size(); i29++) {
                                                    byteArrayOutputStream.write((byte[]) arrayList2.get(i29));
                                                }
                                            } catch (Throwable th28) {
                                                th = th28;
                                                file4 = filesDir;
                                            }
                                        } else {
                                            file3 = filesDir;
                                            byte[] bArr9 = pbd.b;
                                            if (Arrays.equals(bArr2, bArr9)) {
                                                byte[] bArrE = paz.e(paoVarArr3, bArr9);
                                                pap.l(byteArrayOutputStream, paoVarArr3.length);
                                                pap.g(byteArrayOutputStream, bArrE);
                                            } else {
                                                byte[] bArr10 = pbd.d;
                                                if (Arrays.equals(bArr2, bArr10)) {
                                                    pap.l(byteArrayOutputStream, paoVarArr3.length);
                                                    for (pao paoVar7 : paoVarArr3) {
                                                        TreeMap treeMap3 = paoVar7.i;
                                                        int size2 = treeMap3.size() * 4;
                                                        String strB2 = paz.b(paoVar7.a, paoVar7.b, bArr10);
                                                        pap.j(byteArrayOutputStream, pap.c(strB2));
                                                        pap.j(byteArrayOutputStream, paoVar7.h.length);
                                                        pap.k(byteArrayOutputStream, size2);
                                                        pap.k(byteArrayOutputStream, paoVar7.c);
                                                        pap.h(byteArrayOutputStream, strB2);
                                                        Iterator it2 = treeMap3.keySet().iterator();
                                                        while (it2.hasNext()) {
                                                            pap.j(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                                                            pap.j(byteArrayOutputStream, 0);
                                                        }
                                                        for (int i30 : paoVar7.h) {
                                                            pap.j(byteArrayOutputStream, i30);
                                                        }
                                                    }
                                                } else {
                                                    byte[] bArr11 = pbd.c;
                                                    if (Arrays.equals(bArr2, bArr11)) {
                                                        byte[] bArrE2 = paz.e(paoVarArr3, bArr11);
                                                        pap.l(byteArrayOutputStream, paoVarArr3.length);
                                                        pap.g(byteArrayOutputStream, bArrE2);
                                                    } else {
                                                        byte[] bArr12 = pbd.e;
                                                        if (Arrays.equals(bArr2, bArr12)) {
                                                            pap.j(byteArrayOutputStream, paoVarArr3.length);
                                                            for (pao paoVar8 : paoVarArr3) {
                                                                String strB3 = paz.b(paoVar8.a, paoVar8.b, bArr12);
                                                                pap.j(byteArrayOutputStream, pap.c(strB3));
                                                                TreeMap treeMap4 = paoVar8.i;
                                                                pap.j(byteArrayOutputStream, treeMap4.size());
                                                                pap.j(byteArrayOutputStream, paoVar8.h.length);
                                                                pap.k(byteArrayOutputStream, paoVar8.c);
                                                                pap.h(byteArrayOutputStream, strB3);
                                                                Iterator it3 = treeMap4.keySet().iterator();
                                                                while (it3.hasNext()) {
                                                                    pap.j(byteArrayOutputStream, ((Integer) it3.next()).intValue());
                                                                }
                                                                for (int i31 : paoVar8.h) {
                                                                    pap.j(byteArrayOutputStream, i31);
                                                                }
                                                            }
                                                        } else {
                                                            panVar2.b.a(5, null);
                                                            panVar2.i = null;
                                                            byteArrayOutputStream.close();
                                                            file = file3;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        panVar2.j = byteArrayOutputStream.toByteArray();
                                        byteArrayOutputStream.close();
                                        file2 = file3;
                                    } catch (Throwable th29) {
                                        th = th29;
                                        Throwable th30 = th;
                                        try {
                                            byteArrayOutputStream.close();
                                            throw th30;
                                        } catch (Throwable th31) {
                                            th30.addSuppressed(th31);
                                            throw th30;
                                        }
                                    }
                                } catch (IOException e19) {
                                    e = e19;
                                    panVar2.b.a(7, e);
                                    file2 = r23;
                                    panVar2.i = null;
                                    file = file2;
                                    bArr = panVar2.j;
                                    if (bArr != null) {
                                    }
                                    pbc.a(context2, z2);
                                } catch (IllegalStateException e20) {
                                    e = e20;
                                    panVar2.b.a(8, e);
                                    file2 = r23;
                                    panVar2.i = null;
                                    file = file2;
                                    bArr = panVar2.j;
                                    if (bArr != null) {
                                    }
                                    pbc.a(context2, z2);
                                }
                            } catch (IOException e21) {
                                e = e21;
                                r23 = filesDir;
                                panVar2.b.a(7, e);
                                file2 = r23;
                                panVar2.i = null;
                                file = file2;
                                bArr = panVar2.j;
                                if (bArr != null) {
                                }
                                pbc.a(context2, z2);
                            } catch (IllegalStateException e22) {
                                e = e22;
                                r23 = filesDir;
                                panVar2.b.a(8, e);
                                file2 = r23;
                                panVar2.i = null;
                                file = file2;
                                bArr = panVar2.j;
                                if (bArr != null) {
                                }
                                pbc.a(context2, z2);
                            }
                            panVar2.i = null;
                            file = file2;
                        }
                        bArr = panVar2.j;
                        if (bArr != null) {
                            z2 = false;
                            context2 = context;
                        } else {
                            panVar2.a();
                            try {
                                try {
                                    ByteArrayInputStream byteArrayInputStream4 = new ByteArrayInputStream(bArr);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(panVar2.d);
                                        try {
                                            FileChannel fileChannelConvertMaybeLegacyFileChannelFromLibrary = DesugarChannels.convertMaybeLegacyFileChannelFromLibrary(fileOutputStream.getChannel());
                                            try {
                                                FileLock fileLockTryLock = fileChannelConvertMaybeLegacyFileChannelFromLibrary.tryLock();
                                                if (fileLockTryLock != null) {
                                                    try {
                                                        if (fileLockTryLock.isValid()) {
                                                            byte[] bArr13 = new byte[512];
                                                            while (true) {
                                                                int i32 = byteArrayInputStream4.read(bArr13);
                                                                if (i32 <= 0) {
                                                                    break;
                                                                } else {
                                                                    fileOutputStream.write(bArr13, 0, i32);
                                                                }
                                                            }
                                                            panVar2.b(1, null);
                                                            fileLockTryLock.close();
                                                            if (fileChannelConvertMaybeLegacyFileChannelFromLibrary != null) {
                                                                fileChannelConvertMaybeLegacyFileChannelFromLibrary.close();
                                                            }
                                                            fileOutputStream.close();
                                                            byteArrayInputStream4.close();
                                                            panVar2.j = null;
                                                            panVar2.i = null;
                                                            a(packageInfo, file);
                                                            if (z) {
                                                                context2 = context;
                                                                z2 = true;
                                                            }
                                                        }
                                                    } finally {
                                                    }
                                                }
                                                throw new IOException("Unable to acquire a lock on the underlying file channel.");
                                            } finally {
                                            }
                                        } finally {
                                        }
                                    } finally {
                                    }
                                } catch (Throwable th32) {
                                    th = th32;
                                    r3 = 0;
                                    panVar2.j = r3;
                                    panVar2.i = r3;
                                    throw th;
                                }
                            } catch (FileNotFoundException e23) {
                                r3 = 0;
                                try {
                                    panVar2.b(6, e23);
                                    panVar2.j = null;
                                    panVar2.i = null;
                                } catch (Throwable th33) {
                                    th = th33;
                                    panVar2.j = r3;
                                    panVar2.i = r3;
                                    throw th;
                                }
                            } catch (IOException e24) {
                                panVar2.b(7, e24);
                                panVar2.j = null;
                                panVar2.i = null;
                            }
                        }
                    } catch (Throwable th34) {
                        th = th34;
                    }
                } else {
                    try {
                        if (!file7.createNewFile()) {
                            try {
                                panVar2.b(4, null);
                            } catch (IOException unused2) {
                                i = 4;
                                obj = null;
                                panVar2.b(i, obj);
                                z2 = false;
                                context2 = context;
                                pbc.a(context2, z2);
                            }
                        }
                        int i42 = 1;
                        panVar2.h = true;
                        panVar2.a();
                        fileInputStreamCreateInputStream = panVar2.a.openFd(panVar2.f).createInputStream();
                        if (fileInputStreamCreateInputStream == null) {
                        }
                        paoVarArr2 = panVar2.i;
                        if (paoVarArr2 != null) {
                            byte[] bArr42 = panVar2.c;
                            fileInputStreamCreateInputStream2 = panVar2.a.openFd(panVar2.g).createInputStream();
                            if (fileInputStreamCreateInputStream2 == null) {
                            }
                            if (panVar != null) {
                            }
                        }
                        paoVarArr3 = panVar2.i;
                        if (paoVarArr3 != null) {
                            file = filesDir;
                            bArr = panVar2.j;
                            if (bArr != null) {
                            }
                        }
                    } catch (IOException unused3) {
                        obj = null;
                        i = 4;
                    }
                }
                pbc.a(context2, z2);
            }
            panVar2.b(3, Integer.valueOf(Build.VERSION.SDK_INT));
            z2 = false;
            pbc.a(context2, z2);
        } catch (PackageManager.NameNotFoundException e25) {
            paxVar.a(7, e25);
            pbc.a(context2, false);
        }
    }
}
