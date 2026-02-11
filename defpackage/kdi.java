package defpackage;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorBoundsInfo;
import android.view.inputmethod.InputMethodManager;

/* compiled from: PG */
@fcsv
/* loaded from: classes.dex */
public final class kdi {
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public kew h;
    public jyi i;
    public kel j;
    public ihu l;
    public ihu m;
    private final iro n;
    private final kea r;
    public final Object a = new Object();
    public fdap k = kdh.a;
    private final CursorAnchorInfo.Builder o = new CursorAnchorInfo.Builder();
    private final float[] p = iju.f();
    private final Matrix q = new Matrix();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public kdi(iro iroVar, kea keaVar) {
        this.n = iroVar;
        this.r = keaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0148 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        kea keaVar;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i;
        int i2;
        int i3;
        int i4;
        kea keaVar2 = this.r;
        InputMethodManager inputMethodManagerA = keaVar2.a();
        View view = keaVar2.a;
        if (inputMethodManagerA.isActive(view)) {
            fdap fdapVar = this.k;
            float[] fArr = this.p;
            fdapVar.invoke(new iju(fArr));
            this.n.g(fArr);
            Matrix matrix = this.q;
            iih.a(matrix, fArr);
            CursorAnchorInfo.Builder builder = this.o;
            kew kewVar = this.h;
            kewVar.getClass();
            kel kelVar = this.j;
            kelVar.getClass();
            jyi jyiVar = this.i;
            jyiVar.getClass();
            ihu ihuVar = this.l;
            ihuVar.getClass();
            ihu ihuVar2 = this.m;
            ihuVar2.getClass();
            boolean z6 = this.d;
            boolean z7 = this.e;
            boolean z8 = this.f;
            boolean z9 = this.g;
            builder.reset();
            builder.setMatrix(matrix);
            long j = kewVar.c;
            int iD = jyo.d(j);
            builder.setSelectionRange(iD, jyo.c(j));
            if (!z6 || iD < 0) {
                keaVar = keaVar2;
                z = z8;
                z2 = z9;
                z3 = z7;
                z4 = false;
            } else {
                int iA = kelVar.a(iD);
                ihu ihuVarN = jyiVar.n(iA);
                z3 = z7;
                float fE = fddu.e(ihuVarN.b, 0.0f, (int) (jyiVar.c >> 32));
                float f = ihuVarN.c;
                boolean zA = kdf.a(ihuVar, fE, f);
                float f2 = ihuVarN.e;
                boolean zA2 = kdf.a(ihuVar, fE, f2);
                int iT = jyiVar.t(iA);
                int i5 = 1;
                if (!zA && !zA2) {
                    i5 = 0;
                }
                if (!zA || !zA2) {
                    i5 |= 2;
                }
                if (iT == 2) {
                    i5 |= 4;
                }
                keaVar = keaVar2;
                z2 = z9;
                z = z8;
                z4 = false;
                builder.setInsertionMarkerLocation(fE, f, f2, f2, i5);
            }
            if (z3) {
                jyo jyoVar = kewVar.d;
                int iD2 = jyoVar != null ? jyo.d(jyoVar.b) : -1;
                int iC = jyoVar != null ? jyo.c(jyoVar.b) : -1;
                if (iD2 < 0 || iD2 >= iC) {
                    z5 = z;
                } else {
                    builder.setComposingText(iD2, kewVar.a().subSequence(iD2, iC));
                    int iA2 = kelVar.a(iD2);
                    int iA3 = kelVar.a(iC);
                    float[] fArr2 = new float[(iA3 - iA2) * 4];
                    z5 = z;
                    jyiVar.b.n(jyp.a(iA2, iA3), fArr2);
                    while (iD2 < iC) {
                        int iA4 = kelVar.a(iD2);
                        int i6 = (iA4 - iA2) * 4;
                        int i7 = iA2;
                        ihu ihuVar3 = new ihu(fArr2[i6], fArr2[i6 + 1], fArr2[i6 + 2], fArr2[i6 + 3]);
                        boolean zI = ihuVar.i(ihuVar3);
                        float f3 = ihuVar3.b;
                        int i8 = iC;
                        int i9 = iD2;
                        float f4 = ihuVar3.c;
                        if (kdf.a(ihuVar, f3, f4)) {
                            float f5 = ihuVar3.d;
                            i3 = zI ? 1 : 0;
                            if (kdf.a(ihuVar, f5, ihuVar3.e)) {
                                i4 = i3;
                            }
                            if (jyiVar.t(iA4) != 2) {
                                i4 |= 4;
                            }
                            builder.addCharacterBounds(i9, f3, f4, ihuVar3.d, ihuVar3.e, i4);
                            iD2 = i9 + 1;
                            iC = i8;
                            fArr2 = fArr2;
                            z4 = false;
                            iA2 = i7;
                        } else {
                            i3 = zI ? 1 : 0;
                        }
                        i4 = i3 | 2;
                        if (jyiVar.t(iA4) != 2) {
                        }
                        builder.addCharacterBounds(i9, f3, f4, ihuVar3.d, ihuVar3.e, i4);
                        iD2 = i9 + 1;
                        iC = i8;
                        fArr2 = fArr2;
                        z4 = false;
                        iA2 = i7;
                    }
                }
            }
            boolean z10 = z4;
            if (Build.VERSION.SDK_INT >= 33 && z5) {
                builder.setEditorBoundsInfo(new EditorBoundsInfo.Builder().setEditorBounds(ikh.c(ihuVar2)).setHandwritingBounds(ikh.c(ihuVar2)).build());
            }
            if (Build.VERSION.SDK_INT >= 34 && z2 && !ihuVar.h() && (i = jyiVar.i(ihuVar.c)) <= (i2 = jyiVar.i(ihuVar.e))) {
                while (true) {
                    builder.addVisibleLineBounds(jyiVar.c(i), jyiVar.e(i), jyiVar.d(i), jyiVar.b(i));
                    if (i == i2) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            keaVar.a().updateCursorAnchorInfo(view, builder.build());
            this.c = z10;
        }
    }
}
