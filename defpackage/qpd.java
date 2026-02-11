package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qpd implements qpa, qpq, qpg {
    float a;
    private final String b;
    private final boolean c;
    private final quh d;
    private final ctz e = new ctz();
    private final ctz f = new ctz();
    private final Path g;
    private final Paint h;
    private final RectF i;
    private final List j;
    private final qpv k;
    private final qpv l;
    private final qpv m;
    private final qpv n;
    private qpv o;
    private qqn p;
    private final qof q;
    private final int r;
    private qpv s;
    private qpy t;
    private final int u;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qpd(qof qofVar, qnm qnmVar, quh quhVar, qtq qtqVar) {
        Path path = new Path();
        this.g = path;
        this.h = new qou(1);
        this.i = new RectF();
        this.j = new ArrayList();
        this.a = 0.0f;
        this.d = quhVar;
        this.b = qtqVar.f;
        this.c = qtqVar.g;
        this.q = qofVar;
        this.u = qtqVar.h;
        path.setFillType(qtqVar.a);
        this.r = (int) (qnmVar.a() / 32.0f);
        qpv qpvVarA = qtqVar.b.a();
        this.k = qpvVarA;
        qpvVarA.h(this);
        quhVar.k(qpvVarA);
        qpv qpvVarA2 = qtqVar.c.a();
        this.l = qpvVarA2;
        qpvVarA2.h(this);
        quhVar.k(qpvVarA2);
        qpv qpvVarA3 = qtqVar.d.a();
        this.m = qpvVarA3;
        qpvVarA3.h(this);
        quhVar.k(qpvVarA3);
        qpv qpvVarA4 = qtqVar.e.a();
        this.n = qpvVarA4;
        qpvVarA4.h(this);
        quhVar.k(qpvVarA4);
        if (quhVar.i() != null) {
            qpv qpvVarA5 = quhVar.i().a.a();
            this.s = qpvVarA5;
            qpvVarA5.h(this);
            quhVar.k(this.s);
        }
        if (quhVar.j() != null) {
            this.t = new qpy(this, quhVar, quhVar.j());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int h() {
        float f = this.m.c;
        float f2 = this.r;
        int iRound = Math.round(f * f2);
        int iRound2 = Math.round(this.n.c * f2);
        int iRound3 = Math.round(this.k.c * f2);
        int i = iRound != 0 ? iRound * 527 : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int[] i(int[] iArr) {
        qqn qqnVar = this.p;
        if (qqnVar != null) {
            Integer[] numArr = (Integer[]) qqnVar.e();
            int length = iArr.length;
            int length2 = numArr.length;
            int i = 0;
            if (length == length2) {
                while (i < iArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            } else {
                iArr = new int[length2];
                while (i < numArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            }
        }
        return iArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qsu
    public final void a(Object obj, qxc qxcVar) {
        qpy qpyVar;
        qpy qpyVar2;
        qpy qpyVar3;
        qpy qpyVar4;
        qpy qpyVar5;
        if (obj == qok.d) {
            this.l.d = qxcVar;
            return;
        }
        if (obj == qok.K) {
            qpv qpvVar = this.o;
            if (qpvVar != null) {
                this.d.m(qpvVar);
            }
            if (qxcVar == null) {
                this.o = null;
                return;
            }
            qqn qqnVar = new qqn(qxcVar);
            this.o = qqnVar;
            qqnVar.h(this);
            this.d.k(this.o);
            return;
        }
        if (obj == qok.L) {
            qqn qqnVar2 = this.p;
            if (qqnVar2 != null) {
                this.d.m(qqnVar2);
            }
            if (qxcVar == null) {
                this.p = null;
                return;
            }
            this.e.g();
            this.f.g();
            qqn qqnVar3 = new qqn(qxcVar);
            this.p = qqnVar3;
            qqnVar3.h(this);
            this.d.k(this.p);
            return;
        }
        if (obj == qok.j) {
            qpv qpvVar2 = this.s;
            if (qpvVar2 != null) {
                qpvVar2.d = qxcVar;
                return;
            }
            qqn qqnVar4 = new qqn(qxcVar);
            this.s = qqnVar4;
            qqnVar4.h(this);
            this.d.k(this.s);
            return;
        }
        if (obj == qok.e && (qpyVar5 = this.t) != null) {
            qpyVar5.b(qxcVar);
            return;
        }
        if (obj == qok.G && (qpyVar4 = this.t) != null) {
            qpyVar4.f(qxcVar);
            return;
        }
        if (obj == qok.H && (qpyVar3 = this.t) != null) {
            qpyVar3.c(qxcVar);
            return;
        }
        if (obj == qok.I && (qpyVar2 = this.t) != null) {
            qpyVar2.e(qxcVar);
        } else {
            if (obj != qok.J || (qpyVar = this.t) == null) {
                return;
            }
            qpyVar.g(qxcVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0119  */
    @Override // defpackage.qpa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas, Matrix matrix, int i) {
        Shader shader;
        float f;
        qpv qpvVar;
        qpv qpvVar2;
        qpy qpyVar;
        if (this.c) {
            return;
        }
        Path path = this.g;
        path.reset();
        int i2 = 0;
        while (true) {
            List list = this.j;
            if (i2 >= list.size()) {
                break;
            }
            path.addPath(((qpi) list.get(i2)).i(), matrix);
            i2++;
        }
        path.computeBounds(this.i, false);
        if (this.u != 1) {
            int iH = h();
            ctz ctzVar = this.f;
            long j = iH;
            shader = (RadialGradient) ctzVar.d(j);
            if (shader == null) {
                PointF pointF = (PointF) this.m.e();
                PointF pointF2 = (PointF) this.n.e();
                qtp qtpVar = (qtp) this.k.e();
                int[] iArrI = i(qtpVar.b);
                float[] fArr = qtpVar.a;
                float f2 = pointF.x;
                float f3 = pointF.y;
                f = 0.0f;
                float fHypot = (float) Math.hypot(pointF2.x - f2, pointF2.y - f3);
                if (fHypot <= 0.0f) {
                    fHypot = 0.001f;
                }
                RadialGradient radialGradient = new RadialGradient(f2, f3, fHypot, iArrI, fArr, Shader.TileMode.CLAMP);
                ctzVar.h(j, radialGradient);
                shader = radialGradient;
            }
            shader.setLocalMatrix(matrix);
            Paint paint = this.h;
            paint.setShader(shader);
            qpvVar = this.o;
            if (qpvVar != null) {
                paint.setColorFilter((ColorFilter) qpvVar.e());
            }
            qpvVar2 = this.s;
            if (qpvVar2 != null) {
                float fFloatValue = ((Float) qpvVar2.e()).floatValue();
                if (fFloatValue == f) {
                    paint.setMaskFilter(null);
                } else if (fFloatValue != this.a) {
                    paint.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
                }
                this.a = fFloatValue;
            }
            qpyVar = this.t;
            if (qpyVar != null) {
                qpyVar.a(paint);
            }
            paint.setAlpha(qwu.e((int) ((((i / 255.0f) * ((Integer) this.l.e()).intValue()) / 100.0f) * 255.0f)));
            canvas.drawPath(path, paint);
            qnc.a();
        }
        int iH2 = h();
        ctz ctzVar2 = this.e;
        long j2 = iH2;
        shader = (LinearGradient) ctzVar2.d(j2);
        if (shader == null) {
            PointF pointF3 = (PointF) this.m.e();
            PointF pointF4 = (PointF) this.n.e();
            qtp qtpVar2 = (qtp) this.k.e();
            LinearGradient linearGradient = new LinearGradient(pointF3.x, pointF3.y, pointF4.x, pointF4.y, i(qtpVar2.b), qtpVar2.a, Shader.TileMode.CLAMP);
            ctzVar2.h(j2, linearGradient);
            shader = linearGradient;
        }
        f = 0.0f;
        shader.setLocalMatrix(matrix);
        Paint paint2 = this.h;
        paint2.setShader(shader);
        qpvVar = this.o;
        if (qpvVar != null) {
        }
        qpvVar2 = this.s;
        if (qpvVar2 != null) {
        }
        qpyVar = this.t;
        if (qpyVar != null) {
        }
        paint2.setAlpha(qwu.e((int) ((((i / 255.0f) * ((Integer) this.l.e()).intValue()) / 100.0f) * 255.0f)));
        canvas.drawPath(path, paint2);
        qnc.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qpa
    public final void c(RectF rectF, Matrix matrix, boolean z) {
        Path path = this.g;
        path.reset();
        int i = 0;
        while (true) {
            List list = this.j;
            if (i >= list.size()) {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            } else {
                path.addPath(((qpi) list.get(i)).i(), matrix);
                i++;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qpq
    public final void d() {
        this.q.invalidateSelf();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qsu
    public final void e(qst qstVar, int i, List list, qst qstVar2) {
        qwu.d(qstVar, i, list, qstVar2, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qoy
    public final void f(List list, List list2) {
        for (int i = 0; i < list2.size(); i++) {
            qoy qoyVar = (qoy) list2.get(i);
            if (qoyVar instanceof qpi) {
                this.j.add((qpi) qoyVar);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qoy
    public final String g() {
        return this.b;
    }
}
