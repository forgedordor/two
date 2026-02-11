package defpackage;

import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class kbn implements kbi {
    public final kci a;
    public final kbu b;
    public final kch c;
    public final fdap d = new fdap() { // from class: kbl
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdap
        public final Object invoke(Object obj) {
            kcr kcrVar = (kcr) obj;
            kcc kccVar = kcrVar.b;
            int i = kcrVar.c;
            int i2 = kcrVar.d;
            Object obj2 = kcrVar.e;
            return this.a.b(new kcr(null, kccVar, i, i2)).a();
        }
    };
    private final kct e;
    private final kar f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public kbn(kci kciVar, kar karVar, kct kctVar, kbu kbuVar, kch kchVar) {
        this.a = kciVar;
        this.f = karVar;
        this.e = kctVar;
        this.b = kbuVar;
        this.c = kchVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kbi
    public final hsf a(kbj kbjVar, kcc kccVar, int i, int i2) {
        int i3 = this.f.a;
        if (i3 != 0 && i3 != Integer.MAX_VALUE) {
            kccVar = new kcc(fddu.i(kccVar.i + i3, 1, 1000));
        }
        return b(new kcr(kbjVar, kccVar, i, i2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: cub */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [hsf, java.lang.Object, kcw] */
    public final hsf b(final kcr kcrVar) {
        fdap fdapVar = new fdap() { // from class: kbm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Code restructure failed: missing block: B:211:0x0361, code lost:
            
                r3 = (java.util.List) r2.a;
                r4 = r2.b;
             */
            /* JADX WARN: Code restructure failed: missing block: B:212:0x0368, code lost:
            
                if (r3 != null) goto L214;
             */
            /* JADX WARN: Code restructure failed: missing block: B:213:0x036a, code lost:
            
                r0 = new defpackage.kcv(r4);
             */
            /* JADX WARN: Code restructure failed: missing block: B:214:0x0370, code lost:
            
                r2 = new defpackage.kax(r3, r4, r5, r10.a, r7, r11);
                defpackage.fdil.d(r10.b, null, defpackage.fdjz.d, new defpackage.kbs(r2, null), 1);
                r0 = new defpackage.kcu(r2);
             */
            /* JADX WARN: Removed duplicated region for block: B:232:0x03c4  */
            /* JADX WARN: Removed duplicated region for block: B:233:0x03c6  */
            @Override // defpackage.fdap
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke(Object obj) {
                fcti fctiVar;
                Object kcuVar;
                Object objInvoke;
                Object objInvoke2;
                kay kayVar;
                Object objA;
                Typeface typefaceA;
                kcv kcvVar;
                kcr kcrVar2 = kcrVar;
                kbj kbjVar = kcrVar2.a;
                boolean z = kbjVar instanceof kbr;
                fdap fdapVar2 = (fdap) obj;
                kbn kbnVar = this.a;
                if (z) {
                    List list = ((kbr) kbjVar).f;
                    kcc kccVar = kcrVar2.b;
                    int i = kcrVar2.c;
                    ArrayList arrayList = new ArrayList(list.size());
                    int size = list.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        Object obj2 = list.get(i2);
                        kbh kbhVar = (kbh) obj2;
                        if (fdbq.f(kbhVar.b(), kccVar)) {
                            kbhVar.c();
                            if (kbw.b(0, i)) {
                                arrayList.add(obj2);
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        ArrayList arrayList2 = new ArrayList(list.size());
                        int size2 = list.size();
                        for (int i3 = 0; i3 < size2; i3++) {
                            Object obj3 = list.get(i3);
                            ((kbh) obj3).c();
                            if (kbw.b(0, i)) {
                                arrayList2.add(obj3);
                            }
                        }
                        if (true != arrayList2.isEmpty()) {
                            list = arrayList2;
                        }
                        if (kccVar.compareTo(kcc.a) < 0) {
                            int size3 = list.size();
                            int i4 = 0;
                            kcc kccVar2 = null;
                            kcc kccVar3 = null;
                            while (true) {
                                if (i4 >= size3) {
                                    break;
                                }
                                kcc kccVarB = ((kbh) list.get(i4)).b();
                                if (kccVarB.compareTo(kccVar) >= 0) {
                                    if (kccVarB.compareTo(kccVar) <= 0) {
                                        kccVar2 = kccVarB;
                                        kccVar3 = kccVar2;
                                        break;
                                    }
                                    if (kccVar3 == null || kccVarB.compareTo(kccVar3) < 0) {
                                        kccVar3 = kccVarB;
                                    }
                                } else if (kccVar2 == null || kccVarB.compareTo(kccVar2) > 0) {
                                    kccVar2 = kccVarB;
                                }
                                i4++;
                            }
                            arrayList = new ArrayList(list.size());
                            int size4 = list.size();
                            for (int i5 = 0; i5 < size4; i5++) {
                                kcc kccVar4 = kccVar2 == null ? kccVar3 : kccVar2;
                                Object obj4 = list.get(i5);
                                if (fdbq.f(((kbh) obj4).b(), kccVar4)) {
                                    arrayList.add(obj4);
                                }
                            }
                        } else {
                            kcc kccVar5 = kcc.b;
                            if (kccVar.compareTo(kccVar5) > 0) {
                                int size5 = list.size();
                                int i6 = 0;
                                kcc kccVar6 = null;
                                kcc kccVar7 = null;
                                while (true) {
                                    if (i6 >= size5) {
                                        break;
                                    }
                                    kcc kccVarB2 = ((kbh) list.get(i6)).b();
                                    if (kccVarB2.compareTo(kccVar) >= 0) {
                                        if (kccVarB2.compareTo(kccVar) <= 0) {
                                            kccVar6 = kccVarB2;
                                            kccVar7 = kccVar6;
                                            break;
                                        }
                                        if (kccVar7 == null || kccVarB2.compareTo(kccVar7) < 0) {
                                            kccVar7 = kccVarB2;
                                        }
                                    } else if (kccVar6 == null || kccVarB2.compareTo(kccVar6) > 0) {
                                        kccVar6 = kccVarB2;
                                    }
                                    i6++;
                                }
                                arrayList = new ArrayList(list.size());
                                int size6 = list.size();
                                for (int i7 = 0; i7 < size6; i7++) {
                                    kcc kccVar8 = kccVar7 == null ? kccVar6 : kccVar7;
                                    Object obj5 = list.get(i7);
                                    if (fdbq.f(((kbh) obj5).b(), kccVar8)) {
                                        arrayList.add(obj5);
                                    }
                                }
                            } else {
                                int size7 = list.size();
                                int i8 = 0;
                                kcc kccVar9 = null;
                                kcc kccVar10 = null;
                                while (true) {
                                    if (i8 >= size7) {
                                        break;
                                    }
                                    kcc kccVarB3 = ((kbh) list.get(i8)).b();
                                    if (kccVar5 == null || kccVarB3.compareTo(kccVar5) <= 0) {
                                        if (kccVarB3.compareTo(kccVar) >= 0) {
                                            if (kccVarB3.compareTo(kccVar) <= 0) {
                                                kccVar9 = kccVarB3;
                                                kccVar10 = kccVar9;
                                                break;
                                            }
                                            if (kccVar10 == null || kccVarB3.compareTo(kccVar10) < 0) {
                                                kccVar10 = kccVarB3;
                                            }
                                        } else if (kccVar9 == null || kccVarB3.compareTo(kccVar9) > 0) {
                                            kccVar9 = kccVarB3;
                                        }
                                    }
                                    i8++;
                                }
                                arrayList = new ArrayList(list.size());
                                int size8 = list.size();
                                for (int i9 = 0; i9 < size8; i9++) {
                                    kcc kccVar11 = kccVar10 == null ? kccVar9 : kccVar10;
                                    Object obj6 = list.get(i9);
                                    if (fdbq.f(((kbh) obj6).b(), kccVar11)) {
                                        arrayList.add(obj6);
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    int size9 = list.size();
                                    int i10 = 0;
                                    kcc kccVar12 = null;
                                    kcc kccVar13 = null;
                                    while (true) {
                                        if (i10 >= size9) {
                                            break;
                                        }
                                        kcc kccVarB4 = ((kbh) list.get(i10)).b();
                                        if (kccVar5 == null || kccVarB4.compareTo(kccVar5) >= 0) {
                                            if (kccVarB4.compareTo(kccVar) >= 0) {
                                                if (kccVarB4.compareTo(kccVar) <= 0) {
                                                    kccVar12 = kccVarB4;
                                                    kccVar13 = kccVar12;
                                                    break;
                                                }
                                                if (kccVar13 == null || kccVarB4.compareTo(kccVar13) < 0) {
                                                    kccVar13 = kccVarB4;
                                                }
                                            } else if (kccVar12 == null || kccVarB4.compareTo(kccVar12) > 0) {
                                                kccVar12 = kccVarB4;
                                            }
                                        }
                                        i10++;
                                    }
                                    arrayList = new ArrayList(list.size());
                                    int size10 = list.size();
                                    for (int i11 = 0; i11 < size10; i11++) {
                                        kcc kccVar14 = kccVar13 == null ? kccVar12 : kccVar13;
                                        Object obj7 = list.get(i11);
                                        if (fdbq.f(((kbh) obj7).b(), kccVar14)) {
                                            arrayList.add(obj7);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    kbu kbuVar = kbnVar.b;
                    int size11 = arrayList.size();
                    int i12 = 0;
                    List listI = null;
                    while (true) {
                        fdap fdapVar3 = kbnVar.d;
                        kci kciVar = kbnVar.a;
                        if (i12 >= size11) {
                            fctiVar = new fcti(listI, fdapVar3.invoke(kcrVar2));
                            break;
                        }
                        kbb kbbVar = kbuVar.a;
                        kbh kbhVar2 = (kbh) arrayList.get(i12);
                        int iA = kbhVar2.a();
                        if (kbv.a(iA, 0)) {
                            synchronized (kbbVar.c) {
                                kaz kazVar = new kaz(kbhVar2);
                                kay kayVar2 = (kay) kbbVar.a.c(kazVar);
                                if (kayVar2 == null) {
                                    kayVar2 = (kay) kbbVar.b.f(kazVar);
                                }
                                if (kayVar2 != null) {
                                    objInvoke2 = kayVar2.a;
                                } else {
                                    try {
                                        objInvoke = kciVar.b(kbhVar2);
                                    } catch (Exception unused) {
                                        objInvoke = fdapVar3.invoke(kcrVar2);
                                    }
                                    objInvoke2 = objInvoke;
                                    kbb.a(kbbVar, kbhVar2, objInvoke2);
                                }
                            }
                            if (objInvoke2 == null) {
                                objInvoke2 = fdapVar3.invoke(kcrVar2);
                            }
                            fctiVar = new fcti(listI, kby.a(kcrVar2.d, objInvoke2, kbhVar2, kcrVar2.b, kcrVar2.c));
                        } else if (kbv.a(iA, 1)) {
                            synchronized (kbbVar.c) {
                                kaz kazVar2 = new kaz(kbhVar2);
                                kay kayVar3 = (kay) kbbVar.a.c(kazVar2);
                                if (kayVar3 == null) {
                                    kayVar3 = (kay) kbbVar.b.f(kazVar2);
                                }
                                if (kayVar3 != null) {
                                    objA = kayVar3.a;
                                } else {
                                    try {
                                        objA = kciVar.b(kbhVar2);
                                    } catch (Throwable th) {
                                        objA = fctl.a(th);
                                    }
                                    if (true == (objA instanceof fctj)) {
                                        objA = null;
                                    }
                                    kbb.a(kbbVar, kbhVar2, objA);
                                }
                            }
                            if (objA != null) {
                                fctiVar = new fcti(listI, kby.a(kcrVar2.d, objA, kbhVar2, kcrVar2.b, kcrVar2.c));
                                break;
                            }
                            i12++;
                        } else {
                            if (!kbv.a(iA, 2)) {
                                Objects.toString(kbhVar2);
                                throw new IllegalStateException("Unknown font type ".concat(String.valueOf(kbhVar2)));
                            }
                            kaz kazVar3 = new kaz(kbhVar2);
                            synchronized (kbbVar.c) {
                                kayVar = (kay) kbbVar.a.c(kazVar3);
                                if (kayVar == null) {
                                    kayVar = (kay) kbbVar.b.f(kazVar3);
                                }
                            }
                            if (kayVar != null) {
                                if (kayVar.a != null) {
                                    fctiVar = new fcti(listI, kby.a(kcrVar2.d, kayVar.a, kbhVar2, kcrVar2.b, kcrVar2.c));
                                    break;
                                }
                            } else if (listI == null) {
                                listI = fcva.i(kbhVar2);
                            } else {
                                listI.add(kbhVar2);
                            }
                            i12++;
                        }
                    }
                } else {
                    kcuVar = null;
                }
                if (kcuVar != null) {
                    return kcuVar;
                }
                kch kchVar = kbnVar.c;
                kbj kbjVar2 = kcrVar2.a;
                if (kbjVar2 == null || (kbjVar2 instanceof kbc)) {
                    typefaceA = kchVar.a.a(kcrVar2.b, kcrVar2.c);
                } else {
                    if (!(kbjVar2 instanceof kce)) {
                        if (kbjVar2 instanceof kcf) {
                            throw null;
                        }
                        kcvVar = null;
                        if (kcvVar == null) {
                            return kcvVar;
                        }
                        throw new IllegalStateException("Could not load font");
                    }
                    typefaceA = kchVar.a.b((kce) kbjVar2, kcrVar2.b, kcrVar2.c);
                }
                kcvVar = new kcv(typefaceA);
                if (kcvVar == null) {
                }
            }
        };
        final kct kctVar = this.e;
        synchronized (kctVar.a) {
            cub cubVar = kctVar.b;
            kcw kcwVar = (kcw) cubVar.c(kcrVar);
            if (kcwVar != null) {
                if (kcwVar.b()) {
                    return kcwVar;
                }
            }
            try {
                ?? Invoke = fdapVar.invoke(new fdap() { // from class: kcs
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        kcw kcwVar2 = (kcw) obj;
                        kct kctVar2 = kctVar;
                        synchronized (kctVar2.a) {
                            boolean zB = kcwVar2.b();
                            kcr kcrVar2 = kcrVar;
                            if (zB) {
                            }
                        }
                        return fctx.a;
                    }
                });
                synchronized (kctVar.a) {
                    cub cubVar2 = kctVar.b;
                    if (cubVar2.c(kcrVar) == null && Invoke.b()) {
                        cubVar2.d(kcrVar, Invoke);
                    }
                }
                return Invoke;
            } catch (Exception e) {
                throw new IllegalStateException("Could not load font", e);
            }
        }
    }
}
