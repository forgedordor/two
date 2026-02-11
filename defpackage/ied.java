package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import androidx.compose.ui.platform.AndroidComposeView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ied implements View.OnAttachStateChangeListener, lun {
    public final AndroidComposeView a;
    public jog e;
    public boolean f;
    private final fdae i;
    private jqf j;
    private long n;
    private final List k = new ArrayList();
    public int h = 1;
    public boolean b = true;
    private final fdoa l = fdod.a(1, 0, 6);
    public final Handler c = new Handler(Looper.getMainLooper());
    private ctj m = ctk.a();
    public final cuh d = new cuh((byte[]) null);
    public final Runnable g = new Runnable() { // from class: idx
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // java.lang.Runnable
        public final void run() {
            char c;
            long j;
            long j2;
            long j3;
            ctj ctjVar;
            int[] iArr;
            long[] jArr;
            ctj ctjVar2;
            int[] iArr2;
            long[] jArr2;
            long j4;
            int i;
            int i2;
            long[] jArr3;
            long j5;
            char c2;
            long j6;
            ied iedVar = this.a;
            if (iedVar.n()) {
                Trace.beginSection("ContentCapture:changeChecker");
                try {
                    AndroidComposeView androidComposeView = iedVar.a;
                    androidComposeView.q(true);
                    cuh cuhVar = iedVar.d;
                    int[] iArr3 = cuhVar.b;
                    long[] jArr4 = cuhVar.a;
                    int length = jArr4.length - 2;
                    char c3 = 7;
                    long j7 = -9187201950435737472L;
                    int i3 = 8;
                    if (length >= 0) {
                        int i4 = 0;
                        j2 = 128;
                        while (true) {
                            long j8 = jArr4[i4];
                            j3 = 255;
                            if ((((~j8) << c3) & j8 & j7) != j7) {
                                int i5 = 8 - ((~(i4 - length)) >>> 31);
                                int i6 = 0;
                                while (i6 < i5) {
                                    if ((j8 & 255) < 128) {
                                        c2 = c3;
                                        int i7 = iArr3[(i4 << 3) + i6];
                                        j6 = j7;
                                        if (!iedVar.g().b(i7)) {
                                            iedVar.i(i7);
                                            iedVar.j();
                                        }
                                    } else {
                                        c2 = c3;
                                        j6 = j7;
                                    }
                                    j8 >>= 8;
                                    i6++;
                                    c3 = c2;
                                    j7 = j6;
                                }
                                c = c3;
                                j = j7;
                                if (i5 != 8) {
                                    break;
                                }
                            } else {
                                c = c3;
                                j = j7;
                            }
                            if (i4 == length) {
                                break;
                            }
                            i4++;
                            c3 = c;
                            j7 = j;
                        }
                    } else {
                        c = 7;
                        j = -9187201950435737472L;
                        j2 = 128;
                        j3 = 255;
                    }
                    Trace.beginSection("ContentCapture:sendAppearEvents");
                    iedVar.k(androidComposeView.q.a(), iedVar.e);
                    Trace.endSection();
                    ctj ctjVarG = iedVar.g();
                    int[] iArr4 = ctjVarG.b;
                    long[] jArr5 = ctjVarG.a;
                    int length2 = jArr5.length - 2;
                    if (length2 >= 0) {
                        int i8 = 0;
                        while (true) {
                            long j9 = jArr5[i8];
                            if ((((~j9) << c) & j9 & j) != j) {
                                int i9 = 8 - ((~(i8 - length2)) >>> 31);
                                int i10 = 0;
                                while (i10 < i9) {
                                    if ((j9 & j3) < j2) {
                                        int i11 = iArr4[(i8 << 3) + i10];
                                        jog jogVar = (jog) iedVar.d.a(i11);
                                        jsn jsnVar = (jsn) ctjVarG.a(i11);
                                        jsl jslVar = jsnVar != null ? jsnVar.a : null;
                                        if (jslVar == null) {
                                            itw.b("no value for specified key");
                                            throw new fcta();
                                        }
                                        if (jogVar == null) {
                                            jsc jscVar = jslVar.c;
                                            cuz cuzVar = jscVar.a;
                                            Object[] objArr = cuzVar.b;
                                            long[] jArr6 = cuzVar.a;
                                            int i12 = i3;
                                            int length3 = jArr6.length - 2;
                                            ctjVar2 = ctjVarG;
                                            iArr2 = iArr4;
                                            if (length3 >= 0) {
                                                int i13 = 0;
                                                while (true) {
                                                    long j10 = jArr6[i13];
                                                    j4 = j9;
                                                    if ((((~j10) << c) & j10 & j) != j) {
                                                        int i14 = 8 - ((~(i13 - length3)) >>> 31);
                                                        for (int i15 = 0; i15 < i14; i15++) {
                                                            if ((j10 & j3) < j2) {
                                                                j5 = j10;
                                                                jtn jtnVar = (jtn) objArr[(i13 << 3) + i15];
                                                                jtn jtnVar2 = jte.A;
                                                                if (fdbq.f(jtnVar, jtnVar2)) {
                                                                    List list = (List) jsd.a(jscVar, jtnVar2);
                                                                    iedVar.l(jslVar.e, String.valueOf(list != null ? (juo) fcva.P(list) : null));
                                                                }
                                                            } else {
                                                                j5 = j10;
                                                            }
                                                            j10 = j5 >> i12;
                                                        }
                                                        i = i12;
                                                        if (i14 != i) {
                                                            jArr2 = jArr5;
                                                            break;
                                                        }
                                                    }
                                                    if (i13 == length3) {
                                                        break;
                                                    }
                                                    i13++;
                                                    j9 = j4;
                                                    i12 = 8;
                                                }
                                            } else {
                                                j4 = j9;
                                            }
                                            jArr2 = jArr5;
                                        } else {
                                            ctjVar2 = ctjVarG;
                                            iArr2 = iArr4;
                                            j4 = j9;
                                            jsc jscVar2 = jslVar.c;
                                            cuz cuzVar2 = jscVar2.a;
                                            Object[] objArr2 = cuzVar2.b;
                                            long[] jArr7 = cuzVar2.a;
                                            int length4 = jArr7.length - 2;
                                            if (length4 >= 0) {
                                                int i16 = 0;
                                                while (true) {
                                                    long j11 = jArr7[i16];
                                                    long[] jArr8 = jArr7;
                                                    Object[] objArr3 = objArr2;
                                                    if ((((~j11) << c) & j11 & j) != j) {
                                                        int i17 = 8 - ((~(i16 - length4)) >>> 31);
                                                        int i18 = 0;
                                                        while (i18 < i17) {
                                                            if ((j11 & j3) < j2) {
                                                                i2 = i18;
                                                                jtn jtnVar3 = (jtn) objArr3[(i16 << 3) + i18];
                                                                jArr3 = jArr5;
                                                                jtn jtnVar4 = jte.A;
                                                                if (fdbq.f(jtnVar3, jtnVar4)) {
                                                                    List list2 = (List) jsd.a(jogVar.a, jtnVar4);
                                                                    juo juoVar = list2 != null ? (juo) fcva.P(list2) : null;
                                                                    List list3 = (List) jsd.a(jscVar2, jtnVar4);
                                                                    juo juoVar2 = list3 != null ? (juo) fcva.P(list3) : null;
                                                                    if (!fdbq.f(juoVar, juoVar2)) {
                                                                        iedVar.l(jslVar.e, String.valueOf(juoVar2));
                                                                    }
                                                                }
                                                            } else {
                                                                i2 = i18;
                                                                jArr3 = jArr5;
                                                            }
                                                            j11 >>= 8;
                                                            i18 = i2 + 1;
                                                            jArr5 = jArr3;
                                                        }
                                                        jArr2 = jArr5;
                                                        if (i17 != 8) {
                                                            i = 8;
                                                            break;
                                                        }
                                                    } else {
                                                        jArr2 = jArr5;
                                                    }
                                                    if (i16 == length4) {
                                                        break;
                                                    }
                                                    i16++;
                                                    objArr2 = objArr3;
                                                    jArr7 = jArr8;
                                                    jArr5 = jArr2;
                                                }
                                            } else {
                                                jArr2 = jArr5;
                                            }
                                        }
                                        i = 8;
                                    } else {
                                        ctjVar2 = ctjVarG;
                                        iArr2 = iArr4;
                                        jArr2 = jArr5;
                                        j4 = j9;
                                        i = i3;
                                    }
                                    j9 = j4 >> i;
                                    i10++;
                                    i3 = i;
                                    ctjVarG = ctjVar2;
                                    iArr4 = iArr2;
                                    jArr5 = jArr2;
                                }
                                ctjVar = ctjVarG;
                                iArr = iArr4;
                                jArr = jArr5;
                                if (i9 != i3) {
                                    break;
                                }
                            } else {
                                ctjVar = ctjVarG;
                                iArr = iArr4;
                                jArr = jArr5;
                            }
                            if (i8 == length2) {
                                break;
                            }
                            i8++;
                            ctjVarG = ctjVar;
                            iArr4 = iArr;
                            jArr5 = jArr;
                            i3 = 8;
                        }
                    }
                    cuh cuhVar2 = iedVar.d;
                    cuhVar2.e();
                    ctj ctjVarG2 = iedVar.g();
                    int[] iArr5 = ctjVarG2.b;
                    Object[] objArr4 = ctjVarG2.c;
                    long[] jArr9 = ctjVarG2.a;
                    int length5 = jArr9.length - 2;
                    if (length5 >= 0) {
                        int i19 = 0;
                        while (true) {
                            long j12 = jArr9[i19];
                            if ((((~j12) << c) & j12 & j) != j) {
                                int i20 = 8 - ((~(i19 - length5)) >>> 31);
                                for (int i21 = 0; i21 < i20; i21++) {
                                    if ((j12 & j3) < j2) {
                                        int i22 = (i19 << 3) + i21;
                                        cuhVar2.f(iArr5[i22], new jog(((jsn) objArr4[i22]).a, iedVar.g()));
                                    }
                                    j12 >>= 8;
                                }
                                if (i20 != 8) {
                                    break;
                                }
                            }
                            if (i19 == length5) {
                                break;
                            } else {
                                i19++;
                            }
                        }
                    }
                    iedVar.e = new jog(iedVar.a.q.a(), iedVar.g());
                    iedVar.f = false;
                } catch (Throwable th) {
                    throw th;
                } finally {
                    Trace.endSection();
                }
            }
        }
    };

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ied(AndroidComposeView androidComposeView, fdae fdaeVar) {
        this.a = androidComposeView;
        this.i = fdaeVar;
        this.e = new jog(androidComposeView.q.a(), ctk.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void o(jsl jslVar, fdat fdatVar) {
        List listJ = jslVar.j();
        int size = listJ.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = listJ.get(i2);
            if (g().b(((jsl) obj).e)) {
                fdatVar.a(Integer.valueOf(i), obj);
                i++;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void p() {
        jqf jqfVar = this.j;
        if (jqfVar != null && Build.VERSION.SDK_INT >= 29) {
            List list = this.k;
            if (list.isEmpty()) {
                return;
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                iee ieeVar = (iee) list.get(i);
                if (ieeVar.c - 1 != 0) {
                    AutofillId autofillIdA = jqfVar.a(ieeVar.a);
                    if (autofillIdA != null && Build.VERSION.SDK_INT >= 29) {
                        ied$$ExternalSyntheticApiModelOutline0.m(jqfVar.a).notifyViewDisappeared(autofillIdA);
                    }
                } else {
                    jqh jqhVar = ieeVar.b;
                    if (jqhVar != null && Build.VERSION.SDK_INT >= 29) {
                        ied$$ExternalSyntheticApiModelOutline0.m(jqfVar.a).notifyViewAppeared((ViewStructure) jqhVar.a);
                    }
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                ied$$ExternalSyntheticApiModelOutline0.m(jqfVar.a).notifyViewsDisappeared(iy$$ExternalSyntheticApiModelOutline1.m511m(jqg.a(jqfVar.b).a), new long[]{Long.MIN_VALUE});
            }
            list.clear();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void q(jsl jslVar) {
        if (n()) {
            i(jslVar.e);
            List listJ = jslVar.j();
            int size = listJ.size();
            for (int i = 0; i < size; i++) {
                q((jsl) listJ.get(i));
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lun
    public final void f(lvj lvjVar) {
        q(this.a.q.a());
        p();
        this.j = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ctj g() {
        if (this.b) {
            this.b = false;
            this.m = jsp.c(this.a.q);
            this.n = System.currentTimeMillis();
        }
        return this.m;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lun
    public final void gG(lvj lvjVar) {
        this.j = (jqf) this.i.invoke();
        m(-1, this.a.q.a());
        p();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x007e -> B:17:0x0043). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(fcxy fcxyVar) throws Throwable {
        iea ieaVar;
        fdoc fdocVarR;
        if (fcxyVar instanceof iea) {
            ieaVar = (iea) fcxyVar;
            int i = ieaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ieaVar.c = i - Integer.MIN_VALUE;
            } else {
                ieaVar = new iea(this, fcxyVar);
            }
        }
        Object objA = ieaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ieaVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fdocVarR = this.l.r();
        } else {
            if (i2 == 1) {
                fdocVarR = ieaVar.d;
                fctl.b(objA);
                if (((Boolean) objA).booleanValue()) {
                    return fctx.a;
                }
                fdocVarR.b();
                if (n()) {
                    p();
                }
                if (!this.f) {
                    this.f = true;
                    this.c.post(this.g);
                }
                ieaVar.d = (fdnq) fdocVarR;
                ieaVar.c = 2;
                if (fdkj.c(100L, ieaVar) != fcylVar) {
                }
                return fcylVar;
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdocVarR = ieaVar.d;
            fctl.b(objA);
        }
        ieaVar.d = (fdnq) fdocVarR;
        ieaVar.c = 1;
        objA = fdocVarR.a(ieaVar);
        if (objA != fcylVar) {
            if (((Boolean) objA).booleanValue()) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(int i) {
        this.k.add(new iee(i, this.n, 2, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j() {
        this.l.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(jsl jslVar, jog jogVar) {
        o(jslVar, new ieb(jogVar, this));
        List listJ = jslVar.j();
        int size = listJ.size();
        for (int i = 0; i < size; i++) {
            jsl jslVar2 = (jsl) listJ.get(i);
            ctj ctjVarG = g();
            int i2 = jslVar2.e;
            if (ctjVarG.b(i2)) {
                cuh cuhVar = this.d;
                if (cuhVar.b(i2)) {
                    Object objA = cuhVar.a(i2);
                    if (objA == null) {
                        itw.b("node not present in pruned tree before this change");
                        throw new fcta();
                    }
                    k(jslVar2, (jog) objA);
                } else {
                    continue;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l(int i, String str) {
        jqf jqfVar;
        if (Build.VERSION.SDK_INT >= 29 && (jqfVar = this.j) != null) {
            AutofillId autofillIdA = jqfVar.a(i);
            if (autofillIdA == null) {
                itw.b("Invalid content capture ID");
                throw new fcta();
            }
            if (Build.VERSION.SDK_INT >= 29) {
                ied$$ExternalSyntheticApiModelOutline0.m(jqfVar.a).notifyViewTextChanged(autofillIdA, str);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0184  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(int i, jsl jslVar) {
        jrn jrnVar;
        Object objA;
        jer jerVarE;
        jqh jqhVar;
        String strD;
        if (n()) {
            jsc jscVar = jslVar.c;
            Boolean bool = (Boolean) jsd.a(jscVar, jte.C);
            if (this.h == 1 && fdbq.f(bool, true)) {
                jrn jrnVar2 = (jrn) jsd.a(jscVar, jsa.l);
                if (jrnVar2 != null) {
                }
            } else if (this.h == 2 && fdbq.f(bool, false) && (jrnVar = (jrn) jsd.a(jscVar, jsa.l)) != null) {
            }
            int i2 = jslVar.e;
            jqf jqfVar = this.j;
            if (jqfVar != null && Build.VERSION.SDK_INT >= 29) {
                jqe jqeVarA = jqg.a(this.a);
                if (jslVar.h() != null) {
                    objA = jqfVar.a(r10.e);
                    if (objA == null) {
                        jqhVar = null;
                    }
                } else {
                    objA = jqeVarA.a;
                }
                jqh jqhVar2 = Build.VERSION.SDK_INT >= 29 ? new jqh(ied$$ExternalSyntheticApiModelOutline0.m(jqfVar.a).newVirtualViewStructure(iy$$ExternalSyntheticApiModelOutline1.m511m(objA), i2)) : null;
                if (jqhVar2 != null && !jscVar.f(jte.J)) {
                    ViewStructure viewStructure = (ViewStructure) jqhVar2.a;
                    Bundle extras = viewStructure.getExtras();
                    if (extras != null) {
                        extras.putLong("android.view.contentcapture.EventTimestamp", this.n);
                        extras.putInt("android.view.ViewStructure.extra.EXTRA_VIEW_NODE_INDEX", i);
                    }
                    String str = (String) jsd.a(jscVar, jte.y);
                    if (str != null) {
                        viewStructure.setId(i2, null, null, str);
                    }
                    Boolean bool2 = (Boolean) jsd.a(jscVar, jte.m);
                    if (bool2 != null) {
                        bool2.booleanValue();
                        jqhVar2.a("android.widget.ViewGroup");
                    }
                    List list = (List) jsd.a(jscVar, jte.A);
                    if (list != null) {
                        jqhVar2.a("android.widget.TextView");
                        jqhVar2.b(kjw.d(list, "\n", null, 62));
                    }
                    juo juoVar = (juo) jsd.a(jscVar, jte.E);
                    if (juoVar != null) {
                        jqhVar2.a("android.widget.EditText");
                        jqhVar2.b(juoVar);
                    }
                    List list2 = (List) jsd.a(jscVar, jte.a);
                    if (list2 != null) {
                        viewStructure.setContentDescription(kjw.d(list2, "\n", null, 62));
                    }
                    jrw jrwVar = (jrw) jsd.a(jscVar, jte.x);
                    if (jrwVar != null && (strD = joh.d(jrwVar.a)) != null) {
                        jqhVar2.a(strD);
                    }
                    jyi jyiVarC = joh.c(jscVar);
                    if (jyiVarC != null) {
                        jyh jyhVar = jyiVarC.a;
                        float fA = kjl.a(jyhVar.b.g());
                        kio kioVar = jyhVar.g;
                        viewStructure.setTextStyle(fA * kioVar.ed() * kioVar.ee(), 0, 0, 0);
                    }
                    jsl jslVarH = jslVar.h();
                    if (jslVarH != null && (jerVarE = jslVar.e()) != null) {
                        jer jerVar = true == jerVarE.u() ? jerVarE : null;
                        ihu ihuVarO = jerVar != null ? jbg.e(jslVarH.a, 8).o(jerVar, true) : ihu.a;
                        float f = ihuVarO.d;
                        float f2 = ihuVarO.b;
                        float f3 = ihuVarO.e;
                        float f4 = ihuVarO.c;
                        viewStructure.setDimens((int) f2, (int) f4, 0, 0, (int) (f - f2), (int) (f3 - f4));
                        jqhVar = jqhVar2;
                    }
                }
            }
            if (jqhVar != null) {
                this.k.add(new iee(i2, this.n, 1, jqhVar));
            }
            o(jslVar, new iec(this));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean n() {
        return this.j != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.c.removeCallbacks(this.g);
        this.j = null;
    }

    @Override // defpackage.lun
    public final /* synthetic */ void c(lvj lvjVar) {
    }

    @Override // defpackage.lun
    public final /* synthetic */ void d(lvj lvjVar) {
    }

    @Override // defpackage.lun
    public final /* synthetic */ void fh(lvj lvjVar) {
    }

    @Override // defpackage.lun
    public final /* synthetic */ void gF(lvj lvjVar) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
