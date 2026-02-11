package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.util.Log;
import androidx.camera.core.ImageProcessingUtil;
import java.nio.ByteBuffer;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class bfi implements bth {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0160 A[Catch: all -> 0x0173, UnsupportedOperationException -> 0x0175, TryCatch #8 {UnsupportedOperationException -> 0x0175, all -> 0x0173, blocks: (B:45:0x015b, B:47:0x0160, B:48:0x016a, B:49:0x0172, B:33:0x00fd, B:35:0x0103, B:36:0x0109, B:38:0x0111, B:39:0x0138, B:41:0x013e, B:42:0x0144, B:43:0x0152), top: B:90:0x005c }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x016a A[Catch: all -> 0x0173, UnsupportedOperationException -> 0x0175, TryCatch #8 {UnsupportedOperationException -> 0x0175, all -> 0x0173, blocks: (B:45:0x015b, B:47:0x0160, B:48:0x016a, B:49:0x0172, B:33:0x00fd, B:35:0x0103, B:36:0x0109, B:38:0x0111, B:39:0x0138, B:41:0x013e, B:42:0x0144, B:43:0x0152), top: B:90:0x005c }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Bitmap b(bti btiVar) throws Throwable {
        bco bcoVar;
        bco bcoVar2;
        Bitmap bitmapCreateBitmap;
        bco bcoVar3;
        bcr bcrVar;
        try {
            try {
                int i = ((bsg) btiVar).c;
                if (i != 35) {
                    bcoVar2 = null;
                    try {
                        if (i != 256 && i != 4101) {
                            throw new IllegalArgumentException("Invalid postview image format : " + i);
                        }
                        bbm bbmVar = (bbm) ((bsg) btiVar).a;
                        Bitmap bitmapA = bsc.a(bbmVar);
                        bbmVar.close();
                        int i2 = ((bsg) btiVar).f;
                        Matrix matrix = new Matrix();
                        matrix.postRotate(i2);
                        bitmapCreateBitmap = Bitmap.createBitmap(bitmapA, 0, 0, bitmapA.getWidth(), bitmapA.getHeight(), matrix, true);
                        if (bcoVar2 != null) {
                        }
                        return bitmapCreateBitmap;
                    } catch (UnsupportedOperationException e) {
                        e = e;
                        throw new bbg(a.a(((bsg) btiVar).c != 35 ? "YUV" : "JPEG", "Can't convert ", " to bitmap"), e);
                    }
                }
                final bbm bbmVar2 = (bbm) ((bsg) btiVar).a;
                int i3 = ((bsg) btiVar).f;
                boolean z = i3 % 180 != 0;
                bco bcoVar4 = new bco(bbo.a(z ? bbmVar2.b() : bbmVar2.c(), z ? bbmVar2.c() : bbmVar2.b(), 1, 2));
                try {
                    ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bbmVar2.c() * bbmVar2.b() * 4);
                    int i4 = ImageProcessingUtil.a;
                    try {
                        if (bbmVar2.a() == 35 && bbmVar2.f().length == 3) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (i3 == 0 || i3 == 90 || i3 == 180 || i3 == 270) {
                                bcoVar3 = bcoVar4;
                                if (ImageProcessingUtil.nativeConvertAndroid420ToABGR(bbmVar2.f()[0].c(), bbmVar2.f()[0].b(), bbmVar2.f()[1].c(), bbmVar2.f()[1].b(), bbmVar2.f()[2].c(), bbmVar2.f()[2].b(), bbmVar2.f()[0].a(), bbmVar2.f()[1].a(), bcoVar4.e(), byteBufferAllocateDirect, bbmVar2.c(), bbmVar2.b(), 0, 0, 0, i3) != 0) {
                                    bbs.c("ImageProcessingUtil", "YUV to RGB conversion failure");
                                } else {
                                    if (Log.isLoggable("MH", 3)) {
                                        bbs.a("ImageProcessingUtil", String.format(Locale.US, "Image processing performance profiling, duration: [%d], image count: %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(ImageProcessingUtil.a)));
                                        ImageProcessingUtil.a++;
                                    }
                                    bbm bbmVarF = bcoVar3.f();
                                    if (bbmVarF != null) {
                                        bcrVar = new bcr(bbmVarF);
                                        bcrVar.g(new baa() { // from class: bbi
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.baa
                                            public final void k(bbm bbmVar3) {
                                                int i5 = ImageProcessingUtil.a;
                                                bbmVar2.close();
                                            }
                                        });
                                        bbmVar2.close();
                                        if (bcrVar != null) {
                                            throw new bbg("Can't covert YUV to RGB", null);
                                        }
                                        bitmapCreateBitmap = bsc.a(bcrVar);
                                        bcrVar.close();
                                        bcoVar2 = bcoVar3;
                                        if (bcoVar2 != null) {
                                            bcoVar2.i();
                                        }
                                        return bitmapCreateBitmap;
                                    }
                                    bbs.c("ImageProcessingUtil", "YUV to RGB acquireLatestImage failure");
                                }
                            } else {
                                bbs.c("ImageProcessingUtil", "Unsupported rotation degrees for rotate RGB");
                                bcoVar3 = bcoVar4;
                            }
                        } else {
                            bcoVar3 = bcoVar4;
                            bbs.c("ImageProcessingUtil", "Unsupported format for YUV to RGB");
                        }
                        bcrVar = null;
                        bbmVar2.close();
                        if (bcrVar != null) {
                        }
                    } catch (UnsupportedOperationException e2) {
                        e = e2;
                        throw new bbg(a.a(((bsg) btiVar).c != 35 ? "YUV" : "JPEG", "Can't convert ", " to bitmap"), e);
                    } catch (Throwable th) {
                        th = th;
                        bcoVar = bcoVar4;
                        if (bcoVar != null) {
                            bcoVar.i();
                        }
                        throw th;
                    }
                } catch (UnsupportedOperationException e3) {
                    e = e3;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (UnsupportedOperationException e4) {
            e = e4;
        } catch (Throwable th4) {
            th = th4;
            bcoVar = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bth
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        throw null;
    }
}
