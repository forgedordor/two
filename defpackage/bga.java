/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.hardware.camera2.CameraCharacteristics
 *  android.hardware.camera2.CaptureResult
 */
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.concurrent.Executor;

public final class bga {
    final Executor a;
    final btf b;
    bfg c;
    public bfy d;
    public bth e;
    public bth f;
    public bth g;
    public final bly h;
    private final CameraCharacteristics i;

    public bga(Executor executor, CameraCharacteristics cameraCharacteristics, btf btf2) {
        bly bly2 = brt.a;
        this.a = brt.a(LowMemoryQuirk.class) != null ? new bpq(executor) : executor;
        this.b = btf2;
        this.i = cameraCharacteristics;
        this.h = bly2;
        bly2.d(IncorrectJpegMetadataQuirk.class);
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final bbc b(bti object, bbb object2) {
        Throwable throwable422222;
        block13: {
            Object object3;
            Object object4;
            if (this.c == null) {
                object4 = this.i;
                if (object4 == null) throw new bbg("CameraCharacteristics is null, DngCreator cannot be created", null);
                object3 = ((bsg)object).h;
                if (object3.b() == null) throw new bbg("CameraCaptureResult is null, DngCreator cannot be created", null);
                object3 = object3.b();
                object3.getClass();
                this.c = new bfg((CameraCharacteristics)object4, (CaptureResult)object3);
            }
            object4 = this.c;
            object = (bsg)object;
            object3 = ((bsg)object).a;
            int n = ((bsg)object).f;
            object2 = new bef((bbm)object3, n, (bbb)object2);
            object3 = ((bef)object2).c;
            object = ((bef)object2).a;
            n = ((bef)object2).b;
            File file = bfh.a();
            object2 = new FileOutputStream(file);
            object4 = object4.a;
            n = n != 0 ? (n != 90 ? (n != 180 ? (n != 270 ? 0 : 8) : 3) : 6) : 1;
            object4.setOrientation(n);
            object4.writeImage((OutputStream)object2, object.d());
            ((FileOutputStream)object2).close();
            object.close();
            bfh.b(file, (bbb)object3);
            return new bbc();
            catch (Throwable throwable2) {
                try {
                    ((FileOutputStream)object2).close();
                    throw throwable2;
                }
                catch (Throwable throwable3) {
                    try {
                        throwable2.addSuppressed(throwable3);
                        throw throwable2;
                    }
                    catch (Throwable throwable422222) {
                        break block13;
                    }
                    catch (IOException iOException) {
                        object2 = new bbg("Failed to write to temp file", iOException);
                        throw object2;
                    }
                    catch (IllegalStateException illegalStateException) {
                        object2 = new bbg("Not enough metadata information has been set to write a well-formatted DNG file", illegalStateException);
                        throw object2;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        object4 = new bbg("Image with an unsupported format was used", illegalArgumentException);
                        throw object4;
                    }
                }
            }
        }
        object.close();
        throw throwable422222;
    }

    private static final void c(bgb bgb2, bbg bbg2) {
        bpn.a().execute(new bfu(bgb2, bbg2));
    }

    /*
     * Exception decompiling
     */
    final void a(bfz var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [188[CATCHBLOCK], 6[TRYBLOCK]], but top level block is 13[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doClass(Driver.java:84)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:78)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }
}
