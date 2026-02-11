package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qpk implements qpq, qpg, qpi {
    private final String c;
    private final boolean d;
    private final qof e;
    private final qpv f;
    private final qpv g;
    private final qpv h;
    private boolean k;
    private final Path a = new Path();
    private final RectF b = new RectF();
    private final qox i = new qox();
    private qpv j = null;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qpk(qof qofVar, quh quhVar, qtv qtvVar) {
        this.c = qtvVar.a;
        this.d = qtvVar.e;
        this.e = qofVar;
        qpv qpvVarA = qtvVar.b.a();
        this.f = qpvVarA;
        qpv qpvVarA2 = qtvVar.c.a();
        this.g = qpvVarA2;
        qpv qpvVarA3 = qtvVar.d.a();
        this.h = qpvVarA3;
        quhVar.k(qpvVarA);
        quhVar.k(qpvVarA2);
        quhVar.k(qpvVarA3);
        qpvVarA.h(this);
        qpvVarA2.h(this);
        qpvVarA3.h(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qsu
    public final void a(Object obj, qxc qxcVar) {
        qpv qpvVar;
        if (obj == qok.l) {
            qpvVar = this.g;
        } else if (obj == qok.n) {
            qpvVar = this.f;
        } else if (obj != qok.m) {
            return;
        } else {
            qpvVar = this.h;
        }
        qpvVar.d = qxcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qpq
    public final void d() {
        this.k = false;
        this.e.invalidateSelf();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qsu
    public final void e(qst qstVar, int i, List list, qst qstVar2) {
        qwu.d(qstVar, i, list, qstVar2, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    @Override // defpackage.qoy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(List list, List list2) {
        for (int i = 0; i < list.size(); i++) {
            qoy qoyVar = (qoy) list.get(i);
            if (qoyVar instanceof qpp) {
                qpp qppVar = (qpp) qoyVar;
                if (qppVar.e == 1) {
                    this.i.a(qppVar);
                    qppVar.a(this);
                } else if (qoyVar instanceof qpm) {
                    this.j = ((qpm) qoyVar).a;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qoy
    public final String g() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qpi
    public final Path i() {
        qpv qpvVar;
        if (this.k) {
            return this.a;
        }
        Path path = this.a;
        path.reset();
        if (this.d) {
            this.k = true;
            return path;
        }
        PointF pointF = (PointF) this.g.e();
        float f = pointF.x / 2.0f;
        float f2 = pointF.y / 2.0f;
        float fK = ((qpz) this.h).k();
        if (fK == 0.0f && (qpvVar = this.j) != null) {
            fK = Math.min(((Float) qpvVar.e()).floatValue(), Math.min(f, f2));
        }
        float fMin = Math.min(f, f2);
        if (fK > fMin) {
            fK = fMin;
        }
        PointF pointF2 = (PointF) this.f.e();
        path.moveTo(pointF2.x + f, (pointF2.y - f2) + fK);
        path.lineTo(pointF2.x + f, (pointF2.y + f2) - fK);
        if (fK > 0.0f) {
            float f3 = fK + fK;
            RectF rectF = this.b;
            rectF.set((pointF2.x + f) - f3, (pointF2.y + f2) - f3, pointF2.x + f, pointF2.y + f2);
            path.arcTo(rectF, 0.0f, 90.0f, false);
        }
        path.lineTo((pointF2.x - f) + fK, pointF2.y + f2);
        if (fK > 0.0f) {
            float f4 = fK + fK;
            RectF rectF2 = this.b;
            rectF2.set(pointF2.x - f, (pointF2.y + f2) - f4, (pointF2.x - f) + f4, pointF2.y + f2);
            path.arcTo(rectF2, 90.0f, 90.0f, false);
        }
        path.lineTo(pointF2.x - f, (pointF2.y - f2) + fK);
        if (fK > 0.0f) {
            float f5 = fK + fK;
            RectF rectF3 = this.b;
            rectF3.set(pointF2.x - f, pointF2.y - f2, (pointF2.x - f) + f5, (pointF2.y - f2) + f5);
            path.arcTo(rectF3, 180.0f, 90.0f, false);
        }
        path.lineTo((pointF2.x + f) - fK, pointF2.y - f2);
        if (fK > 0.0f) {
            float f6 = fK + fK;
            RectF rectF4 = this.b;
            rectF4.set((pointF2.x + f) - f6, pointF2.y - f2, pointF2.x + f, (pointF2.y - f2) + f6);
            path.arcTo(rectF4, 270.0f, 90.0f, false);
        }
        path.close();
        this.i.b(path);
        this.k = true;
        return path;
    }
}
