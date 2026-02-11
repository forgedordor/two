package defpackage;

import android.content.Context;
import android.net.TrafficStats;
import android.net.Uri;
import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bxfu {
    public static final cqce a = cqce.g("Bugle", "ScratchUtil");
    private static final Object c = new Object();
    public final Context b;
    private final bxfs d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bxfu(Context context, bxfs bxfsVar) {
        this.b = context;
        this.d = bxfsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Uri a(String str, String str2) {
        long jAbs = Math.abs(this.d.a.nextLong());
        Uri.Builder builderScheme = new Uri.Builder().authority(str).scheme("content");
        builderScheme.appendPath(String.valueOf(jAbs));
        if (!TextUtils.isEmpty(str2)) {
            builderScheme.appendQueryParameter("ext", str2);
        }
        return builderScheme.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Uri b(String str) {
        Uri uriA = a(bxlg.a(this.b), str);
        String path = uriA.getPath();
        if (path != null && i(f(path, str))) {
            return uriA;
        }
        cqbd cqbdVarB = a.b();
        cqbdVarB.I("Failed to create temp file");
        cqbdVarB.I(path);
        cqbdVarB.r();
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Uri c(Uri uri) {
        return k(uri);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Uri d(InputStream inputStream, String str) {
        Uri uriB = b(str);
        if (uriB == null) {
            return null;
        }
        return cqmz.d(this.b, inputStream, uriB);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final File e(Uri uri) {
        if (uri != null) {
            String path = !j(uri) ? null : uri.getPath();
            if (path != null) {
                return f(path, g(uri));
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final File f(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            str = a.q(str2, str, ".");
        }
        File file = new File(this.b.getCacheDir(), "mediascratchspace");
        File file2 = new File(file, str);
        try {
            if (file2.getCanonicalPath().startsWith(file.getCanonicalPath())) {
                return file2;
            }
            cqbd cqbdVarB = a.b();
            cqbdVarB.I("getFileWithExtension: path");
            cqbdVarB.I(file2.getCanonicalPath());
            cqbdVarB.I("does not start with");
            cqbdVarB.I(file.getCanonicalPath());
            cqbdVarB.r();
            return null;
        } catch (IOException e) {
            a.o("getCanonicalPath failed.", e);
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String g(Uri uri) {
        return uri.getQueryParameter("ext");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(Context context, Uri uri) {
        ekrd ekrdVarI = a.i();
        ekrdVarI.Z(eksk.LARGE);
        ((ekrd) ekrdVarI.h("com/google/android/apps/messaging/shared/datamodel/media/cache/ScratchUtil", "deleteContent", 396, "ScratchUtil.java")).t("Deleting content from scratch directory: %s", uri);
        if (uri == null || !j(uri)) {
            return;
        }
        context.getContentResolver().delete(uri, null, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean i(File file) {
        File parentFile;
        if (file == null) {
            return false;
        }
        boolean z = true;
        if (file.exists()) {
            return true;
        }
        try {
            parentFile = file.getParentFile();
        } catch (IOException unused) {
        }
        if (parentFile != null && !parentFile.exists()) {
            synchronized (c) {
                if (!parentFile.exists() && !parentFile.mkdirs()) {
                    z = false;
                }
            }
            if (z) {
                return file.createNewFile();
            }
            return false;
        }
        return file.createNewFile();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean j(Uri uri) {
        if (uri == null) {
            return false;
        }
        List<String> pathSegments = uri.getPathSegments();
        if (TextUtils.equals(uri.getScheme(), "content")) {
            Context context = this.b;
            if ((TextUtils.equals(uri.getAuthority(), bxlg.b(context)) || TextUtils.equals(uri.getAuthority(), bxlg.a(context))) && pathSegments.size() == 1 && cqmr.h(pathSegments.get(0))) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Uri k(Uri uri) throws Throwable {
        Exception e;
        InputStream bufferedInputStream;
        cqce cqceVar;
        InputStream inputStream = null;
        uriD = null;
        uriD = null;
        uriD = null;
        Uri uriD = null;
        try {
            if (cqmz.p(uri)) {
                bufferedInputStream = this.b.getContentResolver().openInputStream(uri);
            } else {
                TrafficStats.setThreadStatsTag(8962);
                bufferedInputStream = new BufferedInputStream(new URL(uri.toString()).openConnection().getInputStream());
            }
            if (bufferedInputStream != null) {
                try {
                    try {
                        uriD = d(bufferedInputStream, null);
                    } catch (Exception e2) {
                        e = e2;
                        a.s("Error while retrieving media.", e);
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e3) {
                                e = e3;
                                cqceVar = a;
                                cqceVar.o("error trying to close the inputStream.", e);
                                TrafficStats.clearThreadStatsTag();
                                return uriD;
                            }
                        }
                        TrafficStats.clearThreadStatsTag();
                        return uriD;
                    }
                    try {
                        bufferedInputStream.close();
                    } catch (IOException e4) {
                        e = e4;
                        cqceVar = a;
                        cqceVar.o("error trying to close the inputStream.", e);
                        TrafficStats.clearThreadStatsTag();
                        return uriD;
                    }
                } catch (Throwable th) {
                    inputStream = bufferedInputStream;
                    th = th;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e5) {
                            a.o("error trying to close the inputStream.", e5);
                        }
                    }
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
            }
        } catch (Exception e6) {
            e = e6;
            bufferedInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            if (inputStream != null) {
            }
            TrafficStats.clearThreadStatsTag();
            throw th;
        }
        TrafficStats.clearThreadStatsTag();
        return uriD;
    }
}
