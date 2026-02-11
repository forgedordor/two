package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class duh {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final float a(jou jouVar, int i) {
        return ita.b(i, 2) ? jouVar.d() * 0.0069444445f : jouVar.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v3, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:32:0x00c8, B:38:0x00e4], limit reached: 70 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00fa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x008f -> B:23:0x009a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(ire ireVar, ise iseVar, iru iruVar, fcxy fcxyVar) throws Throwable {
        dto dtoVar;
        fdch fdchVar;
        dzr dzrVar;
        int i;
        iru iruVar2;
        dto dtoVar2;
        float f;
        ire ireVar2;
        Object objR;
        dto dtoVar3;
        Object obj;
        int size;
        int i2;
        Object obj2;
        ise iseVar2;
        int size2;
        int i3;
        if (fcxyVar instanceof dto) {
            dtoVar = (dto) fcxyVar;
            int i4 = dtoVar.e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                dtoVar.e = i4 - Integer.MIN_VALUE;
            } else {
                dtoVar = new dto(fcxyVar);
            }
        }
        Object obj3 = dtoVar.d;
        fcyl fcylVar = fcyl.a;
        int i5 = dtoVar.e;
        int i6 = 0;
        int i7 = 1;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            float f2 = dtoVar.c;
            int i8 = dtoVar.b;
            dzr dzrVar2 = dtoVar.h;
            fdch fdchVar2 = dtoVar.g;
            iru iruVar3 = dtoVar.f;
            Object obj4 = dtoVar.a;
            fctl.b(obj3);
            dto dtoVar4 = dtoVar;
            f = f2;
            ireVar2 = obj4;
            fdch fdchVar3 = fdchVar2;
            dzrVar = dzrVar2;
            dto dtoVar5 = dtoVar4;
            List list = ((irs) obj3).a;
            int size3 = list.size();
            int i9 = i6;
            while (true) {
                if (i9 < size3) {
                    dtoVar3 = dtoVar5;
                    obj = null;
                    break;
                }
                obj = list.get(i9);
                dtoVar3 = dtoVar5;
                if (isd.b(((ise) obj).a, fdchVar3.a)) {
                    break;
                }
                i9++;
                dtoVar5 = dtoVar3;
            }
            ise iseVar3 = (ise) obj;
            if (iseVar3 == null && !irt.f(iseVar3)) {
                if ((dzrVar.b(iseVar3, f) & 9223372034707292159L) != 9205357640488583168L) {
                    i = 1;
                }
                size2 = list.size();
                for (i3 = 0; i3 < size2; i3++) {
                    if (((ise) list.get(i3)).d) {
                        dtoVar2 = dtoVar3;
                        iruVar2 = iruVar3;
                        fdchVar = fdchVar3;
                        i6 = 0;
                        i7 = 1;
                        dtoVar2.a = ireVar2;
                        dtoVar2.f = iruVar2;
                        dtoVar2.g = fdchVar;
                        dtoVar2.h = dzrVar;
                        dtoVar2.b = i;
                        dtoVar2.c = f;
                        dtoVar2.e = i7;
                        objR = ireVar2.r(iruVar2, dtoVar2);
                        if (objR != fcylVar) {
                            return fcylVar;
                        }
                        fdch fdchVar4 = fdchVar;
                        iruVar3 = iruVar2;
                        obj3 = objR;
                        fdchVar3 = fdchVar4;
                        int i10 = i;
                        dtoVar5 = dtoVar2;
                        i8 = i10;
                        List list2 = ((irs) obj3).a;
                        int size32 = list2.size();
                        int i92 = i6;
                        while (true) {
                            if (i92 < size32) {
                            }
                            i92++;
                            dtoVar5 = dtoVar3;
                        }
                        ise iseVar32 = (ise) obj;
                        if (iseVar32 == null) {
                        }
                        size = list2.size();
                        i2 = 0;
                        while (true) {
                            if (i2 < size) {
                            }
                            i2++;
                        }
                        iseVar2 = (ise) obj2;
                        if (iseVar2 != null) {
                        }
                    }
                }
                return Boolean.valueOf(1 != i);
            }
            size = list2.size();
            i2 = 0;
            while (true) {
                if (i2 < size) {
                    obj2 = null;
                    break;
                }
                obj2 = list2.get(i2);
                if (((ise) obj2).d) {
                    break;
                }
                i2++;
            }
            iseVar2 = (ise) obj2;
            if (iseVar2 != null) {
                return Boolean.valueOf(1 == i8);
            }
            fdchVar3.a = iseVar2.a;
            i = i8;
            size2 = list2.size();
            while (i3 < size2) {
            }
            return Boolean.valueOf(1 != i);
        }
        fctl.b(obj3);
        if (dvn.c(ireVar)) {
            return false;
        }
        fdch fdchVar5 = new fdch();
        fdchVar5.a = iseVar.a;
        float fA = a(ireVar.q(), iseVar.i);
        fdchVar = fdchVar5;
        dzrVar = new dzr(null, 0L);
        i = 0;
        iruVar2 = iruVar;
        dtoVar2 = dtoVar;
        f = fA;
        ireVar2 = ireVar;
        dtoVar2.a = ireVar2;
        dtoVar2.f = iruVar2;
        dtoVar2.g = fdchVar;
        dtoVar2.h = dzrVar;
        dtoVar2.b = i;
        dtoVar2.c = f;
        dtoVar2.e = i7;
        objR = ireVar2.r(iruVar2, dtoVar2);
        if (objR != fcylVar) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r13v5, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ae, code lost:
    
        if (defpackage.irt.i(r6) != false) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0058 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x007d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0059 -> B:22:0x005c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(ire ireVar, long j, fcxy fcxyVar) throws Throwable {
        dtp dtpVar;
        fdch fdchVar;
        Object objR;
        Object obj;
        Object obj2;
        if (fcxyVar instanceof dtp) {
            dtpVar = (dtp) fcxyVar;
            int i = dtpVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dtpVar.c = i - Integer.MIN_VALUE;
            } else {
                dtpVar = new dtp(fcxyVar);
            }
        }
        Object obj3 = dtpVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dtpVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdch fdchVar2 = dtpVar.d;
            Object obj4 = dtpVar.a;
            fctl.b(obj3);
            fdch fdchVar3 = fdchVar2;
            ireVar = obj4;
            List list = ((irs) obj3).a;
            int size = list.size();
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i4 < size) {
                    obj = null;
                    break;
                }
                obj = list.get(i4);
                if (isd.b(((ise) obj).a, fdchVar3.a)) {
                    break;
                }
                i4++;
            }
            ise iseVar = (ise) obj;
            if (iseVar == null) {
                if (irt.f(iseVar)) {
                    int size2 = list.size();
                    while (true) {
                        if (i3 >= size2) {
                            obj2 = null;
                            break;
                        }
                        obj2 = list.get(i3);
                        if (((ise) obj2).d) {
                            break;
                        }
                        i3++;
                    }
                    ise iseVar2 = (ise) obj2;
                    if (iseVar2 != null) {
                        fdchVar3.a = iseVar2.a;
                        fdchVar = fdchVar3;
                    }
                }
                dtpVar.a = ireVar;
                dtpVar.d = fdchVar;
                dtpVar.c = 1;
                objR = ireVar.r(iru.b, dtpVar);
                if (objR != fcylVar) {
                    return fcylVar;
                }
                fdch fdchVar4 = fdchVar;
                obj3 = objR;
                fdchVar3 = fdchVar4;
                List list2 = ((irs) obj3).a;
                int size3 = list2.size();
                int i32 = 0;
                int i42 = 0;
                while (true) {
                    if (i42 < size3) {
                    }
                    i42++;
                }
                ise iseVar3 = (ise) obj;
                if (iseVar3 == null) {
                    iseVar3 = null;
                }
            }
            if (iseVar3 == null || iseVar3.c()) {
                return null;
            }
            return iseVar3;
        }
        fctl.b(obj3);
        if (m(ireVar.p(), j)) {
            return null;
        }
        fdchVar = new fdch();
        fdchVar.a = j;
        dtpVar.a = ireVar;
        dtpVar.d = fdchVar;
        dtpVar.c = 1;
        objR = ireVar.r(iru.b, dtpVar);
        if (objR != fcylVar) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:56:0x013a) to fix multi-entry loop: BACK_EDGE: B:56:0x013a -> B:64:0x0166 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:68:0x00d8 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0164 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x0158 -> B:60:0x015e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(ire ireVar, long j, int i, fdat fdatVar, fcxy fcxyVar) throws Throwable {
        dtq dtqVar;
        float fA;
        fdch fdchVar;
        fdat fdatVar2;
        dzr dzrVar;
        ire ireVar2;
        dtq dtqVar2;
        fdch fdchVar2;
        float f;
        dzr dzrVar2;
        int size;
        int i2;
        ise iseVar;
        ise iseVar2;
        ise iseVar3;
        Object obj;
        int i3;
        Object objR;
        if (fcxyVar instanceof dtq) {
            dtqVar = (dtq) fcxyVar;
            int i4 = dtqVar.d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                dtqVar.d = i4 - Integer.MIN_VALUE;
            } else {
                dtqVar = new dtq(fcxyVar);
            }
        }
        Object obj2 = dtqVar.c;
        fcyl fcylVar = fcyl.a;
        int i5 = dtqVar.d;
        int i6 = 1;
        ise iseVar4 = null;
        if (i5 == 0) {
            fctl.b(obj2);
            dwm dwmVar = dwm.b;
            if (m(ireVar.p(), j)) {
                return null;
            }
            fA = a(ireVar.q(), i);
            fdchVar = new fdch();
            fdchVar.a = j;
            fdatVar2 = fdatVar;
            dzrVar = new dzr(dwmVar, 0L);
            ireVar2 = ireVar;
            dtqVar.h = (dty) fdatVar2;
            dtqVar.a = ireVar2;
            dtqVar.e = fdchVar;
            dtqVar.f = dzrVar;
            dtqVar.g = iseVar4;
            dtqVar.b = fA;
            dtqVar.d = i6;
            objR = ireVar2.r(iru.b, dtqVar);
            if (objR != fcylVar) {
            }
            return fcylVar;
        }
        if (i5 == 1) {
            float f2 = dtqVar.b;
            dzr dzrVar3 = dtqVar.f;
            fdch fdchVar3 = dtqVar.e;
            ?? r9 = dtqVar.a;
            dty dtyVar = dtqVar.h;
            fctl.b(obj2);
            f = f2;
            ireVar2 = r9;
            dtqVar2 = dtqVar;
            dzrVar2 = dzrVar3;
            fdatVar2 = dtyVar;
            fdchVar2 = fdchVar3;
            dtq dtqVar3 = dtqVar2;
            List list = ((irs) obj2).a;
            size = list.size();
            i2 = 0;
            while (true) {
                if (i2 < size) {
                }
                i2 = i3 + 1;
                iseVar4 = iseVar;
            }
            iseVar3 = iseVar2;
            if (iseVar3 != null) {
                return iseVar;
            }
            if (irt.f(iseVar3)) {
            }
            iseVar4 = iseVar;
            i6 = 1;
            dtqVar.h = (dty) fdatVar2;
            dtqVar.a = ireVar2;
            dtqVar.e = fdchVar;
            dtqVar.f = dzrVar;
            dtqVar.g = iseVar4;
            dtqVar.b = fA;
            dtqVar.d = i6;
            objR = ireVar2.r(iru.b, dtqVar);
            if (objR != fcylVar) {
            }
            return fcylVar;
        }
        if (i5 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        float f3 = dtqVar.b;
        ise iseVar5 = dtqVar.g;
        dzr dzrVar4 = dtqVar.f;
        fdchVar = dtqVar.e;
        ?? r10 = dtqVar.a;
        fdat fdatVar3 = dtqVar.h;
        fctl.b(obj2);
        dzrVar = dzrVar4;
        iseVar = null;
        fA = f3;
        ireVar2 = r10;
        if (!iseVar5.c()) {
            return iseVar;
        }
        fdatVar2 = fdatVar3;
        iseVar4 = iseVar;
        i6 = 1;
        dtqVar.h = (dty) fdatVar2;
        dtqVar.a = ireVar2;
        dtqVar.e = fdchVar;
        dtqVar.f = dzrVar;
        dtqVar.g = iseVar4;
        dtqVar.b = fA;
        dtqVar.d = i6;
        objR = ireVar2.r(iru.b, dtqVar);
        if (objR != fcylVar) {
            dtqVar2 = dtqVar;
            dzrVar2 = dzrVar;
            obj2 = objR;
            fdchVar2 = fdchVar;
            f = fA;
            dtq dtqVar32 = dtqVar2;
            List list2 = ((irs) obj2).a;
            size = list2.size();
            i2 = 0;
            while (true) {
                if (i2 < size) {
                    iseVar = iseVar4;
                    iseVar2 = iseVar;
                    break;
                }
                iseVar2 = list2.get(i2);
                iseVar = iseVar4;
                i3 = i2;
                if (isd.b(((ise) iseVar2).a, fdchVar2.a)) {
                    break;
                }
                i2 = i3 + 1;
                iseVar4 = iseVar;
            }
            iseVar3 = iseVar2;
            if (iseVar3 != null || iseVar3.c()) {
                return iseVar;
            }
            if (irt.f(iseVar3)) {
                long jB = dzrVar2.b(iseVar3, f);
                if ((9223372034707292159L & jB) != 9205357640488583168L) {
                    fdatVar2.a(iseVar3, new Float(Float.intBitsToFloat((int) (jB >> 32))));
                    if (iseVar3.c()) {
                        return iseVar3;
                    }
                    dzrVar2.c();
                    dzrVar = dzrVar2;
                    dtqVar = dtqVar32;
                    fA = f;
                    fdchVar = fdchVar2;
                } else {
                    iru iruVar = iru.c;
                    dtqVar32.h = (dty) fdatVar2;
                    dtqVar32.a = ireVar2;
                    dtqVar32.e = fdchVar2;
                    dtqVar32.f = dzrVar2;
                    dtqVar32.g = iseVar3;
                    dtqVar32.b = f;
                    dtqVar32.d = 2;
                    if (ireVar2.r(iruVar, dtqVar32) != fcylVar) {
                        fdatVar3 = fdatVar2;
                        dzrVar = dzrVar2;
                        dtqVar = dtqVar32;
                        iseVar5 = iseVar3;
                        fA = f;
                        fdchVar = fdchVar2;
                        if (!iseVar5.c()) {
                        }
                    }
                }
            } else {
                int size2 = list2.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size2) {
                        obj = iseVar;
                        break;
                    }
                    obj = list2.get(i7);
                    if (((ise) obj).d) {
                        break;
                    }
                    i7++;
                }
                ise iseVar6 = (ise) obj;
                if (iseVar6 == null) {
                    return iseVar;
                }
                fdchVar2.a = iseVar6.a;
                dzrVar = dzrVar2;
                dtqVar = dtqVar32;
                fA = f;
                fdchVar = fdchVar2;
            }
            iseVar4 = iseVar;
            i6 = 1;
            dtqVar.h = (dty) fdatVar2;
            dtqVar.a = ireVar2;
            dtqVar.e = fdchVar;
            dtqVar.f = dzrVar;
            dtqVar.g = iseVar4;
            dtqVar.b = fA;
            dtqVar.d = i6;
            objR = ireVar2.r(iru.b, dtqVar);
            if (objR != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:56:0x0135) to fix multi-entry loop: BACK_EDGE: B:56:0x0135 -> B:64:0x015e */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:68:0x00d3 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x015c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x0150 -> B:60:0x0156). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object e(ire ireVar, long j, fdat fdatVar, fcxy fcxyVar) throws Throwable {
        dtr dtrVar;
        float fA;
        fdch fdchVar;
        fdat fdatVar2;
        dzr dzrVar;
        ire ireVar2;
        dtr dtrVar2;
        fdch fdchVar2;
        float f;
        dzr dzrVar2;
        int size;
        int i;
        ise iseVar;
        ise iseVar2;
        ise iseVar3;
        Object obj;
        int i2;
        Object objR;
        if (fcxyVar instanceof dtr) {
            dtrVar = (dtr) fcxyVar;
            int i3 = dtrVar.e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dtrVar.e = i3 - Integer.MIN_VALUE;
            } else {
                dtrVar = new dtr(fcxyVar);
            }
        }
        Object obj2 = dtrVar.d;
        fcyl fcylVar = fcyl.a;
        int i4 = dtrVar.e;
        int i5 = 1;
        ise iseVar4 = null;
        if (i4 == 0) {
            fctl.b(obj2);
            dwm dwmVar = dwm.b;
            if (m(ireVar.p(), j)) {
                return null;
            }
            fA = a(ireVar.q(), 1);
            fdchVar = new fdch();
            fdchVar.a = j;
            fdatVar2 = fdatVar;
            dzrVar = new dzr(dwmVar, 0L);
            ireVar2 = ireVar;
            dtrVar.a = fdatVar2;
            dtrVar.b = ireVar2;
            dtrVar.f = fdchVar;
            dtrVar.g = dzrVar;
            dtrVar.h = iseVar4;
            dtrVar.c = fA;
            dtrVar.e = i5;
            objR = ireVar2.r(iru.b, dtrVar);
            if (objR != fcylVar) {
            }
            return fcylVar;
        }
        if (i4 == 1) {
            float f2 = dtrVar.c;
            dzr dzrVar3 = dtrVar.g;
            fdch fdchVar3 = dtrVar.f;
            ?? r9 = dtrVar.b;
            ?? r10 = dtrVar.a;
            fctl.b(obj2);
            f = f2;
            ireVar2 = r9;
            dtrVar2 = dtrVar;
            dzrVar2 = dzrVar3;
            fdatVar2 = r10;
            fdchVar2 = fdchVar3;
            dtr dtrVar3 = dtrVar2;
            List list = ((irs) obj2).a;
            size = list.size();
            i = 0;
            while (true) {
                if (i < size) {
                }
                i = i2 + 1;
                iseVar4 = iseVar;
            }
            iseVar3 = iseVar2;
            if (iseVar3 != null) {
                return iseVar;
            }
            if (irt.f(iseVar3)) {
            }
            iseVar4 = iseVar;
            i5 = 1;
            dtrVar.a = fdatVar2;
            dtrVar.b = ireVar2;
            dtrVar.f = fdchVar;
            dtrVar.g = dzrVar;
            dtrVar.h = iseVar4;
            dtrVar.c = fA;
            dtrVar.e = i5;
            objR = ireVar2.r(iru.b, dtrVar);
            if (objR != fcylVar) {
            }
            return fcylVar;
        }
        if (i4 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        float f3 = dtrVar.c;
        ise iseVar5 = dtrVar.h;
        dzr dzrVar4 = dtrVar.g;
        fdchVar = dtrVar.f;
        ?? r102 = dtrVar.b;
        ?? r11 = dtrVar.a;
        fctl.b(obj2);
        dzrVar = dzrVar4;
        iseVar = null;
        fA = f3;
        ireVar2 = r102;
        fdat fdatVar3 = r11;
        if (!iseVar5.c()) {
            return iseVar;
        }
        fdatVar2 = fdatVar3;
        iseVar4 = iseVar;
        i5 = 1;
        dtrVar.a = fdatVar2;
        dtrVar.b = ireVar2;
        dtrVar.f = fdchVar;
        dtrVar.g = dzrVar;
        dtrVar.h = iseVar4;
        dtrVar.c = fA;
        dtrVar.e = i5;
        objR = ireVar2.r(iru.b, dtrVar);
        if (objR != fcylVar) {
            dtrVar2 = dtrVar;
            dzrVar2 = dzrVar;
            obj2 = objR;
            fdchVar2 = fdchVar;
            f = fA;
            dtr dtrVar32 = dtrVar2;
            List list2 = ((irs) obj2).a;
            size = list2.size();
            i = 0;
            while (true) {
                if (i < size) {
                    iseVar = iseVar4;
                    iseVar2 = iseVar;
                    break;
                }
                iseVar2 = list2.get(i);
                iseVar = iseVar4;
                i2 = i;
                if (isd.b(((ise) iseVar2).a, fdchVar2.a)) {
                    break;
                }
                i = i2 + 1;
                iseVar4 = iseVar;
            }
            iseVar3 = iseVar2;
            if (iseVar3 != null || iseVar3.c()) {
                return iseVar;
            }
            if (irt.f(iseVar3)) {
                long jB = dzrVar2.b(iseVar3, f);
                if ((9223372034707292159L & jB) != 9205357640488583168L) {
                    fdatVar2.a(iseVar3, new Float(Float.intBitsToFloat((int) (jB >> 32))));
                    if (iseVar3.c()) {
                        return iseVar3;
                    }
                    dzrVar2.c();
                    dzrVar = dzrVar2;
                    dtrVar = dtrVar32;
                    fA = f;
                    fdchVar = fdchVar2;
                } else {
                    iru iruVar = iru.c;
                    dtrVar32.a = fdatVar2;
                    dtrVar32.b = ireVar2;
                    dtrVar32.f = fdchVar2;
                    dtrVar32.g = dzrVar2;
                    dtrVar32.h = iseVar3;
                    dtrVar32.c = f;
                    dtrVar32.e = 2;
                    if (ireVar2.r(iruVar, dtrVar32) != fcylVar) {
                        fdatVar3 = fdatVar2;
                        dzrVar = dzrVar2;
                        dtrVar = dtrVar32;
                        iseVar5 = iseVar3;
                        fA = f;
                        fdchVar = fdchVar2;
                        if (!iseVar5.c()) {
                        }
                    }
                }
            } else {
                int size2 = list2.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size2) {
                        obj = iseVar;
                        break;
                    }
                    obj = list2.get(i6);
                    if (((ise) obj).d) {
                        break;
                    }
                    i6++;
                }
                ise iseVar6 = (ise) obj;
                if (iseVar6 == null) {
                    return iseVar;
                }
                fdchVar2.a = iseVar6.a;
                dzrVar = dzrVar2;
                dtrVar = dtrVar32;
                fA = f;
                fdchVar = fdchVar2;
            }
            iseVar4 = iseVar;
            i5 = 1;
            dtrVar.a = fdatVar2;
            dtrVar.b = ireVar2;
            dtrVar.f = fdchVar;
            dtrVar.g = dzrVar;
            dtrVar.h = iseVar4;
            dtrVar.c = fA;
            dtrVar.e = i5;
            objR = ireVar2.r(iru.b, dtrVar);
            if (objR != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:45:0x0020 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v0, resolved type: long */
    /* JADX DEBUG: Multi-variable search result rejected for r10v1, resolved type: fdci */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v3, types: [fdci] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object f(ire ireVar, long j, fcxy fcxyVar) {
        dts dtsVar;
        Object obj;
        ise iseVar;
        fdce fdceVar;
        if (fcxyVar instanceof dts) {
            dtsVar = (dts) fcxyVar;
            int i = dtsVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                dtsVar.b = i - Integer.MIN_VALUE;
            } else {
                dtsVar = new dts(fcxyVar);
            }
        }
        Object obj2 = dtsVar.a;
        Object obj3 = fcyl.a;
        int i2 = dtsVar.b;
        try {
            if (i2 == 0) {
                fctl.b(obj2);
                if (m(ireVar.p(), j)) {
                    return null;
                }
                List list = ireVar.p().a;
                int size = list.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        obj = null;
                        break;
                    }
                    obj = list.get(i3);
                    if (isd.b(((ise) obj).a, j)) {
                        break;
                    }
                    i3++;
                }
                iseVar = (ise) obj;
                if (iseVar == null) {
                    return null;
                }
                fdci fdciVar = new fdci();
                fdci fdciVar2 = new fdci();
                fdciVar2.a = iseVar;
                long jF = ireVar.q().f();
                fdce fdceVar2 = new fdce();
                fdat dttVar = new dtt(fdceVar2, fdciVar2, fdciVar, null);
                dtsVar.c = iseVar;
                dtsVar.d = fdciVar;
                dtsVar.e = fdceVar2;
                dtsVar.b = 1;
                if (ireVar.s(jF, dttVar, dtsVar) == obj3) {
                    return obj3;
                }
                fdceVar = fdceVar2;
                j = fdciVar;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fdceVar = dtsVar.e;
                fdci fdciVar3 = dtsVar.d;
                iseVar = dtsVar.c;
                fctl.b(obj2);
                j = fdciVar3;
            }
            if (!fdceVar.a) {
                return null;
            }
            ise iseVar2 = (ise) j.a;
            return iseVar2 != null ? iseVar2 : iseVar;
        } catch (irv unused) {
            ise iseVar3 = (ise) j.a;
            return iseVar3 != null ? iseVar3 : iseVar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:56:0x013d) to fix multi-entry loop: BACK_EDGE: B:56:0x013d -> B:64:0x0169 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:68:0x00d8 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0167 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x015b -> B:60:0x0161). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object g(ire ireVar, long j, int i, fdat fdatVar, fcxy fcxyVar) throws Throwable {
        dtu dtuVar;
        float fA;
        fdch fdchVar;
        fdat fdatVar2;
        dzr dzrVar;
        ire ireVar2;
        dtu dtuVar2;
        fdch fdchVar2;
        float f;
        dzr dzrVar2;
        int size;
        int i2;
        ise iseVar;
        ise iseVar2;
        ise iseVar3;
        Object obj;
        int i3;
        Object objR;
        if (fcxyVar instanceof dtu) {
            dtuVar = (dtu) fcxyVar;
            int i4 = dtuVar.d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                dtuVar.d = i4 - Integer.MIN_VALUE;
            } else {
                dtuVar = new dtu(fcxyVar);
            }
        }
        Object obj2 = dtuVar.c;
        fcyl fcylVar = fcyl.a;
        int i5 = dtuVar.d;
        int i6 = 1;
        ise iseVar4 = null;
        if (i5 == 0) {
            fctl.b(obj2);
            dwm dwmVar = dwm.a;
            if (m(ireVar.p(), j)) {
                return null;
            }
            fA = a(ireVar.q(), i);
            fdchVar = new fdch();
            fdchVar.a = j;
            fdatVar2 = fdatVar;
            dzrVar = new dzr(dwmVar, 0L);
            ireVar2 = ireVar;
            dtuVar.h = (dub) fdatVar2;
            dtuVar.a = ireVar2;
            dtuVar.e = fdchVar;
            dtuVar.f = dzrVar;
            dtuVar.g = iseVar4;
            dtuVar.b = fA;
            dtuVar.d = i6;
            objR = ireVar2.r(iru.b, dtuVar);
            if (objR != fcylVar) {
            }
            return fcylVar;
        }
        if (i5 == 1) {
            float f2 = dtuVar.b;
            dzr dzrVar3 = dtuVar.f;
            fdch fdchVar3 = dtuVar.e;
            ?? r9 = dtuVar.a;
            dub dubVar = dtuVar.h;
            fctl.b(obj2);
            f = f2;
            ireVar2 = r9;
            dtuVar2 = dtuVar;
            dzrVar2 = dzrVar3;
            fdatVar2 = dubVar;
            fdchVar2 = fdchVar3;
            dtu dtuVar3 = dtuVar2;
            List list = ((irs) obj2).a;
            size = list.size();
            i2 = 0;
            while (true) {
                if (i2 < size) {
                }
                i2 = i3 + 1;
                iseVar4 = iseVar;
            }
            iseVar3 = iseVar2;
            if (iseVar3 != null) {
                return iseVar;
            }
            if (irt.f(iseVar3)) {
            }
            iseVar4 = iseVar;
            i6 = 1;
            dtuVar.h = (dub) fdatVar2;
            dtuVar.a = ireVar2;
            dtuVar.e = fdchVar;
            dtuVar.f = dzrVar;
            dtuVar.g = iseVar4;
            dtuVar.b = fA;
            dtuVar.d = i6;
            objR = ireVar2.r(iru.b, dtuVar);
            if (objR != fcylVar) {
            }
            return fcylVar;
        }
        if (i5 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        float f3 = dtuVar.b;
        ise iseVar5 = dtuVar.g;
        dzr dzrVar4 = dtuVar.f;
        fdchVar = dtuVar.e;
        ?? r10 = dtuVar.a;
        fdat fdatVar3 = dtuVar.h;
        fctl.b(obj2);
        dzrVar = dzrVar4;
        iseVar = null;
        fA = f3;
        ireVar2 = r10;
        if (!iseVar5.c()) {
            return iseVar;
        }
        fdatVar2 = fdatVar3;
        iseVar4 = iseVar;
        i6 = 1;
        dtuVar.h = (dub) fdatVar2;
        dtuVar.a = ireVar2;
        dtuVar.e = fdchVar;
        dtuVar.f = dzrVar;
        dtuVar.g = iseVar4;
        dtuVar.b = fA;
        dtuVar.d = i6;
        objR = ireVar2.r(iru.b, dtuVar);
        if (objR != fcylVar) {
            dtuVar2 = dtuVar;
            dzrVar2 = dzrVar;
            obj2 = objR;
            fdchVar2 = fdchVar;
            f = fA;
            dtu dtuVar32 = dtuVar2;
            List list2 = ((irs) obj2).a;
            size = list2.size();
            i2 = 0;
            while (true) {
                if (i2 < size) {
                    iseVar = iseVar4;
                    iseVar2 = iseVar;
                    break;
                }
                iseVar2 = list2.get(i2);
                iseVar = iseVar4;
                i3 = i2;
                if (isd.b(((ise) iseVar2).a, fdchVar2.a)) {
                    break;
                }
                i2 = i3 + 1;
                iseVar4 = iseVar;
            }
            iseVar3 = iseVar2;
            if (iseVar3 != null || iseVar3.c()) {
                return iseVar;
            }
            if (irt.f(iseVar3)) {
                long jB = dzrVar2.b(iseVar3, f);
                if ((9223372034707292159L & jB) != 9205357640488583168L) {
                    fdatVar2.a(iseVar3, new Float(Float.intBitsToFloat((int) (jB & 4294967295L))));
                    if (iseVar3.c()) {
                        return iseVar3;
                    }
                    dzrVar2.c();
                    dzrVar = dzrVar2;
                    dtuVar = dtuVar32;
                    fA = f;
                    fdchVar = fdchVar2;
                } else {
                    iru iruVar = iru.c;
                    dtuVar32.h = (dub) fdatVar2;
                    dtuVar32.a = ireVar2;
                    dtuVar32.e = fdchVar2;
                    dtuVar32.f = dzrVar2;
                    dtuVar32.g = iseVar3;
                    dtuVar32.b = f;
                    dtuVar32.d = 2;
                    if (ireVar2.r(iruVar, dtuVar32) != fcylVar) {
                        fdatVar3 = fdatVar2;
                        dzrVar = dzrVar2;
                        dtuVar = dtuVar32;
                        iseVar5 = iseVar3;
                        fA = f;
                        fdchVar = fdchVar2;
                        if (!iseVar5.c()) {
                        }
                    }
                }
            } else {
                int size2 = list2.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size2) {
                        obj = iseVar;
                        break;
                    }
                    obj = list2.get(i7);
                    if (((ise) obj).d) {
                        break;
                    }
                    i7++;
                }
                ise iseVar6 = (ise) obj;
                if (iseVar6 == null) {
                    return iseVar;
                }
                fdchVar2.a = iseVar6.a;
                dzrVar = dzrVar2;
                dtuVar = dtuVar32;
                fA = f;
                fdchVar = fdchVar2;
            }
            iseVar4 = iseVar;
            i6 = 1;
            dtuVar.h = (dub) fdatVar2;
            dtuVar.a = ireVar2;
            dtuVar.e = fdchVar;
            dtuVar.f = dzrVar;
            dtuVar.g = iseVar4;
            dtuVar.b = fA;
            dtuVar.d = i6;
            objR = ireVar2.r(iru.b, dtuVar);
            if (objR != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Object h(isn isnVar, final fdap fdapVar, final fdae fdaeVar, fdae fdaeVar2, fdat fdatVar, fcxy fcxyVar) {
        Object objI = i(isnVar, new fdau() { // from class: dtk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdau
            public final Object a(Object obj, Object obj2, Object obj3) {
                fdapVar.invoke(new ihs(((ise) obj2).c));
                return fctx.a;
            }
        }, new fdap() { // from class: dtl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                fdaeVar.invoke();
                return fctx.a;
            }
        }, fdaeVar2, new fdae() { // from class: dtm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return true;
            }
        }, null, fdatVar, fcxyVar);
        return objI == fcyl.a ? objI : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Object i(isn isnVar, fdau fdauVar, fdap fdapVar, fdae fdaeVar, fdae fdaeVar2, dwm dwmVar, fdat fdatVar, fcxy fcxyVar) {
        Object objB = dvn.b(isnVar, new dtv(fdaeVar2, new fdch(), dwmVar, fdauVar, fdatVar, fdaeVar, fdapVar, null), fcxyVar);
        return objB == fcyl.a ? objB : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v7, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r5v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0044 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0042 -> B:18:0x0045). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object j(ire ireVar, long j, fdap fdapVar, fcxy fcxyVar) {
        due dueVar;
        ise iseVar;
        if (fcxyVar instanceof due) {
            dueVar = (due) fcxyVar;
            int i = dueVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dueVar.d = i - Integer.MIN_VALUE;
            } else {
                dueVar = new due(fcxyVar);
            }
        }
        Object objC = dueVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = dueVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            dueVar.a = ireVar;
            dueVar.b = fdapVar;
            dueVar.d = 1;
            objC = c(ireVar, j, dueVar);
            if (objC == fcylVar) {
            }
            iseVar = (ise) objC;
            if (iseVar == null) {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = dueVar.b;
            Object obj2 = dueVar.a;
            fctl.b(objC);
            fdapVar = obj;
            ireVar = obj2;
            iseVar = (ise) objC;
            if (iseVar == null) {
                if (irt.f(iseVar)) {
                    return true;
                }
                fdapVar.invoke(iseVar);
                j = iseVar.a;
                dueVar.a = ireVar;
                dueVar.b = fdapVar;
                dueVar.d = 1;
                objC = c(ireVar, j, dueVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
                iseVar = (ise) objC;
                if (iseVar == null) {
                    return false;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v4, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r7v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r9v7, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ed, code lost:
    
        if (r0 != 0.0f) goto L56;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:35:0x00ab, B:46:0x00cc], limit reached: 69 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0076 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x009e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0077 -> B:23:0x007d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object k(ire ireVar, long j, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        duf dufVar;
        long j2;
        dwm dwmVar;
        duf dufVar2;
        ire ireVar2;
        fdap fdapVar2;
        dwm dwmVar2;
        ire ireVar3;
        fdch fdchVar;
        Object objR;
        Object obj;
        float fIntBitsToFloat;
        Object obj2;
        if (fcxyVar instanceof duf) {
            dufVar = (duf) fcxyVar;
            int i = dufVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                dufVar.e = i - Integer.MIN_VALUE;
            } else {
                dufVar = new duf(fcxyVar);
            }
        }
        Object obj3 = dufVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = dufVar.e;
        int i3 = 1;
        ise iseVar = null;
        if (i2 == 0) {
            fctl.b(obj3);
            dwm dwmVar3 = dwm.b;
            j2 = j;
            if (!m(ireVar.p(), j2)) {
                dwmVar = dwmVar3;
                dufVar2 = dufVar;
                ireVar2 = ireVar;
                fdapVar2 = fdapVar;
                fdch fdchVar2 = new fdch();
                fdchVar2.a = j2;
                ireVar3 = ireVar2;
                dwmVar2 = dwmVar;
                fdchVar = fdchVar2;
                dufVar2.a = fdapVar2;
                dufVar2.b = ireVar2;
                dufVar2.f = dwmVar2;
                dufVar2.c = ireVar3;
                dufVar2.g = fdchVar;
                dufVar2.e = i3;
                objR = ireVar3.r(iru.b, dufVar2);
                if (objR == fcylVar) {
                }
            }
            return Boolean.valueOf(iseVar == null);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fdchVar = dufVar.g;
        Object obj4 = dufVar.c;
        dwmVar2 = dufVar.f;
        Object obj5 = dufVar.b;
        Object obj6 = dufVar.a;
        fctl.b(obj3);
        duf dufVar3 = dufVar;
        fdapVar2 = obj6;
        ire ireVar4 = obj4;
        ire ireVar5 = obj5;
        List list = ((irs) obj3).a;
        int size = list.size();
        int i4 = 0;
        while (true) {
            if (i4 < size) {
                obj = null;
                break;
            }
            obj = list.get(i4);
            if (isd.b(((ise) obj).a, fdchVar.a)) {
                break;
            }
            i4++;
        }
        ise iseVar2 = (ise) obj;
        if (iseVar2 == null) {
            if (irt.f(iseVar2)) {
                int size2 = list.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i5);
                    if (((ise) obj2).d) {
                        break;
                    }
                    i5++;
                }
                ise iseVar3 = (ise) obj2;
                if (iseVar3 != null) {
                    fdchVar.a = iseVar3.a;
                    ireVar2 = ireVar5;
                    dufVar2 = dufVar3;
                    i3 = 1;
                    ireVar3 = ireVar4;
                    dufVar2.a = fdapVar2;
                    dufVar2.b = ireVar2;
                    dufVar2.f = dwmVar2;
                    dufVar2.c = ireVar3;
                    dufVar2.g = fdchVar;
                    dufVar2.e = i3;
                    objR = ireVar3.r(iru.b, dufVar2);
                    if (objR == fcylVar) {
                        return fcylVar;
                    }
                    duf dufVar4 = dufVar2;
                    ireVar5 = ireVar2;
                    obj3 = objR;
                    dufVar3 = dufVar4;
                    ireVar4 = ireVar3;
                    List list2 = ((irs) obj3).a;
                    int size3 = list2.size();
                    int i42 = 0;
                    while (true) {
                        if (i42 < size3) {
                        }
                        i42++;
                    }
                    ise iseVar22 = (ise) obj;
                    if (iseVar22 == null) {
                        iseVar22 = null;
                    }
                }
            } else {
                long jB = irt.b(iseVar22);
                if (dwmVar2 != null) {
                    fIntBitsToFloat = Float.intBitsToFloat((int) (dwmVar2 == dwm.a ? jB & 4294967295L : jB >> 32));
                } else {
                    fIntBitsToFloat = ihs.a(jB);
                }
            }
        }
        if (iseVar22 != null && !iseVar22.c()) {
            if (irt.f(iseVar22)) {
                iseVar = iseVar22;
            } else {
                fdapVar2.invoke(iseVar22);
                dwmVar = dwmVar2;
                j2 = iseVar22.a;
                ireVar2 = ireVar5;
                dufVar2 = dufVar3;
                i3 = 1;
                fdch fdchVar22 = new fdch();
                fdchVar22.a = j2;
                ireVar3 = ireVar2;
                dwmVar2 = dwmVar;
                fdchVar = fdchVar22;
                dufVar2.a = fdapVar2;
                dufVar2.b = ireVar2;
                dufVar2.f = dwmVar2;
                dufVar2.c = ireVar3;
                dufVar2.g = fdchVar;
                dufVar2.e = i3;
                objR = ireVar3.r(iru.b, dufVar2);
                if (objR == fcylVar) {
                }
            }
        }
        return Boolean.valueOf(iseVar == null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r9v7, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f0, code lost:
    
        if (r0 != 0.0f) goto L56;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:35:0x00ae, B:46:0x00cf], limit reached: 69 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0079 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x007a -> B:23:0x0080). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object l(ire ireVar, long j, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        dug dugVar;
        long j2;
        dwm dwmVar;
        dug dugVar2;
        ire ireVar2;
        fdap fdapVar2;
        dwm dwmVar2;
        ire ireVar3;
        fdch fdchVar;
        Object objR;
        Object obj;
        float fIntBitsToFloat;
        Object obj2;
        if (fcxyVar instanceof dug) {
            dugVar = (dug) fcxyVar;
            int i = dugVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dugVar.d = i - Integer.MIN_VALUE;
            } else {
                dugVar = new dug(fcxyVar);
            }
        }
        Object obj3 = dugVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = dugVar.d;
        int i3 = 1;
        ise iseVar = null;
        if (i2 == 0) {
            fctl.b(obj3);
            dwm dwmVar3 = dwm.a;
            j2 = j;
            if (!m(ireVar.p(), j2)) {
                dwmVar = dwmVar3;
                dugVar2 = dugVar;
                ireVar2 = ireVar;
                fdapVar2 = fdapVar;
                fdch fdchVar2 = new fdch();
                fdchVar2.a = j2;
                ireVar3 = ireVar2;
                dwmVar2 = dwmVar;
                fdchVar = fdchVar2;
                dugVar2.g = (duc) fdapVar2;
                dugVar2.a = ireVar2;
                dugVar2.e = dwmVar2;
                dugVar2.b = ireVar3;
                dugVar2.f = fdchVar;
                dugVar2.d = i3;
                objR = ireVar3.r(iru.b, dugVar2);
                if (objR == fcylVar) {
                }
            }
            return Boolean.valueOf(iseVar == null);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fdchVar = dugVar.f;
        Object obj4 = dugVar.b;
        dwmVar2 = dugVar.e;
        Object obj5 = dugVar.a;
        duc ducVar = dugVar.g;
        fctl.b(obj3);
        dug dugVar3 = dugVar;
        fdapVar2 = ducVar;
        ire ireVar4 = obj4;
        ire ireVar5 = obj5;
        List list = ((irs) obj3).a;
        int size = list.size();
        int i4 = 0;
        while (true) {
            if (i4 < size) {
                obj = null;
                break;
            }
            obj = list.get(i4);
            if (isd.b(((ise) obj).a, fdchVar.a)) {
                break;
            }
            i4++;
        }
        ise iseVar2 = (ise) obj;
        if (iseVar2 == null) {
            if (irt.f(iseVar2)) {
                int size2 = list.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i5);
                    if (((ise) obj2).d) {
                        break;
                    }
                    i5++;
                }
                ise iseVar3 = (ise) obj2;
                if (iseVar3 != null) {
                    fdchVar.a = iseVar3.a;
                    ireVar2 = ireVar5;
                    dugVar2 = dugVar3;
                    i3 = 1;
                    ireVar3 = ireVar4;
                    dugVar2.g = (duc) fdapVar2;
                    dugVar2.a = ireVar2;
                    dugVar2.e = dwmVar2;
                    dugVar2.b = ireVar3;
                    dugVar2.f = fdchVar;
                    dugVar2.d = i3;
                    objR = ireVar3.r(iru.b, dugVar2);
                    if (objR == fcylVar) {
                        return fcylVar;
                    }
                    dug dugVar4 = dugVar2;
                    ireVar5 = ireVar2;
                    obj3 = objR;
                    dugVar3 = dugVar4;
                    ireVar4 = ireVar3;
                    List list2 = ((irs) obj3).a;
                    int size3 = list2.size();
                    int i42 = 0;
                    while (true) {
                        if (i42 < size3) {
                        }
                        i42++;
                    }
                    ise iseVar22 = (ise) obj;
                    if (iseVar22 == null) {
                        iseVar22 = null;
                    }
                }
            } else {
                long jB = irt.b(iseVar22);
                if (dwmVar2 != null) {
                    fIntBitsToFloat = Float.intBitsToFloat((int) (dwmVar2 == dwm.a ? jB & 4294967295L : jB >> 32));
                } else {
                    fIntBitsToFloat = ihs.a(jB);
                }
            }
        }
        if (iseVar22 != null && !iseVar22.c()) {
            if (irt.f(iseVar22)) {
                iseVar = iseVar22;
            } else {
                fdapVar2.invoke(iseVar22);
                dwmVar = dwmVar2;
                j2 = iseVar22.a;
                ireVar2 = ireVar5;
                dugVar2 = dugVar3;
                i3 = 1;
                fdch fdchVar22 = new fdch();
                fdchVar22.a = j2;
                ireVar3 = ireVar2;
                dwmVar2 = dwmVar;
                fdchVar = fdchVar22;
                dugVar2.g = (duc) fdapVar2;
                dugVar2.a = ireVar2;
                dugVar2.e = dwmVar2;
                dugVar2.b = ireVar3;
                dugVar2.f = fdchVar;
                dugVar2.d = i3;
                objR = ireVar3.r(iru.b, dugVar2);
                if (objR == fcylVar) {
                }
            }
        }
        return Boolean.valueOf(iseVar == null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean m(irs irsVar, long j) {
        Object obj;
        List list = irsVar.a;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = list.get(i);
            if (isd.b(((ise) obj).a, j)) {
                break;
            }
            i++;
        }
        ise iseVar = (ise) obj;
        return iseVar == null || !iseVar.d;
    }
}
