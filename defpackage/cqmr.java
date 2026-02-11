package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import com.android.vcard.VCardConfig;
import com.google.android.rcs.client.messaging.data.ContentType;
import j$.nio.file.Files;
import j$.nio.file.Path;
import j$.nio.file.Paths;
import j$.util.Objects;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cqmr {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/util/file/FileUtil");
    public final cogw a;
    private final fcsu c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cqmr(cogw cogwVar, fcsu fcsuVar) {
        this.a = cogwVar;
        this.c = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int a(String str) {
        if (TextUtils.equals(str, "r")) {
            return VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES;
        }
        return 603979776;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ContentType c(ContentType contentType) {
        if (!efne.e.g(contentType)) {
            return contentType;
        }
        efhh efhhVar = new efhh(efne.j);
        efhhVar.h(contentType.a());
        return efhhVar.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String d(Uri uri) {
        String lastPathSegment;
        if (uri != null && cqmz.o(uri) && (lastPathSegment = uri.getLastPathSegment()) != null && lastPathSegment.lastIndexOf(46) >= 0) {
            return lastPathSegment;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String e(String str, String str2) {
        return str.length() + str2.length() > 127 ? str.substring(0, 127 - str2.length()) : str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean h(String str) {
        for (int iStartsWith = str.startsWith("/"); iStartsWith < str.length(); iStartsWith++) {
            char cCharAt = str.charAt(iStartsWith);
            if (cCharAt != '-' && !Character.isDigit(cCharAt) && !Character.isAlphabetic(cCharAt)) {
                return false;
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean i(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            return parentFile.exists() || parentFile.mkdirs();
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static synchronized File j(File file, String str, String str2) {
        String strConcat;
        String strB = ejwk.b(str);
        if (str2 != null) {
            int iLastIndexOf = str2.lastIndexOf(46);
            if (iLastIndexOf >= 0) {
                strB = str2.substring(iLastIndexOf + 1);
                str2 = str2.substring(0, iLastIndexOf);
            }
            String strConcat2 = strB.length() == 0 ? "" : ".".concat(String.valueOf(strB));
            File file2 = new File(file, String.valueOf(e(str2, strConcat2)).concat(strConcat2));
            if (!file2.exists()) {
                file2.createNewFile();
                return file2;
            }
        }
        String strConcat3 = !ejwk.c(strB) ? ".".concat(String.valueOf(strB)) : "";
        String string = UUID.randomUUID().toString();
        if (ejwk.c(str2)) {
            strConcat = String.valueOf(string).concat(strConcat3);
        } else {
            String str3 = "_" + string + strConcat3;
            strConcat = String.valueOf(e(str2, str3)).concat(str3);
        }
        File file3 = new File(file, strConcat);
        if (file3.createNewFile()) {
            return file3;
        }
        ekrw ekrwVarI = b.i();
        ekrwVarI.X(eksq.a, "Bugle");
        ((ekrd) ((ekrd) ekrwVarI).h("com/google/android/apps/messaging/shared/util/file/FileUtil", "createNewFileUsingUuid", 115, "FileUtil.java")).D("Could not create a file for file name = %s because a file already exists with name = %s", str2, strConcat);
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean l(File file, File file2) throws IOException {
        try {
            File canonicalFile = file.getCanonicalFile();
            for (File canonicalFile2 = file2.getCanonicalFile(); canonicalFile2 != null; canonicalFile2 = canonicalFile2.getParentFile()) {
                if (canonicalFile.equals(canonicalFile2)) {
                    return true;
                }
            }
            return false;
        } catch (IOException e) {
            ekrw ekrwVarI = b.i();
            ekrwVarI.X(eksq.a, "Bugle");
            ((ekrd) ((ekrd) ((ekrd) ekrwVarI).g(e)).h("com/google/android/apps/messaging/shared/util/file/FileUtil", "isSameOrSubDirectory", (char) 311, "FileUtil.java")).q("Error while accessing file");
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Uri b(Uri uri) throws IOException {
        if (uri == null) {
            return null;
        }
        if (!cqmz.o(uri)) {
            return uri;
        }
        String path = uri.getPath();
        if (path == null) {
            return null;
        }
        try {
            return Uri.parse("file://" + new File(path).getCanonicalFile().getCanonicalPath());
        } catch (IOException unused) {
            return uri;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean f(File file) {
        return l(Environment.getDataDirectory(), file);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b1, code lost:
    
        if (l(android.os.Environment.getDataDirectory(), r0.toFile()) != false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(Context context, Uri uri) throws IOException {
        String authority;
        String path = uri.getPath();
        if (path != null && cqmz.o(uri) && f(new File(path))) {
            ekrw ekrwVarJ = b.j();
            ekrwVarJ.X(eksq.a, "Bugle");
            ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/util/file/FileUtil", "isPrivateFile", 221, "FileUtil.java")).q("isPrivateFile because data dir file URI");
            return true;
        }
        if (Objects.equals(uri.getScheme(), "content") && ((authority = uri.getAuthority()) == null || (authority.contains(context.getPackageName()) && !authority.equals(bxlk.a(context)) && !authority.equals(bxlg.a(context)) && !authority.equals(((bxle) this.c.b()).a)))) {
            try {
                try {
                    AssetFileDescriptor assetFileDescriptorD = ebsv.d(context, uri);
                    Path symbolicLink = Files.readSymbolicLink(Paths.get("/proc/self/fd/" + assetFileDescriptorD.getParcelFileDescriptor().getFd(), new String[0]));
                    assetFileDescriptorD.close();
                } catch (FileNotFoundException unused) {
                }
            } catch (Exception unused2) {
            }
        }
        if (!cqmz.s(uri)) {
            return false;
        }
        ekrw ekrwVarJ2 = b.j();
        ekrwVarJ2.X(eksq.a, "Bugle");
        ((ekrd) ((ekrd) ekrwVarJ2).h("com/google/android/apps/messaging/shared/util/file/FileUtil", "isPrivateFile", 233, "FileUtil.java")).q("isPrivateFile because Telephony MMS URI");
        return true;
        ekrw ekrwVarJ3 = b.j();
        ekrwVarJ3.X(eksq.a, "Bugle");
        ((ekrd) ((ekrd) ekrwVarJ3).h("com/google/android/apps/messaging/shared/util/file/FileUtil", "isPrivateFile", 227, "FileUtil.java")).q("isPrivateFile because private dir content URI");
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(File file) {
        if (file.exists()) {
            if (!file.isDirectory()) {
                if (file.isFile()) {
                    file.delete();
                    return;
                }
                return;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    k(file2);
                }
            }
            file.delete();
        }
    }
}
