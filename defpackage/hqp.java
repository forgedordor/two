package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class hqp extends fcyz implements fdau {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    Object f;
    Object g;
    Object h;
    int i;
    /* synthetic */ Object j;
    final /* synthetic */ hqq k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hqp(hqq hqqVar, fcxy fcxyVar) {
        super(3, fcxyVar);
        this.k = hqqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(hqq hqqVar, List list, List list2, List list3, cva cvaVar, cva cvaVar2, cva cvaVar3, cva cvaVar4) {
        char c;
        long j;
        long j2;
        synchronized (hqqVar.d) {
            list.clear();
            list2.clear();
            int size = list3.size();
            for (int i = 0; i < size; i++) {
                hnq hnqVar = (hnq) list3.get(i);
                hnqVar.g();
                hqqVar.y(hnqVar);
            }
            list3.clear();
            Object[] objArr = cvaVar.b;
            long[] jArr = cvaVar.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                j = 255;
                while (true) {
                    long j3 = jArr[i2];
                    c = 7;
                    j2 = -9187201950435737472L;
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                        for (int i4 = 0; i4 < i3; i4++) {
                            if ((j3 & 255) < 128) {
                                hnq hnqVar2 = (hnq) objArr[(i2 << 3) + i4];
                                hnqVar2.g();
                                hqqVar.y(hnqVar2);
                            }
                            j3 >>= 8;
                        }
                        if (i3 != 8) {
                            break;
                        } else if (i2 == length) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
            c = 7;
            j = 255;
            j2 = -9187201950435737472L;
            cvaVar.a();
            Object[] objArr2 = cvaVar2.b;
            long[] jArr2 = cvaVar2.a;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                int i5 = 0;
                while (true) {
                    long j4 = jArr2[i5];
                    if ((((~j4) << c) & j4 & j2) != j2) {
                        int i6 = 8 - ((~(i5 - length2)) >>> 31);
                        for (int i7 = 0; i7 < i6; i7++) {
                            if ((j4 & j) < 128) {
                                ((hnq) objArr2[(i5 << 3) + i7]).k();
                            }
                            j4 >>= 8;
                        }
                        if (i6 != 8) {
                            break;
                        } else if (i5 == length2) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                }
            }
            cvaVar2.a();
            cvaVar3.a();
            Object[] objArr3 = cvaVar4.b;
            long[] jArr3 = cvaVar4.a;
            int length3 = jArr3.length - 2;
            if (length3 >= 0) {
                int i8 = 0;
                while (true) {
                    long j5 = jArr3[i8];
                    if ((((~j5) << c) & j5 & j2) != j2) {
                        int i9 = 8 - ((~(i8 - length3)) >>> 31);
                        for (int i10 = 0; i10 < i9; i10++) {
                            if ((j5 & j) < 128) {
                                hnq hnqVar3 = (hnq) objArr3[(i8 << 3) + i10];
                                hnqVar3.g();
                                hqqVar.y(hnqVar3);
                            }
                            j5 >>= 8;
                        }
                        if (i9 != 8) {
                            break;
                        } else if (i8 == length3) {
                            break;
                        } else {
                            i8++;
                        }
                    }
                }
            }
            cvaVar4.a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void e(List list, hqq hqqVar) {
        list.clear();
        synchronized (hqqVar.d) {
            List list2 = hqqVar.i;
            int size = list2.size();
            for (int i = 0; i < size; i++) {
                list.add((how) list2.get(i));
            }
            list2.clear();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        hqp hqpVar = new hqp(this.k, (fcxy) obj3);
        hqpVar.j = (hoq) obj2;
        return hqpVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:75:0x0209 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0130 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0089 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0239 A[Catch: all -> 0x02c1, LOOP:0: B:78:0x0237->B:79:0x0239, LOOP_END, TryCatch #0 {all -> 0x02c1, blocks: (B:77:0x0217, B:79:0x0239, B:80:0x024e, B:51:0x0168, B:53:0x017f, B:54:0x0184, B:56:0x018d, B:58:0x0197, B:60:0x01a2, B:70:0x01f3, B:63:0x01ae, B:65:0x01bf, B:66:0x01c2, B:67:0x01da, B:76:0x020b, B:81:0x0254), top: B:112:0x0217 }] */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r14v8, types: [cvh] */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [hoq, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r5v29, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v31, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:109:0x02c8 -> B:9:0x0082). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0123 -> B:39:0x0129). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object cvaVar;
        cva cvaVar2;
        Object obj2;
        hup hupVar;
        ArrayList arrayList;
        cva cvaVar3;
        Object obj3;
        cva cvaVar4;
        cva cvaVar5;
        final hup hupVar2;
        final ArrayList arrayList2;
        cva cvaVar6;
        cva cvaVar7;
        ?? r2;
        final hqq hqqVar;
        Object obj4;
        Object obj5;
        Object objM;
        fdiu fdiuVar;
        Object obj6;
        cuz cuzVar;
        Object obj7;
        cva cvaVar8;
        hup hupVar3;
        fcyl fcylVar;
        cva cvaVar9;
        Object obj8;
        cvh cvhVar;
        cuu cuuVar;
        int i;
        char c;
        Object obj9;
        cva cvaVar10;
        int i2;
        int i3;
        int i4;
        int i5;
        hqp hqpVar = this;
        fcyl fcylVar2 = fcyl.a;
        int i6 = hqpVar.i;
        int i7 = 1;
        if (i6 == 0) {
            fctl.b(obj);
            Object obj10 = hqpVar.j;
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            int i8 = cvs.a;
            cvaVar = new cva((byte[]) null);
            cva cvaVar11 = new cva((byte[]) null);
            cva cvaVar12 = new cva((byte[]) null);
            hup hupVar4 = new hup(cvaVar12);
            cvaVar2 = new cva((byte[]) null);
            obj2 = arrayList3;
            hupVar = hupVar4;
            arrayList = arrayList4;
            cvaVar3 = cvaVar11;
            obj3 = arrayList5;
            cvaVar4 = cvaVar12;
            obj4 = obj10;
            fduf fdufVar = hqq.a;
            hqq hqqVar2 = hqpVar.k;
            obj5 = hqqVar2.d;
            synchronized (obj5) {
            }
        } else if (i6 != 1) {
            ?? r22 = hqpVar.h;
            ?? r5 = hqpVar.g;
            ?? r6 = hqpVar.f;
            ?? r7 = hqpVar.e;
            Object obj11 = hqpVar.d;
            obj3 = hqpVar.c;
            ?? r10 = hqpVar.b;
            obj2 = hqpVar.a;
            Object obj12 = hqpVar.j;
            fctl.b(obj);
            cvaVar2 = r22;
            Object obj13 = obj12;
            cvaVar7 = r7;
            cva cvaVar13 = r6;
            fcyl fcylVar3 = fcylVar2;
            hup hupVar5 = r5;
            ArrayList arrayList6 = r10;
            fduf fdufVar2 = hqq.a;
            hqq hqqVar3 = hqpVar.k;
            Object obj14 = hqqVar3.d;
            synchronized (obj14) {
                try {
                    cuzVar = hqqVar3.j;
                } catch (Throwable th) {
                    th = th;
                    obj6 = obj14;
                }
                if (cuzVar.k()) {
                    try {
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (cuzVar.j()) {
                        obj7 = obj13;
                        cuuVar = cvi.b;
                    } else {
                        cuuVar = new cuu((byte[]) null);
                        Object[] objArr = cuzVar.c;
                        long[] jArr = cuzVar.a;
                        obj7 = obj13;
                        int length = jArr.length - 2;
                        cuuVar = cuuVar;
                        if (length >= 0) {
                            cvaVar8 = cvaVar7;
                            obj6 = obj14;
                            int i9 = 0;
                            hup hupVar6 = hupVar5;
                            while (true) {
                                long j = jArr[i9];
                                hupVar3 = hupVar6;
                                fcylVar = fcylVar3;
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i10 = i9 - length;
                                    long j2 = j;
                                    int i11 = 0;
                                    while (true) {
                                        i = 8 - ((~i10) >>> 31);
                                        if (i11 >= i) {
                                            break;
                                        }
                                        if ((j2 & 255) < 128) {
                                            Object obj15 = objArr[(i9 << 3) + i11];
                                            c = '\b';
                                            if (obj15 instanceof cuu) {
                                                obj15.getClass();
                                                cuu cuuVar2 = (cuu) obj15;
                                                if (!cuuVar2.o()) {
                                                    int i12 = cuuVar.c + cuuVar2.c;
                                                    i3 = i10;
                                                    Object[] objArr2 = cuuVar.b;
                                                    i2 = i11;
                                                    if (objArr2.length < i12) {
                                                        cuuVar.e(i12, objArr2);
                                                    }
                                                    cvaVar10 = cvaVar13;
                                                    obj9 = obj11;
                                                    fcur.n(cuuVar2.b, cuuVar.b, cuuVar.c, 0, cuuVar2.c);
                                                    cuuVar.c += cuuVar2.c;
                                                }
                                            } else {
                                                i3 = i10;
                                                i2 = i11;
                                                cvaVar10 = cvaVar13;
                                                obj9 = obj11;
                                                obj15.getClass();
                                                cuuVar.h(obj15);
                                            }
                                            j2 >>= c;
                                            i11 = i2 + 1;
                                            i10 = i3;
                                            cvaVar13 = cvaVar10;
                                            obj11 = obj9;
                                        } else {
                                            c = '\b';
                                        }
                                        i3 = i10;
                                        i2 = i11;
                                        cvaVar10 = cvaVar13;
                                        obj9 = obj11;
                                        j2 >>= c;
                                        i11 = i2 + 1;
                                        i10 = i3;
                                        cvaVar13 = cvaVar10;
                                        obj11 = obj9;
                                    }
                                    cvaVar9 = cvaVar13;
                                    obj8 = obj11;
                                    if (i == 8) {
                                    }
                                } else {
                                    cvaVar9 = cvaVar13;
                                    obj8 = obj11;
                                }
                                if (i9 != length) {
                                    i9++;
                                    fcylVar3 = fcylVar;
                                    hupVar6 = hupVar3;
                                    cvaVar13 = cvaVar9;
                                    obj11 = obj8;
                                }
                            }
                            throw th;
                        }
                        cuzVar.d();
                        hoz hozVar = hqqVar3.k;
                        hozVar.a.d();
                        hozVar.b.d();
                        hqqVar3.m.d();
                        cuu cuuVar3 = new cuu(cuuVar.c);
                        Object[] objArr3 = cuuVar.b;
                        i4 = cuuVar.c;
                        for (i5 = 0; i5 < i4; i5++) {
                            how howVar = (how) objArr3[i5];
                            cuuVar3.h(new fcti(howVar, hqqVar3.l.f(howVar)));
                        }
                        hqqVar3.l.d();
                        cvhVar = cuuVar3;
                    }
                    cvaVar8 = cvaVar7;
                    obj6 = obj14;
                    hupVar3 = hupVar5;
                    fcylVar = fcylVar3;
                    cvaVar9 = cvaVar13;
                    obj8 = obj11;
                    cuzVar.d();
                    hoz hozVar2 = hqqVar3.k;
                    hozVar2.a.d();
                    hozVar2.b.d();
                    hqqVar3.m.d();
                    cuu cuuVar32 = new cuu(cuuVar.c);
                    Object[] objArr32 = cuuVar.b;
                    i4 = cuuVar.c;
                    while (i5 < i4) {
                    }
                    hqqVar3.l.d();
                    cvhVar = cuuVar32;
                } else {
                    obj7 = obj13;
                    cvaVar8 = cvaVar7;
                    obj6 = obj14;
                    hupVar3 = hupVar5;
                    fcylVar = fcylVar3;
                    cvaVar9 = cvaVar13;
                    obj8 = obj11;
                    cvhVar = cvi.b;
                }
                Object[] objArr4 = cvhVar.b;
                int i13 = cvhVar.c;
                for (int i14 = 0; i14 < i13; i14++) {
                    fcti fctiVar = (fcti) objArr4[i14];
                    how howVar2 = (how) fctiVar.a;
                    hov hovVar = (hov) fctiVar.b;
                    if (hovVar != null) {
                        hne hneVar = (hne) howVar2.c;
                        hxl hxlVar = hneVar.j;
                        try {
                            hxlVar.g(hneVar.c, hneVar.k.Q());
                            hre hreVarD = hovVar.a.d();
                            try {
                                hmz.l(hreVarD, hxlVar);
                                hreVarD.A(true);
                                hxlVar.e();
                            } catch (Throwable th3) {
                                hreVarD.A(false);
                                throw th3;
                            }
                        } finally {
                            hxlVar.c();
                        }
                    }
                }
                hqpVar = this;
                obj4 = obj7;
                cvaVar3 = cvaVar8;
                fcylVar2 = fcylVar;
                hupVar = hupVar3;
                cvaVar4 = cvaVar9;
                cvaVar = obj8;
                i7 = 1;
                arrayList = arrayList6;
                fduf fdufVar3 = hqq.a;
                hqq hqqVar22 = hqpVar.k;
                obj5 = hqqVar22.d;
                synchronized (obj5) {
                }
                hqpVar.j = obj4;
                hqpVar.a = obj2;
                hqpVar.b = arrayList;
                hqpVar.c = obj3;
                hqpVar.d = cvaVar;
                hqpVar.e = cvaVar3;
                hqpVar.f = cvaVar4;
                hqpVar.g = hupVar;
                hqpVar.h = cvaVar2;
                hqpVar.i = i7;
                if (hqqVar22.A()) {
                    objM = fctx.a;
                } else {
                    fdiu fdiuVar2 = new fdiu(fcym.c(hqpVar), i7);
                    fdiuVar2.B();
                    synchronized (obj5) {
                        if (hqqVar22.A()) {
                            fdiuVar = fdiuVar2;
                        } else {
                            hqqVar22.o = fdiuVar2;
                            fdiuVar = null;
                        }
                    }
                    if (fdiuVar != null) {
                        fdiuVar.w(fctx.a);
                    }
                    objM = fdiuVar2.m();
                    if (objM != fcylVar2) {
                        objM = fctx.a;
                    }
                }
                if (objM == fcylVar2) {
                    return fcylVar2;
                }
                hupVar2 = hupVar;
                cvaVar7 = cvaVar3;
                cvaVar5 = cvaVar4;
                cvaVar6 = cvaVar2;
                r2 = obj4;
                arrayList2 = arrayList;
                final ?? r12 = obj3;
                final ?? r9 = obj2;
                fduf fdufVar4 = hqq.a;
                hqqVar = hqpVar.k;
                if (hqqVar.B()) {
                    fcyl fcylVar4 = fcylVar2;
                    cva cvaVar14 = cvaVar6;
                    hqpVar = this;
                    i7 = i7;
                    cvaVar4 = cvaVar5;
                    obj2 = r9;
                    obj3 = r12;
                    hupVar = hupVar2;
                    cvaVar2 = cvaVar14;
                    cvaVar3 = cvaVar7;
                    fcylVar2 = fcylVar4;
                    obj4 = r2;
                    arrayList = arrayList2;
                    fduf fdufVar32 = hqq.a;
                    hqq hqqVar222 = hqpVar.k;
                    obj5 = hqqVar222.d;
                    synchronized (obj5) {
                    }
                } else {
                    cva cvaVar15 = cvaVar6;
                    final cva cvaVar16 = (cva) cvaVar;
                    final cva cvaVar17 = cvaVar7;
                    final cva cvaVar18 = cvaVar5;
                    Object obj16 = cvaVar;
                    final cva cvaVar19 = cvaVar15;
                    fdap fdapVar = new fdap() { // from class: hqo
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:102:0x0193  */
                        /* JADX WARN: Removed duplicated region for block: B:115:0x01b8  */
                        /* JADX WARN: Removed duplicated region for block: B:201:0x02d1 A[Catch: all -> 0x02dd, TryCatch #23 {all -> 0x02dd, blocks: (B:186:0x02b4, B:201:0x02d1, B:202:0x02d4, B:196:0x02c7, B:197:0x02ca), top: B:307:0x02b4 }] */
                        /* JADX WARN: Removed duplicated region for block: B:267:0x014c A[EXC_TOP_SPLITTER, SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:296:0x0234 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:302:0x01c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                        /* JADX WARN: Type inference failed for: r11v2, types: [java.util.Collection, java.util.List] */
                        /* JADX WARN: Type inference failed for: r6v34 */
                        /* JADX WARN: Type inference failed for: r6v35 */
                        /* JADX WARN: Type inference failed for: r6v6 */
                        /* JADX WARN: Type inference failed for: r6v7, types: [int] */
                        /* JADX WARN: Type inference failed for: r6v8 */
                        /* JADX WARN: Type inference failed for: r6v9, types: [int] */
                        @Override // defpackage.fdap
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object invoke(Object obj17) {
                            boolean z;
                            hum humVar;
                            List list;
                            cva cvaVar20;
                            ?? r11;
                            cva cvaVar21;
                            List list2;
                            fctx fctxVar;
                            long j3;
                            char c2;
                            List list3;
                            List list4;
                            cva cvaVar22;
                            boolean z2;
                            hnq hnqVar;
                            Set set;
                            hza hzaVar;
                            Throwable th4;
                            int i15;
                            fdis fdisVar;
                            Object objA;
                            hqo hqoVar = this;
                            Long l = (Long) obj17;
                            l.longValue();
                            final cva cvaVar23 = cvaVar18;
                            cva cvaVar24 = cvaVar19;
                            Set set2 = hupVar2;
                            hqq hqqVar4 = hqqVar;
                            synchronized (hqqVar4.d) {
                                z = hqqVar4.z();
                            }
                            boolean z3 = false;
                            boolean z4 = true;
                            if (z) {
                                Trace.beginSection("Recomposer:animation");
                                try {
                                    hma hmaVar = hqqVar4.c;
                                    synchronized (hmaVar.a) {
                                        cuu cuuVar4 = hmaVar.c;
                                        hmaVar.c = hmaVar.d;
                                        hmaVar.d = cuuVar4;
                                        hwu hwuVar = hmaVar.b;
                                        do {
                                            i15 = hwuVar.get();
                                        } while (!hwuVar.compareAndSet(i15, hlx.a(((i15 >>> 27) & 15) + 1)));
                                        int i16 = cuuVar4.c;
                                        for (int i17 = 0; i17 < i16; i17++) {
                                            hly hlyVar = (hly) cuuVar4.l(i17);
                                            fdap fdapVar2 = hlyVar.a;
                                            if (fdapVar2 != null && (fdisVar = hlyVar.b) != null) {
                                                try {
                                                    objA = fdapVar2.invoke(l);
                                                } catch (Throwable th5) {
                                                    objA = fctl.a(th5);
                                                }
                                                fdisVar.w(objA);
                                            }
                                        }
                                        cuuVar4.c();
                                    }
                                    hzf.f();
                                } finally {
                                }
                            }
                            Trace.beginSection("Recomposer:recompose");
                            try {
                                hqqVar4.B();
                                Object obj18 = hqqVar4.d;
                                synchronized (obj18) {
                                    humVar = hqqVar4.h;
                                    Object[] objArr5 = humVar.a;
                                    int i18 = humVar.b;
                                    int i19 = 0;
                                    while (true) {
                                        list = r9;
                                        if (i19 >= i18) {
                                            break;
                                        }
                                        list.add((hnq) objArr5[i19]);
                                        i19++;
                                    }
                                    humVar.g();
                                }
                                cvaVar23.a();
                                cvaVar24.a();
                                while (true) {
                                    boolean zIsEmpty = list.isEmpty();
                                    cvaVar20 = cvaVar17;
                                    r11 = r12;
                                    cvaVar21 = cvaVar16;
                                    list2 = arrayList2;
                                    if (zIsEmpty && list2.isEmpty()) {
                                        break;
                                    }
                                    try {
                                        int size = list.size();
                                        int i20 = 0;
                                        while (i20 < size) {
                                            try {
                                                final hnq hnqVar2 = (hnq) list.get(i20);
                                                if (hnqVar2.t() || hnqVar2.e() || ((set = hqqVar4.n) != null && set.contains(hnqVar2) == z4)) {
                                                    cvaVar22 = cvaVar20;
                                                    z2 = z4;
                                                } else {
                                                    hza hzaVarG = hzf.g(new hqb(hnqVar2), new hqe(hnqVar2, cvaVar23));
                                                    try {
                                                        hzg hzgVarW = hzaVarG.w();
                                                        if (cvaVar23 != null) {
                                                            hzaVar = hzaVarG;
                                                            try {
                                                                cvaVar22 = cvaVar20;
                                                                z2 = true;
                                                                if (cvaVar23.l()) {
                                                                    try {
                                                                        hnqVar2.q(new fdae() { // from class: hqf
                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                            /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
                                                                            @Override // defpackage.fdae
                                                                            /*
                                                                                Code decompiled incorrectly, please refer to instructions dump.
                                                                            */
                                                                            public final Object invoke() {
                                                                                int i21;
                                                                                fduf fdufVar5 = hqq.a;
                                                                                cva cvaVar25 = cvaVar23;
                                                                                Object[] objArr6 = cvaVar25.b;
                                                                                long[] jArr2 = cvaVar25.a;
                                                                                int length2 = jArr2.length - 2;
                                                                                if (length2 >= 0) {
                                                                                    int i22 = 0;
                                                                                    while (true) {
                                                                                        long j4 = jArr2[i22];
                                                                                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                                            int i23 = i22 - length2;
                                                                                            int i24 = 0;
                                                                                            while (true) {
                                                                                                i21 = 8 - ((~i23) >>> 31);
                                                                                                if (i24 >= i21) {
                                                                                                    break;
                                                                                                }
                                                                                                if ((255 & j4) < 128) {
                                                                                                    hnqVar2.s(objArr6[(i22 << 3) + i24]);
                                                                                                }
                                                                                                j4 >>= 8;
                                                                                                i24++;
                                                                                            }
                                                                                            if (i21 != 8) {
                                                                                                break;
                                                                                            }
                                                                                            if (i22 == length2) {
                                                                                                break;
                                                                                            }
                                                                                            i22++;
                                                                                        }
                                                                                    }
                                                                                }
                                                                                return fctx.a;
                                                                            }
                                                                        });
                                                                    } catch (Throwable th6) {
                                                                        th4 = th6;
                                                                        hzg.E(hzgVarW);
                                                                        throw th4;
                                                                    }
                                                                }
                                                            } catch (Throwable th7) {
                                                                th4 = th7;
                                                                cvaVar22 = cvaVar20;
                                                                hzg.E(hzgVarW);
                                                                throw th4;
                                                            }
                                                        } else {
                                                            hzaVar = hzaVarG;
                                                            cvaVar22 = cvaVar20;
                                                            z2 = true;
                                                        }
                                                        boolean zV = hnqVar2.v();
                                                        try {
                                                            hzg.E(hzgVarW);
                                                            try {
                                                                hqq.D(hzaVar);
                                                                hnqVar = zV ? hnqVar2 : null;
                                                                if (hnqVar != null) {
                                                                    r11.add(hnqVar);
                                                                }
                                                                cvaVar24.g(hnqVar2);
                                                                i20++;
                                                                z4 = z2;
                                                                cvaVar20 = cvaVar22;
                                                            } catch (Throwable th8) {
                                                                th = th8;
                                                                list4 = r11;
                                                                cvaVar20 = cvaVar22;
                                                                try {
                                                                    hqqVar4.J(th, null);
                                                                    hqp.d(hqqVar4, list, list2, list4, cvaVar21, cvaVar20, cvaVar23, cvaVar24);
                                                                    fctxVar = fctx.a;
                                                                    return fctxVar;
                                                                } finally {
                                                                    list.clear();
                                                                }
                                                            }
                                                        } catch (Throwable th9) {
                                                            th = th9;
                                                            hqq.D(hzaVar);
                                                            throw th;
                                                        }
                                                    } catch (Throwable th10) {
                                                        th = th10;
                                                        hzaVar = hzaVarG;
                                                        cvaVar22 = cvaVar20;
                                                    }
                                                }
                                                if (hnqVar != null) {
                                                }
                                                cvaVar24.g(hnqVar2);
                                                i20++;
                                                z4 = z2;
                                                cvaVar20 = cvaVar22;
                                            } catch (Throwable th11) {
                                                th = th11;
                                                list4 = r11;
                                                hqqVar4.J(th, null);
                                                hqp.d(hqqVar4, list, list2, list4, cvaVar21, cvaVar20, cvaVar23, cvaVar24);
                                                fctxVar = fctx.a;
                                                return fctxVar;
                                            }
                                        }
                                        cva cvaVar25 = cvaVar20;
                                        boolean z5 = z4;
                                        list.clear();
                                        if (cvaVar23.l() || humVar.b != 0) {
                                            synchronized (obj18) {
                                                List listG = hqqVar4.g();
                                                int size2 = listG.size();
                                                for (int i21 = 0; i21 < size2; i21++) {
                                                    hnq hnqVar3 = (hnq) listG.get(i21);
                                                    if (!cvaVar24.j(hnqVar3) && hnqVar3.u(set2)) {
                                                        list.add(hnqVar3);
                                                    }
                                                }
                                                int i22 = humVar.b;
                                                int i23 = 0;
                                                for (int i24 = 0; i24 < i22; i24++) {
                                                    hnq hnqVar4 = (hnq) humVar.a[i24];
                                                    if (!cvaVar24.j(hnqVar4) && !list.contains(hnqVar4)) {
                                                        list.add(hnqVar4);
                                                        i23++;
                                                    } else if (i23 > 0) {
                                                        Object[] objArr6 = humVar.a;
                                                        objArr6[i24 - i23] = objArr6[i24];
                                                    }
                                                }
                                                int i25 = i22 - i23;
                                                fcur.d(humVar.a, null, i25, i22);
                                                humVar.b = i25;
                                            }
                                        }
                                        if (list.isEmpty()) {
                                            try {
                                                hqp.e(list2, hqqVar4);
                                                while (!list2.isEmpty()) {
                                                    cvaVar21.d(hqqVar4.u(list2, cvaVar23));
                                                    hqp.e(list2, hqqVar4);
                                                }
                                            } catch (Throwable th12) {
                                                hqqVar4.J(th12, null);
                                                hqp.d(hqqVar4, list, list2, r11, cvaVar21, cvaVar25, cvaVar23, cvaVar24);
                                                fctxVar = fctx.a;
                                            }
                                        }
                                        hqoVar = this;
                                        z4 = z5;
                                        z3 = false;
                                    } catch (Throwable th13) {
                                        th = th13;
                                    }
                                    return fctxVar;
                                }
                                hzg hzgVarB = hzt.b();
                                hzg ibbVar = hzgVarB instanceof hza ? new ibb((hza) hzgVarB, null, null, true, false) : new ibc(hzgVarB, null, z4, z3);
                                try {
                                    hzg hzgVarW2 = ibbVar.w();
                                    try {
                                        if (r11.isEmpty()) {
                                            if (cvaVar21.l()) {
                                            }
                                            if (cvaVar20.l()) {
                                            }
                                            hzg.E(hzgVarW2);
                                            ibbVar.d();
                                            synchronized (hqqVar4.d) {
                                            }
                                        } else {
                                            hqqVar4.b++;
                                            try {
                                                int size3 = r11.size();
                                                for (?? r62 = z3; r62 < size3; r62++) {
                                                    cvaVar20.g((hnq) r11.get(r62));
                                                }
                                                int size4 = r11.size();
                                                for (?? r63 = z3; r63 < size4; r63++) {
                                                    ((hnq) r11.get(r63)).i();
                                                }
                                                r11.clear();
                                                if (cvaVar21.l()) {
                                                    j3 = 128;
                                                    c2 = 7;
                                                } else {
                                                    try {
                                                        cvaVar20.c(cvaVar21);
                                                        Object[] objArr7 = cvaVar21.b;
                                                        j3 = 128;
                                                        long[] jArr2 = cvaVar21.a;
                                                        int length2 = jArr2.length - 2;
                                                        if (length2 >= 0) {
                                                            int i26 = 0;
                                                            c2 = 7;
                                                            while (true) {
                                                                long j4 = jArr2[i26];
                                                                Object[] objArr8 = objArr7;
                                                                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                    int i27 = 8 - ((~(i26 - length2)) >>> 31);
                                                                    for (int i28 = 0; i28 < i27; i28++) {
                                                                        if ((j4 & 255) < 128) {
                                                                            ((hnq) objArr8[(i26 << 3) + i28]).j();
                                                                        }
                                                                        j4 >>= 8;
                                                                    }
                                                                    if (i27 != 8) {
                                                                        break;
                                                                    }
                                                                    if (i26 == length2) {
                                                                        break;
                                                                    }
                                                                    i26++;
                                                                    objArr7 = objArr8;
                                                                }
                                                            }
                                                        } else {
                                                            c2 = 7;
                                                        }
                                                    } catch (Throwable th14) {
                                                        try {
                                                            hqqVar4.J(th14, null);
                                                            hqp.d(hqqVar4, list, list2, r11, cvaVar21, cvaVar20, cvaVar23, cvaVar24);
                                                            fctxVar = fctx.a;
                                                            hzg.E(hzgVarW2);
                                                            return fctxVar;
                                                        } finally {
                                                            cvaVar21.a();
                                                        }
                                                    }
                                                }
                                                if (cvaVar20.l()) {
                                                    try {
                                                        Object[] objArr9 = cvaVar20.b;
                                                        long[] jArr3 = cvaVar20.a;
                                                        int length3 = jArr3.length - 2;
                                                        if (length3 >= 0) {
                                                            int i29 = 0;
                                                            while (true) {
                                                                long j5 = jArr3[i29];
                                                                Object[] objArr10 = objArr9;
                                                                long[] jArr4 = jArr3;
                                                                if ((((~j5) << c2) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                    int i30 = 8 - ((~(i29 - length3)) >>> 31);
                                                                    for (int i31 = 0; i31 < i30; i31++) {
                                                                        if ((j5 & 255) < j3) {
                                                                            ((hnq) objArr10[(i29 << 3) + i31]).k();
                                                                        }
                                                                        j5 >>= 8;
                                                                    }
                                                                    if (i30 != 8) {
                                                                        break;
                                                                    }
                                                                }
                                                                if (i29 == length3) {
                                                                    break;
                                                                }
                                                                i29++;
                                                                objArr9 = objArr10;
                                                                jArr3 = jArr4;
                                                            }
                                                        }
                                                    } catch (Throwable th15) {
                                                        try {
                                                            hqqVar4.J(th15, null);
                                                            hqp.d(hqqVar4, list, list2, r11, cvaVar21, cvaVar20, cvaVar23, cvaVar24);
                                                            fctxVar = fctx.a;
                                                            hzg.E(hzgVarW2);
                                                            return fctxVar;
                                                        } finally {
                                                            cvaVar20.a();
                                                        }
                                                    }
                                                }
                                                hzg.E(hzgVarW2);
                                                ibbVar.d();
                                                synchronized (hqqVar4.d) {
                                                    hqqVar4.v();
                                                }
                                                hzf.c();
                                                cvaVar24.a();
                                                cvaVar23.a();
                                                hqqVar4.n = null;
                                                Trace.endSection();
                                                return fctx.a;
                                            } catch (Throwable th16) {
                                                try {
                                                    hqqVar4.J(th16, null);
                                                    list3 = r11;
                                                    try {
                                                        hqp.d(hqqVar4, list, list2, list3, cvaVar21, cvaVar20, cvaVar23, cvaVar24);
                                                        fctxVar = fctx.a;
                                                        list3.clear();
                                                        hzg.E(hzgVarW2);
                                                        return fctxVar;
                                                    } catch (Throwable th17) {
                                                        th = th17;
                                                        list3.clear();
                                                        throw th;
                                                    }
                                                } catch (Throwable th18) {
                                                    th = th18;
                                                    list3 = r11;
                                                }
                                            }
                                        }
                                    } catch (Throwable th19) {
                                        hzg.E(hzgVarW2);
                                        throw th19;
                                    }
                                } finally {
                                    ibbVar.d();
                                }
                                return fctxVar;
                            } finally {
                            }
                        }
                    };
                    hqpVar.j = r2;
                    hqpVar.a = r9;
                    hqpVar.b = arrayList2;
                    hqpVar.c = r12;
                    hqpVar.d = obj16;
                    hqpVar.e = cvaVar7;
                    hqpVar.f = cvaVar5;
                    hqpVar.g = hupVar2;
                    hqpVar.h = cvaVar15;
                    hqpVar.i = 2;
                    fcylVar3 = fcylVar2;
                    if (r2.a(fdapVar, hqpVar) == fcylVar3) {
                        return fcylVar3;
                    }
                    obj11 = obj16;
                    obj2 = r9;
                    obj3 = r12;
                    hupVar5 = hupVar2;
                    cvaVar13 = cvaVar5;
                    cvaVar2 = cvaVar15;
                    obj13 = r2;
                    arrayList6 = arrayList2;
                    fduf fdufVar22 = hqq.a;
                    hqq hqqVar32 = hqpVar.k;
                    Object obj142 = hqqVar32.d;
                    synchronized (obj142) {
                    }
                }
            }
        } else {
            ?? r23 = hqpVar.h;
            ?? r52 = hqpVar.g;
            ?? r62 = hqpVar.f;
            ?? r72 = hqpVar.e;
            cvaVar = hqpVar.d;
            obj3 = hqpVar.c;
            ?? r102 = hqpVar.b;
            obj2 = hqpVar.a;
            Object obj17 = hqpVar.j;
            fctl.b(obj);
            hupVar2 = r52;
            cvaVar5 = r62;
            cvaVar7 = r72;
            cvaVar6 = r23;
            r2 = obj17;
            arrayList2 = r102;
            final List r122 = obj3;
            final List r92 = obj2;
            fduf fdufVar42 = hqq.a;
            hqqVar = hqpVar.k;
            if (hqqVar.B()) {
            }
        }
    }
}
