package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class quj extends quh {
    private final Paint j;
    private final Rect k;
    private final Rect l;
    private final qog m;
    private qpv n;
    private qpv o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public quj(qof qofVar, qul qulVar) {
        super(qofVar, qulVar);
        this.j = new qou(3);
        this.k = new Rect();
        this.l = new Rect();
        String str = qulVar.f;
        qnm qnmVar = qofVar.a;
        this.m = qnmVar == null ? null : (qog) qnmVar.c.get(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.quh, defpackage.qsu
    public final void a(Object obj, qxc qxcVar) {
        super.a(obj, qxcVar);
        if (obj == qok.K) {
            if (qxcVar == null) {
                this.n = null;
                return;
            } else {
                this.n = new qqn(qxcVar);
                return;
            }
        }
        if (obj == qok.N) {
            if (qxcVar == null) {
                this.o = null;
            } else {
                this.o = new qqn(qxcVar);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.quh, defpackage.qpa
    public final void c(RectF rectF, Matrix matrix, boolean z) {
        super.c(rectF, matrix, z);
        qog qogVar = this.m;
        if (qogVar != null) {
            float f = qogVar.a;
            float fA = qwz.a();
            rectF.set(0.0f, 0.0f, f * fA, qogVar.b * fA);
            this.a.mapRect(rectF);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0102  */
    @Override // defpackage.quh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(Canvas canvas, Matrix matrix, int i) {
        Bitmap bitmap;
        String str;
        Bitmap bitmapDecodeStream;
        Bitmap bitmapD;
        qpv qpvVar = this.o;
        if (qpvVar == null || (bitmap = (Bitmap) qpvVar.e()) == null) {
            qul qulVar = this.c;
            qof qofVar = this.b;
            qso qsoVar = qofVar.f;
            if (qsoVar != null) {
                Drawable.Callback callback = qofVar.getCallback();
                Context context = (callback != null && (callback instanceof View)) ? ((View) callback).getContext() : null;
                if ((context != null || qsoVar.a != null) && !qsoVar.a.equals(context)) {
                    qofVar.f = null;
                }
            }
            if (qofVar.f == null) {
                qofVar.f = new qso(qofVar.getCallback(), qofVar.g, qofVar.a.c);
            }
            qso qsoVar2 = qofVar.f;
            if (qsoVar2 != null) {
                String str2 = qulVar.f;
                qog qogVar = (qog) qsoVar2.c.get(str2);
                if (qogVar != null) {
                    Bitmap bitmap2 = qogVar.e;
                    if (bitmap2 != null) {
                        bitmap = bitmap2;
                    } else {
                        Context context2 = qsoVar2.a;
                        if (context2 == null) {
                            bitmap = null;
                        } else {
                            String str3 = qogVar.d;
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inScaled = true;
                            options.inDensity = 160;
                            if (!str3.startsWith("data:") || str3.indexOf("base64,") <= 0) {
                                try {
                                    str = qsoVar2.b;
                                } catch (IOException e) {
                                    qws.b("Unable to open asset.", e);
                                }
                                if (TextUtils.isEmpty(str)) {
                                    throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
                                }
                                try {
                                    bitmapDecodeStream = BitmapFactory.decodeStream(context2.getAssets().open(str + str3), null, options);
                                } catch (IllegalArgumentException e2) {
                                    qws.b(a.a(str2, "Unable to decode image `", "`."), e2);
                                }
                                if (bitmapDecodeStream == null) {
                                    qws.a(a.a(str2, "Decoded image `", "` is null."));
                                    bitmap = null;
                                } else {
                                    bitmapD = qwz.d(bitmapDecodeStream, qogVar.a, qogVar.b);
                                    qsoVar2.a(str2, bitmapD);
                                    bitmap = bitmapD;
                                }
                            } else {
                                try {
                                    byte[] bArrDecode = Base64.decode(str3.substring(str3.indexOf(44) + 1), 0);
                                    bitmapD = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                                    qsoVar2.a(str2, bitmapD);
                                    bitmap = bitmapD;
                                } catch (IllegalArgumentException e3) {
                                    qws.b("data URL did not have correct base64 format.", e3);
                                }
                            }
                        }
                    }
                    if (bitmap == null) {
                        qog qogVar2 = this.m;
                        bitmap = qogVar2 != null ? qogVar2.e : null;
                    }
                }
            }
        }
        if (bitmap == null || bitmap.isRecycled() || this.m == null) {
            return;
        }
        Paint paint = this.j;
        float fA = qwz.a();
        paint.setAlpha(i);
        qpv qpvVar2 = this.n;
        if (qpvVar2 != null) {
            paint.setColorFilter((ColorFilter) qpvVar2.e());
        }
        canvas.save();
        canvas.concat(matrix);
        Rect rect = this.k;
        rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
        Rect rect2 = this.l;
        rect2.set(0, 0, (int) (bitmap.getWidth() * fA), (int) (bitmap.getHeight() * fA));
        canvas.drawBitmap(bitmap, rect, rect2, paint);
        canvas.restore();
    }
}
