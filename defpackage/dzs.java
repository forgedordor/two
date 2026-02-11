package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class dzs extends fcyy implements fdat {
    float a;
    float b;
    float c;
    long d;
    int e;
    int f;
    final /* synthetic */ fdav g;
    private /* synthetic */ Object h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dzs(fdav fdavVar, fcxy fcxyVar) {
        super(fcxyVar);
        this.g = fdavVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dzs) c((ire) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0077, code lost:
    
        if (r6 != r1) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01e1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0077 -> B:12:0x0079). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ire ireVar;
        float fD;
        long jE;
        float f;
        float f2;
        int i;
        float f3;
        Object objR;
        int i2;
        fcyl fcylVar;
        float f4;
        int i3;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        int size;
        int i4;
        fcyl fcylVar2 = fcyl.a;
        int i5 = this.f;
        int i6 = 2;
        float f14 = 1.0f;
        float f15 = 0.0f;
        int i7 = 1;
        int i8 = 0;
        if (i5 == 0) {
            fctl.b(obj);
            ireVar = (ire) this.h;
            fD = ireVar.q().d();
            this.h = ireVar;
            this.a = 0.0f;
            this.b = 1.0f;
            this.d = 0L;
            this.e = 0;
            this.c = fD;
            this.f = 1;
            if (dzm.g(ireVar, null, this, 2) != fcylVar2) {
                jE = 0;
                f = 1.0f;
                f2 = 0.0f;
                i = 0;
            }
            return fcylVar2;
        }
        if (i5 != 1) {
            fD = this.c;
            i = this.e;
            jE = this.d;
            f = this.b;
            f2 = this.a;
            ireVar = (ire) this.h;
            fctl.b(obj);
            f3 = 1.0f;
            objR = obj;
            irs irsVar = (irs) objR;
            float f16 = f15;
            List list = irsVar.a;
            int size2 = list.size();
            int i9 = i8;
            while (true) {
                if (i9 >= size2) {
                    i2 = i8;
                    break;
                }
                if (((ise) list.get(i9)).c()) {
                    i2 = i7;
                    break;
                }
                i9++;
            }
            if (i2 == 0) {
                float fC = dzt.c(irsVar);
                int size3 = list.size();
                int i10 = 0;
                int i11 = 0;
                while (i11 < size3) {
                    fcyl fcylVar3 = fcylVar2;
                    ise iseVar = (ise) list.get(i11);
                    float f17 = fD;
                    i10 += (iseVar.h && iseVar.d) ? 1 : 0;
                    i11++;
                    fD = f17;
                    fcylVar2 = fcylVar3;
                }
                fcylVar = fcylVar2;
                f4 = fD;
                if (i10 < 2) {
                    i3 = i2;
                    f6 = fC;
                    f7 = f;
                    f8 = f2;
                    f9 = f16;
                    f5 = 180.0f;
                } else {
                    long jD = dzt.d(irsVar, true);
                    f5 = 180.0f;
                    long jD2 = dzt.d(irsVar, false);
                    int size4 = list.size();
                    i3 = i2;
                    float f18 = f16;
                    float f19 = f18;
                    int i12 = 0;
                    while (i12 < size4) {
                        int i13 = size4;
                        ise iseVar2 = (ise) list.get(i12);
                        int i14 = i12;
                        if (iseVar2.d && iseVar2.h) {
                            float f20 = f;
                            f12 = f2;
                            long j = iseVar2.c;
                            f11 = f20;
                            f10 = fC;
                            long jD3 = ihs.d(iseVar2.g, jD2);
                            long jD4 = ihs.d(j, jD);
                            float fA = dzt.a(jD4) - dzt.a(jD3);
                            float fA2 = ihs.a(ihs.e(jD4, jD3)) / 2.0f;
                            if (fA <= 180.0f) {
                                f13 = fA < -180.0f ? 360.0f : -360.0f;
                                f19 += fA * fA2;
                                f18 += fA2;
                            }
                            fA += f13;
                            f19 += fA * fA2;
                            f18 += fA2;
                        } else {
                            f10 = fC;
                            f11 = f;
                            f12 = f2;
                        }
                        i12 = i14 + 1;
                        size4 = i13;
                        f2 = f12;
                        fC = f10;
                        f = f11;
                    }
                    f6 = fC;
                    f7 = f;
                    f8 = f2;
                    f9 = f18 == f16 ? f16 : f19 / f18;
                }
                long jE2 = dzt.e(irsVar);
                if (i == 0) {
                    f = f7 * f6;
                    f2 = f8 + f9;
                    jE = ihs.e(jE, jE2);
                    float fB = dzt.b(irsVar, false);
                    float fAbs = Math.abs(f3 - f) * fB;
                    float fAbs2 = Math.abs(((3.1415927f * f2) * fB) / f5);
                    float fA3 = ihs.a(jE);
                    if (fAbs > f4 || fAbs2 > f4 || fA3 > f4) {
                        i = 1;
                    }
                } else {
                    f2 = f8;
                    f = f7;
                }
                if (i != 0) {
                    long jD5 = dzt.d(irsVar, false);
                    if (f9 == f16 && f6 == f3) {
                        if (!ihs.h(jE2, 0L)) {
                        }
                        size = list.size();
                        for (i4 = 0; i4 < size; i4++) {
                            ise iseVar3 = (ise) list.get(i4);
                            if (irt.h(iseVar3)) {
                                iseVar3.b();
                            }
                        }
                    }
                    this.g.a(new ihs(jD5), new ihs(jE2), new Float(f6), new Float(f9));
                    size = list.size();
                    while (i4 < size) {
                    }
                }
            } else {
                fcylVar = fcylVar2;
                f4 = fD;
                i3 = i2;
            }
            if (i3 == 0) {
                int size5 = list.size();
                for (int i15 = 0; i15 < size5; i15++) {
                    if (((ise) list.get(i15)).d) {
                        fD = f4;
                        f14 = f3;
                        f15 = f16;
                        fcylVar2 = fcylVar;
                        i6 = 2;
                        i7 = 1;
                        i8 = 0;
                    }
                }
            }
            return fctx.a;
        }
        fD = this.c;
        i = this.e;
        jE = this.d;
        f = this.b;
        f2 = this.a;
        ireVar = (ire) this.h;
        fctl.b(obj);
        this.h = ireVar;
        this.a = f2;
        this.b = f;
        this.d = jE;
        this.e = i;
        this.c = fD;
        this.f = i6;
        f3 = f14;
        objR = ireVar.r(iru.b, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dzs dzsVar = new dzs(this.g, fcxyVar);
        dzsVar.h = obj;
        return dzsVar;
    }
}
