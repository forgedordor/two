package defpackage;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class quz {
    private static final qwl a = qwl.a("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa");
    private static final qwl b = qwl.a("k");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x016a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static qtj a(qwn qwnVar, qnm qnmVar) {
        qte qteVar;
        List list;
        qsz qszVar;
        int iQ = qwnVar.q();
        int i = 3;
        if (iQ == 3) {
            qwnVar.i();
        }
        qsz qszVar2 = null;
        qtc qtcVarA = null;
        qtk qtkVarB = null;
        qte qteVar2 = null;
        qsz qszVarC = null;
        qsz qszVarC2 = null;
        qtb qtbVarE = null;
        qsz qszVarC3 = null;
        qsz qszVarC4 = null;
        while (qwnVar.o()) {
            switch (qwnVar.c(a)) {
                case 0:
                    qwnVar.i();
                    while (qwnVar.o()) {
                        if (qwnVar.c(b) != 0) {
                            qwnVar.m();
                            qwnVar.n();
                        } else {
                            qtcVarA = qux.a(qwnVar, qnmVar);
                        }
                    }
                    qwnVar.k();
                    i = 3;
                    break;
                case 1:
                    qtkVarB = qux.b(qwnVar, qnmVar);
                    i = 3;
                    break;
                case 2:
                    qteVar2 = new qte(qva.h(qwnVar, qnmVar, qwb.a));
                    i = 3;
                    break;
                case 3:
                    qnmVar.e("Lottie doesn't support 3D layers.");
                    qsz qszVarC5 = qva.c(qwnVar, qnmVar, false);
                    list = qszVarC5.a;
                    if (list.isEmpty()) {
                        qszVar = qszVarC5;
                        if (((qxa) list.get(0)).b == null) {
                            Float fValueOf = Float.valueOf(0.0f);
                            list.set(0, new qxa(qnmVar, fValueOf, fValueOf, (Interpolator) null, 0.0f, Float.valueOf(qnmVar.k)));
                        }
                    } else {
                        Float fValueOf2 = Float.valueOf(0.0f);
                        qszVar = qszVarC5;
                        list.add(new qxa(qnmVar, fValueOf2, fValueOf2, (Interpolator) null, 0.0f, Float.valueOf(qnmVar.k)));
                    }
                    qszVar2 = qszVar;
                    i = 3;
                    break;
                case 4:
                    qsz qszVarC52 = qva.c(qwnVar, qnmVar, false);
                    list = qszVarC52.a;
                    if (list.isEmpty()) {
                    }
                    qszVar2 = qszVar;
                    i = 3;
                    break;
                case 5:
                    qtbVarE = qva.e(qwnVar, qnmVar);
                    break;
                case 6:
                    qszVarC3 = qva.c(qwnVar, qnmVar, false);
                    break;
                case 7:
                    qszVarC4 = qva.c(qwnVar, qnmVar, false);
                    break;
                case 8:
                    qszVarC = qva.c(qwnVar, qnmVar, false);
                    break;
                case 9:
                    qszVarC2 = qva.c(qwnVar, qnmVar, false);
                    break;
                default:
                    qwnVar.m();
                    qwnVar.n();
                    i = 3;
                    break;
            }
        }
        if (iQ == i) {
            qwnVar.k();
        }
        if (qtcVarA == null || (qtcVarA.c() && ((PointF) ((qxa) qtcVarA.a.get(0)).b).equals(0.0f, 0.0f))) {
            qtcVarA = null;
        }
        qtk qtkVar = (qtkVarB == null || (!(qtkVarB instanceof qtg) && qtkVarB.c() && ((PointF) ((qxa) qtkVarB.b().get(0)).b).equals(0.0f, 0.0f))) ? null : qtkVarB;
        qsz qszVar3 = (qszVar2 == null || (qszVar2.c() && ((Float) ((qxa) qszVar2.a.get(0)).b).floatValue() == 0.0f)) ? null : qszVar2;
        if (qteVar2 == null) {
            qteVar = null;
        } else {
            if (qteVar2.c()) {
                qxd qxdVar = (qxd) ((qxa) qteVar2.a.get(0)).b;
                if (qxdVar.a != 1.0f || qxdVar.b != 1.0f) {
                }
            }
            qteVar = qteVar2;
        }
        return new qtj(qtcVarA, qtkVar, qteVar, qszVar3, qtbVarE, qszVarC3, qszVarC4, (qszVarC == null || (qszVarC.c() && ((Float) ((qxa) qszVarC.a.get(0)).b).floatValue() == 0.0f)) ? null : qszVarC, (qszVarC2 == null || (qszVarC2.c() && ((Float) ((qxa) qszVarC2.a.get(0)).b).floatValue() == 0.0f)) ? null : qszVarC2);
    }
}
