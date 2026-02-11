package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.pdf.PdfRenderer;
import android.os.ParcelFileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bxqx extends bxrf {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/richcard/previewgenerator/pdf/PdfFilePreviewGeneratorServiceImpl");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bxqx(fcyh fcyhVar) {
        super(fcyhVar);
        fcyhVar.getClass();
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0165  */
    @Override // defpackage.bxrf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b() throws Exception {
        Bitmap bitmapCreateBitmap;
        PdfRenderer pdfRenderer;
        ekrg ekrgVar = a;
        ((ekrd) ekrgVar.h().h("com/google/android/apps/messaging/shared/datamodel/richcard/previewgenerator/pdf/PdfFilePreviewGeneratorServiceImpl", "generateFilePreviewImage", 44, "PdfFilePreviewGeneratorServiceImpl.kt")).q("Generating preview image for PDF file");
        esum esumVar = bxqv.a;
        ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) esun.a(bxqv.a, fbog.k());
        if (parcelFileDescriptor != null) {
            try {
                pdfRenderer = new PdfRenderer(parcelFileDescriptor);
                try {
                } finally {
                }
            } catch (IOException e) {
                ((ekrd) ((ekrd) bxqu.a.j()).g(e).h("com/google/android/apps/messaging/shared/datamodel/richcard/previewgenerator/pdf/PdfFilePreviewGeneratorImpl", "generateFilePreviewImage", 56, "PdfFilePreviewGeneratorImpl.kt")).q("Unable to generate pdf preview");
            } catch (SecurityException e2) {
                ((ekrd) ((ekrd) bxqu.a.j()).g(e2).h("com/google/android/apps/messaging/shared/datamodel/richcard/previewgenerator/pdf/PdfFilePreviewGeneratorImpl", "generateFilePreviewImage", 59, "PdfFilePreviewGeneratorImpl.kt")).q("Unable to generate password-protected pdf preview");
            }
            if (pdfRenderer.getPageCount() <= 0) {
                ((ekrd) bxqu.a.j().h("com/google/android/apps/messaging/shared/datamodel/richcard/previewgenerator/pdf/PdfFilePreviewGeneratorImpl", "generateFilePreviewImage", 35, "PdfFilePreviewGeneratorImpl.kt")).q("PDF file has no pages");
                fdaa.a(pdfRenderer, null);
            } else {
                PdfRenderer.Page pageOpenPage = pdfRenderer.openPage(0);
                try {
                    bitmapCreateBitmap = Bitmap.createBitmap(pageOpenPage.getWidth(), pageOpenPage.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    canvas.drawColor(-1);
                    canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, (Paint) null);
                    pageOpenPage.render(bitmapCreateBitmap, null, null, 1);
                    fdaa.a(pageOpenPage, null);
                    fdaa.a(pdfRenderer, null);
                    if (bitmapCreateBitmap == null) {
                        ekrg ekrgVar2 = a;
                        ((ekrd) ekrgVar2.h().h("com/google/android/apps/messaging/shared/datamodel/richcard/previewgenerator/pdf/PdfFilePreviewGeneratorServiceImpl", "generatePdfPreview", 34, "PdfFilePreviewGeneratorServiceImpl.kt")).q("Preview image for PDF file generated");
                        ParcelFileDescriptor parcelFileDescriptor2 = (ParcelFileDescriptor) esun.a(bxqv.b, fbog.k());
                        if (parcelFileDescriptor2 != null) {
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(parcelFileDescriptor2.getFileDescriptor());
                                try {
                                    bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                                    ((ekrd) ekrgVar2.h().h("com/google/android/apps/messaging/shared/datamodel/richcard/previewgenerator/pdf/PdfFilePreviewGeneratorServiceImpl", "savePreviewImageToFile", 61, "PdfFilePreviewGeneratorServiceImpl.kt")).q("Saved bitmap to file");
                                    fczl.a(fileOutputStream, null);
                                } finally {
                                }
                            } catch (IOException e3) {
                                ((ekrd) ((ekrd) a.j()).g(e3).h("com/google/android/apps/messaging/shared/datamodel/richcard/previewgenerator/pdf/PdfFilePreviewGeneratorServiceImpl", "savePreviewImageToFile", 64, "PdfFilePreviewGeneratorServiceImpl.kt")).q("Unable to save preview to file due to IO issues");
                            } catch (SecurityException e4) {
                                ((ekrd) ((ekrd) a.j()).g(e4).h("com/google/android/apps/messaging/shared/datamodel/richcard/previewgenerator/pdf/PdfFilePreviewGeneratorServiceImpl", "savePreviewImageToFile", 66, "PdfFilePreviewGeneratorServiceImpl.kt")).q("Unable to save preview to file due to security issues");
                            }
                        } else {
                            ((ekrd) ekrgVar2.j().h("com/google/android/apps/messaging/shared/datamodel/richcard/previewgenerator/pdf/PdfFilePreviewGeneratorServiceImpl", "savePreviewImageToFile", 69, "PdfFilePreviewGeneratorServiceImpl.kt")).q("Unable to save preview to file due to missing file descriptor");
                        }
                    } else {
                        ((ekrd) a.h().h("com/google/android/apps/messaging/shared/datamodel/richcard/previewgenerator/pdf/PdfFilePreviewGeneratorServiceImpl", "generatePdfPreview", 37, "PdfFilePreviewGeneratorServiceImpl.kt")).q("Preview image for PDF file not generated");
                    }
                    bxrb bxrbVar = (bxrb) bxrc.a.createBuilder();
                    bxrbVar.getClass();
                    evsn evsnVarBuild = bxrbVar.build();
                    evsnVarBuild.getClass();
                    return (bxrc) evsnVarBuild;
                } finally {
                }
            }
        } else {
            ((ekrd) ekrgVar.j().h("com/google/android/apps/messaging/shared/datamodel/richcard/previewgenerator/pdf/PdfFilePreviewGeneratorServiceImpl", "generateFilePreviewImage", 50, "PdfFilePreviewGeneratorServiceImpl.kt")).q("Unable to read PDF file");
        }
        bitmapCreateBitmap = null;
        if (bitmapCreateBitmap == null) {
        }
        bxrb bxrbVar2 = (bxrb) bxrc.a.createBuilder();
        bxrbVar2.getClass();
        evsn evsnVarBuild2 = bxrbVar2.build();
        evsnVarBuild2.getClass();
        return (bxrc) evsnVarBuild2;
    }
}
