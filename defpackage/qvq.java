package defpackage;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;

/* compiled from: PG */
/* loaded from: classes.dex */
final class qvq {
    private static final Interpolator c = new LinearInterpolator();
    static final qwl a = qwl.a("t", "s", "e", "o", "i", "h", "to", "ti");
    static final qwl b = qwl.a("x", "y");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0208  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static qxa a(qwn qwnVar, qnm qnmVar, float f, qwi qwiVar, boolean z, boolean z2) {
        Interpolator interpolatorB;
        Object obj;
        Interpolator interpolatorB2;
        Interpolator interpolatorB3;
        Interpolator interpolatorB4;
        Object obj2;
        Interpolator interpolator;
        boolean z3;
        boolean z4;
        Object obj3;
        PointF pointF;
        PointF pointF2;
        Object obj4;
        PointF pointF3;
        if (!z) {
            return new qxa(qwiVar.a(qwnVar, f));
        }
        if (!z2) {
            qwnVar.i();
            PointF pointFC = null;
            PointF pointFC2 = null;
            PointF pointFC3 = null;
            boolean z5 = false;
            PointF pointFC4 = null;
            Object objA = null;
            float fA = 0.0f;
            Object objA2 = null;
            while (qwnVar.o()) {
                switch (qwnVar.c(a)) {
                    case 0:
                        fA = (float) qwnVar.a();
                        break;
                    case 1:
                        objA = qwiVar.a(qwnVar, f);
                        break;
                    case 2:
                        objA2 = qwiVar.a(qwnVar, f);
                        break;
                    case 3:
                        pointFC = qvp.c(qwnVar, 1.0f);
                        break;
                    case 4:
                        pointFC2 = qvp.c(qwnVar, 1.0f);
                        break;
                    case 5:
                        if (qwnVar.b() != 1) {
                            z5 = false;
                            break;
                        } else {
                            z5 = true;
                            break;
                        }
                    case 6:
                        pointFC3 = qvp.c(qwnVar, f);
                        break;
                    case 7:
                        pointFC4 = qvp.c(qwnVar, f);
                        break;
                    default:
                        qwnVar.n();
                        break;
                }
            }
            qwnVar.k();
            if (z5) {
                interpolatorB = c;
                obj = objA;
            } else {
                interpolatorB = (pointFC == null || pointFC2 == null) ? c : b(pointFC, pointFC2);
                obj = objA2;
            }
            qxa qxaVar = new qxa(qnmVar, objA, obj, interpolatorB, fA, (Float) null);
            qxaVar.m = pointFC3;
            qxaVar.n = pointFC4;
            return qxaVar;
        }
        qwnVar.i();
        PointF pointFC5 = null;
        PointF pointFC6 = null;
        boolean z6 = false;
        PointF pointFC7 = null;
        PointF pointFC8 = null;
        PointF pointF4 = null;
        Object objA3 = null;
        PointF pointF5 = null;
        PointF pointF6 = null;
        PointF pointF7 = null;
        float fA2 = 0.0f;
        Object objA4 = null;
        while (qwnVar.o()) {
            switch (qwnVar.c(a)) {
                case 0:
                    z3 = z6;
                    fA2 = (float) qwnVar.a();
                    pointFC7 = pointFC7;
                    pointFC8 = pointFC8;
                    z6 = z3;
                    break;
                case 1:
                    z3 = z6;
                    objA3 = qwiVar.a(qwnVar, f);
                    z6 = z3;
                    break;
                case 2:
                    z3 = z6;
                    objA4 = qwiVar.a(qwnVar, f);
                    z6 = z3;
                    break;
                case 3:
                    z4 = z6;
                    PointF pointF8 = pointFC8;
                    obj3 = objA3;
                    PointF pointF9 = pointFC7;
                    if (qwnVar.q() == 3) {
                        qwnVar.i();
                        float fA3 = 0.0f;
                        float fA4 = 0.0f;
                        float fA5 = 0.0f;
                        float fA6 = 0.0f;
                        while (qwnVar.o()) {
                            int iC = qwnVar.c(b);
                            if (iC == 0) {
                                pointF = pointF9;
                                if (qwnVar.q() == 7) {
                                    fA5 = (float) qwnVar.a();
                                    pointF9 = pointF;
                                    fA3 = fA5;
                                } else {
                                    qwnVar.h();
                                    fA3 = (float) qwnVar.a();
                                    fA5 = qwnVar.q() == 7 ? (float) qwnVar.a() : fA3;
                                    qwnVar.j();
                                    pointF9 = pointF;
                                }
                            } else if (iC != 1) {
                                qwnVar.n();
                            } else if (qwnVar.q() == 7) {
                                fA6 = (float) qwnVar.a();
                                pointF9 = pointF9;
                                fA4 = fA6;
                            } else {
                                pointF = pointF9;
                                qwnVar.h();
                                fA4 = (float) qwnVar.a();
                                fA6 = qwnVar.q() == 7 ? (float) qwnVar.a() : fA4;
                                qwnVar.j();
                                pointF9 = pointF;
                            }
                        }
                        pointF4 = new PointF(fA3, fA4);
                        pointF5 = new PointF(fA5, fA6);
                        qwnVar.k();
                        pointFC7 = pointF9;
                    } else {
                        pointFC7 = qvp.c(qwnVar, f);
                    }
                    pointFC8 = pointF8;
                    z6 = z4;
                    objA3 = obj3;
                    break;
                case 4:
                    if (qwnVar.q() == 3) {
                        qwnVar.i();
                        float fA7 = 0.0f;
                        float fA8 = 0.0f;
                        float fA9 = 0.0f;
                        float fA10 = 0.0f;
                        while (qwnVar.o()) {
                            boolean z7 = z6;
                            int iC2 = qwnVar.c(b);
                            if (iC2 != 0) {
                                obj4 = objA3;
                                if (iC2 != 1) {
                                    qwnVar.n();
                                } else if (qwnVar.q() == 7) {
                                    fA10 = (float) qwnVar.a();
                                    pointFC7 = pointFC7;
                                    fA8 = fA10;
                                } else {
                                    pointF3 = pointFC7;
                                    qwnVar.h();
                                    fA8 = (float) qwnVar.a();
                                    if (qwnVar.q() == 7) {
                                        pointF2 = pointFC8;
                                        fA10 = (float) qwnVar.a();
                                    } else {
                                        pointF2 = pointFC8;
                                        fA10 = fA8;
                                    }
                                    qwnVar.j();
                                    pointFC8 = pointF2;
                                    pointFC7 = pointF3;
                                }
                            } else {
                                pointF2 = pointFC8;
                                obj4 = objA3;
                                pointF3 = pointFC7;
                                if (qwnVar.q() == 7) {
                                    fA9 = (float) qwnVar.a();
                                    pointFC8 = pointF2;
                                    pointFC7 = pointF3;
                                    fA7 = fA9;
                                } else {
                                    qwnVar.h();
                                    fA7 = (float) qwnVar.a();
                                    fA9 = qwnVar.q() == 7 ? (float) qwnVar.a() : fA7;
                                    qwnVar.j();
                                    pointFC8 = pointF2;
                                    pointFC7 = pointF3;
                                }
                            }
                            z6 = z7;
                            objA3 = obj4;
                        }
                        z4 = z6;
                        obj3 = objA3;
                        PointF pointF10 = pointFC7;
                        PointF pointF11 = new PointF(fA7, fA8);
                        PointF pointF12 = new PointF(fA9, fA10);
                        qwnVar.k();
                        pointF7 = pointF12;
                        pointF6 = pointF11;
                        pointFC7 = pointF10;
                        z6 = z4;
                        objA3 = obj3;
                        break;
                    } else {
                        obj3 = objA3;
                        pointFC8 = qvp.c(qwnVar, f);
                        objA3 = obj3;
                    }
                case 5:
                    if (qwnVar.b() != 1) {
                        z6 = false;
                        break;
                    } else {
                        z6 = true;
                        break;
                    }
                case 6:
                    pointFC5 = qvp.c(qwnVar, f);
                    break;
                case 7:
                    pointFC6 = qvp.c(qwnVar, f);
                    break;
                default:
                    z3 = z6;
                    qwnVar.n();
                    z6 = z3;
                    break;
            }
        }
        boolean z8 = z6;
        PointF pointF13 = pointFC7;
        PointF pointF14 = pointFC8;
        Object obj5 = objA3;
        qwnVar.k();
        if (z8) {
            interpolator = c;
            obj2 = obj5;
        } else {
            if (pointF13 != null && pointF14 != null) {
                interpolatorB2 = b(pointF13, pointF14);
            } else {
                if (pointF4 != null && pointF5 != null && pointF6 != null && pointF7 != null) {
                    interpolatorB3 = b(pointF4, pointF6);
                    interpolatorB4 = b(pointF5, pointF7);
                    obj2 = objA4;
                    interpolator = null;
                    qxa qxaVar2 = interpolatorB3 == null ? new qxa(qnmVar, obj5, obj2, interpolatorB3, interpolatorB4, fA2) : new qxa(qnmVar, obj5, obj2, interpolator, fA2, (Float) null);
                    qxaVar2.m = pointFC5;
                    qxaVar2.n = pointFC6;
                    return qxaVar2;
                }
                interpolatorB2 = c;
            }
            interpolator = interpolatorB2;
            obj2 = objA4;
        }
        interpolatorB3 = null;
        interpolatorB4 = null;
        if (interpolatorB3 == null) {
        }
        qxaVar2.m = pointFC5;
        qxaVar2.n = pointFC6;
        return qxaVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static Interpolator b(PointF pointF, PointF pointF2) {
        pointF.x = qwu.a(pointF.x, -1.0f, 1.0f);
        pointF.y = qwu.a(pointF.y, -100.0f, 100.0f);
        pointF2.x = qwu.a(pointF2.x, -1.0f, 1.0f);
        pointF2.y = qwu.a(pointF2.y, -100.0f, 100.0f);
        float f = pointF.x;
        float f2 = pointF.y;
        float f3 = pointF2.x;
        float f4 = pointF2.y;
        ThreadLocal threadLocal = qwz.a;
        try {
            return new PathInterpolator(pointF.x, pointF.y, pointF2.x, pointF2.y);
        } catch (IllegalArgumentException e) {
            return "The Path cannot loop back on itself.".equals(e.getMessage()) ? new PathInterpolator(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
        }
    }
}
