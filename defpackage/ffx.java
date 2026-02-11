package defpackage;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorBoundsInfo;
import android.view.inputmethod.InputMethodManager;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ffx {
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public kew h;
    public jyi i;
    public kel j;
    public ihu k;
    public ihu l;
    private final fdap m;
    private final fft q;
    public final Object a = new Object();
    private final CursorAnchorInfo.Builder n = new CursorAnchorInfo.Builder();
    private final float[] o = iju.f();
    private final Matrix p = new Matrix();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ffx(fdap fdapVar, fft fftVar) {
        this.m = fdapVar;
        this.q = fftVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:54:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x016e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        fft fftVar;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int i;
        int i2;
        int i3;
        int i4;
        fft fftVar2 = this.q;
        InputMethodManager inputMethodManagerA = fftVar2.a();
        View view = fftVar2.a;
        if (!inputMethodManagerA.isActive(view) || this.h == null || this.j == null || this.i == null || this.k == null || this.l == null) {
            return;
        }
        float[] fArr = this.o;
        iju.c(fArr);
        this.m.invoke(new iju(fArr));
        ihu ihuVar = this.l;
        ihuVar.getClass();
        float f = ihuVar.b;
        ihuVar.getClass();
        iju.h(fArr, -f, -ihuVar.c);
        Matrix matrix = this.p;
        iih.a(matrix, fArr);
        CursorAnchorInfo.Builder builder = this.n;
        kew kewVar = this.h;
        kewVar.getClass();
        kel kelVar = this.j;
        kelVar.getClass();
        jyi jyiVar = this.i;
        jyiVar.getClass();
        ihu ihuVar2 = this.k;
        ihuVar2.getClass();
        ihu ihuVar3 = this.l;
        ihuVar3.getClass();
        boolean z7 = this.d;
        boolean z8 = this.e;
        boolean z9 = this.f;
        boolean z10 = this.g;
        builder.reset();
        builder.setMatrix(matrix);
        long j = kewVar.c;
        int iD = jyo.d(j);
        builder.setSelectionRange(iD, jyo.c(j));
        if (!z7 || iD < 0) {
            fftVar = fftVar2;
            z = z9;
            z2 = z10;
            z3 = z8;
            z4 = false;
        } else {
            int iA = kelVar.a(iD);
            ihu ihuVarN = jyiVar.n(iA);
            z3 = z8;
            float fE = fddu.e(ihuVarN.b, 0.0f, (int) (jyiVar.c >> 32));
            float f2 = ihuVarN.c;
            boolean zA = ffw.a(ihuVar2, fE, f2);
            float f3 = ihuVarN.e;
            boolean zA2 = ffw.a(ihuVar2, fE, f3);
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
            fftVar = fftVar2;
            z2 = z10;
            z = z9;
            z4 = false;
            builder.setInsertionMarkerLocation(fE, f2, f3, f3, i5);
        }
        if (z3) {
            jyo jyoVar = kewVar.d;
            int iD2 = jyoVar != null ? jyo.d(jyoVar.b) : -1;
            int iC = jyoVar != null ? jyo.c(jyoVar.b) : -1;
            if (iD2 < 0 || iD2 >= iC) {
                z5 = z;
                z6 = z4;
            } else {
                builder.setComposingText(iD2, kewVar.a().subSequence(iD2, iC));
                int iA2 = kelVar.a(iD2);
                int iA3 = kelVar.a(iC);
                float[] fArr2 = new float[(iA3 - iA2) * 4];
                kel kelVar2 = kelVar;
                jyiVar.b.n(jyp.a(iA2, iA3), fArr2);
                while (iD2 < iC) {
                    kel kelVar3 = kelVar2;
                    int iA4 = kelVar3.a(iD2);
                    int i6 = (iA4 - iA2) * 4;
                    int i7 = iA2;
                    boolean z11 = z;
                    ihu ihuVar4 = new ihu(fArr2[i6], fArr2[i6 + 1], fArr2[i6 + 2], fArr2[i6 + 3]);
                    boolean zI = ihuVar2.i(ihuVar4);
                    float f4 = ihuVar4.b;
                    int i8 = iC;
                    int i9 = iD2;
                    float f5 = ihuVar4.c;
                    if (ffw.a(ihuVar2, f4, f5)) {
                        float f6 = ihuVar4.d;
                        i3 = zI ? 1 : 0;
                        if (ffw.a(ihuVar2, f6, ihuVar4.e)) {
                            i4 = i3;
                        }
                        if (jyiVar.t(iA4) != 2) {
                            i4 |= 4;
                        }
                        builder.addCharacterBounds(i9, f4, f5, ihuVar4.d, ihuVar4.e, i4);
                        iD2 = i9 + 1;
                        fArr2 = fArr2;
                        iC = i8;
                        iA2 = i7;
                        z = z11;
                        kelVar2 = kelVar3;
                    } else {
                        i3 = zI ? 1 : 0;
                    }
                    i4 = i3 | 2;
                    if (jyiVar.t(iA4) != 2) {
                    }
                    builder.addCharacterBounds(i9, f4, f5, ihuVar4.d, ihuVar4.e, i4);
                    iD2 = i9 + 1;
                    fArr2 = fArr2;
                    iC = i8;
                    iA2 = i7;
                    z = z11;
                    kelVar2 = kelVar3;
                }
                z5 = z;
                z6 = false;
            }
        }
        if (Build.VERSION.SDK_INT >= 33 && z5) {
            builder.setEditorBoundsInfo(new EditorBoundsInfo.Builder().setEditorBounds(ikh.c(ihuVar3)).setHandwritingBounds(ikh.c(ihuVar3)).build());
        }
        if (Build.VERSION.SDK_INT >= 34 && z2 && !ihuVar2.h() && (i = jyiVar.i(ihuVar2.c)) <= (i2 = jyiVar.i(ihuVar2.e))) {
            while (true) {
                builder.addVisibleLineBounds(jyiVar.c(i), jyiVar.e(i), jyiVar.d(i), jyiVar.b(i));
                if (i == i2) {
                    break;
                } else {
                    i++;
                }
            }
        }
        fftVar.a().updateCursorAnchorInfo(view, builder.build());
        this.c = z6;
    }
}
