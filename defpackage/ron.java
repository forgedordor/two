package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.os.Build;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ron {
    public static final rew a = new rew("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", rec.c, rew.a);
    public static final rew b = new rew("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", null, rew.a);
    public static final rew c;
    public static final rew d;
    public static final rom e;
    private static final Queue h;
    public final rig f;
    public final List g;
    private final rii i;
    private final DisplayMetrics j;
    private final rox k = rox.a();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        rok rokVar = rok.b;
        c = new rew("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", false, rew.a);
        d = new rew("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", false, rew.a);
        DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        e = new rol();
        DesugarCollections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        char[] cArr = rvk.a;
        h = new ArrayDeque(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ron(List list, DisplayMetrics displayMetrics, rii riiVar, rig rigVar) {
        this.g = list;
        rvi.f(displayMetrics);
        this.j = displayMetrics;
        rvi.f(riiVar);
        this.i = riiVar;
        rvi.f(rigVar);
        this.f = rigVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int b(double d2) {
        if (d2 > 1.0d) {
            d2 = 1.0d / d2;
        }
        return (int) Math.round(d2 * 2.147483647E9d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int c(double d2) {
        return (int) (d2 + 0.5d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        throw r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Bitmap d(rpb rpbVar, BitmapFactory.Options options, rom romVar, rii riiVar) {
        Bitmap bitmapD;
        if (!options.inJustDecodeBounds) {
            romVar.b();
            rpbVar.d();
        }
        int i = options.outWidth;
        int i2 = options.outHeight;
        String str = options.outMimeType;
        rpm.c.lock();
        try {
            try {
                bitmapD = rpbVar.b(options);
            } catch (IllegalArgumentException e2) {
                IOException iOException = new IOException("Exception decoding bitmap, outWidth: " + i + ", outHeight: " + i2 + ", outMimeType: " + str + ", inBitmap: " + g(options), e2);
                if (Log.isLoggable("Downsampler", 3)) {
                    Log.d("Downsampler", "Failed to decode with inBitmap, trying again without Bitmap re-use", iOException);
                }
                if (options.inBitmap == null) {
                    throw iOException;
                }
                try {
                    riiVar.d(options.inBitmap);
                    options.inBitmap = null;
                    bitmapD = d(rpbVar, options, romVar, riiVar);
                } catch (IOException unused) {
                    throw iOException;
                }
            }
            return bitmapD;
        } finally {
            rpm.c.unlock();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static synchronized BitmapFactory.Options e() {
        BitmapFactory.Options options;
        Queue queue = h;
        synchronized (queue) {
            options = (BitmapFactory.Options) queue.poll();
        }
        if (options != null) {
            return options;
        }
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        i(options2);
        return options2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String f(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        String str = " (" + bitmap.getAllocationByteCount() + ")";
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + String.valueOf(bitmap.getConfig()) + str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String g(BitmapFactory.Options options) {
        return f(options.inBitmap);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void h(BitmapFactory.Options options) {
        i(options);
        Queue queue = h;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void i(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        options.inPreferredColorSpace = null;
        options.outColorSpace = null;
        options.outConfig = null;
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean j(int i) {
        return i == 90 || i == 270;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean k(BitmapFactory.Options options) {
        return options.inTargetDensity > 0 && options.inDensity > 0 && options.inTargetDensity != options.inDensity;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int[] l(rpb rpbVar, BitmapFactory.Options options, rom romVar, rii riiVar) {
        options.inJustDecodeBounds = true;
        d(rpbVar, options, romVar, riiVar);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:118:0x034e A[Catch: all -> 0x04ff, TryCatch #4 {all -> 0x04ff, blocks: (B:95:0x02ee, B:97:0x02fa, B:113:0x0342, B:128:0x03d5, B:131:0x03e0, B:133:0x03e6, B:134:0x03e8, B:136:0x03f0, B:138:0x03f6, B:140:0x03fc, B:142:0x0402, B:144:0x040c, B:146:0x0415, B:145:0x0411, B:147:0x041d, B:148:0x0428, B:150:0x043a, B:118:0x034e, B:120:0x0354, B:121:0x035c, B:123:0x0384, B:98:0x0304, B:101:0x030a, B:103:0x0314, B:109:0x0332, B:111:0x033a, B:108:0x0330, B:112:0x033e, B:105:0x0318, B:107:0x031f), top: B:181:0x02ee, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0354 A[Catch: all -> 0x04ff, TryCatch #4 {all -> 0x04ff, blocks: (B:95:0x02ee, B:97:0x02fa, B:113:0x0342, B:128:0x03d5, B:131:0x03e0, B:133:0x03e6, B:134:0x03e8, B:136:0x03f0, B:138:0x03f6, B:140:0x03fc, B:142:0x0402, B:144:0x040c, B:146:0x0415, B:145:0x0411, B:147:0x041d, B:148:0x0428, B:150:0x043a, B:118:0x034e, B:120:0x0354, B:121:0x035c, B:123:0x0384, B:98:0x0304, B:101:0x030a, B:103:0x0314, B:109:0x0332, B:111:0x033a, B:108:0x0330, B:112:0x033e, B:105:0x0318, B:107:0x031f), top: B:181:0x02ee, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0384 A[Catch: all -> 0x04ff, TryCatch #4 {all -> 0x04ff, blocks: (B:95:0x02ee, B:97:0x02fa, B:113:0x0342, B:128:0x03d5, B:131:0x03e0, B:133:0x03e6, B:134:0x03e8, B:136:0x03f0, B:138:0x03f6, B:140:0x03fc, B:142:0x0402, B:144:0x040c, B:146:0x0415, B:145:0x0411, B:147:0x041d, B:148:0x0428, B:150:0x043a, B:118:0x034e, B:120:0x0354, B:121:0x035c, B:123:0x0384, B:98:0x0304, B:101:0x030a, B:103:0x0314, B:109:0x0332, B:111:0x033a, B:108:0x0330, B:112:0x033e, B:105:0x0318, B:107:0x031f), top: B:181:0x02ee, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03e0 A[Catch: all -> 0x04ff, TryCatch #4 {all -> 0x04ff, blocks: (B:95:0x02ee, B:97:0x02fa, B:113:0x0342, B:128:0x03d5, B:131:0x03e0, B:133:0x03e6, B:134:0x03e8, B:136:0x03f0, B:138:0x03f6, B:140:0x03fc, B:142:0x0402, B:144:0x040c, B:146:0x0415, B:145:0x0411, B:147:0x041d, B:148:0x0428, B:150:0x043a, B:118:0x034e, B:120:0x0354, B:121:0x035c, B:123:0x0384, B:98:0x0304, B:101:0x030a, B:103:0x0314, B:109:0x0332, B:111:0x033a, B:108:0x0330, B:112:0x033e, B:105:0x0318, B:107:0x031f), top: B:181:0x02ee, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03f0 A[Catch: all -> 0x04ff, TryCatch #4 {all -> 0x04ff, blocks: (B:95:0x02ee, B:97:0x02fa, B:113:0x0342, B:128:0x03d5, B:131:0x03e0, B:133:0x03e6, B:134:0x03e8, B:136:0x03f0, B:138:0x03f6, B:140:0x03fc, B:142:0x0402, B:144:0x040c, B:146:0x0415, B:145:0x0411, B:147:0x041d, B:148:0x0428, B:150:0x043a, B:118:0x034e, B:120:0x0354, B:121:0x035c, B:123:0x0384, B:98:0x0304, B:101:0x030a, B:103:0x0314, B:109:0x0332, B:111:0x033a, B:108:0x0330, B:112:0x033e, B:105:0x0318, B:107:0x031f), top: B:181:0x02ee, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x043a A[Catch: all -> 0x04ff, TRY_LEAVE, TryCatch #4 {all -> 0x04ff, blocks: (B:95:0x02ee, B:97:0x02fa, B:113:0x0342, B:128:0x03d5, B:131:0x03e0, B:133:0x03e6, B:134:0x03e8, B:136:0x03f0, B:138:0x03f6, B:140:0x03fc, B:142:0x0402, B:144:0x040c, B:146:0x0415, B:145:0x0411, B:147:0x041d, B:148:0x0428, B:150:0x043a, B:118:0x034e, B:120:0x0354, B:121:0x035c, B:123:0x0384, B:98:0x0304, B:101:0x030a, B:103:0x0314, B:109:0x0332, B:111:0x033a, B:108:0x0330, B:112:0x033e, B:105:0x0318, B:107:0x031f), top: B:181:0x02ee, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x04cd A[Catch: all -> 0x04eb, TryCatch #3 {all -> 0x04eb, blocks: (B:152:0x0459, B:155:0x04cd, B:157:0x04e2, B:162:0x04f0), top: B:179:0x0459 }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00bb A[Catch: all -> 0x0505, TryCatch #2 {all -> 0x0505, blocks: (B:8:0x006c, B:15:0x0097, B:16:0x009d, B:22:0x00b1, B:24:0x00bb, B:29:0x00c6, B:34:0x00d1), top: B:177:0x006c }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c6 A[Catch: all -> 0x0505, TryCatch #2 {all -> 0x0505, blocks: (B:8:0x006c, B:15:0x0097, B:16:0x009d, B:22:0x00b1, B:24:0x00bb, B:29:0x00c6, B:34:0x00d1), top: B:177:0x006c }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02bb A[Catch: all -> 0x0501, TryCatch #0 {all -> 0x0501, blocks: (B:40:0x00f1, B:47:0x0107, B:49:0x0111, B:51:0x0138, B:53:0x0141, B:55:0x014b, B:57:0x0152, B:58:0x0153, B:60:0x0159, B:62:0x0173, B:79:0x01bb, B:81:0x01e7, B:84:0x01f3, B:86:0x01f9, B:83:0x01ec, B:63:0x0176, B:65:0x017a, B:68:0x017f, B:70:0x0185, B:71:0x0192, B:73:0x0196, B:76:0x019b, B:77:0x01a0, B:78:0x01ab, B:52:0x013d, B:89:0x0277, B:90:0x02ba, B:91:0x02bb, B:93:0x02c6), top: B:174:0x00e9 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02c6 A[Catch: all -> 0x0501, TRY_LEAVE, TryCatch #0 {all -> 0x0501, blocks: (B:40:0x00f1, B:47:0x0107, B:49:0x0111, B:51:0x0138, B:53:0x0141, B:55:0x014b, B:57:0x0152, B:58:0x0153, B:60:0x0159, B:62:0x0173, B:79:0x01bb, B:81:0x01e7, B:84:0x01f3, B:86:0x01f9, B:83:0x01ec, B:63:0x0176, B:65:0x017a, B:68:0x017f, B:70:0x0185, B:71:0x0192, B:73:0x0196, B:76:0x019b, B:77:0x01a0, B:78:0x01ab, B:52:0x013d, B:89:0x0277, B:90:0x02ba, B:91:0x02bb, B:93:0x02c6), top: B:174:0x00e9 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02fa A[Catch: all -> 0x04ff, TryCatch #4 {all -> 0x04ff, blocks: (B:95:0x02ee, B:97:0x02fa, B:113:0x0342, B:128:0x03d5, B:131:0x03e0, B:133:0x03e6, B:134:0x03e8, B:136:0x03f0, B:138:0x03f6, B:140:0x03fc, B:142:0x0402, B:144:0x040c, B:146:0x0415, B:145:0x0411, B:147:0x041d, B:148:0x0428, B:150:0x043a, B:118:0x034e, B:120:0x0354, B:121:0x035c, B:123:0x0384, B:98:0x0304, B:101:0x030a, B:103:0x0314, B:109:0x0332, B:111:0x033a, B:108:0x0330, B:112:0x033e, B:105:0x0318, B:107:0x031f), top: B:181:0x02ee, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0304 A[Catch: all -> 0x04ff, TRY_LEAVE, TryCatch #4 {all -> 0x04ff, blocks: (B:95:0x02ee, B:97:0x02fa, B:113:0x0342, B:128:0x03d5, B:131:0x03e0, B:133:0x03e6, B:134:0x03e8, B:136:0x03f0, B:138:0x03f6, B:140:0x03fc, B:142:0x0402, B:144:0x040c, B:146:0x0415, B:145:0x0411, B:147:0x041d, B:148:0x0428, B:150:0x043a, B:118:0x034e, B:120:0x0354, B:121:0x035c, B:123:0x0384, B:98:0x0304, B:101:0x030a, B:103:0x0314, B:109:0x0332, B:111:0x033a, B:108:0x0330, B:112:0x033e, B:105:0x0318, B:107:0x031f), top: B:181:0x02ee, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rhy a(rpb rpbVar, int i, int i2, rex rexVar, rom romVar) throws Throwable {
        ron ronVar;
        BitmapFactory.Options options;
        String str;
        boolean z;
        int iA;
        int i3;
        int i4;
        int i5;
        boolean zH;
        int iRound;
        boolean z2;
        String str2;
        int i6;
        String str3;
        int i7;
        String str4;
        rii riiVar;
        Bitmap bitmap;
        rii riiVar2;
        Bitmap bitmapI;
        String str5;
        int i8;
        int iFloor;
        int iFloor2;
        int i9 = i;
        byte[] bArr = (byte[]) this.f.a(65536, byte[].class);
        BitmapFactory.Options optionsE = e();
        optionsE.inTempStorage = bArr;
        rec recVar = (rec) rexVar.b(a);
        rey reyVar = (rey) rexVar.b(b);
        rok rokVar = (rok) rexVar.b(rok.h);
        boolean zBooleanValue = ((Boolean) rexVar.b(c)).booleanValue();
        rew rewVar = d;
        boolean z3 = rexVar.b(rewVar) != null && ((Boolean) rexVar.b(rewVar)).booleanValue();
        try {
            int i10 = rvd.a;
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            rii riiVar3 = this.i;
            int[] iArrL = l(rpbVar, optionsE, romVar, riiVar3);
            int i11 = iArrL[0];
            boolean z4 = z3;
            int i12 = iArrL[1];
            String str6 = optionsE.outMimeType;
            int i13 = -1;
            try {
                if (i11 == -1) {
                    i13 = i12;
                } else if (i12 != -1) {
                    i13 = i12;
                    str = "Calculated target [";
                    z = z4;
                    iA = rpbVar.a();
                    Paint paint = rpm.a;
                    switch (iA) {
                        case 3:
                        case 4:
                            i3 = 180;
                            i4 = i3;
                            i5 = iA;
                            break;
                        case 5:
                        case 6:
                            i3 = 90;
                            i4 = i3;
                            i5 = iA;
                            break;
                        case 7:
                        case 8:
                            i3 = 270;
                            i4 = i3;
                            i5 = iA;
                            break;
                        default:
                            i5 = iA;
                            i4 = 0;
                            break;
                    }
                    zH = rpm.h(i5);
                    if (i9 == Integer.MIN_VALUE) {
                        i9 = j(i4) ? i13 : i11;
                    }
                    iRound = i2 != Integer.MIN_VALUE ? j(i4) ? i11 : i13 : i2;
                    ImageHeaderParser.ImageType imageTypeC = rpbVar.c();
                    z2 = z;
                    if (i11 > 0 || i13 <= 0) {
                        str2 = ", density: ";
                        i6 = i11;
                        str3 = ", target density: ";
                        i7 = i13;
                        if (Log.isLoggable("Downsampler", 3)) {
                            Log.d("Downsampler", "Unable to determine dimensions for: " + String.valueOf(imageTypeC) + " with target [" + i9 + "x" + iRound + "]");
                        }
                        ronVar = this;
                    } else {
                        boolean zJ = j(i4);
                        if (true != zJ) {
                            str5 = ", target density: ";
                            i8 = i13;
                        } else {
                            str5 = ", target density: ";
                            i8 = i11;
                        }
                        int i14 = true != zJ ? i11 : i13;
                        float fA = rokVar.a(i14, i8, i9, iRound);
                        if (fA <= 0.0f) {
                            throw new IllegalArgumentException("Cannot scale with factor: " + fA + " from: " + String.valueOf(rokVar) + ", source: [" + i11 + "x" + i13 + "], target: [" + i9 + "x" + iRound + "]");
                        }
                        int iB = rokVar.b(i14, i8, i9, iRound);
                        int i15 = i13;
                        float f = i14;
                        int i16 = i14;
                        int i17 = i11;
                        float f2 = i8;
                        int iC = i16 / c(fA * f);
                        int iC2 = i8 / c(fA * f2);
                        int iMax = Math.max(1, Integer.highestOneBit(iB == 1 ? Math.max(iC, iC2) : Math.min(iC, iC2)));
                        if (iB == 1 && iMax < 1.0f / fA) {
                            iMax += iMax;
                        }
                        optionsE.inSampleSize = iMax;
                        if (imageTypeC == ImageHeaderParser.ImageType.JPEG) {
                            float fMin = Math.min(iMax, 8);
                            iFloor = (int) Math.ceil(f / fMin);
                            iFloor2 = (int) Math.ceil(f2 / fMin);
                            int i18 = iMax / 8;
                            if (i18 > 0) {
                                iFloor /= i18;
                                iFloor2 /= i18;
                            }
                        } else if (imageTypeC == ImageHeaderParser.ImageType.PNG || imageTypeC == ImageHeaderParser.ImageType.PNG_A) {
                            float f3 = iMax;
                            iFloor = (int) Math.floor(f / f3);
                            iFloor2 = (int) Math.floor(f2 / f3);
                        } else if (imageTypeC.isWebp()) {
                            float f4 = iMax;
                            iFloor = Math.round(f / f4);
                            iFloor2 = Math.round(f2 / f4);
                        } else if (i16 % iMax == 0 && i8 % iMax == 0) {
                            iFloor = i16 / iMax;
                            iFloor2 = i8 / iMax;
                        } else {
                            int[] iArrL2 = l(rpbVar, optionsE, romVar, riiVar3);
                            iFloor = iArrL2[0];
                            iFloor2 = iArrL2[1];
                        }
                        double dA = rokVar.a(iFloor, iFloor2, i9, iRound);
                        optionsE.inTargetDensity = c(c(b(dA) * dA) * (dA / (r11 / r8)));
                        optionsE.inDensity = b(dA);
                        if (k(optionsE)) {
                            optionsE.inScaled = true;
                        } else {
                            optionsE.inTargetDensity = 0;
                            optionsE.inDensity = 0;
                        }
                        if (Log.isLoggable("Downsampler", 2)) {
                            int i19 = optionsE.inTargetDensity;
                            int i20 = optionsE.inDensity;
                            StringBuilder sb = new StringBuilder("Calculate scaling, source: [");
                            sb.append(i17);
                            sb.append("x");
                            i17 = i17;
                            i7 = i15;
                            sb.append(i7);
                            sb.append("], degreesToRotate: ");
                            sb.append(i4);
                            sb.append(", target: [");
                            sb.append(i9);
                            sb.append("x");
                            sb.append(iRound);
                            sb.append("], power of two scaled: [");
                            sb.append(iFloor);
                            sb.append("x");
                            sb.append(iFloor2);
                            sb.append("], exact scale factor: ");
                            sb.append(fA);
                            sb.append(", power of 2 sample size: ");
                            sb.append(iMax);
                            sb.append(", adjusted scale factor: ");
                            sb.append(dA);
                            str3 = str5;
                            sb.append(str3);
                            sb.append(i19);
                            str2 = ", density: ";
                            sb.append(str2);
                            sb.append(i20);
                            Log.v("Downsampler", sb.toString());
                        } else {
                            str2 = ", density: ";
                            str3 = str5;
                            i7 = i15;
                        }
                        ronVar = this;
                        i6 = i17;
                    }
                    try {
                        if (!ronVar.k.b(i9, iRound, z2, zH)) {
                            optionsE.inPreferredConfig = Bitmap.Config.HARDWARE;
                            optionsE.inMutable = false;
                        } else if (recVar != rec.PREFER_ARGB_8888) {
                            try {
                            } catch (IOException e2) {
                                if (Log.isLoggable("Downsampler", 3)) {
                                    Log.d("Downsampler", "Cannot determine whether the image has alpha or not from header, format ".concat(String.valueOf(String.valueOf(recVar))), e2);
                                }
                            }
                            Bitmap.Config config = rpbVar.c().hasAlpha() ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
                            optionsE.inPreferredConfig = config;
                            if (optionsE.inPreferredConfig == Bitmap.Config.RGB_565) {
                                optionsE.inDither = true;
                            }
                        } else {
                            optionsE.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        }
                        int i21 = optionsE.inSampleSize;
                        if (i6 >= 0 || i7 < 0 || !zBooleanValue) {
                            float f5 = k(optionsE) ? optionsE.inTargetDensity / optionsE.inDensity : 1.0f;
                            int i22 = optionsE.inSampleSize;
                            float f6 = i22;
                            int iCeil = (int) Math.ceil(i6 / f6);
                            int iCeil2 = (int) Math.ceil(i7 / f6);
                            int iRound2 = Math.round(iCeil * f5);
                            iRound = Math.round(iCeil2 * f5);
                            if (Log.isLoggable("Downsampler", 2)) {
                                str4 = str3;
                            } else {
                                str4 = str3;
                                Log.v("Downsampler", str + iRound2 + "x" + iRound + "] for source [" + i6 + "x" + i7 + "], sampleSize: " + i22 + ", targetDensity: " + optionsE.inTargetDensity + str2 + optionsE.inDensity + ", density multiplier: " + f5);
                            }
                            i9 = iRound2;
                        } else {
                            str4 = str3;
                        }
                        if (i9 > 0 && iRound > 0) {
                            rii riiVar4 = ronVar.i;
                            if (optionsE.inPreferredConfig != Bitmap.Config.HARDWARE) {
                                Bitmap.Config config2 = optionsE.outConfig;
                                if (config2 == null) {
                                    config2 = optionsE.inPreferredConfig;
                                }
                                optionsE.inBitmap = riiVar4.b(i9, iRound, config2);
                            }
                        }
                        if (reyVar != null) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                optionsE.inPreferredColorSpace = ColorSpace.get((reyVar == rey.DISPLAY_P3 && optionsE.outColorSpace != null && optionsE.outColorSpace.isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
                            } else {
                                optionsE.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
                            }
                        }
                        rii riiVar5 = ronVar.i;
                        Bitmap bitmapD = d(rpbVar, optionsE, romVar, riiVar5);
                        romVar.a(riiVar5, bitmapD);
                        if (Log.isLoggable("Downsampler", 2)) {
                            riiVar = riiVar5;
                            bitmap = bitmapD;
                            options = optionsE;
                        } else {
                            bitmap = bitmapD;
                            options = optionsE;
                            try {
                                riiVar = riiVar5;
                                Log.v("Downsampler", "Decoded " + f(bitmapD) + " from [" + i6 + "x" + i7 + "] " + str6 + " with inBitmap " + g(optionsE) + " for [" + i + "x" + i2 + "], sample size: " + optionsE.inSampleSize + str2 + optionsE.inDensity + str4 + optionsE.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + rvd.a(jElapsedRealtimeNanos));
                            } catch (Throwable th) {
                                th = th;
                            }
                        }
                        if (bitmap == null) {
                            Bitmap bitmap2 = bitmap;
                            bitmap2.setDensity(ronVar.j.densityDpi);
                            bitmapI = rpm.i(bitmap2, i5);
                            if (bitmap2.equals(bitmapI)) {
                                riiVar2 = riiVar;
                            } else {
                                riiVar2 = riiVar;
                                riiVar2.d(bitmap2);
                            }
                        } else {
                            riiVar2 = riiVar;
                            bitmapI = null;
                        }
                        rnr rnrVarF = rnr.f(bitmapI, riiVar2);
                        h(options);
                        ronVar.f.c(bArr);
                        return rnrVarF;
                    } catch (Throwable th2) {
                        th = th2;
                        options = optionsE;
                        h(options);
                        ronVar.f.c(bArr);
                        throw th;
                    }
                }
                if (i11 > 0) {
                    str2 = ", density: ";
                    i6 = i11;
                    str3 = ", target density: ";
                    i7 = i13;
                    if (Log.isLoggable("Downsampler", 3)) {
                    }
                    ronVar = this;
                    if (!ronVar.k.b(i9, iRound, z2, zH)) {
                    }
                    int i212 = optionsE.inSampleSize;
                    if (i6 >= 0) {
                        float f52 = k(optionsE) ? optionsE.inTargetDensity / optionsE.inDensity : 1.0f;
                        int i222 = optionsE.inSampleSize;
                        float f62 = i222;
                        int iCeil3 = (int) Math.ceil(i6 / f62);
                        int iCeil22 = (int) Math.ceil(i7 / f62);
                        int iRound22 = Math.round(iCeil3 * f52);
                        iRound = Math.round(iCeil22 * f52);
                        if (Log.isLoggable("Downsampler", 2)) {
                        }
                        i9 = iRound22;
                        if (i9 > 0) {
                            rii riiVar42 = ronVar.i;
                            if (optionsE.inPreferredConfig != Bitmap.Config.HARDWARE) {
                            }
                        }
                        if (reyVar != null) {
                        }
                        rii riiVar52 = ronVar.i;
                        Bitmap bitmapD2 = d(rpbVar, optionsE, romVar, riiVar52);
                        romVar.a(riiVar52, bitmapD2);
                        if (Log.isLoggable("Downsampler", 2)) {
                        }
                        if (bitmap == null) {
                        }
                        rnr rnrVarF2 = rnr.f(bitmapI, riiVar2);
                        h(options);
                        ronVar.f.c(bArr);
                        return rnrVarF2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                ronVar = this;
            }
            str = "Calculated target [";
            z = false;
            iA = rpbVar.a();
            Paint paint2 = rpm.a;
            switch (iA) {
            }
            zH = rpm.h(i5);
            if (i9 == Integer.MIN_VALUE) {
            }
            if (i2 != Integer.MIN_VALUE) {
            }
            ImageHeaderParser.ImageType imageTypeC2 = rpbVar.c();
            z2 = z;
        } catch (Throwable th4) {
            th = th4;
            ronVar = this;
        }
        h(options);
        ronVar.f.c(bArr);
        throw th;
    }
}
