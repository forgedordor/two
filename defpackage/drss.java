package defpackage;

import android.content.Context;
import android.os.Build;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class drss {
    private static final ekrg a = ekrg.c("com/google/android/libraries/inputmethod/emoji/search/SafeLibraryLoader");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:46:0x00ee */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0114 A[Catch: IOException -> 0x0122, TRY_ENTER, TryCatch #3 {IOException -> 0x0122, blocks: (B:29:0x00ad, B:44:0x00e4, B:60:0x0114, B:62:0x0119, B:64:0x011e, B:65:0x0121), top: B:83:0x00ad }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0119 A[Catch: IOException -> 0x0122, TryCatch #3 {IOException -> 0x0122, blocks: (B:29:0x00ad, B:44:0x00e4, B:60:0x0114, B:62:0x0119, B:64:0x011e, B:65:0x0121), top: B:83:0x00ad }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x011e A[Catch: IOException -> 0x0122, TryCatch #3 {IOException -> 0x0122, blocks: (B:29:0x00ad, B:44:0x00e4, B:60:0x0114, B:62:0x0119, B:64:0x011e, B:65:0x0121), top: B:83:0x00ad }] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.io.BufferedInputStream, java.io.InputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(Context context) throws Throwable {
        ZipFile zipFile;
        FileOutputStream fileOutputStream;
        ?? bufferedInputStream;
        try {
            System.loadLibrary("jni_emojisearch");
        } catch (UnsatisfiedLinkError e) {
            String str = String.valueOf(context.getFilesDir()) + File.separator + b(context);
            String str2 = str + File.separator + "libjni_emojisearch.so";
            String str3 = context.getApplicationInfo().sourceDir;
            if (!new File(str2).exists()) {
                File file = new File(str);
                if (file.exists() || file.mkdirs()) {
                    final String str4 = "temp_lib_" + b(context);
                    File[] fileArrListFiles = context.getFilesDir().listFiles(new FileFilter() { // from class: drsr
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.io.FileFilter
                        public final boolean accept(File file2) {
                            String name = file2.getName();
                            return file2.isDirectory() && name.startsWith("temp_lib_") && !name.startsWith(str4);
                        }
                    });
                    if (fileArrListFiles != null) {
                        for (File file2 : fileArrListFiles) {
                            File[] fileArrListFiles2 = file2.listFiles();
                            if (fileArrListFiles2 != null) {
                                for (File file3 : fileArrListFiles2) {
                                    file3.delete();
                                }
                            }
                            file2.delete();
                        }
                    }
                    for (String str5 : Build.SUPPORTED_ABIS) {
                        try {
                            String strN = a.n("libjni_emojisearch.so", str5, "lib/", "/");
                            try {
                                zipFile = new ZipFile(str3);
                                try {
                                    ZipEntry entry = zipFile.getEntry(strN);
                                    if (entry == null) {
                                        throw new IOException(a.n(str3, strN, "Did not find ", " in "));
                                    }
                                    InputStream inputStream = zipFile.getInputStream(entry);
                                    if (inputStream == null) {
                                        throw new IOException(a.n(str3, strN, "Null InputStream for ", " in "));
                                    }
                                    bufferedInputStream = new BufferedInputStream(inputStream);
                                    try {
                                        fileOutputStream = new FileOutputStream(str2);
                                    } catch (Throwable th) {
                                        th = th;
                                        fileOutputStream = null;
                                    }
                                    try {
                                        byte[] bArr = new byte[1024];
                                        while (true) {
                                            int i = bufferedInputStream.read(bArr);
                                            if (i == -1) {
                                                break;
                                            } else {
                                                fileOutputStream.write(bArr, 0, i);
                                            }
                                        }
                                        fileOutputStream.flush();
                                        fileOutputStream.close();
                                        bufferedInputStream.close();
                                        zipFile.close();
                                    } catch (Throwable th2) {
                                        th = th2;
                                        if (fileOutputStream != null) {
                                        }
                                        if (bufferedInputStream != 0) {
                                        }
                                        if (zipFile != null) {
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    fileOutputStream = null;
                                    bufferedInputStream = fileOutputStream;
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                    }
                                    if (bufferedInputStream != 0) {
                                        bufferedInputStream.close();
                                    }
                                    if (zipFile != null) {
                                        zipFile.close();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                zipFile = null;
                                fileOutputStream = null;
                            }
                        } catch (IOException unused) {
                        }
                    }
                    File file4 = new File(str2);
                    if (file4.exists()) {
                        try {
                            file4.delete();
                        } catch (SecurityException e2) {
                            ((ekrd) ((ekrd) ((ekrd) a.i()).g(e2)).h("com/google/android/libraries/inputmethod/emoji/search/SafeLibraryLoader", "deleteFile", 'l', "SafeLibraryLoader.java")).q("Failed to remove old lib, ");
                        }
                    }
                    str2 = null;
                } else {
                    str2 = null;
                }
            }
            if (str2 == null) {
                throw e;
            }
            new File(str2).setReadOnly();
            System.load(str2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (Exception unused) {
            return 1;
        }
    }
}
