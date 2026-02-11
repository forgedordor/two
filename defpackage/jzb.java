package defpackage;

import android.text.Layout;
import android.text.TextUtils;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class jzb {
    public final Layout a;
    private final List b;
    private final List c;
    private final boolean[] d;
    private char[] e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public jzb(Layout layout) {
        this.a = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iN = fdgn.N(this.a.getText(), '\n', length, 4);
            length = iN < 0 ? this.a.getText().length() : iN + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < this.a.getText().length());
        this.b = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList2.add(null);
        }
        this.c = arrayList2;
        this.d = new boolean[this.b.size()];
        this.b.size();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final float g(int i, boolean z) {
        Layout layout = this.a;
        int iG = fddu.g(i, layout.getLineEnd(layout.getLineForOffset(i)));
        return z ? layout.getPrimaryHorizontal(iG) : layout.getSecondaryHorizontal(iG);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float a(int i, boolean z, boolean z2) {
        int i2;
        int i3;
        int iD = i;
        if (!z2) {
            return g(i, z);
        }
        Layout layout = this.a;
        int iA = jyz.a(layout, iD);
        int lineStart = layout.getLineStart(iA);
        int lineEnd = layout.getLineEnd(iA);
        if (iD != lineStart && iD != lineEnd) {
            return g(i, z);
        }
        if (iD == 0 || iD == layout.getText().length()) {
            return g(i, z);
        }
        boolean z3 = true;
        int iB = b(iD, true);
        boolean zF = f(iB);
        int iD2 = d(lineEnd, lineStart);
        int iC = c(iB);
        int i4 = lineStart - iC;
        int i5 = iD2 - iC;
        Bidi bidiE = e(iB);
        Bidi bidiCreateLineBidi = bidiE != null ? bidiE.createLineBidi(i4, i5) : null;
        if (bidiCreateLineBidi == null || bidiCreateLineBidi.getRunCount() == 1) {
            boolean zIsRtlCharAt = layout.isRtlCharAt(lineStart);
            if (!z && zF != zIsRtlCharAt) {
                z3 = zF;
            } else if (zF) {
                z3 = false;
            }
            return (iD != lineStart ? z3 : !z3) ? layout.getLineRight(iA) : layout.getLineLeft(iA);
        }
        int runCount = bidiCreateLineBidi.getRunCount();
        jza[] jzaVarArr = new jza[runCount];
        for (int i6 = 0; i6 < runCount; i6++) {
            jzaVarArr[i6] = new jza(bidiCreateLineBidi.getRunStart(i6) + lineStart, bidiCreateLineBidi.getRunLimit(i6) + lineStart, bidiCreateLineBidi.getRunLevel(i6) % 2 == 1);
        }
        int runCount2 = bidiCreateLineBidi.getRunCount();
        byte[] bArr = new byte[runCount2];
        for (int i7 = 0; i7 < runCount2; i7++) {
            bArr[i7] = (byte) bidiCreateLineBidi.getRunLevel(i7);
        }
        Bidi.reorderVisually(bArr, 0, jzaVarArr, 0, runCount);
        if (iD == lineStart) {
            int i8 = 0;
            while (true) {
                if (i8 >= runCount) {
                    i8 = -1;
                    break;
                }
                if (jzaVarArr[i8].a == iD) {
                    break;
                }
                i8++;
            }
            jza jzaVar = jzaVarArr[i8];
            if (z || zF == jzaVar.c) {
                zF = !zF;
            }
            if (i8 != 0) {
                i3 = i8;
            } else {
                if (zF) {
                    return layout.getLineLeft(iA);
                }
                i3 = 0;
            }
            return (i3 != fcur.C(jzaVarArr) || zF) ? zF ? layout.getPrimaryHorizontal(jzaVarArr[i3 - 1].a) : layout.getPrimaryHorizontal(jzaVarArr[i3 + 1].a) : layout.getLineRight(iA);
        }
        if (iD > iD2) {
            iD = d(iD, lineStart);
        }
        int i9 = 0;
        while (true) {
            if (i9 >= runCount) {
                i9 = -1;
                break;
            }
            if (jzaVarArr[i9].b == iD) {
                break;
            }
            i9++;
        }
        jza jzaVar2 = jzaVarArr[i9];
        if (!z && zF != jzaVar2.c) {
            zF = !zF;
        }
        if (i9 != 0) {
            i2 = i9;
        } else {
            if (zF) {
                return layout.getLineLeft(iA);
            }
            i2 = 0;
        }
        return (i2 != fcur.C(jzaVarArr) || zF) ? zF ? layout.getPrimaryHorizontal(jzaVarArr[i2 - 1].b) : layout.getPrimaryHorizontal(jzaVarArr[i2 + 1].b) : layout.getLineRight(iA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int b(int i, boolean z) {
        List list = this.b;
        int iO = fcva.o(list, Integer.valueOf(i));
        int i2 = iO < 0 ? -(iO + 1) : iO + 1;
        if (z && i2 > 0) {
            int i3 = i2 - 1;
            if (i == ((Number) list.get(i3)).intValue()) {
                return i3;
            }
        }
        return i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int c(int i) {
        if (i == 0) {
            return 0;
        }
        return ((Number) this.b.get(i - 1)).intValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int d(int i, int i2) {
        while (i > i2) {
            int i3 = i - 1;
            char cCharAt = this.a.getText().charAt(i3);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != 5760) {
                if (fdbq.a(cCharAt, 8192) >= 0 && fdbq.a(cCharAt, 8202) <= 0) {
                    if (cCharAt == 8199) {
                        cCharAt = 8199;
                    } else {
                        continue;
                    }
                }
                if (cCharAt != 8287 && cCharAt != 12288) {
                    break;
                }
            }
            i = i3;
        }
        return i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bidi e(int i) {
        Bidi bidi;
        boolean[] zArr = this.d;
        if (zArr[i]) {
            return (Bidi) this.c.get(i);
        }
        int iIntValue = i == 0 ? 0 : ((Number) this.b.get(i - 1)).intValue();
        int iIntValue2 = ((Number) this.b.get(i)).intValue();
        int i2 = iIntValue2 - iIntValue;
        char[] cArr = this.e;
        if (cArr == null || cArr.length < i2) {
            cArr = new char[i2];
        }
        char[] cArr2 = cArr;
        TextUtils.getChars(this.a.getText(), iIntValue, iIntValue2, cArr2, 0);
        if (Bidi.requiresBidi(cArr2, 0, i2)) {
            bidi = new Bidi(cArr2, 0, null, 0, i2, f(i) ? 1 : 0);
            if (bidi.getRunCount() == 1) {
                bidi = null;
            }
        }
        this.c.set(i, bidi);
        zArr[i] = true;
        if (bidi != null) {
            char[] cArr3 = this.e;
            cArr2 = cArr2 == cArr3 ? null : cArr3;
        }
        this.e = cArr2;
        return bidi;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean f(int i) {
        Layout layout = this.a;
        return layout.getParagraphDirection(layout.getLineForOffset(c(i))) == -1;
    }
}
