package defpackage;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qve {
    private static final qwl a = qwl.a("ty", "d");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v19, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r7v20, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r7v21, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r7v23, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r7v25, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:399:0x067f  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0751 A[LOOP:1: B:439:0x074b->B:441:0x0751, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static qto a(qwn qwnVar, qnm qnmVar) {
        String strG;
        char c;
        qto quaVar;
        qto queVar;
        Object[] objArr;
        qto qtoVarA;
        qwnVar.i();
        int iB = 2;
        while (true) {
            if (!qwnVar.o()) {
                strG = null;
                break;
            }
            int iC = qwnVar.c(a);
            if (iC == 0) {
                strG = qwnVar.g();
                break;
            }
            if (iC != 1) {
                qwnVar.m();
                qwnVar.n();
            } else {
                iB = qwnVar.b();
            }
        }
        if (strG == null) {
            return null;
        }
        int iHashCode = strG.hashCode();
        boolean zP = false;
        boolean zP2 = false;
        int i = 0;
        int iB2 = 0;
        if (iHashCode != 3239) {
            if (iHashCode != 3270) {
                if (iHashCode != 3295) {
                    if (iHashCode != 3488) {
                        if (iHashCode != 3646) {
                            if (iHashCode != 3669) {
                                if (iHashCode != 3679) {
                                    if (iHashCode != 3681) {
                                        if (iHashCode != 3705) {
                                            if (iHashCode != 3710) {
                                                if (iHashCode != 3307) {
                                                    if (iHashCode != 3308) {
                                                        if (iHashCode != 3633) {
                                                            c = (iHashCode == 3634 && strG.equals("rd")) ? '\r' : (char) 65535;
                                                        } else if (strG.equals("rc")) {
                                                            c = '\b';
                                                        }
                                                    } else if (strG.equals("gs")) {
                                                        c = 2;
                                                    }
                                                } else if (strG.equals("gr")) {
                                                    c = 0;
                                                }
                                            } else if (strG.equals("tr")) {
                                                c = 5;
                                            }
                                        } else if (strG.equals("tm")) {
                                            c = '\t';
                                        }
                                    } else if (strG.equals("st")) {
                                        c = 1;
                                    }
                                } else if (strG.equals("sr")) {
                                    c = '\n';
                                }
                            } else if (strG.equals("sh")) {
                                c = 6;
                            }
                        } else if (strG.equals("rp")) {
                            c = '\f';
                        }
                    } else if (strG.equals("mm")) {
                        c = 11;
                    }
                } else if (strG.equals("gf")) {
                    c = 4;
                }
            } else if (strG.equals("fl")) {
                c = 3;
            }
        } else if (strG.equals("el")) {
            c = 7;
        }
        qtb qtbVarE = null;
        switch (c) {
            case 0:
                qwl qwlVar = qwe.a;
                ArrayList arrayList = new ArrayList();
                String strG2 = null;
                while (qwnVar.o()) {
                    int iC2 = qwnVar.c(qwe.a);
                    if (iC2 == 0) {
                        strG2 = qwnVar.g();
                    } else if (iC2 == 1) {
                        zP = qwnVar.p();
                    } else if (iC2 != 2) {
                        qwnVar.n();
                    } else {
                        qwnVar.h();
                        while (qwnVar.o()) {
                            qto qtoVarA2 = a(qwnVar, qnmVar);
                            if (qtoVarA2 != null) {
                                arrayList.add(qtoVarA2);
                            }
                        }
                        qwnVar.j();
                    }
                }
                quaVar = new qua(strG2, arrayList, zP);
                qtoVarA = quaVar;
                while (qwnVar.o()) {
                    qwnVar.n();
                }
                qwnVar.k();
                return qtoVarA;
            case 1:
                qwl qwlVar2 = qwg.a;
                ArrayList arrayList2 = new ArrayList();
                int i2 = 0;
                int i3 = 0;
                boolean zP3 = false;
                float fA = 0.0f;
                qtb qtbVar = null;
                String strG3 = null;
                qsz qszVar = null;
                qsy qsyVarA = null;
                qsz qszVarB = null;
                while (qwnVar.o()) {
                    switch (qwnVar.c(qwg.a)) {
                        case 0:
                            strG3 = qwnVar.g();
                            break;
                        case 1:
                            qsyVarA = qva.a(qwnVar, qnmVar);
                            break;
                        case 2:
                            qszVarB = qva.b(qwnVar, qnmVar);
                            break;
                        case 3:
                            qtbVar = qva.e(qwnVar, qnmVar);
                            break;
                        case 4:
                            i2 = quc.b()[qwnVar.b() - 1];
                            break;
                        case 5:
                            i3 = qud.b()[qwnVar.b() - 1];
                            break;
                        case 6:
                            fA = (float) qwnVar.a();
                            break;
                        case 7:
                            zP3 = qwnVar.p();
                            break;
                        case 8:
                            qwnVar.h();
                            while (qwnVar.o()) {
                                qwnVar.i();
                                String strG4 = null;
                                qsz qszVarB2 = null;
                                while (qwnVar.o()) {
                                    int iC3 = qwnVar.c(qwg.b);
                                    if (iC3 == 0) {
                                        strG4 = qwnVar.g();
                                    } else if (iC3 != 1) {
                                        qwnVar.m();
                                        qwnVar.n();
                                    } else {
                                        qszVarB2 = qva.b(qwnVar, qnmVar);
                                    }
                                }
                                qwnVar.k();
                                int iHashCode2 = strG4.hashCode();
                                if (iHashCode2 != 100) {
                                    if (iHashCode2 != 103) {
                                        objArr = (iHashCode2 == 111 && strG4.equals("o")) ? (char) 0 : (char) 65535;
                                    } else if (strG4.equals("g")) {
                                        objArr = 2;
                                    }
                                } else if (strG4.equals("d")) {
                                    objArr = 1;
                                }
                                if (objArr == 0) {
                                    qszVar = qszVarB2;
                                } else if (objArr == 1 || objArr == 2) {
                                    qnmVar.g();
                                    arrayList2.add(qszVarB2);
                                }
                            }
                            qwnVar.j();
                            if (arrayList2.size() != 1) {
                                break;
                            } else {
                                arrayList2.add((qsz) arrayList2.get(0));
                                break;
                            }
                            break;
                        default:
                            qwnVar.n();
                            break;
                    }
                }
                if (qtbVar == null) {
                    qtbVar = new qtb(Collections.singletonList(new qxa(100)));
                }
                queVar = new que(strG3, qszVar, arrayList2, qsyVarA, qtbVar, qszVarB, i2, i3, fA, zP3);
                qtoVarA = queVar;
                while (qwnVar.o()) {
                }
                qwnVar.k();
                return qtoVarA;
            case 2:
                qwl qwlVar3 = qvn.a;
                ArrayList arrayList3 = new ArrayList();
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                boolean zP4 = false;
                float fA2 = 0.0f;
                qtb qtbVar2 = null;
                String strG5 = null;
                qta qtaVarD = null;
                qtd qtdVarF = null;
                qtd qtdVarF2 = null;
                qsz qszVarB3 = null;
                qsz qszVar2 = null;
                while (qwnVar.o()) {
                    switch (qwnVar.c(qvn.a)) {
                        case 0:
                            strG5 = qwnVar.g();
                            break;
                        case 1:
                            qwnVar.i();
                            int iB3 = -1;
                            while (qwnVar.o()) {
                                int iC4 = qwnVar.c(qvn.b);
                                if (iC4 == 0) {
                                    iB3 = qwnVar.b();
                                } else if (iC4 != 1) {
                                    qwnVar.m();
                                    qwnVar.n();
                                } else {
                                    qtaVarD = qva.d(qwnVar, qnmVar, iB3);
                                }
                            }
                            qwnVar.k();
                            break;
                        case 2:
                            qtbVar2 = qva.e(qwnVar, qnmVar);
                            break;
                        case 3:
                            if (qwnVar.b() != 1) {
                                i4 = 2;
                                break;
                            } else {
                                i4 = 1;
                                break;
                            }
                        case 4:
                            qtdVarF = qva.f(qwnVar, qnmVar);
                            break;
                        case 5:
                            qtdVarF2 = qva.f(qwnVar, qnmVar);
                            break;
                        case 6:
                            qszVarB3 = qva.b(qwnVar, qnmVar);
                            break;
                        case 7:
                            i5 = quc.b()[qwnVar.b() - 1];
                            break;
                        case 8:
                            i6 = qud.b()[qwnVar.b() - 1];
                            break;
                        case 9:
                            fA2 = (float) qwnVar.a();
                            break;
                        case 10:
                            zP4 = qwnVar.p();
                            break;
                        case 11:
                            qwnVar.h();
                            while (qwnVar.o()) {
                                qwnVar.i();
                                String strG6 = null;
                                qsz qszVarB4 = null;
                                while (qwnVar.o()) {
                                    int iC5 = qwnVar.c(qvn.c);
                                    if (iC5 == 0) {
                                        strG6 = qwnVar.g();
                                    } else if (iC5 != 1) {
                                        qwnVar.m();
                                        qwnVar.n();
                                    } else {
                                        qszVarB4 = qva.b(qwnVar, qnmVar);
                                    }
                                }
                                qwnVar.k();
                                if (strG6.equals("o")) {
                                    qszVar2 = qszVarB4;
                                } else if (strG6.equals("d") || strG6.equals("g")) {
                                    qnmVar.g();
                                    arrayList3.add(qszVarB4);
                                }
                            }
                            qwnVar.j();
                            if (arrayList3.size() != 1) {
                                break;
                            } else {
                                arrayList3.add((qsz) arrayList3.get(0));
                                break;
                            }
                            break;
                        default:
                            qwnVar.m();
                            qwnVar.n();
                            break;
                    }
                }
                if (qtbVar2 == null) {
                    qtbVar2 = new qtb(Collections.singletonList(new qxa(100)));
                }
                queVar = new qtr(strG5, i4, qtaVarD, qtbVar2, qtdVarF, qtdVarF2, qszVarB3, i5, i6, fA2, arrayList3, qszVar2, zP4);
                qtoVarA = queVar;
                while (qwnVar.o()) {
                }
                qwnVar.k();
                return qtoVarA;
            case 3:
                qwl qwlVar4 = qwd.a;
                int iB4 = 1;
                boolean zP5 = false;
                boolean zP6 = false;
                String strG7 = null;
                qsy qsyVarA2 = null;
                while (qwnVar.o()) {
                    int iC6 = qwnVar.c(qwd.a);
                    if (iC6 == 0) {
                        strG7 = qwnVar.g();
                    } else if (iC6 == 1) {
                        qsyVarA2 = qva.a(qwnVar, qnmVar);
                    } else if (iC6 == 2) {
                        qtbVarE = qva.e(qwnVar, qnmVar);
                    } else if (iC6 == 3) {
                        zP5 = qwnVar.p();
                    } else if (iC6 == 4) {
                        iB4 = qwnVar.b();
                    } else if (iC6 != 5) {
                        qwnVar.m();
                        qwnVar.n();
                    } else {
                        zP6 = qwnVar.p();
                    }
                }
                queVar = new qtz(strG7, zP5, iB4 == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, qsyVarA2, qtbVarE == null ? new qtb(Collections.singletonList(new qxa(100))) : qtbVarE, zP6);
                qtoVarA = queVar;
                while (qwnVar.o()) {
                }
                qwnVar.k();
                return qtoVarA;
            case 4:
                qwl qwlVar5 = qvm.a;
                Path.FillType fillType = Path.FillType.WINDING;
                int i7 = 0;
                boolean zP7 = false;
                String strG8 = null;
                qta qtaVarD2 = null;
                qtd qtdVarF3 = null;
                qtd qtdVarF4 = null;
                while (qwnVar.o()) {
                    switch (qwnVar.c(qvm.a)) {
                        case 0:
                            strG8 = qwnVar.g();
                            break;
                        case 1:
                            qwnVar.i();
                            int iB5 = -1;
                            while (qwnVar.o()) {
                                int iC7 = qwnVar.c(qvm.b);
                                if (iC7 == 0) {
                                    iB5 = qwnVar.b();
                                } else if (iC7 != 1) {
                                    qwnVar.m();
                                    qwnVar.n();
                                } else {
                                    qtaVarD2 = qva.d(qwnVar, qnmVar, iB5);
                                }
                            }
                            qwnVar.k();
                            break;
                        case 2:
                            qtbVarE = qva.e(qwnVar, qnmVar);
                            break;
                        case 3:
                            if (qwnVar.b() != 1) {
                                i7 = 2;
                                break;
                            } else {
                                i7 = 1;
                                break;
                            }
                        case 4:
                            qtdVarF3 = qva.f(qwnVar, qnmVar);
                            break;
                        case 5:
                            qtdVarF4 = qva.f(qwnVar, qnmVar);
                            break;
                        case 6:
                            if (qwnVar.b() != 1) {
                                fillType = Path.FillType.EVEN_ODD;
                                break;
                            } else {
                                fillType = Path.FillType.WINDING;
                                break;
                            }
                        case 7:
                            zP7 = qwnVar.p();
                            break;
                        default:
                            qwnVar.m();
                            qwnVar.n();
                            break;
                    }
                }
                queVar = new qtq(strG8, i7, fillType, qtaVarD2, qtbVarE == null ? new qtb(Collections.singletonList(new qxa(100))) : qtbVarE, qtdVarF3, qtdVarF4, zP7);
                qtoVarA = queVar;
                while (qwnVar.o()) {
                }
                qwnVar.k();
                return qtoVarA;
            case 5:
                qtoVarA = quz.a(qwnVar, qnmVar);
                while (qwnVar.o()) {
                }
                qwnVar.k();
                return qtoVarA;
            case 6:
                int i8 = qwf.b;
                boolean zP8 = false;
                qtf qtfVarG = null;
                String strG9 = null;
                while (qwnVar.o()) {
                    int iC8 = qwnVar.c(qwf.a);
                    if (iC8 == 0) {
                        strG9 = qwnVar.g();
                    } else if (iC8 == 1) {
                        iB2 = qwnVar.b();
                    } else if (iC8 == 2) {
                        qtfVarG = qva.g(qwnVar, qnmVar);
                    } else if (iC8 != 3) {
                        qwnVar.n();
                    } else {
                        zP8 = qwnVar.p();
                    }
                }
                quaVar = new qub(strG9, iB2, qtfVarG, zP8);
                qtoVarA = quaVar;
                while (qwnVar.o()) {
                }
                qwnVar.k();
                return qtoVarA;
            case 7:
                boolean z = iB == 3;
                qwl qwlVar6 = qvc.a;
                boolean z2 = z;
                boolean zP9 = false;
                String strG10 = null;
                qtk qtkVarB = null;
                qtd qtdVarF5 = null;
                while (qwnVar.o()) {
                    int iC9 = qwnVar.c(qvc.a);
                    if (iC9 == 0) {
                        strG10 = qwnVar.g();
                    } else if (iC9 == 1) {
                        qtkVarB = qux.b(qwnVar, qnmVar);
                    } else if (iC9 == 2) {
                        qtdVarF5 = qva.f(qwnVar, qnmVar);
                    } else if (iC9 == 3) {
                        zP9 = qwnVar.p();
                    } else if (iC9 != 4) {
                        qwnVar.m();
                        qwnVar.n();
                    } else {
                        z2 = qwnVar.b() == 3;
                    }
                }
                queVar = new qtn(strG10, qtkVarB, qtdVarF5, z2, zP9);
                qtoVarA = queVar;
                while (qwnVar.o()) {
                }
                qwnVar.k();
                return qtoVarA;
            case '\b':
                qwl qwlVar7 = qvy.a;
                boolean zP10 = false;
                String strG11 = null;
                qtk qtkVarB2 = null;
                qtd qtdVarF6 = null;
                qsz qszVarB5 = null;
                while (qwnVar.o()) {
                    int iC10 = qwnVar.c(qvy.a);
                    if (iC10 == 0) {
                        strG11 = qwnVar.g();
                    } else if (iC10 == 1) {
                        qtkVarB2 = qux.b(qwnVar, qnmVar);
                    } else if (iC10 == 2) {
                        qtdVarF6 = qva.f(qwnVar, qnmVar);
                    } else if (iC10 == 3) {
                        qszVarB5 = qva.b(qwnVar, qnmVar);
                    } else if (iC10 != 4) {
                        qwnVar.n();
                    } else {
                        zP10 = qwnVar.p();
                    }
                }
                queVar = new qtv(strG11, qtkVarB2, qtdVarF6, qszVarB5, zP10);
                qtoVarA = queVar;
                while (qwnVar.o()) {
                }
                qwnVar.k();
                return qtoVarA;
            case '\t':
                qwl qwlVar8 = qwh.a;
                int i9 = 0;
                boolean zP11 = false;
                qsz qszVarC = null;
                qsz qszVarC2 = null;
                qsz qszVarC3 = null;
                while (qwnVar.o()) {
                    int iC11 = qwnVar.c(qwh.a);
                    if (iC11 == 0) {
                        qszVarC = qva.c(qwnVar, qnmVar, false);
                    } else if (iC11 == 1) {
                        qszVarC2 = qva.c(qwnVar, qnmVar, false);
                    } else if (iC11 == 2) {
                        qszVarC3 = qva.c(qwnVar, qnmVar, false);
                    } else if (iC11 == 3) {
                        qwnVar.g();
                    } else if (iC11 == 4) {
                        int iB6 = qwnVar.b();
                        if (iB6 == 1) {
                            i9 = 1;
                        } else {
                            if (iB6 != 2) {
                                throw new IllegalArgumentException(a.g(iB6, "Unknown trim path type "));
                            }
                            i9 = 2;
                        }
                    } else if (iC11 != 5) {
                        qwnVar.n();
                    } else {
                        zP11 = qwnVar.p();
                    }
                }
                queVar = new quf(i9, qszVarC, qszVarC2, qszVarC3, zP11);
                qtoVarA = queVar;
                while (qwnVar.o()) {
                }
                qwnVar.k();
                return qtoVarA;
            case '\n':
                boolean z3 = iB == 3;
                qwl qwlVar9 = qvx.a;
                boolean z4 = z3;
                int i10 = 0;
                boolean zP12 = false;
                String strG12 = null;
                qsz qszVarC4 = null;
                qtk qtkVarB3 = null;
                qsz qszVarC5 = null;
                qsz qszVarB6 = null;
                qsz qszVarB7 = null;
                qsz qszVarC6 = null;
                qsz qszVarC7 = null;
                while (qwnVar.o()) {
                    switch (qwnVar.c(qvx.a)) {
                        case 0:
                            strG12 = qwnVar.g();
                            break;
                        case 1:
                            int iB7 = qwnVar.b();
                            int[] iArr = {1, 2};
                            int i11 = 0;
                            while (true) {
                                if (i11 >= 2) {
                                    i10 = 0;
                                    break;
                                } else {
                                    int i12 = iArr[i11];
                                    if (i12 == 0) {
                                        throw null;
                                    }
                                    if (i12 == iB7) {
                                        i10 = i12;
                                        break;
                                    } else {
                                        i11++;
                                    }
                                }
                            }
                        case 2:
                            qszVarC4 = qva.c(qwnVar, qnmVar, false);
                            break;
                        case 3:
                            qtkVarB3 = qux.b(qwnVar, qnmVar);
                            break;
                        case 4:
                            qszVarC5 = qva.c(qwnVar, qnmVar, false);
                            break;
                        case 5:
                            qszVarB7 = qva.b(qwnVar, qnmVar);
                            break;
                        case 6:
                            qszVarC7 = qva.c(qwnVar, qnmVar, false);
                            break;
                        case 7:
                            qszVarB6 = qva.b(qwnVar, qnmVar);
                            break;
                        case 8:
                            qszVarC6 = qva.c(qwnVar, qnmVar, false);
                            break;
                        case 9:
                            zP12 = qwnVar.p();
                            break;
                        case 10:
                            if (qwnVar.b() != 3) {
                                z4 = false;
                                break;
                            } else {
                                z4 = true;
                                break;
                            }
                        default:
                            qwnVar.m();
                            qwnVar.n();
                            break;
                    }
                }
                queVar = new qtu(strG12, i10, qszVarC4, qtkVarB3, qszVarC5, qszVarB6, qszVarB7, qszVarC6, qszVarC7, zP12, z4);
                qtoVarA = queVar;
                while (qwnVar.o()) {
                }
                qwnVar.k();
                return qtoVarA;
            case 11:
                qwl qwlVar10 = qvu.a;
                boolean zP13 = false;
                while (qwnVar.o()) {
                    int iC12 = qwnVar.c(qvu.a);
                    if (iC12 == 0) {
                        qwnVar.g();
                    } else if (iC12 == 1) {
                        int iB8 = qwnVar.b();
                        if (iB8 != 1) {
                            if (iB8 == 2) {
                                i = 2;
                            } else if (iB8 == 3) {
                                i = 3;
                            } else if (iB8 == 4) {
                                i = 4;
                            } else if (iB8 == 5) {
                                i = 5;
                            }
                        }
                        i = 1;
                    } else if (iC12 != 2) {
                        qwnVar.m();
                        qwnVar.n();
                    } else {
                        zP13 = qwnVar.p();
                    }
                }
                qtoVarA = new qtt(i, zP13);
                qnmVar.e("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                while (qwnVar.o()) {
                }
                qwnVar.k();
                return qtoVarA;
            case '\f':
                qwl qwlVar11 = qvz.a;
                boolean zP14 = false;
                String strG13 = null;
                qsz qszVarC8 = null;
                qsz qszVarC9 = null;
                qtj qtjVarA = null;
                while (qwnVar.o()) {
                    int iC13 = qwnVar.c(qvz.a);
                    if (iC13 == 0) {
                        strG13 = qwnVar.g();
                    } else if (iC13 == 1) {
                        qszVarC8 = qva.c(qwnVar, qnmVar, false);
                    } else if (iC13 == 2) {
                        qszVarC9 = qva.c(qwnVar, qnmVar, false);
                    } else if (iC13 == 3) {
                        qtjVarA = quz.a(qwnVar, qnmVar);
                    } else if (iC13 != 4) {
                        qwnVar.n();
                    } else {
                        zP14 = qwnVar.p();
                    }
                }
                queVar = new qtw(strG13, qszVarC8, qszVarC9, qtjVarA, zP14);
                qtoVarA = queVar;
                while (qwnVar.o()) {
                }
                qwnVar.k();
                return qtoVarA;
            case '\r':
                qwl qwlVar12 = qwa.a;
                qsz qszVarC10 = null;
                while (qwnVar.o()) {
                    int iC14 = qwnVar.c(qwa.a);
                    if (iC14 == 0) {
                        qwnVar.g();
                    } else if (iC14 == 1) {
                        qszVarC10 = qva.c(qwnVar, qnmVar, true);
                    } else if (iC14 != 2) {
                        qwnVar.n();
                    } else {
                        zP2 = qwnVar.p();
                    }
                }
                qtoVarA = zP2 ? null : new qtx(qszVarC10);
                while (qwnVar.o()) {
                }
                qwnVar.k();
                return qtoVarA;
            default:
                qws.a("Unknown shape type ".concat(strG));
                while (qwnVar.o()) {
                }
                qwnVar.k();
                return qtoVarA;
        }
    }
}
