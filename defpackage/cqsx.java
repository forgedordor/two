package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import java.util.concurrent.ExecutionException;
import org.jpeg.jpegli.wrapper.Encoder;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cqsx {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/image/StaticImageCompressor");
    private int b = ((Integer) cqsq.f.e()).intValue();
    private final int c = ((Integer) cqsq.h.e()).intValue();
    private int d = ((Integer) cqsq.g.e()).intValue();
    private final int e = ((Integer) cqsq.a.e()).intValue();
    private final int f = ((Integer) cqsq.b.e()).intValue();
    private final double g = ((Double) cqsq.c.e()).doubleValue();
    private final double h = ((Double) cqsq.d.e()).doubleValue();
    private final int i = ((Integer) cqsq.e.e()).intValue();
    private final cqsu j;
    private final rbv k;
    private final aipo l;
    private final ains m;
    private final cqui n;
    private final cogw o;
    private final cqmz p;
    private final cqtc q;
    private final fcsu r;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cqsx(Context context, cqsu cqsuVar, aipo aipoVar, ains ainsVar, cqui cquiVar, cogw cogwVar, cqmz cqmzVar, cqtc cqtcVar, fcsu fcsuVar) {
        this.j = cqsuVar;
        this.k = raw.c(context);
        this.l = aipoVar;
        this.m = ainsVar;
        this.n = cquiVar;
        this.o = cogwVar;
        this.p = cqmzVar;
        this.q = cqtcVar;
        this.r = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Bitmap c(Uri uri, int i, int i2, long j) {
        long jA = this.o.a();
        try {
            return (Bitmap) this.k.b().i(uri).q(((rtj) new rtj().V(rnp.a, Integer.valueOf(this.f))).z()).t(i, i2).get();
        } catch (InterruptedException | ExecutionException e) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleResizing");
            ekrd ekrdVar = (ekrd) ((ekrd) ekrwVarJ).g(e);
            ekrdVar.X(cqnc.ab, uri);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/util/image/StaticImageCompressor", "scaleBitmap", 405, "StaticImageCompressor.java")).q("Glide was unable to load image.");
            this.m.e("Bugle.Media.Attachment.Resize.Failure.Image.Error.Counts", 9);
            h(13, uri, j, jA);
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void d(Bitmap bitmap, byte[] bArr, int i) {
        if (bitmap == null || bArr == null) {
            return;
        }
        ekrw ekrwVarE = a.e();
        ekrwVarE.X(eksq.a, "BugleResizing");
        ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/util/image/StaticImageCompressor", "maybeLogVerboseResult", 422, "StaticImageCompressor.java")).J("Scaled image. width: %d, height: %d, size: %d, quality: %d", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), Integer.valueOf(bArr.length), Integer.valueOf(i));
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION, THROW, IF] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 3, expect 1 */
    /* JADX WARN: Can't wrap try/catch for region: R(17:4|93|5|91|6|(2:8|(3:10|(1:12)(1:13)|14)(3:15|(1:17)(1:18)|19))(1:20)|21|(1:33)(2:29|(1:31)(9:32|35|96|36|37|98|38|(1:(1:41)(5:42|43|92|44|(1:(1:(2:55|56)(2:49|(1:51)(2:53|54)))(2:57|58))(2:59|60)))(1:69)|(1:83)(2:84|(1:86)(2:87|88))))|34|35|96|36|37|98|38|(0)(0)|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x019d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x019f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01a1, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01a2, code lost:
    
        r12 = r3;
        r13 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01a4, code lost:
    
        h(6, r27, r30, r7);
        r1 = defpackage.cqsx.a.j();
        r1.X(defpackage.eksq.a, "BugleResizing");
        ((defpackage.ekrd) ((defpackage.ekrd) ((defpackage.ekrd) r1).g(r0)).h("com/google/android/apps/messaging/shared/util/image/StaticImageCompressor", "compressInternal", 260, r17)).q("IO exception with jpegli encoder.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01c7, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01c8, code lost:
    
        r12 = r3;
        r13 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01ca, code lost:
    
        r1 = defpackage.cqsx.a.j();
        r1.X(defpackage.eksq.a, "BugleResizing");
        ((defpackage.ekrd) ((defpackage.ekrd) ((defpackage.ekrd) r1).g(r0)).h("com/google/android/apps/messaging/shared/util/image/StaticImageCompressor", "compressInternal", 246, r17)).q("Got OutOfMemoryError while compress image using default config.");
        h(11, r27, r30, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01f0, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0192 A[Catch: IOException -> 0x019d, OutOfMemoryError -> 0x019f, TRY_LEAVE, TryCatch #7 {IOException -> 0x019d, OutOfMemoryError -> 0x019f, blocks: (B:38:0x00f4, B:42:0x0105, B:51:0x0152, B:68:0x0191, B:67:0x018e, B:69:0x0192), top: B:98:0x00f4 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01f3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final byte[] e(Uri uri, int i, int i2, long j) throws evtj {
        String str;
        int iMin;
        int i3;
        int i4;
        int i5;
        byte[] bArrM;
        int iIntValue;
        if (!((Boolean) ccze.B.e()).booleanValue()) {
            return f(uri, i, i2, j);
        }
        long jA = this.o.a();
        try {
            cqtc cqtcVar = this.q;
            this.b = cqtcVar.a(j);
            try {
                if (!((arls) cqtcVar.d.b()).a()) {
                    iIntValue = ((cqsz) cqtcVar.b().l()).d;
                } else if (cqtcVar.c()) {
                    iIntValue = (cqtc.d(j) ? (Integer) cqtd.f.e() : (Integer) cqtd.b.e()).intValue();
                } else {
                    iIntValue = (cqtc.d(j) ? (Integer) cqtd.h.e() : (Integer) cqtd.d.e()).intValue();
                }
                this.d = iIntValue;
                str = "StaticImageCompressor.java";
            } catch (evtj e) {
                ((ains) cqtcVar.c.b()).c("Bugle.Media.FastImageSending.FailToGetJpegQuality.Count");
                throw e;
            }
        } catch (evtj e2) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleResizing");
            str = "StaticImageCompressor.java";
            ((ekrd) ((ekrd) ((ekrd) ekrwVarJ).g(e2)).h("com/google/android/apps/messaging/shared/util/image/StaticImageCompressor", "compressInternal", (char) 190, str)).q("Failed to get long dimension and jpeg quality for fast sending setting!");
            h(12, uri, j, jA);
        }
        if (i <= 0 || i2 <= 0) {
            iMin = this.c;
            i3 = this.b;
        } else {
            float f = i / i2;
            if (f < 1.0d) {
                int iMin2 = Math.min(this.b, i2);
                i4 = iMin2;
                i5 = (int) (iMin2 * f);
                long jA2 = this.o.a();
                Bitmap bitmapC = c(uri, i5, i4, j);
                int i6 = i5;
                int i7 = i4;
                if (((arlt) this.r.b()).a()) {
                    bArrM = this.j.m(bitmapC, this.d);
                } else {
                    if (bitmapC == null) {
                        return null;
                    }
                    int width = bitmapC.getWidth();
                    int height = bitmapC.getHeight();
                    int[] iArr = new int[width * height];
                    bitmapC.getPixels(iArr, 0, width, 0, 0, width, height);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    int i8 = cqsw.a;
                    int i9 = this.d;
                    int i10 = Encoder.a;
                    WritableByteChannel writableByteChannelNewChannel = Channels.newChannel(byteArrayOutputStream);
                    try {
                        int[] iArr2 = new int[33];
                        iArr2[32] = iArr2[32] | 1;
                        iArr2[0] = i9;
                        if (fgqt.a != 0) {
                            throw new IllegalStateException("Native library not initialized");
                        }
                        if (writableByteChannelNewChannel == null) {
                            throw new IllegalArgumentException("output is null");
                        }
                        if (width <= 0 || height <= 0) {
                            throw new IllegalArgumentException("invalid image dimensions");
                        }
                        int iNativeEncode = Encoder.nativeEncode(width, height, iArr2, iArr, writableByteChannelNewChannel);
                        if (iNativeEncode != 0) {
                            throw new IOException("Jpegli wrapper nativeProcess return code: " + iNativeEncode);
                        }
                        writableByteChannelNewChannel.close();
                        bArrM = byteArrayOutputStream.toByteArray();
                    } finally {
                    }
                }
                if (bArrM != null) {
                    return null;
                }
                return ((long) bArrM.length) <= j ? bArrM : f(uri, i6, i7, j);
            }
            iMin = Math.min(this.b, i);
            i3 = (int) (iMin / f);
        }
        i5 = iMin;
        i4 = i3;
        long jA22 = this.o.a();
        Bitmap bitmapC2 = c(uri, i5, i4, j);
        int i62 = i5;
        int i72 = i4;
        if (((arlt) this.r.b()).a()) {
        }
        if (bArrM != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final byte[] f(Uri uri, int i, int i2, long j) {
        int i3;
        int i4;
        int i5;
        int i6;
        Bitmap bitmap;
        byte[] bArr;
        int i7;
        int iMax = Math.max(i, i2);
        int i8 = this.i;
        if (iMax > i8) {
            long j2 = i8;
            long j3 = iMax;
            i4 = (int) ((i * j2) / j3);
            i3 = (int) ((j2 * i2) / j3);
        } else {
            i3 = i2;
            i4 = i;
        }
        cogw cogwVar = this.o;
        long jA = cogwVar.a();
        int i9 = i3;
        Bitmap bitmapC = null;
        byte[] bArrM = null;
        while (true) {
            int i10 = i4;
            long jA2 = cogwVar.a();
            try {
                bitmapC = c(uri, i10, i9, j);
                i5 = i10;
                try {
                    bArrM = this.j.m(bitmapC, this.e);
                    i6 = i9;
                    bitmap = bitmapC;
                } catch (OutOfMemoryError e) {
                    e = e;
                    ekrw ekrwVarJ = a.j();
                    ekrwVarJ.X(eksq.a, "BugleResizing");
                    ((ekrd) ((ekrd) ((ekrd) ekrwVarJ).g(e)).h("com/google/android/apps/messaging/shared/util/image/StaticImageCompressor", "compressToFitLimit", (char) 295, "StaticImageCompressor.java")).q("Got OutOfMemoryError while adjusting image width and height.");
                    this.m.e("Bugle.Media.Attachment.Resize.Failure.Image.Error.Counts", 7);
                    i6 = i9;
                    h(11, uri, j, jA2);
                    bitmap = bitmapC;
                    bArr = bArrM;
                    d(bitmap, bArr, this.e);
                    if (bArr == null) {
                        double d = this.g;
                        double d2 = i6;
                        i4 = (int) (i5 * d);
                        if (i4 < 32) {
                            break;
                        }
                        break;
                    }
                    if (bArr == null) {
                    }
                    i(3, 5, uri, j, jA);
                    return null;
                }
            } catch (OutOfMemoryError e2) {
                e = e2;
                i5 = i10;
            }
            bArr = bArrM;
            d(bitmap, bArr, this.e);
            if (bArr == null && bArr.length <= j) {
                break;
            }
            double d3 = this.g;
            double d22 = i6;
            i4 = (int) (i5 * d3);
            if (i4 < 32 || (i7 = (int) (d22 * d3)) < 32) {
                break;
                break;
            }
            bitmapC = bitmap;
            bArrM = bArr;
            i9 = i7;
        }
        if (bArr == null && bArr.length <= j) {
            return g(bitmap, bArr, j, uri);
        }
        i(3, 5, uri, j, jA);
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final byte[] g(Bitmap bitmap, byte[] bArr, long j, Uri uri) {
        int i = this.f + 1;
        int i2 = this.e;
        byte[] bArr2 = bArr;
        for (int i3 = 1; i - i2 > i3; i3 = 1) {
            int i4 = (i2 + i) >> i3;
            long jA = this.o.a();
            try {
                byte[] bArrM = this.j.m(bitmap, i4);
                d(bitmap, bArrM, i4);
                if (bArrM != null) {
                    int length = bArrM.length;
                    if (length > j) {
                        i = i4;
                    } else {
                        if (length >= this.h * j) {
                            ekrw ekrwVarE = a.e();
                            ekrwVarE.X(eksq.a, "BugleResizing");
                            ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/util/image/StaticImageCompressor", "tuneImageQuality", 358, "StaticImageCompressor.java")).q("Fast exit from the compression step.");
                            d(bitmap, bArrM, i4);
                            this.m.c("Bugle.Media.Attachment.Resize.V2.Image.FastExit.Count");
                            return bArrM;
                        }
                        i2 = i4;
                        bArr2 = bArrM;
                    }
                }
            } catch (OutOfMemoryError e) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleResizing");
                ((ekrd) ((ekrd) ((ekrd) ekrwVarJ).g(e)).h("com/google/android/apps/messaging/shared/util/image/StaticImageCompressor", "tuneImageQuality", (char) 340, "StaticImageCompressor.java")).q("Got OutOfMemoryError while compressing the image. Return the current best result.");
                this.m.e("Bugle.Media.Attachment.Resize.Failure.Image.Error.Counts", 8);
                h(11, uri, j, jA);
                return bArr2;
            }
        }
        d(bitmap, bArr2, i2);
        return bArr2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void h(int i, Uri uri, long j, long j2) {
        i(5, i, uri, j, j2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void i(int i, int i2, Uri uri, long j, long j2) {
        emke emkeVar = (emke) emki.a.createBuilder();
        emkeVar.copyOnWrite();
        emki emkiVar = (emki) emkeVar.instance;
        emkiVar.c = emkf.a(i);
        emkiVar.b |= 1;
        emkeVar.copyOnWrite();
        emki emkiVar2 = (emki) emkeVar.instance;
        emkiVar2.v = emkd.a(i2);
        emkiVar2.b |= 524288;
        int iA = (int) this.p.a(uri);
        emkeVar.copyOnWrite();
        emki emkiVar3 = (emki) emkeVar.instance;
        emkiVar3.b |= 8;
        emkiVar3.f = iA;
        emkeVar.copyOnWrite();
        emki emkiVar4 = (emki) emkeVar.instance;
        emkiVar4.b |= 16;
        emkiVar4.g = (int) j;
        emkeVar.copyOnWrite();
        emki emkiVar5 = (emki) emkeVar.instance;
        emkiVar5.t = emkg.a(3);
        emkiVar5.b |= 131072;
        long jA = this.o.a() - j2;
        emkeVar.copyOnWrite();
        emki emkiVar6 = (emki) emkeVar.instance;
        emkiVar6.b |= 2;
        emkiVar6.d = jA / 1000.0f;
        this.n.k(new cqsv(emkeVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final Bitmap a(Uri uri, int i, int i2) {
        long jA = this.o.a();
        try {
            return c(uri, i, i2, -1L);
        } catch (OutOfMemoryError e) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleResizing");
            ((ekrd) ((ekrd) ((ekrd) ekrwVarJ).g(e)).h("com/google/android/apps/messaging/shared/util/image/StaticImageCompressor", "getScaledBitmapForWeb", (char) 381, "StaticImageCompressor.java")).q("Got OutOfMemoryError while scaling image for web use.");
            h(11, uri, -1L, jA);
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final byte[] b(Uri uri, int i, int i2, long j) throws evtj {
        ainv ainvVarB = this.l.b("Bugle.Media.Attachment.Resize.V2.Image.Duration");
        cogw cogwVar = this.o;
        long jA = cogwVar.a();
        byte[] bArrE = e(uri, i, i2, j);
        emke emkeVar = (emke) emki.a.createBuilder();
        int iA = (int) this.p.a(uri);
        emkeVar.copyOnWrite();
        emki emkiVar = (emki) emkeVar.instance;
        emkiVar.b |= 8;
        emkiVar.f = iA;
        emkeVar.copyOnWrite();
        emki emkiVar2 = (emki) emkeVar.instance;
        emkiVar2.t = emkg.a(3);
        emkiVar2.b |= 131072;
        emkeVar.copyOnWrite();
        emki emkiVar3 = (emki) emkeVar.instance;
        emkiVar3.b |= 16;
        emkiVar3.g = (int) j;
        long jA2 = cogwVar.a() - jA;
        emkeVar.copyOnWrite();
        emki emkiVar4 = (emki) emkeVar.instance;
        emkiVar4.b |= 2;
        emkiVar4.d = jA2 / 1000.0f;
        if (bArrE != null) {
            emkeVar.copyOnWrite();
            emki emkiVar5 = (emki) emkeVar.instance;
            emkiVar5.c = emkf.a(2);
            emkiVar5.b |= 1;
            emkeVar.copyOnWrite();
            emki emkiVar6 = (emki) emkeVar.instance;
            emkiVar6.b |= 32;
            emkiVar6.h = bArrE.length;
        } else {
            emkeVar.copyOnWrite();
            emki emkiVar7 = (emki) emkeVar.instance;
            emkiVar7.c = emkf.a(3);
            emkiVar7.b |= 1;
        }
        this.n.k(new cqsv(emkeVar));
        ainvVarB.c();
        ains ainsVar = this.m;
        ainsVar.c(bArrE != null ? "Bugle.Media.Attachment.Resize.V2.Image.Success.Count" : "Bugle.Media.Attachment.Resize.V2.Image.Fail.Count");
        if (j != 0 && bArrE != null) {
            ainsVar.e("Bugle.Media.Attachment.Resize.V2.Used.Space.Percentage", (int) ((bArrE.length * 100) / j));
        }
        return bArrE;
    }
}
