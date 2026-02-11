package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract;
import android.provider.MediaStore;
import android.provider.Telephony;
import android.system.ErrnoException;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import j$.util.Collection;
import j$.util.DesugarCollections;
import j$.util.function.Predicate$CC;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cqmz {
    private final Context g;
    private final cqms h;
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/file/UriUtil");
    public static final Set b = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("sms", "mms", "smsto", "mmsto")));
    private static final Set d = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("android.resource", "content", "file", "bugle")));
    private static final Set e = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));
    private static final ekhx f = ekhx.r("com.google.android.apps.messaging", "com.google.android.libraries.compose");
    public static final Uri c = Uri.withAppendedPath(ContactsContract.AUTHORITY_URI, "directory_file_enterprise");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cqmz(Context context, cqms cqmsVar) {
        this.g = context;
        this.h = cqmsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static long b(Context context, Uri uri) {
        cqwg cqwgVar = new cqwg(context);
        try {
            if (uri == null) {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "Bugle");
                ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/util/file/UriUtil", "getMediaDurationMs", 420, "UriUtil.java")).q("Unable to extract duration from media file. Uri is null");
                return 0L;
            }
            try {
                cqwgVar.c(uri);
                return cqwgVar.d(0L);
            } catch (IOException | SecurityException e2) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "Bugle");
                ((ekrd) ((ekrd) ((ekrd) ekrwVarJ).g(e2)).h("com/google/android/apps/messaging/shared/util/file/UriUtil", "getMediaDurationMs", 428, "UriUtil.java")).t("Unable to extract duration from media file: %s", cqcv.b(uri.toString()));
                return 0L;
            }
        } finally {
            cqwgVar.b();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static long c(Context context, String str, String... strArr) {
        Long l = (Long) y(context, MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "date_modified", new cqmv(), str, strArr);
        if (l != null) {
            return l.longValue();
        }
        return -1L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:10:0x0025 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:18:0x004b */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:55:0x0010 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:58:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x009e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v16, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Uri d(Context context, InputStream inputStream, Uri uri) throws Throwable {
        Throwable th;
        Exception e2;
        cqaz.h();
        OutputStream outputStream = null;
        try {
            try {
                context = context.getContentResolver().openOutputStream(uri);
                if (context == 0) {
                    return null;
                }
                try {
                    try {
                        try {
                            elec.a(inputStream, context);
                        } catch (Exception e3) {
                            e2 = e3;
                            ekrw ekrwVarI = a.i();
                            ekrwVarI.X(eksq.a, "Bugle");
                            ((ekrd) ((ekrd) ((ekrd) ekrwVarI).g(e2)).h("com/google/android/apps/messaging/shared/util/file/UriUtil", "copyContent", 585, "UriUtil.java")).q("Error while copying content ");
                            if (context != 0) {
                                try {
                                    context.flush();
                                } catch (IOException e4) {
                                    ekrw ekrwVarI2 = a.i();
                                    ekrwVarI2.X(eksq.a, "Bugle");
                                    ((ekrd) ((ekrd) ((ekrd) ekrwVarI2).g(e4)).h("com/google/android/apps/messaging/shared/util/file/UriUtil", "copyContent", 592, "UriUtil.java")).q("error trying to flush the outputStream");
                                }
                                try {
                                    context.close();
                                } catch (IOException unused) {
                                }
                            }
                            return null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        outputStream = context;
                        try {
                            if (outputStream != null) {
                                try {
                                    outputStream.flush();
                                } catch (IOException e5) {
                                    ekrw ekrwVarI3 = a.i();
                                    ekrwVarI3.X(eksq.a, "Bugle");
                                    ((ekrd) ((ekrd) ((ekrd) ekrwVarI3).g(e5)).h("com/google/android/apps/messaging/shared/util/file/UriUtil", "copyContent", 592, "UriUtil.java")).q("error trying to flush the outputStream");
                                }
                                try {
                                    outputStream.close();
                                } catch (IOException unused2) {
                                }
                            }
                            throw th;
                        } catch (Throwable th3) {
                            th = th3;
                            context = outputStream;
                            try {
                                context.close();
                            } catch (IOException unused3) {
                            }
                            throw th;
                        }
                    }
                } catch (IOException unused4) {
                }
                try {
                    context.flush();
                    context.close();
                    return uri;
                } catch (IOException e6) {
                    ekrw ekrwVarI4 = a.i();
                    ekrwVarI4.X(eksq.a, "Bugle");
                    ((ekrd) ((ekrd) ((ekrd) ekrwVarI4).g(e6)).h("com/google/android/apps/messaging/shared/util/file/UriUtil", "copyContent", 592, "UriUtil.java")).q("error trying to flush the outputStream");
                    context.close();
                    return uri;
                }
            } catch (Throwable th4) {
                th = th4;
                context.close();
                throw th;
            }
        } catch (Exception e7) {
            e2 = e7;
            context = 0;
        } catch (Throwable th5) {
            th = th5;
            if (outputStream != null) {
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Uri e(Context context, Uri uri, File file, String str, String str2, cqmr cqmrVar) throws Throwable {
        Throwable th;
        Exception exc;
        InputStream inputStreamOpenInputStream;
        ?? r11 = 0;
        uriD = null;
        uriD = null;
        Uri uriD = null;
        try {
            try {
                inputStreamOpenInputStream = p(uri) ? context.getContentResolver().openInputStream(uri) : u(uri) ? new BufferedInputStream(new URL(uri.toString()).openConnection().getInputStream()) : null;
                if (inputStreamOpenInputStream == null) {
                    return null;
                }
                try {
                    if (file.exists() || file.mkdirs()) {
                        try {
                            String strC = cqmt.c(str == null ? null : MimeTypeMap.getSingleton().getExtensionFromMimeType(str));
                            cqmt.a(context, str);
                            cqmrVar.a.f().toEpochMilli();
                            File fileJ = cqmr.j(file, strC, str2);
                            if (fileJ != null) {
                                uriD = d(context, inputStreamOpenInputStream, Uri.fromFile(fileJ));
                            }
                        } catch (IOException unused) {
                            ekrw ekrwVarI = a.i();
                            ekrwVarI.X(eksq.a, "Bugle");
                            ((ekrd) ((ekrd) ekrwVarI).h("com/google/android/apps/messaging/shared/util/file/UriUtil", "persistContent", 520, "UriUtil.java")).t("Error creating file in %s", file.getAbsolutePath());
                        }
                    } else {
                        ekrw ekrwVarI2 = a.i();
                        ekrwVarI2.X(eksq.a, "Bugle");
                        ((ekrd) ((ekrd) ekrwVarI2).h("com/google/android/apps/messaging/shared/util/file/UriUtil", "persistContent", 508, "UriUtil.java")).t("Error creating %s", file.getAbsolutePath());
                    }
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException e2) {
                        ekrw ekrwVarI3 = a.i();
                        ekrwVarI3.X(eksq.a, "Bugle");
                        ((ekrd) ((ekrd) ((ekrd) ekrwVarI3).g(e2)).h("com/google/android/apps/messaging/shared/util/file/UriUtil", "persistContent", (char) 564, "UriUtil.java")).q("error trying to close the inputStream");
                    }
                    return uriD;
                } catch (Exception e3) {
                    exc = e3;
                    ekrw ekrwVarJ = a.j();
                    ekrwVarJ.X(eksq.a, "Bugle");
                    ((ekrd) ((ekrd) ((ekrd) ekrwVarJ).g(exc)).h("com/google/android/apps/messaging/shared/util/file/UriUtil", "persistContent", 557, "UriUtil.java")).q("Error while retrieving media ");
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (IOException e4) {
                            ekrw ekrwVarI4 = a.i();
                            ekrwVarI4.X(eksq.a, "Bugle");
                            ((ekrd) ((ekrd) ((ekrd) ekrwVarI4).g(e4)).h("com/google/android/apps/messaging/shared/util/file/UriUtil", "persistContent", (char) 564, "UriUtil.java")).q("error trying to close the inputStream");
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                r11 = uri;
                if (r11 != 0) {
                    throw th;
                }
                try {
                    r11.close();
                    throw th;
                } catch (IOException e5) {
                    ekrw ekrwVarI5 = a.i();
                    ekrwVarI5.X(eksq.a, "Bugle");
                    ((ekrd) ((ekrd) ((ekrd) ekrwVarI5).g(e5)).h("com/google/android/apps/messaging/shared/util/file/UriUtil", "persistContent", (char) 564, "UriUtil.java")).q("error trying to close the inputStream");
                    throw th;
                }
            }
        } catch (Exception e6) {
            exc = e6;
            inputStreamOpenInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            if (r11 != 0) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Object g(Context context, Uri uri, String str, cqmy cqmyVar) {
        return y(context, uri, str, cqmyVar, null, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String h(Context context, Uri uri) {
        String strI;
        try {
            String strD = (String) g(context, uri, "_display_name", new cqmw());
            if (strD == null && (strI = i(context, uri)) != null) {
                strD = cqmr.d(Uri.parse(a.v(strI, "file://")));
            }
            if (strD != null) {
                return new File(strD).getName();
            }
            return null;
        } catch (SecurityException e2) {
            ekrw ekrwVarI = a.i();
            ekrwVarI.X(eksq.a, "Bugle");
            ((ekrd) ((ekrd) ((ekrd) ekrwVarI).g(e2)).h("com/google/android/apps/messaging/shared/util/file/UriUtil", "extractFileNameFromUri", 814, "UriUtil.java")).t("Unable to extract file name from uri: %s", cqcv.b(uri.toString()));
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String i(Context context, Uri uri) {
        return (String) g(context, uri, "_data", new cqmw());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String j(Context context, Uri uri) {
        String scheme = uri.getScheme();
        if (scheme != null && !o(uri)) {
            if (scheme.equals("content")) {
                return context.getContentResolver().getType(uri);
            }
            return null;
        }
        String path = uri.getPath();
        if (path == null) {
            return null;
        }
        try {
            return MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(Uri.fromFile(new File(path)).toString()));
        } catch (Exception unused) {
            ekrw ekrwVarI = a.i();
            ekrwVarI.X(eksq.a, "Bugle");
            ((ekrd) ((ekrd) ekrwVarI).h("com/google/android/apps/messaging/shared/util/file/UriUtil", "getMimeTypeFromUri", 336, "UriUtil.java")).t("getMimeTypeFromUri failed on: %s", cqcv.b(uri.toString()));
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 3, expect 1 */
    public static void k(Context context, Uri uri, Uri uri2) throws IOException {
        InputStream bufferedInputStream = null;
        try {
            try {
                if (p(uri)) {
                    bufferedInputStream = context.getContentResolver().openInputStream(uri);
                } else if (u(uri)) {
                    bufferedInputStream = new BufferedInputStream(new URL(uri.toString()).openConnection().getInputStream());
                }
                if (bufferedInputStream != null) {
                    d(context, bufferedInputStream, uri2);
                } else {
                    ekrw ekrwVarJ = a.j();
                    ekrwVarJ.X(eksq.a, "Bugle");
                    ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/util/file/UriUtil", "persistContent", 476, "UriUtil.java")).q("Could not open sourceUri.");
                }
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                    } catch (IOException e2) {
                        ekrw ekrwVarJ2 = a.j();
                        ekrwVarJ2.X(eksq.a, "Bugle");
                        ((ekrd) ((ekrd) ((ekrd) ekrwVarJ2).g(e2)).h("com/google/android/apps/messaging/shared/util/file/UriUtil", "persistContent", (char) 485, "UriUtil.java")).q("Error trying to close the inputStream.");
                    }
                }
            } catch (Exception e3) {
                ekrw ekrwVarJ3 = a.j();
                ekrwVarJ3.X(eksq.a, "Bugle");
                ((ekrd) ((ekrd) ((ekrd) ekrwVarJ3).g(e3)).h("com/google/android/apps/messaging/shared/util/file/UriUtil", "persistContent", 479, "UriUtil.java")).q("Error while retrieving media.");
                if (0 != 0) {
                    try {
                        bufferedInputStream.close();
                    } catch (IOException e4) {
                        ekrw ekrwVarJ4 = a.j();
                        ekrwVarJ4.X(eksq.a, "Bugle");
                        ((ekrd) ((ekrd) ((ekrd) ekrwVarJ4).g(e4)).h("com/google/android/apps/messaging/shared/util/file/UriUtil", "persistContent", (char) 485, "UriUtil.java")).q("Error trying to close the inputStream.");
                    }
                }
            }
        } catch (Throwable th) {
            if (0 == 0) {
                throw th;
            }
            try {
                bufferedInputStream.close();
                throw th;
            } catch (IOException e5) {
                ekrw ekrwVarJ5 = a.j();
                ekrwVarJ5.X(eksq.a, "Bugle");
                ((ekrd) ((ekrd) ((ekrd) ekrwVarJ5).g(e5)).h("com/google/android/apps/messaging/shared/util/file/UriUtil", "persistContent", (char) 485, "UriUtil.java")).q("Error trying to close the inputStream.");
                throw th;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean m(Uri uri) {
        return TextUtils.equals(uri.getScheme(), "android.resource");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public static boolean n(final Uri uri) {
        if (ashc.a()) {
            return cqmu.a(uri);
        }
        if ("content".equals(uri.getScheme())) {
            return Collection.EL.stream(f).noneMatch(new Predicate() { // from class: cqmx
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Predicate and(Predicate predicate) {
                    return Predicate$CC.$default$and(this, predicate);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Predicate
                /* renamed from: negate */
                public final /* synthetic */ Predicate mo538negate() {
                    return Predicate$CC.$default$negate(this);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Predicate or(Predicate predicate) {
                    return Predicate$CC.$default$or(this, predicate);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return cqmz.r(uri, (String) obj);
                }
            });
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean o(Uri uri) {
        String scheme;
        if (uri == null || (scheme = uri.getScheme()) == null) {
            return false;
        }
        return TextUtils.equals(scheme.trim().toLowerCase(Locale.US), "file");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean p(Uri uri) {
        String scheme = uri.getScheme();
        return TextUtils.equals(scheme, "android.resource") || TextUtils.equals(scheme, "content") || o(uri);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean q(Uri uri) {
        return d.contains(uri.getScheme());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public static boolean r(Uri uri, String str) {
        if (ashc.a()) {
            return cqmu.c(uri, str);
        }
        String authority = uri.getAuthority();
        return TextUtils.equals("content", uri.getScheme()) && authority != null && authority.startsWith(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean s(Uri uri) {
        return uri.toString().startsWith(Telephony.Mms.CONTENT_URI.toString());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean t(Uri uri) {
        return uri.toString().startsWith(Telephony.Sms.CONTENT_URI.toString());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean u(Uri uri) {
        String scheme = uri.getScheme();
        return scheme != null && scheme.toLowerCase(Locale.US).startsWith("http");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean v(Uri uri) {
        if (uri == null) {
            return false;
        }
        return e.contains(ejwk.b(uri.getScheme()).toLowerCase(Locale.US)) && !TextUtils.isEmpty(uri.getHost());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean w(String str) {
        return !TextUtils.isEmpty(str) && v(Uri.parse(str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Uri x(Context context) {
        return new Uri.Builder().scheme("android.resource").authority(context.getPackageName()).appendPath("raw").appendPath("message_failure").build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    private static Object y(Context context, Uri uri, String str, cqmy cqmyVar, String str2, String[] strArr) {
        int columnIndex;
        Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{str}, str2, strArr, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToFirst() && (columnIndex = cursorQuery.getColumnIndex(str)) >= 0) {
                    Object objA = cqmyVar.a(cursorQuery, columnIndex);
                    cursorQuery.close();
                    return objA;
                }
            } finally {
            }
        }
        if (cursorQuery == null) {
            return null;
        }
        cursorQuery.close();
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long a(Uri uri) throws IOException {
        AssetFileDescriptor assetFileDescriptor = null;
        try {
            try {
                AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = this.g.getContentResolver().openAssetFileDescriptor(uri, "r");
                if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                    ekrw ekrwVarJ = a.j();
                    ekrwVarJ.X(eksq.a, "Bugle");
                    ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/util/file/UriUtil", "getContentLength", 656, "UriUtil.java")).t("Failed to open asset for length of %s", cqcv.b(uri.toString()));
                    return 0L;
                }
                long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
                try {
                    assetFileDescriptorOpenAssetFileDescriptor.close();
                    return length;
                } catch (IOException unused) {
                    ekrw ekrwVarJ2 = a.j();
                    ekrwVarJ2.X(eksq.a, "Bugle");
                    ((ekrd) ((ekrd) ekrwVarJ2).h("com/google/android/apps/messaging/shared/util/file/UriUtil", "getContentLength", 670, "UriUtil.java")).t("Failed to close afd for %s", cqcv.b(uri.toString()));
                    return length;
                }
            } catch (FileNotFoundException e2) {
                ekrw ekrwVarJ3 = a.j();
                ekrwVarJ3.X(eksq.a, "Bugle");
                ((ekrd) ((ekrd) ((ekrd) ekrwVarJ3).g(e2)).h("com/google/android/apps/messaging/shared/util/file/UriUtil", "getContentLength", 663, "UriUtil.java")).t("Failed to query length of %s", cqcv.b(uri.toString()));
                if (0 == 0) {
                    return 0L;
                }
                try {
                    assetFileDescriptor.close();
                    return 0L;
                } catch (IOException unused2) {
                    ekrw ekrwVarJ4 = a.j();
                    ekrwVarJ4.X(eksq.a, "Bugle");
                    ((ekrd) ((ekrd) ekrwVarJ4).h("com/google/android/apps/messaging/shared/util/file/UriUtil", "getContentLength", 670, "UriUtil.java")).t("Failed to close afd for %s", cqcv.b(uri.toString()));
                    return 0L;
                }
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    assetFileDescriptor.close();
                } catch (IOException unused3) {
                    ekrw ekrwVarJ5 = a.j();
                    ekrwVarJ5.X(eksq.a, "Bugle");
                    ((ekrd) ((ekrd) ekrwVarJ5).h("com/google/android/apps/messaging/shared/util/file/UriUtil", "getContentLength", 670, "UriUtil.java")).t("Failed to close afd for %s", cqcv.b(uri.toString()));
                }
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final InputStream f(Uri uri) throws IOException, ErrnoException {
        InputStream inputStreamB;
        if (ashc.a()) {
            return this.h.a(uri);
        }
        if (n(uri)) {
            inputStreamB = ebsv.b(this.g, uri, ebsu.a(uri.toString().contains("content://mms") ? "com.android.providers.telephony" : uri.toString().contains("contacts") ? "com.android.providers.contacts" : uri.toString().contains("content://com.google.android.gms.people.gal.provider/people_photo") ? "com.google.android.gms" : "com.android.providers."));
        } else {
            inputStreamB = ebsv.b(this.g, uri, ebsu.c);
        }
        if (inputStreamB != null) {
            return inputStreamB;
        }
        throw new FileNotFoundException("Could not open uri for upload: ".concat(String.valueOf(String.valueOf(uri))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean l(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        Iterator it = ejxk.b(',').g("video/3gpp,video/3gp,video/3g2,video/3gpp2").iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(str, (String) it.next())) {
                return false;
            }
        }
        return true;
    }
}
