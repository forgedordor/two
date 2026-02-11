package defpackage;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.widget.EdgeEffect;

/* compiled from: PG */
/* loaded from: classes.dex */
final class dpt extends jbi implements jbp {
    private final dkh a;
    private final dmc b;
    private RenderNode c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dpt(jbf jbfVar, dkh dkhVar, dmc dmcVar) {
        this.a = dkhVar;
        this.b = dmcVar;
        N(jbfVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final RenderNode a() {
        RenderNode renderNode = this.c;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode renderNode2 = new RenderNode("AndroidEdgeEffectOverscrollEffect");
        this.c = renderNode2;
        return renderNode2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean e(float f, EdgeEffect edgeEffect, Canvas canvas) {
        if (f == 0.0f) {
            return edgeEffect.draw(canvas);
        }
        int iSave = canvas.save();
        canvas.rotate(f);
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean f(EdgeEffect edgeEffect, Canvas canvas) {
        return e(180.0f, edgeEffect, canvas);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean g(EdgeEffect edgeEffect, Canvas canvas) {
        return e(270.0f, edgeEffect, canvas);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean h(EdgeEffect edgeEffect, Canvas canvas) {
        return e(90.0f, edgeEffect, canvas);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean i(EdgeEffect edgeEffect, Canvas canvas) {
        return e(0.0f, edgeEffect, canvas);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0193 A[PHI: r15
      0x0193: PHI (r15v2 boolean) = (r15v1 boolean), (r15v12 boolean) binds: [B:77:0x0161, B:85:0x0177] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.jbp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(imw imwVar) {
        long j;
        boolean zG;
        float f;
        char c;
        float f2;
        float f3;
        dkh dkhVar = this.a;
        dkhVar.f(imwVar.b());
        Canvas canvasA = iid.a(imwVar.t().b());
        dkhVar.b.a();
        if (ihz.g(imwVar.b())) {
            imwVar.p();
            return;
        }
        if (!canvasA.isHardwareAccelerated()) {
            dmc dmcVar = this.b;
            EdgeEffect edgeEffect = dmcVar.b;
            if (edgeEffect != null) {
                edgeEffect.finish();
            }
            EdgeEffect edgeEffect2 = dmcVar.c;
            if (edgeEffect2 != null) {
                edgeEffect2.finish();
            }
            EdgeEffect edgeEffect3 = dmcVar.d;
            if (edgeEffect3 != null) {
                edgeEffect3.finish();
            }
            EdgeEffect edgeEffect4 = dmcVar.e;
            if (edgeEffect4 != null) {
                edgeEffect4.finish();
            }
            EdgeEffect edgeEffect5 = dmcVar.f;
            if (edgeEffect5 != null) {
                edgeEffect5.finish();
            }
            EdgeEffect edgeEffect6 = dmcVar.g;
            if (edgeEffect6 != null) {
                edgeEffect6.finish();
            }
            EdgeEffect edgeEffect7 = dmcVar.h;
            if (edgeEffect7 != null) {
                edgeEffect7.finish();
            }
            EdgeEffect edgeEffect8 = dmcVar.i;
            if (edgeEffect8 != null) {
                edgeEffect8.finish();
            }
            imwVar.p();
            return;
        }
        float fEn = imwVar.en(30.0f);
        dmc dmcVar2 = this.b;
        boolean z = dmcVar2.r() || dmcVar2.s() || dmcVar2.i() || dmcVar2.j();
        boolean z2 = dmcVar2.l() || dmcVar2.m() || dmcVar2.o() || dmcVar2.p();
        if (z && z2) {
            a().setPosition(0, 0, canvasA.getWidth(), canvasA.getHeight());
        } else if (z) {
            RenderNode renderNodeA = a();
            int width = canvasA.getWidth();
            int iB = fdcu.b(fEn);
            renderNodeA.setPosition(0, 0, width + iB + iB, canvasA.getHeight());
        } else {
            if (!z2) {
                imwVar.p();
                return;
            }
            RenderNode renderNodeA2 = a();
            int width2 = canvasA.getWidth();
            int height = canvasA.getHeight();
            int iB2 = fdcu.b(fEn);
            renderNodeA2.setPosition(0, 0, width2, height + iB2 + iB2);
        }
        RecordingCanvas recordingCanvasBeginRecording = a().beginRecording();
        if (dmcVar2.m()) {
            EdgeEffect edgeEffectD = dmcVar2.d();
            h(edgeEffectD, recordingCanvasBeginRecording);
            edgeEffectD.finish();
        }
        if (dmcVar2.l()) {
            EdgeEffect edgeEffectC = dmcVar2.c();
            zG = g(edgeEffectC, recordingCanvasBeginRecording);
            if (dmcVar2.n()) {
                j = 4294967295L;
                dma.c(dmcVar2.d(), dma.a(edgeEffectC), 1.0f - Float.intBitsToFloat((int) (dkhVar.b() & 4294967295L)));
            } else {
                j = 4294967295L;
            }
        } else {
            j = 4294967295L;
            zG = false;
        }
        if (dmcVar2.s()) {
            EdgeEffect edgeEffectH = dmcVar2.h();
            f(edgeEffectH, recordingCanvasBeginRecording);
            edgeEffectH.finish();
        }
        if (dmcVar2.r()) {
            EdgeEffect edgeEffectG = dmcVar2.g();
            zG = i(edgeEffectG, recordingCanvasBeginRecording) || zG;
            if (dmcVar2.t()) {
                f = 1.0f;
                c = ' ';
                dma.c(dmcVar2.h(), dma.a(edgeEffectG), Float.intBitsToFloat((int) (dkhVar.b() >> 32)));
            } else {
                f = 1.0f;
                c = ' ';
            }
        }
        if (dmcVar2.p()) {
            EdgeEffect edgeEffectF = dmcVar2.f();
            g(edgeEffectF, recordingCanvasBeginRecording);
            edgeEffectF.finish();
        }
        if (dmcVar2.o()) {
            EdgeEffect edgeEffectE = dmcVar2.e();
            zG = h(edgeEffectE, recordingCanvasBeginRecording) || zG;
            if (dmcVar2.q()) {
                dma.c(dmcVar2.f(), dma.a(edgeEffectE), Float.intBitsToFloat((int) (dkhVar.b() & j)));
            }
        }
        if (dmcVar2.j()) {
            EdgeEffect edgeEffectB = dmcVar2.b();
            i(edgeEffectB, recordingCanvasBeginRecording);
            edgeEffectB.finish();
        }
        if (dmcVar2.i()) {
            EdgeEffect edgeEffectA = dmcVar2.a();
            boolean z3 = f(edgeEffectA, recordingCanvasBeginRecording) || zG;
            if (dmcVar2.k()) {
                dma.c(dmcVar2.b(), dma.a(edgeEffectA), f - Float.intBitsToFloat((int) (dkhVar.b() >> c)));
            }
            zG = z3;
        }
        if (zG) {
            dkhVar.e();
        }
        float f4 = true != z2 ? fEn : 0.0f;
        if (true == z) {
            fEn = 0.0f;
        }
        kji kjiVarQ = imwVar.q();
        iic iicVar = new iic();
        iicVar.a = recordingCanvasBeginRecording;
        long jB = imwVar.b();
        kio kioVarC = imwVar.t().c();
        kji kjiVarD = imwVar.t().d();
        ijb ijbVarB = imwVar.t().b();
        long jA = imwVar.t().a();
        ini iniVar = imwVar.t().a;
        imt imtVarT = imwVar.t();
        imtVarT.f(imwVar);
        imtVarT.g(kjiVarQ);
        imtVarT.e(iicVar);
        imtVarT.h(jB);
        imtVarT.a = null;
        iicVar.l();
        try {
            imwVar.t().c.e(f4, fEn);
            try {
                imwVar.p();
                iicVar.j();
                imt imtVarT2 = imwVar.t();
                imtVarT2.f(kioVarC);
                imtVarT2.g(kjiVarD);
                imtVarT2.e(ijbVarB);
                imtVarT2.h(jA);
                imtVarT2.a = iniVar;
                a().endRecording();
                int iSave = canvasA.save();
                canvasA.translate(f3, f2);
                canvasA.drawRenderNode(a());
                canvasA.restoreToCount(iSave);
            } finally {
                imwVar.t().c.e(-f4, -fEn);
            }
        } catch (Throwable th) {
            iicVar.j();
            imt imtVarT3 = imwVar.t();
            imtVarT3.f(kioVarC);
            imtVarT3.g(kjiVarD);
            imtVarT3.e(ijbVarB);
            imtVarT3.h(jA);
            imtVarT3.a = iniVar;
            throw th;
        }
    }

    @Override // defpackage.jbp
    public final /* synthetic */ void t() {
    }
}
