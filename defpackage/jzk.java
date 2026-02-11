package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import java.text.Bidi;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class jzk {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:161:0x00d2 */
    /* JADX DEBUG: Multi-variable search result rejected for r15v16, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r15v17, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r15v19, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x020e A[EDGE_INSN: B:167:0x020e->B:105:0x020e BREAK  A[LOOP:3: B:88:0x01c4->B:102:0x01fb], EDGE_INSN: B:168:0x020e->B:105:0x020e BREAK  A[LOOP:3: B:88:0x01c4->B:102:0x01fb], EDGE_INSN: B:173:0x020e->B:105:0x020e BREAK  A[LOOP:5: B:135:0x027e->B:149:0x02b6], EDGE_INSN: B:174:0x020e->B:105:0x020e BREAK  A[LOOP:5: B:135:0x027e->B:149:0x02b6], PHI: r16 r21
      0x020e: PHI (r16v4 int) = (r16v2 int), (r16v2 int), (r16v2 int), (r16v2 int), (r16v2 int), (r16v7 int), (r16v7 int), (r16v9 int) binds: [B:104:0x020c, B:129:0x025c, B:132:0x0265, B:173:0x020e, B:174:0x020e, B:167:0x020e, B:168:0x020e, B:57:0x014b] A[DONT_GENERATE, DONT_INLINE]
      0x020e: PHI (r21v3 jza[]) = (r21v1 jza[]), (r21v1 jza[]), (r21v1 jza[]), (r21v1 jza[]), (r21v1 jza[]), (r21v5 jza[]), (r21v5 jza[]), (r21v6 jza[]) binds: [B:104:0x020c, B:129:0x025c, B:132:0x0265, B:173:0x020e, B:174:0x020e, B:167:0x020e, B:168:0x020e, B:57:0x014b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int a(jzj jzjVar, Layout layout, jzb jzbVar, int i, RectF rectF, jzr jzrVar, fdat fdatVar, boolean z) {
        int i2;
        jza[] jzaVarArr;
        float f;
        int i3;
        jza[] jzaVarArr2;
        int i4;
        int i5;
        int iB;
        int i6;
        float f2;
        int iF;
        int i7;
        int iF2;
        int i8;
        float f3;
        Bidi bidiCreateLineBidi;
        float fC;
        float fD;
        int lineTop = layout.getLineTop(i);
        int lineBottom = layout.getLineBottom(i);
        int lineStart = layout.getLineStart(i);
        int lineEnd = layout.getLineEnd(i);
        if (lineStart == lineEnd) {
            return -1;
        }
        int i9 = lineEnd - lineStart;
        int i10 = i9 + i9;
        float[] fArr = new float[i10];
        int iN = jzjVar.n(i);
        int iK = jzjVar.k(i);
        int i11 = iK - iN;
        if (i10 < i11 + i11) {
            kfq.b("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2");
        }
        jyx jyxVar = new jyx(jzjVar);
        int i12 = 0;
        boolean z2 = jzjVar.o(i) == 1;
        int i13 = 0;
        while (iN < iK) {
            int i14 = iN + 1;
            boolean zS = jzjVar.s(iN);
            if (z2 && !zS) {
                fC = jyxVar.a(iN);
                fD = jyxVar.b(i14);
            } else if (z2) {
                fD = jyxVar.c(iN);
                fC = jyxVar.d(i14);
            } else if (zS) {
                fD = jyxVar.a(iN);
                fC = jyxVar.b(i14);
            } else {
                fC = jyxVar.c(iN);
                fD = jyxVar.d(i14);
            }
            fArr[i13] = fC;
            fArr[i13 + 1] = fD;
            i13 += 2;
            iN = i14;
        }
        Layout layout2 = jzbVar.a;
        int lineStart2 = layout2.getLineStart(i);
        int lineEnd2 = layout2.getLineEnd(i);
        int iB2 = jzbVar.b(lineStart2, false);
        int iC = jzbVar.c(iB2);
        int i15 = lineStart2 - iC;
        int i16 = lineEnd2 - iC;
        Bidi bidiE = jzbVar.e(iB2);
        if (bidiE == null || (bidiCreateLineBidi = bidiE.createLineBidi(i15, i16)) == null) {
            i2 = 0;
            jzaVarArr = new jza[]{new jza(lineStart2, lineEnd2, layout2.isRtlCharAt(lineStart2))};
        } else {
            int runCount = bidiCreateLineBidi.getRunCount();
            jzaVarArr = new jza[runCount];
            int i17 = 0;
            while (i17 < runCount) {
                int i18 = i12;
                Bidi bidi = bidiCreateLineBidi;
                jzaVarArr[i17] = new jza(bidiCreateLineBidi.getRunStart(i17) + lineStart2, bidiCreateLineBidi.getRunLimit(i17) + lineStart2, bidiCreateLineBidi.getRunLevel(i17) % 2 == 1 ? 1 : i18);
                i17++;
                bidiCreateLineBidi = bidi;
                i12 = i18;
            }
            i2 = i12;
        }
        fddo fddqVar = z ? new fddq(i2, fcur.C(jzaVarArr)) : new fddo(fcur.C(jzaVarArr), i2, -1);
        int i19 = fddqVar.b;
        int i20 = fddqVar.a;
        int i21 = fddqVar.c;
        if ((i21 <= 0 || i20 > i19) && (i21 >= 0 || i19 > i20)) {
            return -1;
        }
        while (true) {
            jza jzaVar = jzaVarArr[i20];
            boolean z3 = jzaVar.c;
            if (z3) {
                int i22 = (jzaVar.b - 1) - lineStart;
                f = fArr[i22 + i22];
            } else {
                int i23 = jzaVar.a - lineStart;
                f = fArr[i23 + i23];
            }
            float fB = z3 ? b(jzaVar.a, lineStart, fArr) : b(jzaVar.b - 1, lineStart, fArr);
            if (z) {
                if (c(rectF, f, fB)) {
                    if ((z3 || rectF.left > f) && (!z3 || rectF.right < fB)) {
                        int i24 = jzaVar.a;
                        i7 = jzaVar.b;
                        while (true) {
                            i3 = i21;
                            if (i7 - i24 <= 1) {
                                break;
                            }
                            int i25 = (i7 + i24) / 2;
                            int i26 = i25 - lineStart;
                            float f4 = fArr[i26 + i26];
                            if ((z3 || f4 <= rectF.left) && (!z3 || f4 >= rectF.right)) {
                                i24 = i25;
                            } else {
                                i7 = i25;
                            }
                            i21 = i3;
                        }
                        if (true != z3) {
                            i7 = i24;
                        }
                    } else {
                        i7 = jzaVar.a;
                        i3 = i21;
                    }
                    int iB3 = jzrVar.b(i7);
                    if (iB3 != -1 && (iF2 = jzrVar.f(iB3)) < (i8 = jzaVar.b)) {
                        jzaVarArr2 = jzaVarArr;
                        iF = fddu.f(iF2, jzaVar.a);
                        int iG = fddu.g(iB3, i8);
                        RectF rectF2 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                        int iG2 = iG;
                        while (true) {
                            if (z3) {
                                int i27 = (iG2 - 1) - lineStart;
                                f3 = fArr[i27 + i27];
                            } else {
                                int i28 = iF - lineStart;
                                f3 = fArr[i28 + i28];
                            }
                            rectF2.left = f3;
                            rectF2.right = z3 ? b(iF, lineStart, fArr) : b(iG2 - 1, lineStart, fArr);
                            if (((Boolean) fdatVar.a(rectF2, rectF)).booleanValue()) {
                                break;
                            }
                            iF = jzrVar.c(iF);
                            if (iF == -1 || iF >= i8) {
                                break;
                            }
                            iG2 = fddu.g(jzrVar.b(iF), i8);
                        }
                    }
                    iF = -1;
                } else {
                    i3 = i21;
                }
                jzaVarArr2 = jzaVarArr;
                iF = -1;
            } else {
                i3 = i21;
                jzaVarArr2 = jzaVarArr;
                if (c(rectF, f, fB)) {
                    if ((z3 || rectF.right < fB) && (!z3 || rectF.left > f)) {
                        int i29 = jzaVar.a;
                        i4 = jzaVar.b;
                        while (true) {
                            i5 = 1;
                            if (i4 - i29 <= 1) {
                                break;
                            }
                            int i30 = (i4 + i29) / 2;
                            int i31 = i30 - lineStart;
                            float f5 = fArr[i31 + i31];
                            if ((z3 || f5 <= rectF.right) && (!z3 || f5 >= rectF.left)) {
                                i29 = i30;
                            } else {
                                i4 = i30;
                            }
                        }
                        if (true != z3) {
                            i4 = i29;
                        }
                    } else {
                        i4 = jzaVar.b - 1;
                        i5 = 1;
                    }
                    int iF3 = jzrVar.f(i4 + i5);
                    if (iF3 != -1 && (iB = jzrVar.b(iF3)) > (i6 = jzaVar.a)) {
                        int iF4 = fddu.f(iF3, i6);
                        int iG3 = fddu.g(iB, jzaVar.b);
                        RectF rectF3 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                        int iF5 = iF4;
                        while (true) {
                            if (z3) {
                                int i32 = (iG3 - 1) - lineStart;
                                f2 = fArr[i32 + i32];
                            } else {
                                int i33 = iF5 - lineStart;
                                f2 = fArr[i33 + i33];
                            }
                            rectF3.left = f2;
                            rectF3.right = z3 ? b(iF5, lineStart, fArr) : b(iG3 - 1, lineStart, fArr);
                            if (((Boolean) fdatVar.a(rectF3, rectF)).booleanValue()) {
                                iF = iG3;
                                break;
                            }
                            iG3 = jzrVar.e(iG3);
                            if (iG3 == -1 || iG3 <= i6) {
                                break;
                            }
                            iF5 = fddu.f(jzrVar.f(iG3), i6);
                        }
                        iF = -1;
                    } else {
                        iF = -1;
                    }
                }
            }
            if (iF >= 0) {
                return iF;
            }
            if (i20 == i19) {
                return -1;
            }
            i20 += i3;
            jzaVarArr = jzaVarArr2;
            i21 = i3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final float b(int i, int i2, float[] fArr) {
        int i3 = i - i2;
        return fArr[i3 + i3 + 1];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean c(RectF rectF, float f, float f2) {
        return f2 >= rectF.left && f <= rectF.right;
    }
}
