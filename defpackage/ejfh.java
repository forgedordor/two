package defpackage;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import com.google.chat.smartmessaging.penpal.ui.Segment;
import com.google.chat.smartmessaging.penpal.ui.imagenative.ImageUtils;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ejfh extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ ejfj c;
    final /* synthetic */ Bitmap d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ejfh(ejfj ejfjVar, Bitmap bitmap, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = ejfjVar;
        this.d = bitmap;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ejfh) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0278  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objA;
        Object obj2;
        Object obj3;
        boolean z;
        Rect rect;
        fcyl fcylVar = fcyl.a;
        boolean z2 = true;
        if (this.b != 0) {
            obj2 = this.a;
            fctl.b(obj);
            objA = obj;
        } else {
            fctl.b(obj);
            ejfj ejfjVar = this.c;
            abvd abvdVar = ejfjVar.x;
            if (abvdVar != null) {
                abvdVar.e = abvdVar.a.f().toEpochMilli();
            }
            ejgd ejgdVar = (ejgd) ejfjVar.d.b();
            Application application = ejfjVar.a;
            Bitmap bitmap = this.d;
            this.a = ejfjVar;
            this.b = 1;
            objA = ejgdVar.a(application, bitmap, this);
            if (objA == fcylVar) {
                return fcylVar;
            }
            obj2 = ejfjVar;
        }
        List list = (List) objA;
        ejfj ejfjVar2 = (ejfj) obj2;
        ekrg ekrgVar = ejfjVar2.e;
        ((ekrd) ekrgVar.h().h("com/google/chat/smartmessaging/penpal/ui/EmotifyViewModel", "onResults", 123, "EmotifyViewModel.kt")).t("onResult is called with result size: %d", list != null ? Integer.valueOf(list.size()) : null);
        ArrayList arrayList = ejfjVar2.p;
        arrayList.clear();
        if (list == null || list.isEmpty()) {
            obj3 = null;
            ejfjVar2.a(ejga.a);
        } else {
            cqdk.a(ejfjVar2.a, "exp");
            cqdk.b("magiceditjni");
            ImageUtils imageUtils = new ImageUtils();
            char c = 0;
            int i = ((ejgc) list.get(0)).b;
            int i2 = ((ejgc) list.get(0)).c;
            FloatBuffer floatBuffer = ((ejgc) list.get(0)).a;
            floatBuffer.getClass();
            floatBuffer.rewind();
            ((ekrd) ekrgVar.h().h("com/google/chat/smartmessaging/penpal/ui/EmotifyViewModel", "onResults", 142, "EmotifyViewModel.kt")).q("beginMaskConversionAndCreation");
            Segment[] segmentArrExtractSegmentsJNI = imageUtils.extractSegmentsJNI(floatBuffer, i, i2, ejfjVar2.l);
            segmentArrExtractSegmentsJNI.getClass();
            arrayList.addAll(fcur.M(segmentArrExtractSegmentsJNI));
            Segment segment = (Segment) fcva.P(arrayList);
            long j = i;
            long j2 = i2;
            if ((segment != null ? Integer.valueOf(segment.d) : null) != null) {
                if (r4.intValue() == j * j2) {
                    obj3 = null;
                    ejfjVar2.a(ejga.a);
                } else {
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList.get(i3);
                        obj4.getClass();
                        Segment segment2 = (Segment) obj4;
                        int[] iArr = segment2.b;
                        if (iArr.length >= 3) {
                            z = z2;
                            rect = new Rect(iArr[c], iArr[z ? 1 : 0], iArr[2] + 1, iArr[3] + 1);
                        } else {
                            z = z2;
                            rect = null;
                        }
                        if (rect == null) {
                            throw new IllegalArgumentException("segment must have a valid visible coordinate Rect");
                        }
                        segment2.f = rect;
                        Object objA2 = ejfjVar2.m.a();
                        if (objA2 == null) {
                            throw new IllegalArgumentException("_selectedImageState.value should remain non-null when segmentation result comes back.");
                        }
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(segment2.a, rect.width(), rect.height(), Bitmap.Config.ALPHA_8);
                        bitmapCreateBitmap.getClass();
                        ekrg ekrgVar2 = ekrgVar;
                        int i4 = size;
                        ((ekrd) ejfy.a.h().h("com/google/chat/smartmessaging/penpal/ui/util/BitmapStickerUtils", "clipSticker", 55, "BitmapStickerUtils.kt")).q("clipSticker");
                        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(rect.width(), rect.height(), Bitmap.Config.ARGB_8888);
                        bitmapCreateBitmap2.getClass();
                        Canvas canvas = new Canvas(bitmapCreateBitmap2);
                        Paint paint = new Paint();
                        canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, paint);
                        paint.setAlpha(255);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
                        int i5 = i3;
                        canvas.drawBitmap((Bitmap) objA2, rect, new Rect(0, 0, rect.width(), rect.height()), paint);
                        segment2.e = bitmapCreateBitmap2;
                        Color.parseColor("#DCB9AFE7");
                        ejfx ejfxVar = new ejfx();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        if (bitmapCreateBitmap2.isRecycled()) {
                            throw new IllegalArgumentException("Bitmap is not valid");
                        }
                        arrayList3.add(oyc.a);
                        arrayList2.add(oyd.a);
                        oyd oydVar = oyd.b;
                        arrayList2.add(oydVar);
                        arrayList2.add(oyd.c);
                        arrayList2.add(oyd.d);
                        arrayList2.add(oyd.e);
                        arrayList2.add(oyd.f);
                        arrayList3.add(ejfxVar);
                        oxz.a(bitmapCreateBitmap2, arrayList2, 16, arrayList3).a(oydVar);
                        i3 = i5 + 1;
                        z2 = z;
                        ekrgVar = ekrgVar2;
                        size = i4;
                        c = 0;
                    }
                    ekrg ekrgVar3 = ekrgVar;
                    obj3 = null;
                    ((ekrd) ekrgVar3.h().h("com/google/chat/smartmessaging/penpal/ui/EmotifyViewModel", "onResults", 180, "EmotifyViewModel.kt")).q("endMaskConversionAndCreation");
                    ejfjVar2.i.f(new kjb((((Segment) arrayList.get(0)).c[z2 ? 1 : 0] & 4294967295L) | (((Segment) arrayList.get(0)).c[0] << 32)));
                    ejfjVar2.o = 0;
                    Rect rect2 = ((Segment) arrayList.get(0)).f;
                    ((ejgd) ejfjVar2.d.b()).b();
                    ejfjVar2.f.f(ejfe.b);
                    ((ekrd) ekrgVar3.h().h("com/google/chat/smartmessaging/penpal/ui/EmotifyViewModel", "onResults", 194, "EmotifyViewModel.kt")).q("ViewModel setting to HIGHLIGHT_SUGGESTIONS state");
                }
            }
        }
        abvd abvdVar2 = this.c.x;
        if (abvdVar2 == null) {
            return obj3;
        }
        abvdVar2.f = abvdVar2.a.f().toEpochMilli();
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ejfh(this.c, this.d, fcxyVar);
    }
}
