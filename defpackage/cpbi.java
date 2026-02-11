package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import com.google.android.apps.messaging.R;
import j$.util.Objects;
import j$.util.OptionalInt;
import java.io.InputStream;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cpbi extends cpcg implements cpbm {
    private static final eksp a = eksp.c("BugleImage");

    /* compiled from: PG */
    public interface a {
        arvh ay();

        cphu cB();

        crpr cQ();

        cpbn cz();

        cpeo iv();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01c0  */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Bitmap b(Uri uri, int i, int i2) throws Throwable {
        String str;
        Bitmap bitmapD;
        int dimensionPixelSize;
        cpbn cpbnVar;
        ?? r1;
        int dimensionPixelSize2;
        Uri uriN;
        Integer num;
        String str2;
        Bitmap bitmapF;
        Bitmap bitmap;
        InputStream inputStream;
        cpbn cpbnVarCz = ((a) cqtf.a(a.class)).cz();
        String strT = cpbr.t(uri);
        String strU = cpbr.u(uri);
        Integer numR = cpbr.r(uri);
        OptionalInt optionalIntQ = cpbr.q(uri);
        if (uri != null && Boolean.parseBoolean(uri.getQueryParameter("v")) && ((strT.equals("z") || strT.equals("u")) && ((Boolean) cssx.a.e()).booleanValue())) {
            strT = "d";
        }
        String strT2 = strT;
        boolean zEquals = "r".equals(strT2);
        Uri uriO = cpbr.o(uri);
        if (uriO != null) {
            if (!cpbr.z(getContext(), uriO)) {
                eksl ekslVar = (eksl) a.i();
                ekslVar.X(bxhf.i, cqcv.b(uriO.toString()));
                ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/ui/avatar/AvatarContentProvider$AvatarContentProviderInner", "getAvatarBitmap", 221, "AvatarContentProvider.java")).q("Rejecting unsafe uri");
            } else if (zEquals) {
                if (((eoth) ((arus) ((a) cqtf.a(a.class)).ay()).a.b()).a("bugle.enable_content_resolver_to_load_avatar")) {
                    try {
                        Context context = getContext();
                        context.getClass();
                        InputStream inputStreamB = ebsv.b(context, uriO, ebsu.c);
                        try {
                            if (inputStreamB == null) {
                                try {
                                    inputStream = inputStreamB;
                                    ((eksl) ((eksl) a.j()).h("com/google/android/apps/messaging/shared/ui/avatar/AvatarContentProvider$AvatarContentProviderInner", "loadLocalBitmap", 409, "AvatarContentProvider.java")).t("Failed to open InputStream via ContentResolver for %s", uriO);
                                } catch (Throwable th) {
                                    th = th;
                                    inputStream = inputStreamB;
                                    Throwable th2 = th;
                                    if (inputStream == null) {
                                        throw th2;
                                    }
                                    try {
                                        inputStream.close();
                                        throw th2;
                                    } catch (Throwable th3) {
                                        th2.addSuppressed(th3);
                                        throw th2;
                                    }
                                }
                            } else {
                                inputStream = inputStreamB;
                                bitmap = BitmapFactory.decodeStream(inputStream);
                                if (bitmap == null) {
                                    ((eksl) ((eksl) a.j()).h("com/google/android/apps/messaging/shared/ui/avatar/AvatarContentProvider$AvatarContentProviderInner", "loadLocalBitmap", 416, "AvatarContentProvider.java")).t("BitmapFactory.decodeStream returned NULL for %s", uriO);
                                    inputStream.close();
                                } else {
                                    inputStream.close();
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Exception e) {
                        ((eksl) ((eksl) ((eksl) a.j()).g(e)).h("com/google/android/apps/messaging/shared/ui/avatar/AvatarContentProvider$AvatarContentProviderInner", "loadLocalBitmap", 421, "AvatarContentProvider.java")).t("Failed to load local avatar resource: %s", uriO);
                    }
                } else {
                    try {
                        bitmap = MediaStore.Images.Media.getBitmap(getContext().getContentResolver(), uriO);
                    } catch (Exception e2) {
                        str = "AvatarContentProvider.java";
                        ((eksl) ((eksl) ((eksl) a.j()).g(e2)).h("com/google/android/apps/messaging/shared/ui/avatar/AvatarContentProvider$AvatarContentProviderInner", "getAvatarBitmap", (char) 234, str)).q("failed to load local avatar resource, switching to fallback rendering");
                    }
                }
                bitmapD = bitmap;
                str = "AvatarContentProvider.java";
            }
            str = "AvatarContentProvider.java";
            bitmapD = null;
        } else {
            str = "AvatarContentProvider.java";
            bitmapD = null;
        }
        boolean z = cqmz.v(uri) || strT2.equals("h");
        if (z) {
            cphu cphuVarCB = ((a) cqtf.a(a.class)).cB();
            if (true != strT2.equals("h")) {
                uriO = uri;
            }
            try {
                dimensionPixelSize = i;
                cpbnVar = cpbnVarCz;
                dimensionPixelSize2 = i2;
            } catch (Exception e3) {
                e = e3;
                dimensionPixelSize = i;
                cpbnVar = cpbnVarCz;
                dimensionPixelSize2 = i2;
            }
            try {
                bitmapD = cphuVarCB.d(getContext(), uriO, dimensionPixelSize, dimensionPixelSize2);
                r1 = 1;
            } catch (Exception e4) {
                e = e4;
                r1 = 1;
                ((eksl) ((eksl) ((eksl) a.j()).g(e)).h("com/google/android/apps/messaging/shared/ui/avatar/AvatarContentProvider$AvatarContentProviderInner", "getAvatarBitmap", (char) 259, str)).q("failed to load remote avatar resource, switching to fallback rendering");
                String str3 = str;
                if (bitmapD == null) {
                }
            }
        } else {
            dimensionPixelSize = i;
            cpbnVar = cpbnVarCz;
            r1 = 1;
            dimensionPixelSize2 = i2;
        }
        String str32 = str;
        if (bitmapD == null) {
            return bitmapD;
        }
        if (zEquals || z) {
            uriN = cpbr.n(uri);
            if (uriN != null) {
                ((eksl) ((eksl) a.j()).h("com/google/android/apps/messaging/shared/ui/avatar/AvatarContentProvider$AvatarContentProviderInner", "getAvatarBitmap", 270, str32)).q("Using fallback URI for local avatar");
                strT2 = cpbr.t(uriN);
                strU = cpbr.u(uriN);
                numR = cpbr.r(uriN);
                optionalIntQ = cpbr.q(uriN);
            }
            if (!cpbr.z(getContext(), uriN)) {
                uriN = cpbr.m(getContext());
            }
            String str4 = strT2;
            num = numR;
            str2 = str4;
        } else {
            num = numR;
            str2 = strT2;
            uriN = uri;
        }
        OptionalInt optionalInt = optionalIntQ;
        String queryParameter = uriN.getQueryParameter("sz");
        if (queryParameter != null && queryParameter.equals(cpbl.b.c)) {
            dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.avatar_display_size);
            dimensionPixelSize2 = getContext().getResources().getDimensionPixelSize(R.dimen.avatar_display_size);
        }
        int i3 = dimensionPixelSize;
        int i4 = dimensionPixelSize2;
        if ("l".equals(str2)) {
            return cpbnVar.j(cpbr.v(uriN), strU, i3, i4, num, this, false, OptionalInt.empty());
        }
        String str5 = str2;
        if ("u".equals(str5)) {
            return cpbnVar.j("?", strU, i3, i4, num, this, true, optionalInt);
        }
        if ("z".equals(str5)) {
            return cpbnVar.h(strU, i3, i4, true, false, num, this, false, false, false);
        }
        if ("p".equals(str5)) {
            return cpbnVar.h(strU, i3, i4, false, false, num, this, true, false, false);
        }
        if ("o".equals(str5)) {
            return cpbnVar.h(strU, i3, i4, false, false, num, this, false, true, false);
        }
        if ("sm".equals(str5)) {
            return cpbnVar.h(strU, i3, i4, false, false, num, this, false, false, true);
        }
        if (!Objects.equals(str5, "ss")) {
            return cpbnVar.h(strU, i3, i4, false, ("b".equals(str5) || ((Boolean) crlv.a.e()).booleanValue()) ? r1 : false, num, this, false, false, false);
        }
        crpr crprVarCQ = ((a) cqtf.a(a.class)).cQ();
        uriN.getClass();
        String queryParameter2 = uriN.getQueryParameter("si");
        Integer numValueOf = queryParameter2 != null ? Integer.valueOf(Integer.parseInt(queryParameter2)) : null;
        if (numValueOf != null) {
            bitmapF = ((crny) crprVarCQ.b.b()).h(numValueOf.intValue()).f(crprVarCQ.a);
        } else {
            bitmapF = null;
        }
        if (bitmapF != null) {
            return bitmapF;
        }
        String queryParameter3 = uriN.getQueryParameter("i");
        String queryParameter4 = uriN.getQueryParameter("c");
        Integer numValueOf2 = queryParameter4 != null ? Integer.valueOf(Integer.parseInt(queryParameter4)) : null;
        if (queryParameter3 == null || numValueOf2 == null) {
            return Bitmap.createBitmap(r1, r1, Bitmap.Config.ARGB_8888);
        }
        Context context2 = crprVarCQ.a;
        int iA = dlst.a(context2, numValueOf2.intValue());
        int dimensionPixelSize3 = context2.getResources().getDimensionPixelSize(R.dimen.compose_sim_size);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize3, dimensionPixelSize3, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Drawable drawable = context2.getDrawable(R.drawable.ic_compose_sim);
        if (drawable != null) {
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.setTint(iA);
            drawable.draw(canvas);
        }
        Paint paint = new Paint();
        paint.setColor(iA);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setFontFeatureSettings("tnum");
        paint.setTypeface(Build.VERSION.SDK_INT >= 28 ? Typeface.create(null, 500, false) : Typeface.create((Typeface) null, 2));
        paint.setTextSize(context2.getResources().getDimension(R.dimen.sim_icon_font_size));
        canvas.drawText(queryParameter3, canvas.getWidth() / 2.0f, (canvas.getHeight() / 2) - ((paint.descent() + paint.ascent()) / 2.0f), paint);
        return bitmapCreateBitmap;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cpcg
    protected final Bitmap a(Uri uri) throws Throwable {
        Bitmap bitmap;
        List list;
        String str;
        String str2;
        Context context = getContext();
        context.getClass();
        String str3 = "Rejecting unsafe uri";
        String str4 = "AvatarContentProvider.java";
        if (!cpbr.z(context, uri)) {
            eksl ekslVar = (eksl) a.i();
            ekslVar.X(bxhf.i, cqcv.b(uri.toString()));
            ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/ui/avatar/AvatarContentProvider$AvatarContentProviderInner", "generateBitmap", 98, "AvatarContentProvider.java")).q("Rejecting unsafe uri");
            return null;
        }
        int dimension = (int) getContext().getResources().getDimension(R.dimen.contact_icon_view_xlarge_size);
        int dimension2 = (int) getContext().getResources().getDimension(R.dimen.contact_icon_view_xlarge_size);
        if (!"g".equals(cpbr.t(uri))) {
            return b(uri, dimension2, dimension);
        }
        cpbn cpbnVarCz = ((a) cqtf.a(a.class)).cz();
        String strT = cpbr.t(uri);
        Bitmap bitmapG = g(dimension2, dimension, 0);
        Canvas canvas = new Canvas(bitmapG);
        cqaz.k("g".equals(strT));
        List listW = cpbr.w(uri);
        RectF[] rectFArrC = cpbnVarCz.c(dimension2, dimension, listW.size());
        int i = 0;
        while (i < rectFArrC.length) {
            try {
                RectF rectF = rectFArrC[i];
                Uri uri2 = Uri.parse((String) listW.get(i));
                Context context2 = getContext();
                context2.getClass();
                if (cpbr.z(context2, uri2)) {
                    Bitmap bitmapB = b(uri2, dimension2, dimension);
                    try {
                        list = listW;
                        RectF rectF2 = new RectF(0.0f, 0.0f, bitmapB.getWidth(), bitmapB.getHeight());
                        Bitmap bitmapG2 = g(Math.round(rectF.width()), Math.round(rectF.height()), 0);
                        str = str3;
                        str2 = str4;
                        RectF rectF3 = new RectF(0.0f, 0.0f, bitmapG2.getWidth(), bitmapG2.getHeight());
                        cqsu.q(bitmapB, new Canvas(bitmapG2), rectF2, rectF3, false, 0, true);
                        Matrix matrix = new Matrix();
                        matrix.setRectToRect(rectF3, rectF, Matrix.ScaleToFit.FILL);
                        canvas.drawBitmap(bitmapG2, matrix, new Paint(1));
                        if (bitmapB != null) {
                            bitmapB.recycle();
                        }
                    } catch (Throwable th) {
                        th = th;
                        bitmap = bitmapB;
                        if (bitmap != null) {
                            bitmap.recycle();
                        }
                        throw th;
                    }
                } else {
                    eksl ekslVar2 = (eksl) a.i();
                    ekslVar2.X(bxhf.i, cqcv.b(uri2.toString()));
                    ((eksl) ekslVar2.h("com/google/android/apps/messaging/shared/ui/avatar/AvatarContentProvider$AvatarContentProviderInner", "getGroupAvatarBitmap", 146, str4)).q(str3);
                    list = listW;
                    str = str3;
                    str2 = str4;
                }
                i++;
                listW = list;
                str3 = str;
                str4 = str2;
            } catch (Throwable th2) {
                th = th2;
                bitmap = null;
            }
        }
        return bitmapG;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cpbm
    public final Bitmap g(int i, int i2, int i3) {
        OutOfMemoryError outOfMemoryError;
        Bitmap bitmapCreateBitmap;
        try {
            bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            try {
                bitmapCreateBitmap.eraseColor(i3);
                return bitmapCreateBitmap;
            } catch (OutOfMemoryError e) {
                outOfMemoryError = e;
                ((eksl) ((eksl) ((eksl) a.j()).g(outOfMemoryError)).h("com/google/android/apps/messaging/shared/ui/avatar/AvatarContentProvider$AvatarContentProviderInner", "createOrReuseBitmap", (char) 439, "AvatarContentProvider.java")).q("Error while creating bitmap");
                ((a) cqtf.a(a.class)).iv().a(15, 1);
                return bitmapCreateBitmap;
            }
        } catch (OutOfMemoryError e2) {
            outOfMemoryError = e2;
            bitmapCreateBitmap = null;
        }
    }
}
