package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class qow implements qpq, qpg, qpa {
    protected final quh a;
    final Paint b;
    float c;
    private final qof h;
    private final float[] j;
    private final qpv k;
    private final qpv l;
    private final List m;
    private final qpv n;
    private qpv o;
    private qpv p;
    private qpy q;
    private final PathMeasure d = new PathMeasure();
    private final Path e = new Path();
    private final Path f = new Path();
    private final RectF g = new RectF();
    private final List i = new ArrayList();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qow(qof qofVar, quh quhVar, Paint.Cap cap, Paint.Join join, float f, qtb qtbVar, qsz qszVar, List list, qsz qszVar2) {
        qou qouVar = new qou(1);
        this.b = qouVar;
        this.c = 0.0f;
        this.h = qofVar;
        this.a = quhVar;
        qouVar.setStyle(Paint.Style.STROKE);
        qouVar.setStrokeCap(cap);
        qouVar.setStrokeJoin(join);
        qouVar.setStrokeMiter(f);
        this.l = qtbVar.a();
        this.k = qszVar.a();
        if (qszVar2 == null) {
            this.n = null;
        } else {
            this.n = qszVar2.a();
        }
        this.m = new ArrayList(list.size());
        this.j = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.m.add(((qsz) list.get(i)).a());
        }
        quhVar.k(this.l);
        quhVar.k(this.k);
        for (int i2 = 0; i2 < this.m.size(); i2++) {
            quhVar.k((qpv) this.m.get(i2));
        }
        qpv qpvVar = this.n;
        if (qpvVar != null) {
            quhVar.k(qpvVar);
        }
        this.l.h(this);
        this.k.h(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            ((qpv) this.m.get(i3)).h(this);
        }
        qpv qpvVar2 = this.n;
        if (qpvVar2 != null) {
            qpvVar2.h(this);
        }
        if (quhVar.i() != null) {
            qpv qpvVarA = quhVar.i().a.a();
            this.p = qpvVarA;
            qpvVarA.h(this);
            quhVar.k(this.p);
        }
        if (quhVar.j() != null) {
            this.q = new qpy(this, quhVar, quhVar.j());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qsu
    public void a(Object obj, qxc qxcVar) {
        qpy qpyVar;
        qpy qpyVar2;
        qpy qpyVar3;
        qpy qpyVar4;
        qpy qpyVar5;
        if (obj == qok.d) {
            this.l.d = qxcVar;
            return;
        }
        if (obj == qok.s) {
            this.k.d = qxcVar;
            return;
        }
        if (obj == qok.K) {
            qpv qpvVar = this.o;
            if (qpvVar != null) {
                this.a.m(qpvVar);
            }
            if (qxcVar == null) {
                this.o = null;
                return;
            }
            qqn qqnVar = new qqn(qxcVar);
            this.o = qqnVar;
            qqnVar.h(this);
            this.a.k(this.o);
            return;
        }
        if (obj == qok.j) {
            qpv qpvVar2 = this.p;
            if (qpvVar2 != null) {
                qpvVar2.d = qxcVar;
                return;
            }
            qqn qqnVar2 = new qqn(qxcVar);
            this.p = qqnVar2;
            qqnVar2.h(this);
            this.a.k(this.p);
            return;
        }
        if (obj == qok.e && (qpyVar5 = this.q) != null) {
            qpyVar5.b(qxcVar);
            return;
        }
        if (obj == qok.G && (qpyVar4 = this.q) != null) {
            qpyVar4.f(qxcVar);
            return;
        }
        if (obj == qok.H && (qpyVar3 = this.q) != null) {
            qpyVar3.c(qxcVar);
            return;
        }
        if (obj == qok.I && (qpyVar2 = this.q) != null) {
            qpyVar2.e(qxcVar);
        } else {
            if (obj != qok.J || (qpyVar = this.q) == null) {
                return;
            }
            qpyVar.g(qxcVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01f2  */
    @Override // defpackage.qpa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(Canvas canvas, Matrix matrix, int i) {
        float[] fArr = (float[]) qwz.a.get();
        boolean z = false;
        float f = 0.0f;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 37394.73f;
        fArr[3] = 39575.234f;
        matrix.mapPoints(fArr);
        if (fArr[0] == fArr[2] || fArr[1] == fArr[3]) {
            qnc.a();
            return;
        }
        qqb qqbVar = (qqb) this.l;
        float fK = qqbVar.k(qqbVar.d(), qqbVar.b());
        Paint paint = this.b;
        float f2 = (i / 255.0f) * fK;
        float f3 = 100.0f;
        paint.setAlpha(qwu.e((int) ((f2 / 100.0f) * 255.0f)));
        paint.setStrokeWidth(((qpz) this.k).k() * qwz.c(matrix));
        if (paint.getStrokeWidth() <= 0.0f) {
            qnc.a();
            return;
        }
        List list = this.m;
        if (list.isEmpty()) {
            qnc.a();
        } else {
            float fC = qwz.c(matrix);
            for (int i2 = 0; i2 < list.size(); i2++) {
                float[] fArr2 = this.j;
                float fFloatValue = ((Float) ((qpv) list.get(i2)).e()).floatValue();
                fArr2[i2] = fFloatValue;
                if (i2 % 2 == 0) {
                    if (fFloatValue < 1.0f) {
                        fArr2[i2] = 1.0f;
                        fFloatValue = 1.0f;
                    }
                } else if (fFloatValue < 0.1f) {
                    fArr2[i2] = 0.1f;
                    fFloatValue = 0.1f;
                }
                fArr2[i2] = fFloatValue * fC;
            }
            qpv qpvVar = this.n;
            paint.setPathEffect(new DashPathEffect(this.j, qpvVar == null ? 0.0f : ((Float) qpvVar.e()).floatValue() * fC));
            qnc.a();
        }
        qpv qpvVar2 = this.o;
        if (qpvVar2 != null) {
            paint.setColorFilter((ColorFilter) qpvVar2.e());
        }
        qpv qpvVar3 = this.p;
        if (qpvVar3 != null) {
            float fFloatValue2 = ((Float) qpvVar3.e()).floatValue();
            if (fFloatValue2 == 0.0f) {
                paint.setMaskFilter(null);
            } else if (fFloatValue2 != this.c) {
                paint.setMaskFilter(this.a.h(fFloatValue2));
            }
            this.c = fFloatValue2;
        }
        qpy qpyVar = this.q;
        if (qpyVar != null) {
            qpyVar.a(paint);
        }
        int i3 = 0;
        while (true) {
            List list2 = this.i;
            if (i3 >= list2.size()) {
                qnc.a();
                return;
            }
            qov qovVar = (qov) list2.get(i3);
            qpp qppVar = qovVar.b;
            if (qppVar != null) {
                Path path = this.e;
                path.reset();
                List list3 = qovVar.a;
                int size = list3.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    } else {
                        path.addPath(((qpi) list3.get(size)).i(), matrix);
                    }
                }
                float fFloatValue3 = ((Float) qppVar.b.e()).floatValue() / f3;
                float fFloatValue4 = ((Float) qppVar.c.e()).floatValue() / f3;
                float fFloatValue5 = ((Float) qppVar.d.e()).floatValue() / 360.0f;
                if (fFloatValue3 >= 0.01f || fFloatValue4 <= 0.99f) {
                    PathMeasure pathMeasure = this.d;
                    pathMeasure.setPath(path, z);
                    float length = pathMeasure.getLength();
                    while (pathMeasure.nextContour()) {
                        length += pathMeasure.getLength();
                    }
                    float f4 = fFloatValue5 * length;
                    float f5 = (fFloatValue3 * length) + f4;
                    float fMin = Math.min((fFloatValue4 * length) + f4, (f5 + length) - 1.0f);
                    int size2 = list3.size() - 1;
                    float f6 = f;
                    while (size2 >= 0) {
                        Path path2 = this.f;
                        path2.set(((qpi) list3.get(size2)).i());
                        path2.transform(matrix);
                        pathMeasure.setPath(path2, z);
                        float length2 = pathMeasure.getLength();
                        float f7 = f6 + length2;
                        if (fMin > length) {
                            float f8 = fMin - length;
                            if (f8 < f7 && f6 < f8) {
                                qwz.e(path2, f5 > length ? (f5 - length) / length2 : 0.0f, Math.min(f8 / length2, 1.0f), 0.0f);
                                canvas.drawPath(path2, paint);
                            } else if (f7 >= f5 && f6 <= fMin) {
                                if (f7 > fMin || f5 >= f6) {
                                    float f9 = f5 < f6 ? 0.0f : (f5 - f6) / length2;
                                    float f10 = fMin > f7 ? 1.0f : (fMin - f6) / length2;
                                    f = 0.0f;
                                    qwz.e(path2, f9, f10, 0.0f);
                                    canvas.drawPath(path2, paint);
                                } else {
                                    canvas.drawPath(path2, paint);
                                }
                            }
                            f = 0.0f;
                        }
                        size2--;
                        f6 = f7;
                        z = false;
                    }
                    qnc.a();
                } else {
                    canvas.drawPath(path, paint);
                    qnc.a();
                }
            } else {
                Path path3 = this.e;
                path3.reset();
                List list4 = qovVar.a;
                int size3 = list4.size();
                while (true) {
                    size3--;
                    if (size3 < 0) {
                        break;
                    } else {
                        path3.addPath(((qpi) list4.get(size3)).i(), matrix);
                    }
                }
                qnc.a();
                canvas.drawPath(path3, paint);
                qnc.a();
            }
            i3++;
            z = false;
            f3 = 100.0f;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qpa
    public final void c(RectF rectF, Matrix matrix, boolean z) {
        Path path = this.e;
        path.reset();
        int i = 0;
        while (true) {
            List list = this.i;
            if (i >= list.size()) {
                RectF rectF2 = this.g;
                path.computeBounds(rectF2, false);
                float fK = ((qpz) this.k).k() / 2.0f;
                rectF2.set(rectF2.left - fK, rectF2.top - fK, rectF2.right + fK, rectF2.bottom + fK);
                rectF.set(rectF2);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                qnc.a();
                return;
            }
            qov qovVar = (qov) list.get(i);
            int i2 = 0;
            while (true) {
                List list2 = qovVar.a;
                if (i2 < list2.size()) {
                    path.addPath(((qpi) list2.get(i2)).i(), matrix);
                    i2++;
                }
            }
            i++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qpq
    public final void d() {
        this.h.invalidateSelf();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qsu
    public final void e(qst qstVar, int i, List list, qst qstVar2) {
        qwu.d(qstVar, i, list, qstVar2, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qoy
    public final void f(List list, List list2) {
        qov qovVar = null;
        qpp qppVar = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            qoy qoyVar = (qoy) list.get(size);
            if (qoyVar instanceof qpp) {
                qpp qppVar2 = (qpp) qoyVar;
                if (qppVar2.e == 2) {
                    qppVar = qppVar2;
                }
            }
        }
        if (qppVar != null) {
            qppVar.a(this);
        }
        int size2 = list2.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            qoy qoyVar2 = (qoy) list2.get(size2);
            if (qoyVar2 instanceof qpp) {
                qpp qppVar3 = (qpp) qoyVar2;
                if (qppVar3.e == 2) {
                    if (qovVar != null) {
                        this.i.add(qovVar);
                    }
                    qov qovVar2 = new qov(qppVar3);
                    qppVar3.a(this);
                    qovVar = qovVar2;
                }
            }
            if (qoyVar2 instanceof qpi) {
                if (qovVar == null) {
                    qovVar = new qov(qppVar);
                }
                qovVar.a.add((qpi) qoyVar2);
            }
        }
        if (qovVar != null) {
            this.i.add(qovVar);
        }
    }
}
