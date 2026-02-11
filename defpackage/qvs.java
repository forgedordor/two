package defpackage;

import android.graphics.Color;
import android.view.animation.Interpolator;
import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qvs {
    public static final /* synthetic */ int a = 0;
    private static final qwl b = qwl.a("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd");
    private static final qwl c = qwl.a("d", "a");
    private static final qwl d = qwl.a("ty", "nm");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x0442 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static qul a(qwn qwnVar, qnm qnmVar) {
        String str;
        String str2;
        Float f;
        int i;
        char c2;
        char c3;
        Float f2;
        String str3;
        int i2;
        qwn qwnVar2 = qwnVar;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        qwnVar2.i();
        int i3 = 1;
        boolean z = false;
        float f3 = 0.0f;
        Float fValueOf = Float.valueOf(0.0f);
        int i4 = 1;
        int i5 = 0;
        int iB = 0;
        int iB2 = 0;
        int color = 0;
        boolean zP = false;
        float fA = 0.0f;
        float fA2 = 0.0f;
        float fA3 = 0.0f;
        float fA4 = 0.0f;
        float fA5 = 0.0f;
        float fA6 = 1.0f;
        long jB = 0;
        String strG = null;
        qtm qtmVar = null;
        qvg qvgVar = null;
        qtj qtjVarA = null;
        qth qthVar = null;
        qti qtiVar = null;
        qsz qszVarC = null;
        long jB2 = -1;
        String strG2 = "UNSET";
        String strG3 = null;
        while (qwnVar2.o()) {
            float f4 = f3;
            switch (qwnVar2.c(b)) {
                case 0:
                    str2 = strG;
                    strG2 = qwnVar.g();
                    qwnVar2 = qwnVar;
                    f3 = f4;
                    strG = str2;
                    z = false;
                case 1:
                    str2 = strG;
                    jB = qwnVar.b();
                    qwnVar2 = qwnVar;
                    f3 = f4;
                    strG = str2;
                    z = false;
                case 2:
                    f3 = f4;
                    z = false;
                    strG = qwnVar.g();
                    qwnVar2 = qwnVar;
                case 3:
                    f = fValueOf;
                    str2 = strG;
                    i = i3;
                    int iB3 = qwnVar.b();
                    if (iB3 < 6) {
                        i5 = new int[]{1, 2, 3, 4, 5, 6, 7}[iB3];
                        qwnVar2 = qwnVar;
                        i3 = i;
                        f3 = f4;
                        fValueOf = f;
                        strG = str2;
                        z = false;
                    } else {
                        qwnVar2 = qwnVar;
                        i5 = 7;
                        i3 = i;
                        f3 = f4;
                        fValueOf = f;
                        strG = str2;
                        z = false;
                    }
                case 4:
                    str2 = strG;
                    jB2 = qwnVar.b();
                    qwnVar2 = qwnVar;
                    f3 = f4;
                    strG = str2;
                    z = false;
                case 5:
                    str3 = strG;
                    iB = (int) (qwnVar.b() * qwz.a());
                    f3 = f4;
                    strG = str3;
                    z = false;
                    qwnVar2 = qwnVar;
                case 6:
                    str3 = strG;
                    iB2 = (int) (qwnVar.b() * qwz.a());
                    f3 = f4;
                    strG = str3;
                    z = false;
                    qwnVar2 = qwnVar;
                case 7:
                    str2 = strG;
                    color = Color.parseColor(qwnVar.g());
                    qwnVar2 = qwnVar;
                    f3 = f4;
                    strG = str2;
                    z = false;
                case 8:
                    str2 = strG;
                    qtjVarA = quz.a(qwnVar, qnmVar);
                    qwnVar2 = qwnVar;
                    f3 = f4;
                    strG = str2;
                    z = false;
                case 9:
                    f = fValueOf;
                    str2 = strG;
                    int iB4 = qwnVar.b();
                    quk.a();
                    if (iB4 >= 6) {
                        qnmVar.e(a.g(iB4, "Unsupported matte type: "));
                        i = 1;
                        qwnVar2 = qwnVar;
                        i3 = i;
                        f3 = f4;
                        fValueOf = f;
                        strG = str2;
                        z = false;
                    } else {
                        i4 = quk.a()[iB4];
                        int i6 = i4 - 1;
                        if (i4 == 0) {
                            throw null;
                        }
                        if (i6 == 3) {
                            qnmVar.e("Unsupported matte type: Luma");
                        } else if (i6 == 4) {
                            qnmVar.e("Unsupported matte type: Luma Inverted");
                        }
                        i = 1;
                        qnmVar.f(1);
                        qwnVar2 = qwnVar;
                        i3 = i;
                        f3 = f4;
                        fValueOf = f;
                        strG = str2;
                        z = false;
                    }
                case 10:
                    f = fValueOf;
                    str2 = strG;
                    qwnVar2.h();
                    while (qwnVar2.o()) {
                        qwnVar2.i();
                        qtb qtbVarE = null;
                        qtf qtfVarG = null;
                        int i7 = 0;
                        boolean zP2 = false;
                        while (qwnVar2.o()) {
                            String strF = qwnVar2.f();
                            int iHashCode = strF.hashCode();
                            if (iHashCode != 111) {
                                if (iHashCode != 3588) {
                                    if (iHashCode != 104433) {
                                        c2 = (iHashCode == 3357091 && strF.equals("mode")) ? (char) 0 : (char) 65535;
                                    } else if (strF.equals("inv")) {
                                        c2 = 3;
                                    }
                                } else if (strF.equals("pt")) {
                                    c2 = 1;
                                }
                            } else if (strF.equals("o")) {
                                c2 = 2;
                            }
                            if (c2 == 0) {
                                String strG4 = qwnVar.g();
                                int iHashCode2 = strG4.hashCode();
                                if (iHashCode2 == 97) {
                                    if (strG4.equals("a")) {
                                        c3 = 0;
                                    }
                                    if (c3 != 0) {
                                    }
                                    i7 = 1;
                                } else if (iHashCode2 == 105) {
                                    if (strG4.equals("i")) {
                                        c3 = 3;
                                    }
                                    if (c3 != 0) {
                                    }
                                    i7 = 1;
                                } else if (iHashCode2 != 110) {
                                    c3 = (iHashCode2 == 115 && strG4.equals("s")) ? (char) 1 : (char) 65535;
                                    if (c3 != 0) {
                                        if (c3 == 1) {
                                            qwnVar2 = qwnVar;
                                            i7 = 2;
                                        } else if (c3 == 2) {
                                            i7 = 4;
                                        } else if (c3 != 3) {
                                            qws.a(a.a(strF, "Unknown mask mode ", ". Defaulting to Add."));
                                        } else {
                                            qnmVar.e("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                                            i7 = 3;
                                        }
                                    }
                                    i7 = 1;
                                } else {
                                    if (strG4.equals("n")) {
                                        c3 = 2;
                                    }
                                    if (c3 != 0) {
                                    }
                                    i7 = 1;
                                }
                            } else if (c2 == 1) {
                                qtfVarG = qva.g(qwnVar, qnmVar);
                            } else if (c2 == 2) {
                                qtbVarE = qva.e(qwnVar, qnmVar);
                            } else if (c2 != 3) {
                                qwnVar.n();
                            } else {
                                zP2 = qwnVar.p();
                            }
                            qwnVar2 = qwnVar;
                        }
                        qwnVar.k();
                        arrayList.add(new qts(i7, qtfVarG, qtbVarE, zP2));
                        qwnVar2 = qwnVar;
                    }
                    qnmVar.f(arrayList.size());
                    qwnVar.j();
                    i = 1;
                    qwnVar2 = qwnVar;
                    i3 = i;
                    f3 = f4;
                    fValueOf = f;
                    strG = str2;
                    z = false;
                    break;
                case 11:
                    f = fValueOf;
                    str2 = strG;
                    qwnVar2.h();
                    while (qwnVar2.o()) {
                        qto qtoVarA = qve.a(qwnVar, qnmVar);
                        if (qtoVarA != null) {
                            arrayList2.add(qtoVarA);
                        }
                    }
                    qwnVar2.j();
                    i = 1;
                    qwnVar2 = qwnVar;
                    i3 = i;
                    f3 = f4;
                    fValueOf = f;
                    strG = str2;
                    z = false;
                case 12:
                    Float f5 = fValueOf;
                    String str4 = strG;
                    qwnVar2.i();
                    while (qwnVar2.o()) {
                        int iC = qwnVar2.c(c);
                        if (iC == 0) {
                            qthVar = new qth(qva.i(qwnVar2, qwz.a(), qnmVar, qvf.a));
                        } else if (iC != i3) {
                            qwnVar2.m();
                            qwnVar2.n();
                        } else {
                            qwnVar2.h();
                            if (qwnVar2.o()) {
                                qwl qwlVar = quy.a;
                                qwnVar2.i();
                                qtiVar = null;
                                while (qwnVar2.o()) {
                                    if (qwnVar2.c(quy.a) != 0) {
                                        qwnVar2.m();
                                        qwnVar2.n();
                                    } else {
                                        qwnVar2.i();
                                        qsy qsyVarA = null;
                                        qsy qsyVarA2 = null;
                                        qsz qszVarB = null;
                                        qsz qszVarB2 = null;
                                        while (qwnVar2.o()) {
                                            int iC2 = qwnVar2.c(quy.b);
                                            if (iC2 == 0) {
                                                qsyVarA = qva.a(qwnVar, qnmVar);
                                            } else if (iC2 == i3) {
                                                qsyVarA2 = qva.a(qwnVar, qnmVar);
                                            } else if (iC2 == 2) {
                                                qszVarB2 = qva.b(qwnVar, qnmVar);
                                            } else if (iC2 != 3) {
                                                qwnVar2.m();
                                                qwnVar2.n();
                                            } else {
                                                qszVarB = qva.b(qwnVar, qnmVar);
                                            }
                                            i3 = 1;
                                        }
                                        qwnVar2.k();
                                        qtiVar = new qti(qsyVarA, qsyVarA2, qszVarB2, qszVarB);
                                        i3 = 1;
                                    }
                                }
                                qwnVar2.k();
                                if (qtiVar == null) {
                                    qtiVar = new qti(null, null, null, null);
                                }
                            }
                            while (qwnVar2.o()) {
                                qwnVar2.n();
                            }
                            qwnVar2.j();
                        }
                        i3 = 1;
                    }
                    qwnVar2.k();
                    f3 = f4;
                    fValueOf = f5;
                    strG = str4;
                    i3 = 1;
                    z = false;
                case 13:
                    Float f6 = fValueOf;
                    String str5 = strG;
                    qwnVar2.h();
                    ArrayList arrayList3 = new ArrayList();
                    while (qwnVar2.o()) {
                        qwnVar2.i();
                        while (qwnVar2.o()) {
                            int iC3 = qwnVar2.c(d);
                            if (iC3 == 0) {
                                int iB5 = qwnVar2.b();
                                if (iB5 == 29) {
                                    qwl qwlVar2 = qvb.a;
                                    qtmVar = null;
                                    while (qwnVar2.o()) {
                                        if (qwnVar2.c(qvb.a) != 0) {
                                            qwnVar2.m();
                                            qwnVar2.n();
                                        } else {
                                            qwnVar2.h();
                                            while (qwnVar2.o()) {
                                                qwnVar2.i();
                                                qtm qtmVar2 = null;
                                                while (true) {
                                                    int i8 = 0;
                                                    while (qwnVar2.o()) {
                                                        int iC4 = qwnVar2.c(qvb.b);
                                                        if (iC4 != 0) {
                                                            if (iC4 != i3) {
                                                                qwnVar2.m();
                                                                qwnVar2.n();
                                                            } else if (i8 != 0) {
                                                                qtmVar2 = new qtm(qva.b(qwnVar, qnmVar));
                                                            } else {
                                                                qwnVar2.n();
                                                            }
                                                        } else if (qwnVar2.b() == 0) {
                                                            i8 = i3;
                                                        }
                                                    }
                                                    qwnVar2.k();
                                                    if (qtmVar2 != null) {
                                                        qtmVar = qtmVar2;
                                                    }
                                                }
                                            }
                                            qwnVar2.j();
                                        }
                                    }
                                } else if (iB5 == 25) {
                                    qwl qwlVar3 = qvh.a;
                                    qsy qsyVarA3 = null;
                                    qsz qszVarC2 = null;
                                    qsz qszVarC3 = null;
                                    qsz qszVarB3 = null;
                                    qsz qszVarB4 = null;
                                    while (qwnVar2.o()) {
                                        if (qwnVar2.c(qvh.a) != 0) {
                                            qwnVar2.m();
                                            qwnVar2.n();
                                        } else {
                                            qwnVar2.h();
                                            while (qwnVar2.o()) {
                                                qwnVar2.i();
                                                String strG5 = "";
                                                while (qwnVar2.o()) {
                                                    int iC5 = qwnVar2.c(qvh.b);
                                                    if (iC5 == 0) {
                                                        strG5 = qwnVar2.g();
                                                    } else if (iC5 != i3) {
                                                        qwnVar2.m();
                                                        qwnVar2.n();
                                                    } else {
                                                        switch (strG5.hashCode()) {
                                                            case 353103893:
                                                                if (!strG5.equals("Distance")) {
                                                                    i2 = -1;
                                                                    break;
                                                                } else {
                                                                    i2 = 3;
                                                                    break;
                                                                }
                                                            case 397447147:
                                                                if (strG5.equals("Opacity")) {
                                                                    i2 = i3;
                                                                    break;
                                                                }
                                                                break;
                                                            case 1041377119:
                                                                if (strG5.equals("Direction")) {
                                                                    i2 = 2;
                                                                    break;
                                                                }
                                                                break;
                                                            case 1379387491:
                                                                if (strG5.equals("Shadow Color")) {
                                                                    i2 = 0;
                                                                    break;
                                                                }
                                                                break;
                                                            case 1383710113:
                                                                if (strG5.equals("Softness")) {
                                                                    i2 = 4;
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                        if (i2 == 0) {
                                                            qsyVarA3 = qva.a(qwnVar, qnmVar);
                                                        } else if (i2 == i3) {
                                                            qszVarC2 = qva.c(qwnVar2, qnmVar, false);
                                                        } else if (i2 == 2) {
                                                            qszVarC3 = qva.c(qwnVar2, qnmVar, false);
                                                        } else if (i2 == 3) {
                                                            qszVarB3 = qva.b(qwnVar, qnmVar);
                                                        } else if (i2 != 4) {
                                                            qwnVar2.n();
                                                        } else {
                                                            qszVarB4 = qva.b(qwnVar, qnmVar);
                                                        }
                                                    }
                                                }
                                                qwnVar2.k();
                                            }
                                            qwnVar2.j();
                                        }
                                    }
                                    qvgVar = (qsyVarA3 == null || qszVarC2 == null || qszVarC3 == null || qszVarB3 == null || qszVarB4 == null) ? null : new qvg(qsyVarA3, qszVarC2, qszVarC3, qszVarB3, qszVarB4);
                                }
                            } else if (iC3 != i3) {
                                qwnVar2.m();
                                qwnVar2.n();
                            } else {
                                arrayList3.add(qwnVar2.g());
                            }
                        }
                        qwnVar2.k();
                    }
                    qwnVar2.j();
                    qnmVar.e("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: ".concat(arrayList3.toString()));
                    z = false;
                    f3 = f4;
                    fValueOf = f6;
                    strG = str5;
                    break;
                case 14:
                    f2 = fValueOf;
                    fA6 = (float) qwnVar2.a();
                    f3 = f4;
                    fValueOf = f2;
                    z = false;
                case 15:
                    f2 = fValueOf;
                    fA5 = (float) qwnVar2.a();
                    f3 = f4;
                    fValueOf = f2;
                    z = false;
                case 16:
                    f = fValueOf;
                    str2 = strG;
                    fA3 = (float) (qwnVar2.a() * qwz.a());
                    f3 = f4;
                    fValueOf = f;
                    strG = str2;
                    z = false;
                case 17:
                    f = fValueOf;
                    str2 = strG;
                    fA4 = (float) (qwnVar2.a() * qwz.a());
                    f3 = f4;
                    fValueOf = f;
                    strG = str2;
                    z = false;
                case 18:
                    f2 = fValueOf;
                    fA = (float) qwnVar2.a();
                    f3 = f4;
                    fValueOf = f2;
                    z = false;
                case 19:
                    f2 = fValueOf;
                    fA2 = (float) qwnVar2.a();
                    f3 = f4;
                    fValueOf = f2;
                    z = false;
                case 20:
                    qszVarC = qva.c(qwnVar2, qnmVar, z);
                    f3 = f4;
                case 21:
                    strG3 = qwnVar2.g();
                    f3 = f4;
                case 22:
                    zP = qwnVar2.p();
                    f3 = f4;
                default:
                    f = fValueOf;
                    str2 = strG;
                    i = i3;
                    qwnVar.m();
                    qwnVar.n();
                    qwnVar2 = qwnVar;
                    i3 = i;
                    f3 = f4;
                    fValueOf = f;
                    strG = str2;
                    z = false;
            }
        }
        Float f7 = fValueOf;
        float f8 = f3;
        String str6 = strG;
        qwnVar.k();
        ArrayList arrayList4 = new ArrayList();
        if (fA > f8) {
            str = strG3;
            arrayList4.add(new qxa(qnmVar, f7, f7, (Interpolator) null, 0.0f, Float.valueOf(fA)));
        } else {
            str = strG3;
        }
        if (fA2 <= f8) {
            fA2 = qnmVar.k;
        }
        Float fValueOf2 = Float.valueOf(1.0f);
        arrayList4.add(new qxa(qnmVar, fValueOf2, fValueOf2, (Interpolator) null, fA, Float.valueOf(fA2)));
        arrayList4.add(new qxa(qnmVar, f7, f7, (Interpolator) null, fA2, Float.valueOf(Float.MAX_VALUE)));
        if (strG2.endsWith(".ai") || "ai".equals(str)) {
            qnmVar.e("Convert your Illustrator layers to shape layers.");
        }
        return new qul(arrayList2, qnmVar, strG2, jB, i5, jB2, str6, arrayList, qtjVarA, iB, iB2, color, fA6, fA5, fA3, fA4, qthVar, qtiVar, arrayList4, i4, qszVarC, zP, qtmVar, qvgVar);
    }
}
