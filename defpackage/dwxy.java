package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.LruCache;
import com.google.android.apps.messaging.R;
import com.google.android.libraries.messaging.lighter.ui.avatar.ContactAvatarView;
import java.lang.ref.WeakReference;
import java.text.Normalizer;
import java.util.Arrays;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dwxy {
    private static WeakReference a = new WeakReference(null);
    private final LruCache b = new LruCache(50);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static synchronized dwxy a() {
        dwxy dwxyVar = (dwxy) a.get();
        if (dwxyVar != null) {
            return dwxyVar;
        }
        dwxy dwxyVar2 = new dwxy();
        a = new WeakReference(dwxyVar2);
        return dwxyVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02ac A[Catch: all -> 0x02fe, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0018, B:8:0x0026, B:11:0x0031, B:12:0x0037, B:14:0x003d, B:16:0x0065, B:18:0x007d, B:19:0x0084, B:21:0x00a4, B:27:0x00b9, B:32:0x014e, B:34:0x0151, B:62:0x02e2, B:65:0x02ee, B:66:0x02f5, B:28:0x00de, B:29:0x011c, B:30:0x013c, B:36:0x01a1, B:37:0x01a6, B:38:0x01a7, B:40:0x01c2, B:42:0x01d0, B:44:0x01e2, B:45:0x01f6, B:46:0x01fc, B:48:0x020c, B:50:0x021c, B:52:0x0233, B:54:0x023b, B:57:0x0248, B:59:0x024e, B:55:0x0244, B:60:0x02ac, B:67:0x02f6, B:68:0x02fd), top: B:72:0x0003 }] */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v19, types: [java.lang.CharSequence, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized Bitmap b(dwpf dwpfVar, int i, dwyb dwybVar) {
        Bitmap bitmap;
        String string;
        Bitmap bitmapB;
        Bitmap bitmap2;
        RectF[] rectFArr;
        dwxt dwxtVar = new dwxt(dwpfVar.d(), i);
        LruCache lruCache = this.b;
        dwxx dwxxVar = (dwxx) lruCache.get(dwxtVar);
        if (dwxxVar != null && dwxxVar.c().equals(dwpfVar.g()) && dwxxVar.a() == dwpfVar.hashCode()) {
            bitmapB = dwxxVar.b();
        } else {
            ejwi ejwiVarG = dwpfVar.g();
            if (ejwiVarG == null) {
                throw new NullPointerException("Null imageUrl");
            }
            int iHashCode = dwpfVar.hashCode();
            int i2 = dwxtVar.a;
            ContactAvatarView contactAvatarView = dwybVar.a;
            int[] iArr = contactAvatarView.b;
            int i3 = contactAvatarView.c;
            Drawable drawable = contactAvatarView.getContext().getDrawable(R.drawable.product_logo_avatar_anonymous_white_color_48);
            if (dwpfVar.f().g()) {
                List listAsList = Arrays.asList((Bitmap) dwpfVar.f().c());
                if (listAsList.size() > 4) {
                    dvhv.f("AvatarUtils", ">4 bitmaps provided. Using first 4 and ignoring the rest.");
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i2, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                int size = listAsList.size();
                float width = bitmapCreateBitmap.getWidth();
                float height = bitmapCreateBitmap.getHeight();
                if (size <= 0) {
                    throw new IllegalArgumentException();
                }
                float f = width / 2.0f;
                float f2 = height / 2.0f;
                if (size == 1) {
                    bitmap2 = bitmapCreateBitmap;
                    rectFArr = new RectF[]{new RectF(0.0f, 0.0f, width, height)};
                } else if (size == 2) {
                    bitmap2 = bitmapCreateBitmap;
                    float f3 = ((float) dwxv.a) * width;
                    rectFArr = new RectF[]{new RectF(0.0f, 0.0f, f3, f3), new RectF(width - f3, height - f3, width, height)};
                } else if (size != 3) {
                    rectFArr = new RectF[]{new RectF(0.0f, 0.0f, f, f2), new RectF(f, 0.0f, width, f2), new RectF(0.0f, f2, f, height), new RectF(f, f2, width, height)};
                    bitmap2 = bitmapCreateBitmap;
                } else {
                    float f4 = width / 4.0f;
                    float f5 = height / 4.0f;
                    bitmap2 = bitmapCreateBitmap;
                    float fSqrt = (height - f5) - ((float) (f5 * Math.sqrt(3.0d)));
                    rectFArr = new RectF[]{new RectF(f4, fSqrt - f5, 3.0f * f4, fSqrt + f5), new RectF(0.0f, f2, f, height), new RectF(f, f2, width, height)};
                }
                for (int i4 = 0; i4 < rectFArr.length; i4++) {
                    RectF rectF = rectFArr[i4];
                    BitmapShader bitmapShader = new BitmapShader((Bitmap) listAsList.get(i4), Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
                    Matrix matrix = new Matrix();
                    matrix.setRectToRect(new RectF(0.0f, 0.0f, r8.getWidth(), r8.getHeight()), rectF, Matrix.ScaleToFit.FILL);
                    bitmapShader.setLocalMatrix(matrix);
                    Paint paint = new Paint();
                    paint.setAntiAlias(true);
                    paint.setShader(bitmapShader);
                    canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, paint);
                }
                bitmap = bitmap2;
            } else {
                float f6 = i2;
                int iHashCode2 = dwpfVar.d().d().hashCode();
                if (dwpfVar.i().g() && !TextUtils.isEmpty(dwpfVar.i().c())) {
                    Object objC = dwpfVar.i().c();
                    iHashCode2 = ((String) objC).length() > 4 ? ((String) objC).substring(((String) objC).length() - 4).hashCode() : ((String) objC).hashCode();
                }
                int iAbs = Math.abs(iHashCode2 % iArr.length);
                if (!dwpfVar.i().g() || dwpfVar.d().b().equals(dwpj.DEVICE_ID)) {
                    int i5 = iArr[iAbs];
                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i2, i2, Bitmap.Config.ARGB_8888);
                    Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                    canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                    Paint paint2 = new Paint();
                    paint2.setAntiAlias(true);
                    paint2.setColor(i5);
                    float f7 = f6 / 2.0f;
                    canvas2.drawCircle(f7, f7, f7, paint2);
                    drawable.setBounds(new Rect(0, 0, i2, i2));
                    drawable.setTint(i3);
                    drawable.draw(canvas2);
                    bitmap = bitmapCreateBitmap2;
                } else {
                    char[] charArray = Normalizer.normalize(dwpfVar.i().c(), Normalizer.Form.NFKC).toCharArray();
                    int length = charArray.length;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= length) {
                            string = null;
                            break;
                        }
                        char c = charArray[i6];
                        if (Character.isLetter(c)) {
                            string = Character.toString(Character.toUpperCase(c));
                            break;
                        }
                        i6++;
                    }
                    if (!TextUtils.isEmpty(string)) {
                        int i7 = iArr[iAbs];
                        Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(i2, i2, Bitmap.Config.ARGB_8888);
                        Canvas canvas3 = new Canvas(bitmapCreateBitmap3);
                        canvas3.drawColor(0, PorterDuff.Mode.CLEAR);
                        Paint paint3 = new Paint();
                        paint3.setAntiAlias(true);
                        paint3.setColor(i7);
                        float f8 = f6 / 2.0f;
                        canvas3.drawCircle(f8, f8, f8, paint3);
                        Paint paint4 = new Paint();
                        paint4.setTextAlign(Paint.Align.CENTER);
                        paint4.setColor(i3);
                        paint4.setTypeface(Typeface.create(Typeface.SANS_SERIF, 0));
                        paint4.setTextSize(f6 * 0.6f);
                        paint4.setAntiAlias(true);
                        paint4.getTextBounds(string, 0, 1, new Rect());
                        canvas3.drawText(string, f8, ((i2 + r8.bottom) - r8.top) / 2.0f, paint4);
                        bitmap = bitmapCreateBitmap3;
                    }
                }
            }
            if (bitmap == null) {
                throw new NullPointerException("Null avatar");
            }
            dwxu dwxuVar = new dwxu(bitmap, ejwiVarG, iHashCode);
            lruCache.put(dwxtVar, dwxuVar);
            bitmapB = dwxuVar.a;
        }
        return bitmapB;
    }
}
