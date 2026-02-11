package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rpy implements rez {
    public static final rew a = new rew("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new rpq());
    public static final rew b = new rew("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new rpr());
    private static final List c = DesugarCollections.unmodifiableList(Arrays.asList("TP1A", "TD1A.220804.031"));
    private final rpv d;
    private final rii e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rpy(rii riiVar, rpv rpvVar) {
        this.e = riiVar;
        this.d = rpvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01d5 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01e7 A[Catch: all -> 0x01ed, TRY_ENTER, TryCatch #4 {all -> 0x01ed, blocks: (B:16:0x0051, B:19:0x0061, B:31:0x009e, B:32:0x00a8, B:33:0x00a9, B:46:0x00c2, B:47:0x00c5, B:48:0x00c6, B:53:0x00d4, B:76:0x012c, B:77:0x0130, B:79:0x013c, B:81:0x0140, B:82:0x0146, B:84:0x014c, B:92:0x0167, B:96:0x0181, B:99:0x0191, B:101:0x0197, B:102:0x019c, B:103:0x01c8, B:105:0x01ce, B:113:0x01e7, B:114:0x01ec, B:87:0x015b, B:89:0x0161, B:70:0x011c, B:72:0x0122, B:39:0x00b1, B:41:0x00b7), top: B:129:0x0051, inners: #0, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x012c A[Catch: all -> 0x01ed, TryCatch #4 {all -> 0x01ed, blocks: (B:16:0x0051, B:19:0x0061, B:31:0x009e, B:32:0x00a8, B:33:0x00a9, B:46:0x00c2, B:47:0x00c5, B:48:0x00c6, B:53:0x00d4, B:76:0x012c, B:77:0x0130, B:79:0x013c, B:81:0x0140, B:82:0x0146, B:84:0x014c, B:92:0x0167, B:96:0x0181, B:99:0x0191, B:101:0x0197, B:102:0x019c, B:103:0x01c8, B:105:0x01ce, B:113:0x01e7, B:114:0x01ec, B:87:0x015b, B:89:0x0161, B:70:0x011c, B:72:0x0122, B:39:0x00b1, B:41:0x00b7), top: B:129:0x0051, inners: #0, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x013c A[Catch: all -> 0x01ed, TryCatch #4 {all -> 0x01ed, blocks: (B:16:0x0051, B:19:0x0061, B:31:0x009e, B:32:0x00a8, B:33:0x00a9, B:46:0x00c2, B:47:0x00c5, B:48:0x00c6, B:53:0x00d4, B:76:0x012c, B:77:0x0130, B:79:0x013c, B:81:0x0140, B:82:0x0146, B:84:0x014c, B:92:0x0167, B:96:0x0181, B:99:0x0191, B:101:0x0197, B:102:0x019c, B:103:0x01c8, B:105:0x01ce, B:113:0x01e7, B:114:0x01ec, B:87:0x015b, B:89:0x0161, B:70:0x011c, B:72:0x0122, B:39:0x00b1, B:41:0x00b7), top: B:129:0x0051, inners: #0, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x015b A[Catch: all -> 0x01ed, TryCatch #4 {all -> 0x01ed, blocks: (B:16:0x0051, B:19:0x0061, B:31:0x009e, B:32:0x00a8, B:33:0x00a9, B:46:0x00c2, B:47:0x00c5, B:48:0x00c6, B:53:0x00d4, B:76:0x012c, B:77:0x0130, B:79:0x013c, B:81:0x0140, B:82:0x0146, B:84:0x014c, B:92:0x0167, B:96:0x0181, B:99:0x0191, B:101:0x0197, B:102:0x019c, B:103:0x01c8, B:105:0x01ce, B:113:0x01e7, B:114:0x01ec, B:87:0x015b, B:89:0x0161, B:70:0x011c, B:72:0x0122, B:39:0x00b1, B:41:0x00b7), top: B:129:0x0051, inners: #0, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x017d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x017f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0191 A[Catch: all -> 0x01ed, TRY_ENTER, TryCatch #4 {all -> 0x01ed, blocks: (B:16:0x0051, B:19:0x0061, B:31:0x009e, B:32:0x00a8, B:33:0x00a9, B:46:0x00c2, B:47:0x00c5, B:48:0x00c6, B:53:0x00d4, B:76:0x012c, B:77:0x0130, B:79:0x013c, B:81:0x0140, B:82:0x0146, B:84:0x014c, B:92:0x0167, B:96:0x0181, B:99:0x0191, B:101:0x0197, B:102:0x019c, B:103:0x01c8, B:105:0x01ce, B:113:0x01e7, B:114:0x01ec, B:87:0x015b, B:89:0x0161, B:70:0x011c, B:72:0x0122, B:39:0x00b1, B:41:0x00b7), top: B:129:0x0051, inners: #0, #5 }] */
    @Override // defpackage.rez
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rhy a(Object obj, int i, int i2, rex rexVar) throws Exception {
        int i3;
        Bitmap bitmapCreateBitmap;
        int i4;
        MediaExtractor mediaExtractor;
        long jLongValue = ((Long) rexVar.b(a)).longValue();
        if (jLongValue < 0 && jLongValue != -1) {
            throw new IllegalArgumentException(a.u(jLongValue, "Requested frame must be non-negative, or DEFAULT_FRAME, given: "));
        }
        Integer num = (Integer) rexVar.b(b);
        if (num == null) {
            num = 2;
        }
        rok rokVar = (rok) rexVar.b(rok.h);
        if (rokVar == null) {
            rokVar = rok.g;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            rpv rpvVar = this.d;
            rpvVar.b(mediaMetadataRetriever, obj);
            int iIntValue = num.intValue();
            if (Build.DEVICE != null && Build.DEVICE.matches(".+_cheets|cheets_.+")) {
                try {
                } catch (Throwable th) {
                    th = th;
                    mediaExtractor = null;
                }
                if ("video/webm".equals(mediaMetadataRetriever.extractMetadata(12))) {
                    mediaExtractor = new MediaExtractor();
                    try {
                        rpvVar.a(mediaExtractor, obj);
                        int trackCount = mediaExtractor.getTrackCount();
                        for (int i5 = 0; i5 < trackCount; i5++) {
                            if ("video/x-vnd.on2.vp8".equals(mediaExtractor.getTrackFormat(i5).getString("mime"))) {
                                mediaExtractor.release();
                                throw new IllegalStateException("Cannot decode VP8 video on CrOS.");
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            if (Log.isLoggable("VideoDecoder", 3)) {
                                Log.d("VideoDecoder", "Exception trying to extract track info for a webm video on CrOS.", th);
                            }
                            if (mediaExtractor != null) {
                                mediaExtractor.release();
                            }
                            if (Build.VERSION.SDK_INT < 27) {
                                i3 = iIntValue;
                                bitmapCreateBitmap = null;
                            }
                            if (bitmapCreateBitmap == null) {
                            }
                            if (!Build.MODEL.startsWith("Pixel")) {
                            }
                            if (bitmapCreateBitmap == null) {
                            }
                        } catch (Throwable th3) {
                            if (mediaExtractor != null) {
                                mediaExtractor.release();
                            }
                            throw th3;
                        }
                    }
                    mediaExtractor.release();
                }
            }
            if (Build.VERSION.SDK_INT < 27 && i != Integer.MIN_VALUE && i2 != Integer.MIN_VALUE && rokVar != rok.f) {
                try {
                    int i6 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
                    int i7 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
                    int i8 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
                    if (i8 == 90 || i8 == 270) {
                        i7 = i6;
                        i6 = i7;
                    }
                    float fA = rokVar.a(i6, i7, i, i2);
                    int iRound = Math.round(i6 * fA);
                    int iRound2 = Math.round(fA * i7);
                    i3 = iIntValue;
                    try {
                        bitmapCreateBitmap = mediaMetadataRetriever.getScaledFrameAtTime(jLongValue, i3, iRound, iRound2);
                    } catch (Throwable th4) {
                        th = th4;
                        if (Log.isLoggable("VideoDecoder", 3)) {
                            Log.d("VideoDecoder", "Exception trying to decode a scaled frame on oreo+, falling back to a fullsize frame", th);
                        }
                        bitmapCreateBitmap = null;
                        if (bitmapCreateBitmap == null) {
                        }
                        if (!Build.MODEL.startsWith("Pixel")) {
                        }
                        if (bitmapCreateBitmap == null) {
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    i3 = iIntValue;
                }
                if (bitmapCreateBitmap == null) {
                    bitmapCreateBitmap = mediaMetadataRetriever.getFrameAtTime(jLongValue, i3);
                }
                if (!Build.MODEL.startsWith("Pixel") && Build.VERSION.SDK_INT == 33) {
                    Iterator it = c.iterator();
                    while (it.hasNext()) {
                        if (Build.ID.startsWith((String) it.next())) {
                            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(36);
                            String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(35);
                            i4 = Integer.parseInt(strExtractMetadata);
                            int i9 = Integer.parseInt(strExtractMetadata2);
                            if (i4 == 7) {
                                if (Math.abs(Integer.parseInt(mediaMetadataRetriever.extractMetadata(24))) == 180) {
                                }
                            } else if (Math.abs(Integer.parseInt(mediaMetadataRetriever.extractMetadata(24))) == 180) {
                            }
                        }
                    }
                } else if (Build.VERSION.SDK_INT >= 30 && Build.VERSION.SDK_INT < 33) {
                    try {
                        String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(36);
                        String strExtractMetadata22 = mediaMetadataRetriever.extractMetadata(35);
                        i4 = Integer.parseInt(strExtractMetadata3);
                        int i92 = Integer.parseInt(strExtractMetadata22);
                        if ((i4 == 7 || i4 == 6) && i92 == 6) {
                            if (Math.abs(Integer.parseInt(mediaMetadataRetriever.extractMetadata(24))) == 180) {
                                if (Log.isLoggable("VideoDecoder", 3)) {
                                    Log.d("VideoDecoder", "Applying HDR 180 deg thumbnail correction");
                                }
                                Matrix matrix = new Matrix();
                                matrix.postRotate(180.0f, bitmapCreateBitmap.getWidth() / 2.0f, bitmapCreateBitmap.getHeight() / 2.0f);
                                bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix, true);
                            }
                        }
                    } catch (NumberFormatException unused) {
                        if (Log.isLoggable("VideoDecoder", 3)) {
                            Log.d("VideoDecoder", "Exception trying to extract HDR transfer function or rotation");
                        }
                    }
                }
                if (bitmapCreateBitmap == null) {
                    return rnr.f(bitmapCreateBitmap, this.e);
                }
                throw new rpx();
            }
            i3 = iIntValue;
            bitmapCreateBitmap = null;
            if (bitmapCreateBitmap == null) {
            }
            if (!Build.MODEL.startsWith("Pixel")) {
                if (Build.VERSION.SDK_INT >= 30) {
                    String strExtractMetadata32 = mediaMetadataRetriever.extractMetadata(36);
                    String strExtractMetadata222 = mediaMetadataRetriever.extractMetadata(35);
                    i4 = Integer.parseInt(strExtractMetadata32);
                    int i922 = Integer.parseInt(strExtractMetadata222);
                    if (i4 == 7) {
                    }
                }
            }
            if (bitmapCreateBitmap == null) {
            }
        } finally {
            if (Build.VERSION.SDK_INT >= 29) {
                mediaMetadataRetriever.close();
            } else {
                mediaMetadataRetriever.release();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rez
    public final boolean b(Object obj, rex rexVar) {
        return true;
    }
}
