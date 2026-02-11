package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhrh implements dhpu {
    public final dhnv a;
    public final dhxi b;
    public final dhxa c;
    public final dhpt d;
    public final fdjx e;
    public long f;
    public final dhqg g;
    private final fdjq h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhrh(dhnv dhnvVar, dhxi dhxiVar, fdjq fdjqVar, dhqg dhqgVar, dhxa dhxaVar, dhpt dhptVar) {
        dhxaVar.getClass();
        this.a = dhnvVar;
        this.b = dhxiVar;
        this.h = fdjqVar;
        this.g = dhqgVar;
        this.c = dhxaVar;
        this.d = dhptVar;
        this.e = fdjy.b(fdjqVar);
        this.f = -1L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dhpu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        dhre dhreVar;
        if (fcxyVar instanceof dhre) {
            dhreVar = (dhre) fcxyVar;
            int i = dhreVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhreVar.c = i - Integer.MIN_VALUE;
            } else {
                dhreVar = new dhre(this, fcxyVar);
            }
        }
        Object objB = dhreVar.a;
        Object obj = fcyl.a;
        int i2 = dhreVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            dhwz dhwzVarA = this.c.a(this.a);
            dhreVar.c = 1;
            objB = dhwzVarA.b(dhreVar);
            if (objB != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
            return objB;
        }
        fctl.b(objB);
        Long l = (Long) objB;
        if (l == null || l.longValue() <= this.f) {
            return null;
        }
        dhreVar.c = 2;
        Object objB2 = b(dhreVar);
        return objB2 == obj ? obj : objB2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ec A[PHI: r1 r4 r9 r11
      0x00ec: PHI (r1v11 java.lang.Object) = (r1v10 java.lang.Object), (r1v1 java.lang.Object) binds: [B:37:0x00ea, B:21:0x0072] A[DONT_GENERATE, DONT_INLINE]
      0x00ec: PHI (r4v7 dhzt) = (r4v6 dhzt), (r4v14 dhzt) binds: [B:37:0x00ea, B:21:0x0072] A[DONT_GENERATE, DONT_INLINE]
      0x00ec: PHI (r9v4 etqc) = (r9v3 etqc), (r9v9 etqc) binds: [B:37:0x00ea, B:21:0x0072] A[DONT_GENERATE, DONT_INLINE]
      0x00ec: PHI (r11v4 dhwz) = (r11v3 dhwz), (r11v10 dhwz) binds: [B:37:0x00ea, B:21:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        dhrd dhrdVar;
        etqc etqcVar;
        dhwz dhwzVar;
        dhrh dhrhVar;
        dhzt dhztVarA;
        Object objD;
        Object obj;
        evqs evqsVar;
        dhwz dhwzVar2;
        dhzt dhztVar;
        Object obj2;
        Object objE;
        int i;
        Object obj3;
        Object obj4;
        etqc etqcVar2;
        dhzt dhztVar2;
        if (fcxyVar instanceof dhrd) {
            dhrdVar = (dhrd) fcxyVar;
            int i2 = dhrdVar.i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dhrdVar.i = i2 - Integer.MIN_VALUE;
            } else {
                dhrdVar = new dhrd(this, fcxyVar);
            }
        }
        Object objB = dhrdVar.g;
        fcyl fcylVar = fcyl.a;
        int i3 = dhrdVar.i;
        if (i3 == 0) {
            fctl.b(objB);
            dhxi dhxiVar = this.b;
            dhnv dhnvVar = this.a;
            dhrdVar.i = 1;
            objB = dhxiVar.b(dhnvVar, dhrdVar);
            if (objB != fcylVar) {
            }
            return fcylVar;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                dhrhVar = (dhrh) dhrdVar.b;
                dhwz dhwzVar3 = (dhwz) dhrdVar.a;
                etqc etqcVar3 = dhrdVar.j;
                fctl.b(objB);
                dhwzVar = dhwzVar3;
                etqcVar = etqcVar3;
                Long l = (Long) objB;
                dhrhVar.f = l == null ? l.longValue() : 0L;
                evqs evqsVar2 = etqcVar.d;
                evqsVar2.getClass();
                dhztVarA = dhzs.a(evqsVar2);
                dhrdVar.j = etqcVar;
                dhrdVar.a = dhwzVar;
                dhrdVar.b = dhztVarA;
                dhrdVar.i = 3;
                objB = dhwzVar.a(dhrdVar);
                if (objB != fcylVar) {
                    evqs evqsVar3 = (evqs) objB;
                    evqs evqsVar4 = etqcVar.c;
                    evqsVar4.getClass();
                    evtg evtgVar = etqcVar.g;
                    evtgVar.getClass();
                    dhrdVar.j = etqcVar;
                    dhrdVar.a = dhwzVar;
                    dhrdVar.b = dhztVarA;
                    dhrdVar.c = evqsVar3;
                    dhrdVar.d = evqsVar4;
                    dhrdVar.e = evtgVar;
                    dhrdVar.i = 4;
                    objD = dhwzVar.d(dhrdVar);
                    if (objD != fcylVar) {
                    }
                }
                return fcylVar;
            }
            if (i3 == 3) {
                dhztVarA = (dhzt) dhrdVar.b;
                dhwz dhwzVar4 = (dhwz) dhrdVar.a;
                etqcVar = dhrdVar.j;
                fctl.b(objB);
                dhwzVar = dhwzVar4;
                evqs evqsVar32 = (evqs) objB;
                evqs evqsVar42 = etqcVar.c;
                evqsVar42.getClass();
                evtg evtgVar2 = etqcVar.g;
                evtgVar2.getClass();
                dhrdVar.j = etqcVar;
                dhrdVar.a = dhwzVar;
                dhrdVar.b = dhztVarA;
                dhrdVar.c = evqsVar32;
                dhrdVar.d = evqsVar42;
                dhrdVar.e = evtgVar2;
                dhrdVar.i = 4;
                objD = dhwzVar.d(dhrdVar);
                if (objD != fcylVar) {
                    obj = evqsVar32;
                    objB = objD;
                    evqsVar = evqsVar42;
                    dhwzVar2 = dhwzVar;
                    dhztVar = dhztVarA;
                    obj2 = evtgVar2;
                    dhwz dhwzVar5 = dhwzVar2;
                    int i4 = !((Boolean) objB).booleanValue() ? 1 : 0;
                    dhrdVar.j = etqcVar;
                    dhrdVar.a = dhztVar;
                    dhrdVar.b = obj;
                    dhrdVar.c = evqsVar;
                    dhrdVar.d = obj2;
                    dhrdVar.e = null;
                    dhrdVar.f = i4;
                    dhrdVar.i = 5;
                    objE = dhwzVar5.e(dhrdVar);
                    if (objE != fcylVar) {
                    }
                }
                return fcylVar;
            }
            if (i3 != 4) {
                if (i3 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = dhrdVar.f;
                obj2 = (List) dhrdVar.d;
                obj3 = dhrdVar.c;
                obj4 = (evqs) dhrdVar.b;
                dhzt dhztVar3 = (dhzt) dhrdVar.a;
                etqcVar2 = dhrdVar.j;
                fctl.b(objB);
                dhztVar2 = dhztVar3;
                ?? r15 = obj2;
                boolean z = 1 == i;
                String str = (String) objB;
                evqs evqsVar5 = etqcVar2.e;
                evqsVar5.getClass();
                return new dhvy(dhztVar2, (evqs) obj4, (evqs) obj3, r15, z, str, evqsVar5, this.a);
            }
            obj2 = dhrdVar.e;
            evqsVar = (evqs) dhrdVar.d;
            obj = dhrdVar.c;
            dhzt dhztVar4 = (dhzt) dhrdVar.b;
            dhwz dhwzVar6 = (dhwz) dhrdVar.a;
            etqc etqcVar4 = dhrdVar.j;
            fctl.b(objB);
            dhwzVar2 = dhwzVar6;
            dhztVar = dhztVar4;
            etqcVar = etqcVar4;
            dhwz dhwzVar52 = dhwzVar2;
            int i42 = !((Boolean) objB).booleanValue() ? 1 : 0;
            dhrdVar.j = etqcVar;
            dhrdVar.a = dhztVar;
            dhrdVar.b = obj;
            dhrdVar.c = evqsVar;
            dhrdVar.d = obj2;
            dhrdVar.e = null;
            dhrdVar.f = i42;
            dhrdVar.i = 5;
            objE = dhwzVar52.e(dhrdVar);
            if (objE != fcylVar) {
                i = i42;
                objB = objE;
                obj3 = evqsVar;
                obj4 = obj;
                etqcVar2 = etqcVar;
                dhztVar2 = dhztVar;
                ?? r152 = obj2;
                if (1 == i) {
                }
                String str2 = (String) objB;
                evqs evqsVar52 = etqcVar2.e;
                evqsVar52.getClass();
                return new dhvy(dhztVar2, (evqs) obj4, (evqs) obj3, r152, z, str2, evqsVar52, this.a);
            }
            return fcylVar;
        }
        fctl.b(objB);
        etqc etqcVar5 = (etqc) objB;
        if (etqcVar5 == null) {
            return null;
        }
        dhwz dhwzVarA = this.c.a(this.a);
        dhrdVar.j = etqcVar5;
        dhrdVar.a = dhwzVarA;
        dhrdVar.b = this;
        dhrdVar.i = 2;
        Object objB2 = dhwzVarA.b(dhrdVar);
        if (objB2 != fcylVar) {
            etqcVar = etqcVar5;
            objB = objB2;
            dhwzVar = dhwzVarA;
            dhrhVar = this;
            Long l2 = (Long) objB;
            dhrhVar.f = l2 == null ? l2.longValue() : 0L;
            evqs evqsVar22 = etqcVar.d;
            evqsVar22.getClass();
            dhztVarA = dhzs.a(evqsVar22);
            dhrdVar.j = etqcVar;
            dhrdVar.a = dhwzVar;
            dhrdVar.b = dhztVarA;
            dhrdVar.i = 3;
            objB = dhwzVar.a(dhrdVar);
            if (objB != fcylVar) {
            }
        }
        return fcylVar;
    }
}
