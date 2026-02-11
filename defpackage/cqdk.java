package defpackage;

import android.content.Context;
import android.os.Build;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cqdk {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/common/SafeLibraryLoader");
    private static final Pattern b = Pattern.compile("\\d+(\\.\\d+)+(\\.[a-z0-9]+)*");
    private static Context c;
    private static String d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(Context context, String str) {
        c = context;
        d = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0248 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x022b A[Catch: IOException -> 0x0239, TRY_ENTER, TryCatch #0 {IOException -> 0x0239, blocks: (B:53:0x01b5, B:63:0x01e0, B:79:0x022b, B:81:0x0230, B:83:0x0235, B:84:0x0238), top: B:96:0x01b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0230 A[Catch: IOException -> 0x0239, TryCatch #0 {IOException -> 0x0239, blocks: (B:53:0x01b5, B:63:0x01e0, B:79:0x022b, B:81:0x0230, B:83:0x0235, B:84:0x0238), top: B:96:0x01b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0235 A[Catch: IOException -> 0x0239, TryCatch #0 {IOException -> 0x0239, blocks: (B:53:0x01b5, B:63:0x01e0, B:79:0x022b, B:81:0x0230, B:83:0x0235, B:84:0x0238), top: B:96:0x01b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x026f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(String str) throws Throwable {
        UnsatisfiedLinkError unsatisfiedLinkError;
        File file;
        BufferedInputStream bufferedInputStream;
        ZipFile zipFile;
        FileOutputStream fileOutputStream;
        File[] fileArr;
        ekrg ekrgVar;
        int i;
        int i2;
        try {
            System.loadLibrary(str);
        } catch (UnsatisfiedLinkError e) {
            UnsatisfiedLinkError unsatisfiedLinkError2 = e;
            c.getClass();
            String strA = a.a(str, "lib", ".so");
            String str2 = String.valueOf(c.getFilesDir()) + File.separator + d;
            String str3 = str2 + File.separator + strA;
            String str4 = c.getApplicationInfo().sourceDir;
            ekrg ekrgVar2 = a;
            ekrw ekrwVarE = ekrgVar2.e();
            ekrz ekrzVar = eksq.a;
            ekrwVarE.X(ekrzVar, "BugleNetwork");
            ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/util/common/SafeLibraryLoader", "getNativeLib", 92, "SafeLibraryLoader.java")).t("sourceDir %s", str4);
            ekrw ekrwVarE2 = ekrgVar2.e();
            ekrwVarE2.X(ekrzVar, "BugleNetwork");
            ((ekrd) ((ekrd) ekrwVarE2).h("com/google/android/apps/messaging/shared/util/common/SafeLibraryLoader", "getNativeLib", 93, "SafeLibraryLoader.java")).t("targetFile %s", str3);
            if (new File(str3).exists()) {
                ekrw ekrwVarE3 = ekrgVar2.e();
                ekrwVarE3.X(ekrzVar, "BugleNetwork");
                ((ekrd) ((ekrd) ekrwVarE3).h("com/google/android/apps/messaging/shared/util/common/SafeLibraryLoader", "getNativeLib", 95, "SafeLibraryLoader.java")).q("Load Library from old path");
                unsatisfiedLinkError = unsatisfiedLinkError2;
            } else {
                File file2 = new File(str2);
                if (file2.exists() || file2.mkdirs()) {
                    try {
                        File[] fileArrListFiles = new File(c.getFilesDir().toString()).listFiles();
                        if (fileArrListFiles != null) {
                            int length = fileArrListFiles.length;
                            int i3 = 0;
                            while (i3 < length) {
                                File file3 = fileArrListFiles[i3];
                                String name = file3.getName();
                                if (file3.isDirectory() && b.matcher(name).matches() && !name.equals(d)) {
                                    File[] fileArrListFiles2 = file3.listFiles();
                                    fileArr = fileArrListFiles;
                                    if (fileArrListFiles2 != null) {
                                        unsatisfiedLinkError = unsatisfiedLinkError2;
                                        try {
                                            int length2 = fileArrListFiles2.length;
                                            ekrgVar = ekrgVar2;
                                            int i4 = 0;
                                            while (i4 < length2) {
                                                File file4 = fileArrListFiles2[i4];
                                                if (file4.delete()) {
                                                    i = length2;
                                                    i2 = i4;
                                                } else {
                                                    i = length2;
                                                    ekrw ekrwVarI = ekrgVar.i();
                                                    ekrwVarI.X(ekrzVar, "BugleNetwork");
                                                    i2 = i4;
                                                    ((ekrd) ((ekrd) ekrwVarI).h("com/google/android/apps/messaging/shared/util/common/SafeLibraryLoader", "deleteOldNativeLibraries", 160, "SafeLibraryLoader.java")).t("Failed to remove %s", file4.getAbsolutePath());
                                                }
                                                i4 = i2 + 1;
                                                length2 = i;
                                            }
                                        } catch (Exception e2) {
                                            e = e2;
                                            ekrw ekrwVarI2 = a.i();
                                            ekrwVarI2.X(eksq.a, "BugleNetwork");
                                            ((ekrd) ((ekrd) ((ekrd) ekrwVarI2).g(e)).h("com/google/android/apps/messaging/shared/util/common/SafeLibraryLoader", "deleteOldNativeLibraries", (char) 173, "SafeLibraryLoader.java")).q("Failed to remove old libs, ");
                                            for (String str5 : Build.SUPPORTED_ABIS) {
                                                try {
                                                    String strN = a.n(strA, str5, "lib/", "/");
                                                    try {
                                                        zipFile = new ZipFile(str4);
                                                        try {
                                                            ZipEntry entry = zipFile.getEntry(strN);
                                                            if (entry == null) {
                                                                throw new IOException(a.n(str4, strN, "Did not find ", " in "));
                                                            }
                                                            InputStream inputStream = zipFile.getInputStream(entry);
                                                            if (inputStream == null) {
                                                                throw new IOException(a.n(str4, strN, "Null InputStream for ", " in "));
                                                            }
                                                            bufferedInputStream = new BufferedInputStream(inputStream);
                                                            try {
                                                                fileOutputStream = new FileOutputStream(str3);
                                                                try {
                                                                    elec.a(bufferedInputStream, fileOutputStream);
                                                                    fileOutputStream.flush();
                                                                    fileOutputStream.close();
                                                                    bufferedInputStream.close();
                                                                    zipFile.close();
                                                                    ekrw ekrwVarE4 = a.e();
                                                                    ekrwVarE4.X(eksq.a, "BugleNetwork");
                                                                    ((ekrd) ((ekrd) ekrwVarE4).h("com/google/android/apps/messaging/shared/util/common/SafeLibraryLoader", "loadNativeLibraryFromApk", 126, "SafeLibraryLoader.java")).I("Successfully unzip Supported%s/lib/%s/%s", str4, str5, strA);
                                                                    if (str3 == null) {
                                                                        throw unsatisfiedLinkError;
                                                                    }
                                                                    System.load(str3);
                                                                    return;
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    if (fileOutputStream != null) {
                                                                        fileOutputStream.close();
                                                                    }
                                                                    if (bufferedInputStream != null) {
                                                                        bufferedInputStream.close();
                                                                    }
                                                                    if (zipFile != null) {
                                                                        zipFile.close();
                                                                    }
                                                                    throw th;
                                                                }
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                fileOutputStream = null;
                                                                if (fileOutputStream != null) {
                                                                }
                                                                if (bufferedInputStream != null) {
                                                                }
                                                                if (zipFile != null) {
                                                                }
                                                                throw th;
                                                            }
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            bufferedInputStream = null;
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        bufferedInputStream = null;
                                                        zipFile = null;
                                                    }
                                                } catch (IOException unused) {
                                                }
                                            }
                                            file = new File(str3);
                                            if (file.exists()) {
                                                try {
                                                    file.delete();
                                                } catch (SecurityException e3) {
                                                    ekrw ekrwVarI3 = a.i();
                                                    ekrwVarI3.X(eksq.a, "BugleNetwork");
                                                    ((ekrd) ((ekrd) ((ekrd) ekrwVarI3).g(e3)).h("com/google/android/apps/messaging/shared/util/common/SafeLibraryLoader", "deleteFile", (char) 143, "SafeLibraryLoader.java")).q("Failed to remove old lib");
                                                }
                                            }
                                            str3 = null;
                                            if (str3 == null) {
                                            }
                                        }
                                    } else {
                                        unsatisfiedLinkError = unsatisfiedLinkError2;
                                        ekrgVar = ekrgVar2;
                                    }
                                    if (file3.delete()) {
                                        ekrw ekrwVarE5 = ekrgVar.e();
                                        ekrwVarE5.X(ekrzVar, "BugleNetwork");
                                        ((ekrd) ((ekrd) ekrwVarE5).h("com/google/android/apps/messaging/shared/util/common/SafeLibraryLoader", "deleteOldNativeLibraries", 167, "SafeLibraryLoader.java")).q("Successfully delete Old native libs");
                                    } else {
                                        ekrw ekrwVarJ = ekrgVar.j();
                                        ekrwVarJ.X(ekrzVar, "BugleNetwork");
                                        ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/util/common/SafeLibraryLoader", "deleteOldNativeLibraries", 165, "SafeLibraryLoader.java")).t("Failed to remove %s", file3.getAbsolutePath());
                                    }
                                } else {
                                    fileArr = fileArrListFiles;
                                    unsatisfiedLinkError = unsatisfiedLinkError2;
                                    ekrgVar = ekrgVar2;
                                }
                                i3++;
                                fileArrListFiles = fileArr;
                                ekrgVar2 = ekrgVar;
                                unsatisfiedLinkError2 = unsatisfiedLinkError;
                            }
                        }
                        unsatisfiedLinkError = unsatisfiedLinkError2;
                    } catch (Exception e4) {
                        e = e4;
                        unsatisfiedLinkError = unsatisfiedLinkError2;
                    }
                    while (i < r5) {
                    }
                    file = new File(str3);
                    if (file.exists()) {
                    }
                } else {
                    unsatisfiedLinkError = unsatisfiedLinkError2;
                }
                str3 = null;
            }
            if (str3 == null) {
            }
        }
    }
}
