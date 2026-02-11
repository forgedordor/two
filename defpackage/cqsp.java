package defpackage;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.format.Formatter;
import com.google.android.apps.messaging.shared.util.gif.common.GifJni;
import j$.util.Objects;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cqsp {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/image/GifCompressor");
    private final Context b;
    private final aipo c;
    private final ains d;
    private final fcsu e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cqsp(Context context, aipo aipoVar, ains ainsVar, fcsu fcsuVar) {
        this.b = context;
        this.c = aipoVar;
        this.d = ainsVar;
        this.e = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String a(Uri uri) throws NumberFormatException {
        Context context = this.b;
        if (bxlf.j(uri, context)) {
            return bxlf.h(uri, context).getAbsolutePath();
        }
        if (!cqmz.m(uri)) {
            if (cqmz.o(uri)) {
                return uri.getPath();
            }
            return null;
        }
        File fileH = bxlf.h(bxlf.d("gif", context), context);
        if (cqmz.m(uri)) {
            try {
                String lastPathSegment = uri.getLastPathSegment();
                if (lastPathSegment != null) {
                    dcnf.c(context.getResources().openRawResource(Integer.parseInt(lastPathSegment)), new FileOutputStream(fileH));
                } else {
                    ekrw ekrwVarJ = a.j();
                    ekrwVarJ.X(eksq.a, "BugleResizing");
                    ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/util/image/GifCompressor", "getScratchFileForBugleAppResource", 183, "GifCompressor.java")).q("uri.getLastPathSegment() is null");
                }
            } catch (FileNotFoundException e) {
                ekrw ekrwVarI = a.i();
                ekrwVarI.X(eksq.a, "BugleResizing");
                ekrd ekrdVar = (ekrd) ((ekrd) ekrwVarI).g(e);
                ekrdVar.X(cqnc.ab, uri);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/util/image/GifCompressor", "getScratchFileForBugleAppResource", 188, "GifCompressor.java")).q("Could not open scratch file.");
            } catch (IOException e2) {
                ekrw ekrwVarI2 = a.i();
                ekrwVarI2.X(eksq.a, "BugleResizing");
                ekrd ekrdVar2 = (ekrd) ((ekrd) ekrwVarI2).g(e2);
                ekrdVar2.X(cqnc.ab, uri);
                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/util/image/GifCompressor", "getScratchFileForBugleAppResource", 193, "GifCompressor.java")).q("Could not copy Bugle app resource to scratch file.");
            } catch (NumberFormatException e3) {
                ekrw ekrwVarI3 = a.i();
                ekrwVarI3.X(eksq.a, "BugleResizing");
                ekrd ekrdVar3 = (ekrd) ((ekrd) ekrwVarI3).g(e3);
                ekrdVar3.X(cqnc.ab, uri);
                ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/util/image/GifCompressor", "getScratchFileForBugleAppResource", 186, "GifCompressor.java")).q("Invalid Bugle app resource id.");
            }
        } else {
            ekrw ekrwVarJ2 = a.j();
            ekrwVarJ2.X(eksq.a, "BugleResizing");
            ((ekrd) ((ekrd) ekrwVarJ2).h("com/google/android/apps/messaging/shared/util/image/GifCompressor", "getScratchFileForBugleAppResource", 171, "GifCompressor.java")).t("Expected a Bugle app resource uri, but actual uri = %s", uri);
        }
        return fileH.getAbsolutePath();
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[INVOKE]}, finally: {[INVOKE, CONSTRUCTOR, INVOKE, IF] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:102:0x0070 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:82:0x0235 */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0222  */
    /* JADX WARN: Type inference failed for: r1v0, types: [cqsp] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final byte[] b(Uri uri, int i, int i2, long j) {
        ainv ainvVar;
        Uri uri2;
        cqsp cqspVar;
        String absolutePath;
        Uri uri3;
        Uri uriF;
        cqsp cqspVar2;
        int i3;
        int i4;
        Uri uri4;
        int i5;
        String str;
        String str2;
        String str3;
        boolean z;
        float f;
        cqsp cqspVar3;
        byte[] bArrB;
        cqsp cqspVar4;
        byte[] bArrB2;
        int i6;
        cqsp cqspVar5;
        ?? r1 = this;
        ainv ainvVarB = r1.c.b("Bugle.Media.Attachment.Resize.Gif.Duration");
        try {
            String strA = a(uri);
            if (strA != null || cqmz.o(uri)) {
                absolutePath = strA;
                uri3 = null;
            } else {
                Context context = r1.b;
                uriF = bxlf.f(uri, context);
                try {
                    uri3 = uriF;
                    absolutePath = bxlf.h(uriF, context).getAbsolutePath();
                } catch (Throwable th) {
                    th = th;
                    ainvVar = ainvVarB;
                    cqspVar2 = r1;
                    uri2 = uriF;
                    cqspVar = cqspVar2;
                    bxlf.i(cqspVar.b, uri2);
                    ainvVar.c();
                    throw th;
                }
            }
            if (absolutePath == null) {
                ainvVar = ainvVarB;
                uri4 = uri3;
                bArrB2 = null;
                cqspVar5 = r1;
            } else {
                try {
                    long length = new File(absolutePath).length();
                    cqok cqokVar = (cqok) r1.e.b();
                    if (i < 0 || i2 < 0) {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(absolutePath, options);
                        i3 = options.outWidth;
                        i4 = options.outHeight;
                    } else {
                        i3 = i;
                        i4 = i2;
                    }
                    String str4 = "com/google/android/apps/messaging/shared/util/image/GifCompressor";
                    String str5 = "BugleResizing";
                    String str6 = "GifCompressor.java";
                    try {
                        if (length > j) {
                            try {
                                if (cqokVar.a(i3, i4)) {
                                    Context context2 = r1.b;
                                    Uri uriD = bxlf.d("gif", context2);
                                    File fileH = bxlf.h(uriD, context2);
                                    String absolutePath2 = fileH.getAbsolutePath();
                                    long length2 = new File(absolutePath).length();
                                    ainvVar = ainvVarB;
                                    try {
                                        ejxm ejxmVarC = ejxm.c(ejsz.a);
                                        uri4 = uri3;
                                        long length3 = 0;
                                        int i7 = 0;
                                        boolean z2 = false;
                                        int i8 = 2;
                                        String str7 = absolutePath;
                                        while (true) {
                                            i5 = i8;
                                            str = str4;
                                            str2 = str6;
                                            if (i7 >= 10) {
                                                str3 = str5;
                                                break;
                                            }
                                            try {
                                                str3 = str5;
                                                String strF = a.f(i7, absolutePath2, ".");
                                                try {
                                                    try {
                                                        boolean zResize = GifJni.resize(str7, strF, 2.0d);
                                                        if (!Objects.equals(str7, absolutePath)) {
                                                            new File(str7).delete();
                                                        }
                                                        z2 = zResize;
                                                        i6 = i7;
                                                    } catch (Throwable th2) {
                                                        if (!Objects.equals(str7, absolutePath)) {
                                                            new File(str7).delete();
                                                        }
                                                        throw th2;
                                                    }
                                                } catch (RuntimeException e) {
                                                    ekrw ekrwVarI = cqok.a.i();
                                                    i6 = i7;
                                                    ekrwVarI.X(eksq.a, "Bugle");
                                                    ((ekrd) ((ekrd) ((ekrd) ekrwVarI).g(e)).h("com/google/android/apps/messaging/shared/util/gif/common/GifTranscoder", "transcode", 55, "GifTranscoder.java")).q("Native crash occurred in GifTranscoder.");
                                                    if (!Objects.equals(str7, absolutePath)) {
                                                        new File(str7).delete();
                                                    }
                                                    z2 = false;
                                                }
                                                if (!z2) {
                                                    break;
                                                }
                                                File file = new File(strF);
                                                length3 = file.length();
                                                if (length3 <= j) {
                                                    file.renameTo(new File(absolutePath2));
                                                    break;
                                                }
                                                i8 = i5 + i5;
                                                i7 = i6 + 1;
                                                str7 = strF;
                                                str4 = str;
                                                str6 = str2;
                                                str5 = str3;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                r1 = this;
                                                uriF = uri4;
                                                cqspVar2 = r1;
                                                uri2 = uriF;
                                                cqspVar = cqspVar2;
                                                bxlf.i(cqspVar.b, uri2);
                                                ainvVar.c();
                                                throw th;
                                            }
                                        }
                                        long j2 = length3;
                                        boolean z3 = z2;
                                        ejxmVarC.g();
                                        long jA = ejxmVarC.a(TimeUnit.MILLISECONDS);
                                        if (length2 > 0) {
                                            z = z3;
                                            f = j2 / length2;
                                        } else {
                                            z = z3;
                                            f = 0.0f;
                                        }
                                        if (z) {
                                            ekrw ekrwVarH = cqok.a.h();
                                            ekrwVarH.X(eksq.a, "Bugle");
                                            r1 = 79;
                                            r1 = 79;
                                            ekrd ekrdVar = (ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/util/gif/common/GifTranscoder", "transcode", 79, "GifTranscoder.java");
                                            String strB = cqcv.b(absolutePath);
                                            Long lValueOf = Long.valueOf(jA);
                                            Context context3 = cqokVar.b;
                                            ekrdVar.L("Resized GIF (%s) in %d ms, %s => %s (%.0f%%) scaleDivisor: %d", strB, lValueOf, Formatter.formatShortFileSize(context3, length2), Formatter.formatShortFileSize(context3, j2), Float.valueOf(f * 100.0f), Integer.valueOf(i5));
                                            try {
                                                bArrB = eleh.b(fileH);
                                                cqspVar4 = this;
                                            } catch (IOException e2) {
                                                cqsp cqspVar6 = this;
                                                cqspVar6.d.e("Bugle.Media.Attachment.Resize.Failure.Gif.Error.Counts", 1);
                                                ekrw ekrwVarI2 = a.i();
                                                ekrwVarI2.X(eksq.a, str3);
                                                ((ekrd) ((ekrd) ((ekrd) ekrwVarI2).g(e2)).h(str, "compress", 135, str2)).t("Could not create FileInputStream. Output path: %s", absolutePath2);
                                                cqspVar3 = cqspVar6;
                                            }
                                            cqspVar4.b.getContentResolver().delete(uriD, null, null);
                                            bArrB2 = bArrB;
                                            cqspVar5 = cqspVar4;
                                        } else {
                                            cqsp cqspVar7 = this;
                                            ekrw ekrwVarI3 = cqok.a.i();
                                            ekrwVarI3.X(eksq.a, "Bugle");
                                            ((ekrd) ((ekrd) ekrwVarI3).h("com/google/android/apps/messaging/shared/util/gif/common/GifTranscoder", "transcode", 88, "GifTranscoder.java")).B("Failed to resized GIF (%s) with scale divisor (%d)", cqcv.b(absolutePath), i5);
                                            cqspVar7.d.e("Bugle.Media.Attachment.Resize.Failure.Gif.Error.Counts", 2);
                                            cqspVar3 = cqspVar7;
                                        }
                                        bArrB = null;
                                        cqspVar4 = cqspVar3;
                                        cqspVar4.b.getContentResolver().delete(uriD, null, null);
                                        bArrB2 = bArrB;
                                        cqspVar5 = cqspVar4;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        uri4 = uri3;
                                        uriF = uri4;
                                        cqspVar2 = r1;
                                        uri2 = uriF;
                                        cqspVar = cqspVar2;
                                        bxlf.i(cqspVar.b, uri2);
                                        ainvVar.c();
                                        throw th;
                                    }
                                } else {
                                    ainvVar = ainvVarB;
                                    uri4 = uri3;
                                    try {
                                        bArrB2 = eleh.b(new File(absolutePath));
                                        cqspVar5 = r1;
                                    } catch (IOException e3) {
                                        ekrw ekrwVarI4 = a.i();
                                        ekrwVarI4.X(eksq.a, "BugleResizing");
                                        ((ekrd) ((ekrd) ((ekrd) ekrwVarI4).g(e3)).h("com/google/android/apps/messaging/shared/util/image/GifCompressor", "compress", 151, "GifCompressor.java")).t("Could not create FileInputStream. Input path: %s", absolutePath);
                                        r1.d.e("Bugle.Media.Attachment.Resize.Failure.Gif.Error.Counts", 1);
                                        bArrB2 = null;
                                        cqspVar5 = r1;
                                    }
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                ainvVar = ainvVarB;
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        uriF = uri4;
                        cqspVar2 = r1;
                        uri2 = uriF;
                        cqspVar = cqspVar2;
                        bxlf.i(cqspVar.b, uri2);
                        ainvVar.c();
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    ainvVar = ainvVarB;
                    uriF = uri3;
                    cqspVar2 = r1;
                }
            }
            bxlf.i(cqspVar5.b, uri4);
            ainvVar.c();
            return bArrB2;
        } catch (Throwable th8) {
            th = th8;
            ainvVar = ainvVarB;
            uri2 = null;
            cqspVar = r1;
        }
    }
}
