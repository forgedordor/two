package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class djhw implements fdau {
    final /* synthetic */ djdm a;
    final /* synthetic */ djga b;
    final /* synthetic */ dia c;
    final /* synthetic */ dia d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public djhw(djdm djdmVar, djga djgaVar, dia diaVar, dia diaVar2) {
        this.a = djdmVar;
        this.b = djgaVar;
        this.c = diaVar;
        this.d = diaVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x010b, code lost:
    
        if (r3 == 2) goto L42;
     */
    /* JADX WARN: Type inference failed for: r5v3, types: [dew, java.lang.Object] */
    @Override // defpackage.fdau
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        Object objE;
        long j;
        long j2;
        cyg cygVar = (cyg) obj;
        hml hmlVar = (hml) obj2;
        ((Number) obj3).intValue();
        cygVar.getClass();
        hmlVar.v(541192321);
        kio kioVar = (kio) hmlVar.e(jmh.e);
        hmlVar.v(1849434622);
        Object objF = hmlVar.f();
        Object obj4 = hmk.a;
        if (objF == obj4) {
            objF = Integer.valueOf(kioVar.ep(48.0f));
            hmlVar.y(objF);
        }
        int iIntValue = ((Number) objF).intValue();
        hmlVar.o();
        hmlVar.o();
        dhk dhkVarA = cygVar.a();
        djht djhtVar = new djht(cygVar, this.c, this.d);
        dib dibVar = diu.h;
        if (dhkVarA.t()) {
            hmlVar.v(1666852333);
            hmlVar.o();
            objE = dhkVarA.e();
        } else {
            hmlVar.v(1666598288);
            boolean zD = hmlVar.D(dhkVarA);
            objE = hmlVar.f();
            if (zD || objE == obj4) {
                hzg hzgVarA = hzf.a();
                fdap fdapVarK = hzgVarA != null ? hzgVarA.k() : null;
                hzg hzgVarB = hzf.b(hzgVarA);
                try {
                    Object objE2 = dhkVarA.e();
                    hzf.e(hzgVarA, hzgVarB, fdapVarK);
                    hmlVar.y(objE2);
                    objE = objE2;
                } catch (Throwable th) {
                    hzf.e(hzgVarA, hzgVarB, fdapVarK);
                    throw th;
                }
            }
            hmlVar.o();
        }
        hmlVar.v(616530990);
        int iOrdinal = ((cze) objE).ordinal();
        long j3 = 0;
        if (iOrdinal == 0) {
            j = 4294967295L;
            j2 = 0;
        } else {
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    j2 = 0;
                    j = 4294967295L;
                }
                throw new fctg();
            }
            j = 4294967295L;
            long j4 = iIntValue;
            j2 = (j4 << 32) | (j4 & 4294967295L);
        }
        hmlVar.o();
        kjg kjgVar = new kjg(j2);
        boolean zD2 = hmlVar.D(dhkVarA);
        Object objF2 = hmlVar.f();
        if (zD2 || objF2 == hmk.a) {
            djhu djhuVar = new djhu(dhkVarA);
            hxn hxnVar = hrp.a;
            objF2 = new hnt(djhuVar, null);
            hmlVar.y(objF2);
        }
        cze czeVar = (cze) ((hsf) objF2).a();
        hmlVar.v(616530990);
        int iOrdinal2 = czeVar.ordinal();
        if (iOrdinal2 != 0) {
            if (iOrdinal2 == 1) {
                long j5 = iIntValue;
                j3 = (j5 & j) | (j5 << 32);
            }
        }
        hmlVar.o();
        kjg kjgVar2 = new kjg(j3);
        boolean zD3 = hmlVar.D(dhkVarA);
        Object objF3 = hmlVar.f();
        if (zD3 || objF3 == hmk.a) {
            djhv djhvVar = new djhv(dhkVarA);
            hxn hxnVar2 = hrp.a;
            objF3 = new hnt(djhvVar, null);
            hmlVar.y(objF3);
        }
        long j6 = ((kjg) dhy.f(dhkVarA, kjgVar, kjgVar2, djhtVar.a(((hsf) objF3).a(), hmlVar, 0), dibVar, hmlVar, 0).a()).a >> 32;
        djco.j(djdi.c, this.a, this.b, true, null, false, 0, 0.0f, ijn.c(ics.e, 0.0f, 0.0f, 0.0f, (hmlVar.e(jmh.j) != kji.b ? -1 : 1) * ((iIntValue - ((int) j6)) / 2), 0.0f, 0.0f, 0L, null, false, 0, 524279), hmlVar, 3078, 240);
        return fctx.a;
    }
}
