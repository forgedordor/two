package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class quh implements qpa, qpq, qsu {
    final Matrix a;
    final qof b;
    final qul c;
    public qpz d;
    public quh e;
    public quh f;
    final qqm g;
    float h;
    BlurMaskFilter i;
    private final Path j = new Path();
    private final Matrix k = new Matrix();
    private final Matrix l = new Matrix();
    private final Paint m = new qou(1);
    private final Paint n = new qou(PorterDuff.Mode.DST_IN, null);
    private final Paint o = new qou(PorterDuff.Mode.DST_OUT, null);
    private final Paint p;
    private final Paint q;
    private final RectF r;
    private final RectF s;
    private final RectF t;
    private final RectF u;
    private final RectF v;
    private qqd w;
    private List x;
    private final List y;
    private boolean z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public quh(qof qofVar, qul qulVar) {
        qou qouVar = new qou(1);
        this.p = qouVar;
        this.q = new qou(PorterDuff.Mode.CLEAR);
        this.r = new RectF();
        this.s = new RectF();
        this.t = new RectF();
        this.u = new RectF();
        this.v = new RectF();
        this.a = new Matrix();
        this.y = new ArrayList();
        this.z = true;
        this.h = 0.0f;
        this.b = qofVar;
        this.c = qulVar;
        String str = qulVar.c;
        if (qulVar.x == 3) {
            qouVar.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        } else {
            qouVar.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        }
        qqm qqmVar = new qqm(qulVar.h);
        this.g = qqmVar;
        qqmVar.d(this);
        List list = qulVar.g;
        if (list != null && !list.isEmpty()) {
            qqd qqdVar = new qqd(qulVar.g);
            this.w = qqdVar;
            Iterator it = qqdVar.a.iterator();
            while (it.hasNext()) {
                ((qpv) it.next()).h(this);
            }
            for (qpv qpvVar : this.w.b) {
                k(qpvVar);
                qpvVar.h(this);
            }
        }
        if (this.c.s.isEmpty()) {
            p(true);
            return;
        }
        qpz qpzVar = new qpz(this.c.s);
        this.d = qpzVar;
        qpzVar.b = true;
        qpzVar.h(new qpq() { // from class: qug
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.qpq
            public final void d() {
                quh quhVar = this.a;
                quhVar.p(quhVar.d.k() == 1.0f);
            }
        });
        p(((Float) this.d.e()).floatValue() == 1.0f);
        k(this.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void s() {
        if (this.x != null) {
            return;
        }
        if (this.f == null) {
            this.x = Collections.EMPTY_LIST;
            return;
        }
        this.x = new ArrayList();
        for (quh quhVar = this.f; quhVar != null; quhVar = quhVar.f) {
            this.x.add(quhVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void t(Canvas canvas) {
        RectF rectF = this.r;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.q);
        qnc.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void u() {
        this.b.invalidateSelf();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void v() {
        qoq qoqVar = this.b.a.a;
        String str = this.c.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qsu
    public void a(Object obj, qxc qxcVar) {
        this.g.e(obj, qxcVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010f  */
    @Override // defpackage.qpa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas, Matrix matrix, int i) throws Throwable {
        Throwable th;
        float f;
        Integer num;
        if (this.z) {
            qul qulVar = this.c;
            if (!qulVar.t) {
                s();
                Matrix matrix2 = this.k;
                matrix2.reset();
                matrix2.set(matrix);
                int size = this.x.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    } else {
                        matrix2.preConcat(((quh) this.x.get(size)).g.a());
                    }
                }
                qnc.a();
                qqm qqmVar = this.g;
                qpv qpvVar = qqmVar.e;
                int iIntValue = 100;
                if (qpvVar != null && (num = (Integer) qpvVar.e()) != null) {
                    iIntValue = num.intValue();
                }
                int i2 = (int) ((((i / 255.0f) * iIntValue) / 100.0f) * 255.0f);
                if (!r() && !q()) {
                    matrix2.preConcat(qqmVar.a());
                    l(canvas, matrix2, i2);
                    qnc.a();
                    qnc.a();
                    v();
                    return;
                }
                RectF rectF = this.r;
                c(rectF, matrix2, false);
                int i3 = 3;
                if (r() && qulVar.x != 3) {
                    RectF rectF2 = this.u;
                    rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
                    this.e.c(rectF2, matrix, true);
                    if (!rectF.intersect(rectF2)) {
                        rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                }
                matrix2.preConcat(qqmVar.a());
                RectF rectF3 = this.t;
                rectF3.set(0.0f, 0.0f, 0.0f, 0.0f);
                int i4 = 2;
                if (q()) {
                    int size2 = this.w.c.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 < size2) {
                            qts qtsVar = (qts) this.w.c.get(i5);
                            th = null;
                            Path path = (Path) ((qpv) this.w.a.get(i5)).e();
                            if (path != null) {
                                Path path2 = this.j;
                                path2.set(path);
                                path2.transform(matrix2);
                                int i6 = qtsVar.d;
                                int i7 = i6 - 1;
                                if (i6 == 0) {
                                    throw null;
                                }
                                if (i7 != 0) {
                                    if (i7 == 1) {
                                        break;
                                    }
                                    if (i7 != 2) {
                                        if (i7 == i3) {
                                            break;
                                        }
                                        RectF rectF4 = this.v;
                                        path2.computeBounds(rectF4, false);
                                        if (i5 != 0) {
                                            rectF3.set(rectF4);
                                        } else {
                                            rectF3.set(Math.min(rectF3.left, rectF4.left), Math.min(rectF3.top, rectF4.top), Math.max(rectF3.right, rectF4.right), Math.max(rectF3.bottom, rectF4.bottom));
                                        }
                                    }
                                }
                                if (qtsVar.c) {
                                    break;
                                }
                                RectF rectF42 = this.v;
                                path2.computeBounds(rectF42, false);
                                if (i5 != 0) {
                                }
                            }
                            i5++;
                            i3 = 3;
                        } else {
                            th = null;
                            if (!rectF.intersect(rectF3)) {
                                f = 0.0f;
                                rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                        }
                    }
                    f = 0.0f;
                } else {
                    f = 0.0f;
                    th = null;
                }
                RectF rectF5 = this.s;
                rectF5.set(f, f, canvas.getWidth(), canvas.getHeight());
                Matrix matrix3 = this.l;
                canvas.getMatrix(matrix3);
                if (!matrix3.isIdentity()) {
                    matrix3.invert(matrix3);
                    matrix3.mapRect(rectF5);
                }
                if (!rectF.intersect(rectF5)) {
                    rectF.set(f, f, f, f);
                }
                qnc.a();
                if (rectF.width() >= 1.0f && rectF.height() >= 1.0f) {
                    Paint paint = this.m;
                    paint.setAlpha(255);
                    qwz.g(canvas, rectF, paint);
                    qnc.a();
                    t(canvas);
                    l(canvas, matrix2, i2);
                    qnc.a();
                    if (q()) {
                        Paint paint2 = this.n;
                        qwz.g(canvas, rectF, paint2);
                        if (Build.VERSION.SDK_INT < 28) {
                            t(canvas);
                        }
                        qnc.a();
                        int i8 = 0;
                        while (i8 < this.w.c.size()) {
                            qts qtsVar2 = (qts) this.w.c.get(i8);
                            qpv qpvVar2 = (qpv) this.w.a.get(i8);
                            qpv qpvVar3 = (qpv) this.w.b.get(i8);
                            int i9 = qtsVar2.d;
                            int i10 = i9 - 1;
                            if (i9 == 0) {
                                throw th;
                            }
                            if (i10 != 0) {
                                if (i10 == 1) {
                                    if (i8 == 0) {
                                        paint.setColor(-16777216);
                                        paint.setAlpha(255);
                                        canvas.drawRect(rectF, paint);
                                        i8 = 0;
                                    }
                                    if (qtsVar2.c) {
                                        Paint paint3 = this.o;
                                        qwz.g(canvas, rectF, paint3);
                                        canvas.drawRect(rectF, paint);
                                        paint3.setAlpha((int) (((Integer) qpvVar3.e()).intValue() * 2.55f));
                                        Path path3 = (Path) qpvVar2.e();
                                        Path path4 = this.j;
                                        path4.set(path3);
                                        path4.transform(matrix2);
                                        canvas.drawPath(path4, paint3);
                                        canvas.restore();
                                    } else {
                                        Path path5 = (Path) qpvVar2.e();
                                        Path path6 = this.j;
                                        path6.set(path5);
                                        path6.transform(matrix2);
                                        canvas.drawPath(path6, this.o);
                                    }
                                } else if (i10 != i4) {
                                    if (i10 == 3 && !this.w.a.isEmpty()) {
                                        int i11 = 0;
                                        while (true) {
                                            if (i11 >= this.w.c.size()) {
                                                paint.setAlpha(255);
                                                canvas.drawRect(rectF, paint);
                                                break;
                                            } else if (((qts) this.w.c.get(i11)).d != 4) {
                                                break;
                                            } else {
                                                i11++;
                                            }
                                        }
                                    }
                                } else if (qtsVar2.c) {
                                    qwz.g(canvas, rectF, paint2);
                                    canvas.drawRect(rectF, paint);
                                    Paint paint4 = this.o;
                                    paint4.setAlpha((int) (((Integer) qpvVar3.e()).intValue() * 2.55f));
                                    Path path7 = (Path) qpvVar2.e();
                                    Path path8 = this.j;
                                    path8.set(path7);
                                    path8.transform(matrix2);
                                    canvas.drawPath(path8, paint4);
                                    canvas.restore();
                                } else {
                                    qwz.g(canvas, rectF, paint2);
                                    Path path9 = (Path) qpvVar2.e();
                                    Path path10 = this.j;
                                    path10.set(path9);
                                    path10.transform(matrix2);
                                    paint.setAlpha((int) (((Integer) qpvVar3.e()).intValue() * 2.55f));
                                    canvas.drawPath(path10, paint);
                                    canvas.restore();
                                }
                            } else if (qtsVar2.c) {
                                qwz.g(canvas, rectF, paint);
                                canvas.drawRect(rectF, paint);
                                Path path11 = (Path) qpvVar2.e();
                                Path path12 = this.j;
                                path12.set(path11);
                                path12.transform(matrix2);
                                paint.setAlpha((int) (((Integer) qpvVar3.e()).intValue() * 2.55f));
                                canvas.drawPath(path12, this.o);
                                canvas.restore();
                            } else {
                                Path path13 = (Path) qpvVar2.e();
                                Path path14 = this.j;
                                path14.set(path13);
                                path14.transform(matrix2);
                                paint.setAlpha((int) (((Integer) qpvVar3.e()).intValue() * 2.55f));
                                canvas.drawPath(path14, paint);
                            }
                            i8++;
                            i4 = 2;
                        }
                        canvas.restore();
                        qnc.a();
                    }
                    if (r()) {
                        qwz.g(canvas, rectF, this.p);
                        qnc.a();
                        t(canvas);
                        this.e.b(canvas, matrix, i2);
                        canvas.restore();
                        qnc.a();
                        qnc.a();
                    }
                    canvas.restore();
                    qnc.a();
                }
                qnc.a();
                v();
                return;
            }
        }
        qnc.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qpa
    public void c(RectF rectF, Matrix matrix, boolean z) {
        this.r.set(0.0f, 0.0f, 0.0f, 0.0f);
        s();
        Matrix matrix2 = this.a;
        matrix2.set(matrix);
        if (z) {
            List list = this.x;
            if (list != null) {
                int size = list.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    } else {
                        matrix2.preConcat(((quh) this.x.get(size)).g.a());
                    }
                }
            } else {
                quh quhVar = this.f;
                if (quhVar != null) {
                    matrix2.preConcat(quhVar.g.a());
                }
            }
        }
        matrix2.preConcat(this.g.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qpq
    public final void d() {
        u();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qsu
    public final void e(qst qstVar, int i, List list, qst qstVar2) {
        quh quhVar = this.e;
        if (quhVar != null) {
            qst qstVarB = qstVar2.b(quhVar.g());
            if (qstVar.d(this.e.g(), i)) {
                list.add(qstVarB.c(this.e));
            }
            if (qstVar.f(g(), i)) {
                this.e.n(qstVar, qstVar.a(this.e.g(), i) + i, list, qstVarB);
            }
        }
        if (qstVar.e(g(), i)) {
            if (!"__container".equals(g())) {
                qstVar2 = qstVar2.b(g());
                if (qstVar.d(g(), i)) {
                    list.add(qstVar2.c(this));
                }
            }
            if (qstVar.f(g(), i)) {
                n(qstVar, i + qstVar.a(g(), i), list, qstVar2);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qoy
    public final String g() {
        return this.c.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final BlurMaskFilter h(float f) {
        if (this.h == f) {
            return this.i;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.i = blurMaskFilter;
        this.h = f;
        return blurMaskFilter;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qtm i() {
        return this.c.u;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qvg j() {
        return this.c.v;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(qpv qpvVar) {
        if (qpvVar == null) {
            return;
        }
        this.y.add(qpvVar);
    }

    public abstract void l(Canvas canvas, Matrix matrix, int i);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m(qpv qpvVar) {
        this.y.remove(qpvVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void o(float f) {
        qqm qqmVar = this.g;
        qpv qpvVar = qqmVar.e;
        if (qpvVar != null) {
            qpvVar.j(f);
        }
        qpv qpvVar2 = qqmVar.h;
        if (qpvVar2 != null) {
            qpvVar2.j(f);
        }
        qpv qpvVar3 = qqmVar.i;
        if (qpvVar3 != null) {
            qpvVar3.j(f);
        }
        qpv qpvVar4 = qqmVar.a;
        if (qpvVar4 != null) {
            qpvVar4.j(f);
        }
        qpv qpvVar5 = qqmVar.b;
        if (qpvVar5 != null) {
            qpvVar5.j(f);
        }
        qpv qpvVar6 = qqmVar.c;
        if (qpvVar6 != null) {
            qpvVar6.j(f);
        }
        qpv qpvVar7 = qqmVar.d;
        if (qpvVar7 != null) {
            qpvVar7.j(f);
        }
        qpz qpzVar = qqmVar.f;
        if (qpzVar != null) {
            qpzVar.j(f);
        }
        qpz qpzVar2 = qqmVar.g;
        if (qpzVar2 != null) {
            qpzVar2.j(f);
        }
        int i = 0;
        if (this.w != null) {
            for (int i2 = 0; i2 < this.w.a.size(); i2++) {
                ((qpv) this.w.a.get(i2)).j(f);
            }
        }
        qpz qpzVar3 = this.d;
        if (qpzVar3 != null) {
            qpzVar3.j(f);
        }
        quh quhVar = this.e;
        if (quhVar != null) {
            quhVar.o(f);
        }
        while (true) {
            List list = this.y;
            if (i >= list.size()) {
                return;
            }
            ((qpv) list.get(i)).j(f);
            i++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void p(boolean z) {
        if (z != this.z) {
            this.z = z;
            u();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean q() {
        qqd qqdVar = this.w;
        return (qqdVar == null || qqdVar.a.isEmpty()) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean r() {
        return this.e != null;
    }

    @Override // defpackage.qoy
    public final void f(List list, List list2) {
    }

    public void n(qst qstVar, int i, List list, qst qstVar2) {
    }
}
