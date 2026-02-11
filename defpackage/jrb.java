package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import android.view.View;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class jrb implements ScrollCaptureCallback {
    public final jsl a;
    public final jrg b;
    public final jrk c;
    private final kjd d;
    private final View e;
    private final fdjx f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public jrb(jsl jslVar, kjd kjdVar, fdjx fdjxVar, jrk jrkVar, View view) {
        this.a = jslVar;
        this.d = kjdVar;
        this.c = jrkVar;
        this.e = view;
        this.f = fdjy.d(fdjxVar, jre.a);
        this.b = new jrg(kjdVar.a(), new jra(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v11, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ScrollCaptureSession scrollCaptureSession, kjd kjdVar, fcxy fcxyVar) {
        jqy jqyVar;
        int i;
        int i2;
        Object objC;
        Object obj;
        kjd kjdVar2;
        int i3;
        int i4;
        int iA;
        int iA2;
        if (fcxyVar instanceof jqy) {
            jqyVar = (jqy) fcxyVar;
            int i5 = jqyVar.f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                jqyVar.f = i5 - Integer.MIN_VALUE;
            } else {
                jqyVar = new jqy(this, fcxyVar);
            }
        }
        Object obj2 = jqyVar.d;
        fcyl fcylVar = fcyl.a;
        int i6 = jqyVar.f;
        if (i6 == 0) {
            fctl.b(obj2);
            i = kjdVar.c;
            i2 = kjdVar.e;
            jrg jrgVar = this.b;
            jqyVar.a = scrollCaptureSession;
            jqyVar.g = kjdVar;
            jqyVar.b = i;
            jqyVar.c = i2;
            jqyVar.f = 1;
            if (i > i2) {
                throw new IllegalArgumentException(a.s(i2, i, "Expected min=", " ≤ max="));
            }
            int i7 = jrgVar.a;
            int i8 = i2 - i;
            if (i8 > i7) {
                throw new IllegalArgumentException("Expected range (" + i8 + ") to be ≤ viewportSize=" + jrgVar.a);
            }
            float f = i;
            float f2 = jrgVar.b;
            if (f < f2 || i2 > i7 + f2) {
                objC = jrgVar.c(f < f2 ? i : i2 - i7, jqyVar);
                if (objC != fcylVar) {
                    objC = fctx.a;
                }
            } else {
                objC = fctx.a;
            }
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i6 != 1) {
            if (i6 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i4 = jqyVar.c;
            i3 = jqyVar.b;
            kjdVar2 = jqyVar.g;
            obj = jqyVar.a;
            fctl.b(obj2);
            jrg jrgVar2 = this.b;
            iA = jrgVar2.a(i3);
            iA2 = jrgVar2.a(i4);
            kjd kjdVar3 = new kjd(kjdVar2.b, iA, kjdVar2.d, iA2);
            if (iA != iA2) {
                return kjd.a;
            }
            Canvas canvasLockHardwareCanvas = air$$ExternalSyntheticApiModelOutline1.m114m(obj).getSurface().lockHardwareCanvas();
            try {
                canvasLockHardwareCanvas.save();
                canvasLockHardwareCanvas.translate(-kjdVar3.b, -kjdVar3.c);
                kjd kjdVar4 = this.d;
                canvasLockHardwareCanvas.translate(-kjdVar4.b, -kjdVar4.c);
                this.e.getRootView().draw(canvasLockHardwareCanvas);
                air$$ExternalSyntheticApiModelOutline1.m114m(obj).getSurface().unlockCanvasAndPost(canvasLockHardwareCanvas);
                int iB = fdcu.b(this.b.b);
                return new kjd(kjdVar3.b, kjdVar3.c + iB, kjdVar3.d, kjdVar3.e + iB);
            } catch (Throwable th) {
                air$$ExternalSyntheticApiModelOutline1.m114m(obj).getSurface().unlockCanvasAndPost(canvasLockHardwareCanvas);
                throw th;
            }
        }
        int i9 = jqyVar.c;
        int i10 = jqyVar.b;
        kjd kjdVar5 = jqyVar.g;
        Object obj3 = jqyVar.a;
        fctl.b(obj2);
        i = i10;
        kjdVar = kjdVar5;
        i2 = i9;
        scrollCaptureSession = obj3;
        jqz jqzVar = jqz.a;
        jqyVar.a = scrollCaptureSession;
        jqyVar.g = kjdVar;
        jqyVar.b = i;
        jqyVar.c = i2;
        jqyVar.f = 2;
        if (hos.c(jqzVar, jqyVar) != fcylVar) {
            obj = scrollCaptureSession;
            kjdVar2 = kjdVar;
            i3 = i;
            i4 = i2;
            jrg jrgVar22 = this.b;
            iA = jrgVar22.a(i3);
            iA2 = jrgVar22.a(i4);
            kjd kjdVar32 = new kjd(kjdVar2.b, iA, kjdVar2.d, iA2);
            if (iA != iA2) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void onScrollCaptureEnd(Runnable runnable) {
        fdil.d(this.f, fdmk.a, null, new jqw(this, runnable, null), 2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer consumer) {
        final fdlr fdlrVarD = fdil.d(this.f, null, null, new jqx(this, scrollCaptureSession, rect, consumer, null), 3);
        fdlrVarD.hK(new jrd(cancellationSignal));
        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: jrc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.os.CancellationSignal.OnCancelListener
            public final void onCancel() {
                fdlrVarD.t(null);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer consumer) {
        consumer.z(ikh.b(this.d));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.b.b = 0.0f;
        this.c.a(true);
        runnable.run();
    }
}
