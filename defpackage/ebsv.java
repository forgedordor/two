package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.system.StructStat;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.Callable;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ebsv {
    public static final /* synthetic */ int a = 0;
    private static final String[] b = {"com.android.", "com.google.", "com.chrome.", "com.nest.", "com.waymo.", "com.waze", "com.waze."};
    private static final String[] c;
    private static final String[] d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        c = new String[]{"media", (Build.HARDWARE.equals("goldfish") || Build.HARDWARE.equals("ranchu")) ? "androidx.test.services.storage.runfiles" : ""};
        d = new String[]{"", "", "com.google.android.apps.docs.storage.legacy"};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static AssetFileDescriptor a(Context context, Uri uri, String str, ebsu ebsuVar) throws IOException, ErrnoException {
        ContentResolver contentResolver = context.getContentResolver();
        Uri uriG = g(uri);
        String scheme = uriG.getScheme();
        if ("android.resource".equals(scheme)) {
            return contentResolver.openAssetFileDescriptor(uriG, str);
        }
        if ("content".equals(scheme)) {
            if (!m(context, uriG, f(str), ebsuVar)) {
                throw new FileNotFoundException("Can't open content uri.");
            }
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uriG, str);
            o(assetFileDescriptorOpenAssetFileDescriptor);
            return assetFileDescriptorOpenAssetFileDescriptor;
        }
        if (!"file".equals(scheme)) {
            throw new FileNotFoundException("Unsupported scheme");
        }
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor2 = contentResolver.openAssetFileDescriptor(uriG, str);
        o(assetFileDescriptorOpenAssetFileDescriptor2);
        try {
            l(context, assetFileDescriptorOpenAssetFileDescriptor2.getParcelFileDescriptor(), uriG, ebsuVar);
            return assetFileDescriptorOpenAssetFileDescriptor2;
        } catch (FileNotFoundException e) {
            j(assetFileDescriptorOpenAssetFileDescriptor2, e);
            throw e;
        } catch (IOException e2) {
            FileNotFoundException fileNotFoundException = new FileNotFoundException("Validation failed.");
            fileNotFoundException.initCause(e2);
            j(assetFileDescriptorOpenAssetFileDescriptor2, fileNotFoundException);
            throw fileNotFoundException;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static InputStream b(Context context, Uri uri, ebsu ebsuVar) throws IOException, ErrnoException {
        ContentResolver contentResolver = context.getContentResolver();
        Uri uriG = g(uri);
        String scheme = uriG.getScheme();
        if ("android.resource".equals(scheme)) {
            return contentResolver.openInputStream(uriG);
        }
        if ("content".equals(scheme)) {
            if (!m(context, uriG, 1, ebsuVar)) {
                throw new FileNotFoundException("Can't open content uri.");
            }
            InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uriG);
            o(inputStreamOpenInputStream);
            return inputStreamOpenInputStream;
        }
        if (!"file".equals(scheme)) {
            throw new FileNotFoundException("Unsupported scheme");
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(Uri.fromFile(new File(uriG.getPath()).getCanonicalFile()), "r");
            try {
                l(context, parcelFileDescriptorOpenFileDescriptor, uriG, ebsuVar);
                return new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptorOpenFileDescriptor);
            } catch (FileNotFoundException e) {
                k(parcelFileDescriptorOpenFileDescriptor, e);
                throw e;
            } catch (IOException e2) {
                FileNotFoundException fileNotFoundException = new FileNotFoundException("Validation failed.");
                fileNotFoundException.initCause(e2);
                k(parcelFileDescriptorOpenFileDescriptor, fileNotFoundException);
                throw fileNotFoundException;
            }
        } catch (IOException e3) {
            FileNotFoundException fileNotFoundException2 = new FileNotFoundException("Canonicalization failed.");
            fileNotFoundException2.initCause(e3);
            throw fileNotFoundException2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static OutputStream c(Context context, Uri uri, ebsu ebsuVar) throws IOException, ErrnoException {
        AssetFileDescriptor assetFileDescriptorA = a(context, uri, "w", ebsuVar);
        if (assetFileDescriptorA == null) {
            return null;
        }
        try {
            return assetFileDescriptorA.createOutputStream();
        } catch (IOException e) {
            FileNotFoundException fileNotFoundException = new FileNotFoundException("Unable to create stream");
            fileNotFoundException.initCause(e);
            j(assetFileDescriptorA, fileNotFoundException);
            throw fileNotFoundException;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static AssetFileDescriptor d(Context context, Uri uri) {
        return a(context, uri, "r", ebsu.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static AssetFileDescriptor e(Context context, Uri uri, CancellationSignal cancellationSignal, ebsu ebsuVar) throws IOException, ErrnoException {
        ContentResolver contentResolver = context.getContentResolver();
        Uri uriG = g(uri);
        String scheme = uriG.getScheme();
        if ("android.resource".equals(scheme)) {
            return contentResolver.openAssetFileDescriptor(uriG, "r", cancellationSignal);
        }
        if ("content".equals(scheme)) {
            if (!m(context, uriG, f("r"), ebsuVar)) {
                throw new FileNotFoundException("Can't open content uri.");
            }
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uriG, "r", cancellationSignal);
            o(assetFileDescriptorOpenAssetFileDescriptor);
            return assetFileDescriptorOpenAssetFileDescriptor;
        }
        if (!"file".equals(scheme)) {
            throw new FileNotFoundException("Unsupported scheme");
        }
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor2 = contentResolver.openAssetFileDescriptor(uriG, "r", cancellationSignal);
        try {
            l(context, assetFileDescriptorOpenAssetFileDescriptor2.getParcelFileDescriptor(), uriG, ebsuVar);
            return assetFileDescriptorOpenAssetFileDescriptor2;
        } catch (FileNotFoundException e) {
            j(assetFileDescriptorOpenAssetFileDescriptor2, e);
            throw e;
        } catch (IOException e2) {
            FileNotFoundException fileNotFoundException = new FileNotFoundException("Validation failed.");
            fileNotFoundException.initCause(e2);
            j(assetFileDescriptorOpenAssetFileDescriptor2, fileNotFoundException);
            throw fileNotFoundException;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int f(String str) {
        char c2;
        int iHashCode = str.hashCode();
        if (iHashCode != 114) {
            if (iHashCode != 119) {
                if (iHashCode != 3653) {
                    if (iHashCode != 3786) {
                        if (iHashCode != 3805) {
                            c2 = (iHashCode == 113359 && str.equals("rwt")) ? (char) 5 : (char) 65535;
                        } else if (str.equals("wt")) {
                            c2 = 2;
                        }
                    } else if (str.equals("wa")) {
                        c2 = 3;
                    }
                } else if (str.equals("rw")) {
                    c2 = 4;
                }
            } else if (str.equals("w")) {
                c2 = 1;
            }
        } else if (str.equals("r")) {
            c2 = 0;
        }
        if (c2 == 0) {
            return 1;
        }
        if (c2 == 1 || c2 == 2 || c2 == 3 || c2 == 4 || c2 == 5) {
            return 2;
        }
        throw new IllegalArgumentException();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static Uri g(Uri uri) {
        return Build.VERSION.SDK_INT < 30 ? Uri.parse(uri.toString()) : uri;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String h(File file) throws IOException {
        String canonicalPath = file.getCanonicalPath();
        return !canonicalPath.endsWith("/") ? String.valueOf(canonicalPath).concat("/") : canonicalPath;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void i(ParcelFileDescriptor parcelFileDescriptor, String str) throws IOException, ErrnoException {
        try {
            StructStat structStatFstat = Os.fstat(parcelFileDescriptor.getFileDescriptor());
            try {
                StructStat structStatLstat = Os.lstat(str);
                if (OsConstants.S_ISLNK(structStatLstat.st_mode)) {
                    throw new FileNotFoundException("Can't open file: ".concat(String.valueOf(str)));
                }
                if (structStatFstat.st_dev != structStatLstat.st_dev || structStatFstat.st_ino != structStatLstat.st_ino) {
                    throw new FileNotFoundException("Can't open file: ".concat(String.valueOf(str)));
                }
            } catch (ErrnoException e) {
                throw new IOException(e);
            }
        } catch (ErrnoException e2) {
            throw new IOException(e2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void j(AssetFileDescriptor assetFileDescriptor, FileNotFoundException fileNotFoundException) throws IOException {
        try {
            assetFileDescriptor.close();
        } catch (IOException e) {
            fileNotFoundException.addSuppressed(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void k(ParcelFileDescriptor parcelFileDescriptor, FileNotFoundException fileNotFoundException) throws IOException {
        try {
            parcelFileDescriptor.close();
        } catch (IOException e) {
            fileNotFoundException.addSuppressed(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v3, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void l(final Context context, ParcelFileDescriptor parcelFileDescriptor, Uri uri, ebsu ebsuVar) throws IOException, ErrnoException {
        int i;
        Context contextCreateDeviceProtectedStorageContext;
        int length;
        int i2;
        File dataDir;
        String canonicalPath = new File(uri.getPath()).getCanonicalPath();
        i(parcelFileDescriptor, canonicalPath);
        if (!canonicalPath.startsWith("/proc/") && !canonicalPath.startsWith("/data/misc/")) {
            ebsu ebsuVar2 = ebsu.a;
            if (!ebsuVar.e) {
                ekgb ekgbVar = ebsuVar.g;
                int i3 = ((ekoe) ekgbVar).c;
                boolean z = false;
                int i4 = 0;
                while (true) {
                    if (i4 >= i3) {
                        i = 3;
                        break;
                    }
                    ebso ebsoVar = (ebso) ekgbVar.get(i4);
                    boolean z2 = ebsuVar.d;
                    int iA = ebsoVar.a();
                    int i5 = iA - 1;
                    if (iA == 0) {
                        throw null;
                    }
                    i4++;
                    if (i5 != 0) {
                        if (i5 == 1) {
                            i = 2;
                            break;
                        }
                    } else {
                        i = 1;
                        break;
                    }
                }
                int i6 = i - 1;
                if (i6 == 0) {
                    return;
                }
                if (i6 != 1) {
                    if ((r7 = context.getDataDir()) != null) {
                        contextCreateDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
                        if (contextCreateDeviceProtectedStorageContext == null && (dataDir = contextCreateDeviceProtectedStorageContext.getDataDir()) != null && canonicalPath.startsWith(h(dataDir))) {
                            z = true;
                            if (z == ebsuVar.d) {
                            }
                        } else {
                            File[] fileArrN = n(new Callable() { // from class: ebsp
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    int i7 = ebsv.a;
                                    return kxj.f(context);
                                }
                            });
                            length = fileArrN.length;
                            i2 = 0;
                            while (true) {
                                if (i2 < length) {
                                    File file = fileArrN[i2];
                                    if (file != null && canonicalPath.startsWith(h(file))) {
                                        break;
                                    } else {
                                        i2++;
                                    }
                                } else {
                                    for (File file2 : n(new Callable() { // from class: ebsq
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.concurrent.Callable
                                        public final Object call() {
                                            int i7 = ebsv.a;
                                            return context.getExternalCacheDirs();
                                        }
                                    })) {
                                        if (file2 == null || !canonicalPath.startsWith(h(file2))) {
                                        }
                                    }
                                }
                            }
                            z = true;
                            if (z == ebsuVar.d) {
                                return;
                            }
                        }
                    } else {
                        contextCreateDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
                        if (contextCreateDeviceProtectedStorageContext == null) {
                            File[] fileArrN2 = n(new Callable() { // from class: ebsp
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    int i7 = ebsv.a;
                                    return kxj.f(context);
                                }
                            });
                            length = fileArrN2.length;
                            i2 = 0;
                            while (true) {
                                if (i2 < length) {
                                }
                                i2++;
                            }
                            z = true;
                            if (z == ebsuVar.d) {
                            }
                        }
                    }
                }
            }
        }
        throw new FileNotFoundException("Can't open file: ".concat(String.valueOf(canonicalPath)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v0, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    private static boolean m(Context context, Uri uri, int i, ebsu ebsuVar) {
        int i2;
        String authority = uri.getAuthority();
        ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(authority, 0);
        if (providerInfoResolveContentProvider == null) {
            int iLastIndexOf = authority.lastIndexOf(64);
            if (iLastIndexOf >= 0) {
                authority = authority.substring(iLastIndexOf + 1);
                providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(authority, 0);
            }
            if (providerInfoResolveContentProvider == null) {
                ebsu ebsuVar2 = ebsu.a;
                return !ebsuVar.d;
            }
        }
        ebsy ebsyVar = new ebsy(uri, providerInfoResolveContentProvider, authority);
        ebsu ebsuVar3 = ebsu.a;
        ekgb ekgbVar = ebsuVar.f;
        int i3 = ((ekoe) ekgbVar).c;
        int i4 = 0;
        while (true) {
            if (i4 >= i3) {
                i2 = 3;
                break;
            }
            int iA = ((ebsz) ekgbVar.get(i4)).a(context, ebsyVar, ebsuVar.d) - 1;
            i4++;
            if (iA == 0) {
                i2 = 1;
                break;
            }
            if (iA == 1) {
                i2 = 2;
                break;
            }
        }
        int i5 = i2 - 1;
        if (i5 == 0) {
            return true;
        }
        if (i5 == 1) {
            return false;
        }
        if (context.getPackageName().equals(providerInfoResolveContentProvider.packageName)) {
            return ebsuVar.d;
        }
        if (ebsuVar.d) {
            return false;
        }
        if (context.checkUriPermission(uri, Process.myPid(), Process.myUid(), i) != 0 && providerInfoResolveContentProvider.exported) {
            String[] strArr = c;
            int length = strArr.length;
            for (int i6 = 0; i6 < 2; i6++) {
                if (strArr[i6].equals(authority)) {
                    return true;
                }
            }
            String[] strArr2 = d;
            int length2 = strArr2.length;
            for (int i7 = 0; i7 < 3; i7++) {
                if (strArr2[i7].equals(authority)) {
                    return true;
                }
            }
            String[] strArr3 = b;
            for (int i8 = 0; i8 < 7; i8++) {
                String str = strArr3[i8];
                if (str.charAt(str.length() - 1) == '.') {
                    if (providerInfoResolveContentProvider.packageName.startsWith(str)) {
                        return false;
                    }
                } else if (providerInfoResolveContentProvider.packageName.equals(str)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static File[] n(Callable callable) {
        try {
            return (File[]) callable.call();
        } catch (NullPointerException e) {
            throw e;
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void o(Object obj) throws FileNotFoundException {
        if (obj == null) {
            throw new FileNotFoundException("Content resolver returned null value.");
        }
    }
}
