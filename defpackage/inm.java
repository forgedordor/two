package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class inm {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(imz imzVar, ini iniVar) {
        boolean z;
        boolean z2;
        Canvas canvas;
        float f;
        ikb iiiVar;
        float f2;
        float f3;
        ijb ijbVarB = imzVar.t().b();
        ini iniVar2 = imzVar.t().a;
        if (iniVar.l) {
            return;
        }
        iniVar.d();
        if (!iniVar.a.M()) {
            try {
                iniVar.h();
            } catch (Throwable unused) {
            }
        }
        boolean z3 = iniVar.b() > 0.0f;
        if (z3) {
            ijbVarB.i();
        }
        Canvas canvasA = iid.a(ijbVarB);
        boolean zIsHardwareAccelerated = canvasA.isHardwareAccelerated();
        if (zIsHardwareAccelerated) {
            z = z3;
        } else {
            long j = iniVar.m;
            int iA = kjb.a(j);
            int iB = kjb.b(j);
            int iA2 = kjb.a(j);
            long j2 = iniVar.n;
            long j3 = j2 >> 32;
            int iB2 = kjb.b(j);
            long j4 = j2 & 4294967295L;
            float fA = iniVar.a();
            inl inlVar = iniVar.a;
            z = z3;
            int iK = inlVar.k();
            float f4 = iA;
            float f5 = iB;
            if (fA >= 1.0f) {
                canvas = canvasA;
                if (iis.b(iK, 3)) {
                    f = f4;
                    if (!inf.a(inlVar.l(), 1)) {
                        canvas.save();
                        f2 = f5;
                        canvasA = canvas;
                        f3 = f;
                    }
                    canvasA.translate(f3, f2);
                    canvasA.concat(inlVar.o());
                }
                iiiVar = iniVar.i;
                if (iiiVar == null) {
                    iiiVar = new iii();
                    iniVar.i = iiiVar;
                }
                float f6 = iA2;
                iiiVar.i(fA);
                iiiVar.j(iK);
                iiiVar.l(null);
                float f7 = iB2 + ((int) j4);
                Paint paint = ((iii) iiiVar).a;
                f2 = f5;
                canvasA = canvas;
                f3 = f;
                canvasA.saveLayer(f3, f2, f6 + ((int) j3), f7, paint);
                canvasA.translate(f3, f2);
                canvasA.concat(inlVar.o());
            } else {
                canvas = canvasA;
            }
            f = f4;
            iiiVar = iniVar.i;
            if (iiiVar == null) {
            }
            float f62 = iA2;
            iiiVar.i(fA);
            iiiVar.j(iK);
            iiiVar.l(null);
            float f72 = iB2 + ((int) j4);
            Paint paint2 = ((iii) iiiVar).a;
            f2 = f5;
            canvasA = canvas;
            f3 = f;
            canvasA.saveLayer(f3, f2, f62 + ((int) j3), f72, paint2);
            canvasA.translate(f3, f2);
            canvasA.concat(inlVar.o());
        }
        boolean z4 = !zIsHardwareAccelerated && iniVar.p;
        if (z4) {
            ijbVarB.l();
            ijz ijzVarC = iniVar.c();
            if (ijzVarC instanceof ijx) {
                ijbVarB.s(((ijx) ijzVarC).a);
            } else if (ijzVarC instanceof ijy) {
                ikd iikVar = iniVar.f;
                if (iikVar != null) {
                    iikVar.l();
                } else {
                    iikVar = new iik((byte[]) null);
                    iniVar.f = iikVar;
                }
                iikVar.t(((ijy) ijzVarC).a);
                ijbVarB.r(iikVar);
            } else {
                if (!(ijzVarC instanceof ijw)) {
                    throw new fctg();
                }
                ijbVarB.r(((ijw) ijzVarC).a);
            }
        }
        if (iniVar2 != null) {
            ine ineVar = iniVar2.k;
            if (!ineVar.e) {
                ijs.a("Only add dependencies during a tracking");
            }
            cva cvaVar = ineVar.c;
            if (cvaVar != null) {
                cvaVar.g(iniVar);
            } else if (ineVar.a != null) {
                int i = cvs.a;
                cva cvaVar2 = new cva((byte[]) null);
                ini iniVar3 = ineVar.a;
                iniVar3.getClass();
                cvaVar2.g(iniVar3);
                cvaVar2.g(iniVar);
                ineVar.c = cvaVar2;
                ineVar.a = null;
            } else {
                ineVar.a = iniVar;
            }
            cva cvaVar3 = ineVar.d;
            if (cvaVar3 != null) {
                if (!cvaVar3.i(iniVar)) {
                    iniVar.j++;
                }
            } else if (ineVar.b == iniVar) {
                ineVar.b = null;
            }
        }
        if (iid.a(ijbVarB).isHardwareAccelerated()) {
            z2 = z4;
            iniVar.a.r(ijbVarB);
        } else {
            inl inlVar2 = iniVar.a;
            imu imuVar = iniVar.h;
            if (imuVar == null) {
                imuVar = new imu();
                iniVar.h = imuVar;
            }
            kio kioVar = iniVar.b;
            kji kjiVar = iniVar.c;
            long jD = kjh.d(iniVar.n);
            imt imtVar = imuVar.b;
            kio kioVarC = imtVar.c();
            kji kjiVarD = imtVar.d();
            ijb ijbVarB2 = imtVar.b();
            long jA = imtVar.a();
            z2 = z4;
            ini iniVar4 = imtVar.a;
            imtVar.f(kioVar);
            imtVar.g(kjiVar);
            imtVar.e(ijbVarB);
            imtVar.h(jD);
            imtVar.a = iniVar;
            ijbVarB.l();
            try {
                iniVar.f(imuVar);
            } finally {
                ijbVarB.j();
                imt imtVar2 = imuVar.b;
                imtVar2.f(kioVarC);
                imtVar2.g(kjiVarD);
                imtVar2.e(ijbVarB2);
                imtVar2.h(jA);
                imtVar2.a = iniVar4;
            }
        }
        if (z2) {
            ijbVarB.j();
        }
        if (z) {
            ijbVarB.c();
        }
        if (zIsHardwareAccelerated) {
            return;
        }
        canvasA.restore();
    }
}
