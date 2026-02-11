package defpackage;

import android.content.res.TypedArray;
import android.graphics.Bitmap;
import com.google.android.apps.messaging.shared.datamodel.data.common.ParticipantColor;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class axju implements bxgq {
    public final String a;
    public final fcsu b;
    private final axjv c;
    private final fcsu d;
    private final fcsu e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public axju(axjv axjvVar, String str, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        this.c = axjvVar;
        this.a = str;
        this.d = fcsuVar;
        this.b = fcsuVar2;
        this.e = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxgq
    public final void fU(bxgk bxgkVar) {
        eksl ekslVar = (eksl) axjv.a.j();
        ekslVar.X(bxhf.g, bxgkVar.f());
        ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/datamodel/ProfilePhotoBasedParticipantColorUpdater$ImageRequestListener", "onMediaResourceLoadError", 104, "ProfilePhotoBasedParticipantColorUpdater.java")).q("Unable to load resource");
        this.c.a(this.a);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c6 A[Catch: bxgg -> 0x0145, TRY_LEAVE, TryCatch #2 {bxgg -> 0x0145, blocks: (B:3:0x0002, B:6:0x0020, B:8:0x0026, B:10:0x002e, B:12:0x0038, B:14:0x003e, B:16:0x0044, B:18:0x0054, B:20:0x0083, B:27:0x00c6, B:38:0x011f, B:49:0x0130, B:47:0x012e, B:46:0x012b, B:21:0x0086, B:22:0x00a1, B:23:0x00a8, B:24:0x00a9, B:28:0x00cc, B:29:0x00d5, B:31:0x00df, B:36:0x00f6, B:37:0x00f9, B:42:0x0125), top: B:59:0x0002, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012f  */
    @Override // defpackage.bxgq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ void fV(bxgk bxgkVar, bxgz bxgzVar, boolean z) {
        Bitmap bitmapD;
        final crlw crlwVar;
        final int i;
        final int i2;
        try {
            bitmapD = ((bxgh) bxgzVar).d();
            crlwVar = (crlw) this.d.b();
            bitmapD.getClass();
        } catch (bxgg e) {
            ((eksl) ((eksl) ((eksl) axjv.a.j()).g(e)).h("com/google/android/apps/messaging/shared/datamodel/ProfilePhotoBasedParticipantColorUpdater$ImageRequestListener", "onMediaResourceLoaded", '\\', "ProfilePhotoBasedParticipantColorUpdater.java")).q("Could not get bitmap from profile photo image for updating participant color.");
        }
        if (bitmapD.isRecycled() || bitmapD.getColorSpace() == null || bitmapD.getConfig() == Bitmap.Config.ALPHA_8 || bitmapD.getConfig() == Bitmap.Config.HARDWARE || (bitmapD.getHeight() >= 0 && bitmapD.getWidth() >= 0)) {
            ekrw ekrwVarE = crlw.a.e();
            ekrwVarE.X(eksq.a, "Bugle");
            ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/util/palette/PaletteUtil", "extractVibrantColorFrom", 312, "PaletteUtil.java")).q("Unable to extract palette from bitmap");
        } else {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (bitmapD.isRecycled()) {
                throw new IllegalArgumentException("Bitmap is not valid");
            }
            arrayList2.add(oyc.a);
            arrayList.add(oyd.a);
            oyd oydVar = oyd.b;
            arrayList.add(oydVar);
            arrayList.add(oyd.c);
            arrayList.add(oyd.d);
            arrayList.add(oyd.e);
            arrayList.add(oyd.f);
            oyb oybVarA = oxz.a(bitmapD, arrayList, 24, arrayList2).a(oydVar);
            if (oybVarA != null) {
                i = oybVarA.a;
                if (i == 0) {
                    eieu eieuVarK = eiiy.k("PaletteUtil#calculatePrimaryAndSecondaryColor");
                    try {
                        float fA = crlw.a(i);
                        float f = Float.MAX_VALUE;
                        int i3 = 0;
                        i2 = 0;
                        while (true) {
                            TypedArray[] typedArrayArr = crlwVar.d;
                            if (i3 >= typedArrayArr[0].length()) {
                                break;
                            }
                            float fAbs = Math.abs(crlw.a(typedArrayArr[0].getColor(i3, 0)) - fA);
                            if (fAbs < f) {
                                i2 = i3;
                            }
                            if (fAbs < f) {
                                f = fAbs;
                            }
                            i3++;
                        }
                        ekrw ekrwVarE2 = crlw.a.e();
                        ekrwVarE2.X(eksq.a, "Bugle");
                        ((ekrd) ((ekrd) ekrwVarE2).h("com/google/android/apps/messaging/shared/util/palette/PaletteUtil", "calculatePrimaryAndSecondaryColorPaletteIndex", 298, "PaletteUtil.java")).D("Material palette match: %s->%s", new ekri() { // from class: crlt
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ekri
                            public final Object a() {
                                return crlw.i(i);
                            }
                        }, new ekri() { // from class: crlu
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ekri
                            public final Object a() {
                                return crlw.i(crlwVar.d[0].getColor(i2, 0));
                            }
                        });
                        eieuVarK.close();
                    } finally {
                    }
                } else {
                    i2 = -1;
                }
                auvh.h(eijx.f(new Runnable() { // from class: axjt
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        axju axjuVar = this.a;
                        ((bakt) axjuVar.b.b()).X(axjuVar.a, new ParticipantColor(0, i2, 0));
                    }
                }, (Executor) this.e.b()));
                this.c.a(this.a);
            }
            ekrw ekrwVarE3 = crlw.a.e();
            ekrwVarE3.X(eksq.a, "Bugle");
            ((ekrd) ((ekrd) ekrwVarE3).h("com/google/android/apps/messaging/shared/util/palette/PaletteUtil", "extractVibrantColorFrom", 324, "PaletteUtil.java")).q("No vibrant color");
        }
        i = 0;
        if (i == 0) {
        }
        auvh.h(eijx.f(new Runnable() { // from class: axjt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                axju axjuVar = this.a;
                ((bakt) axjuVar.b.b()).X(axjuVar.a, new ParticipantColor(0, i2, 0));
            }
        }, (Executor) this.e.b()));
        this.c.a(this.a);
    }
}
