package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class fxv implements fdat {
    final /* synthetic */ fdat a;
    final /* synthetic */ fdat b;
    final /* synthetic */ fdat c;
    final /* synthetic */ long d;
    final /* synthetic */ long e;
    final /* synthetic */ long f;
    final /* synthetic */ long g;
    final /* synthetic */ fdat h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fxv(fdat fdatVar, fdat fdatVar2, fdat fdatVar3, long j, long j2, long j3, long j4, fdat fdatVar4) {
        this.a = fdatVar;
        this.b = fdatVar2;
        this.c = fdatVar3;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = j4;
        this.h = fdatVar4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0171  */
    @Override // defpackage.fdat
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        int i;
        fdae fdaeVar;
        fdat fdatVar;
        fdae fdaeVar2;
        int iA;
        hml hmlVar = (hml) obj;
        int iIntValue = ((Number) obj2).intValue();
        int i2 = iIntValue & 3;
        if (hmlVar.J(i2 != 2, iIntValue & 1)) {
            ico icoVar = ics.e;
            ics icsVarC = efy.c(icoVar, fyb.a);
            fdat fdatVar2 = this.a;
            fdat fdatVar3 = this.b;
            fdat fdatVar4 = this.c;
            long j = this.d;
            long j2 = this.e;
            long j3 = this.f;
            long j4 = this.g;
            fdat fdatVar5 = this.h;
            ixm ixmVarA = edl.a(ecr.c, ibw.j, hmlVar, 0);
            int iA2 = hmg.a(hmlVar);
            hxi hxiVarN = hmlVar.N();
            ics icsVarB = icj.b(hmlVar, icsVarC);
            fdae fdaeVar3 = jbb.a;
            hmlVar.M();
            hmlVar.x();
            if (hmlVar.H()) {
                hmlVar.j(fdaeVar3);
            } else {
                hmlVar.z();
            }
            fdat fdatVar6 = jbb.e;
            hsk.b(hmlVar, ixmVarA, fdatVar6);
            fdat fdatVar7 = jbb.d;
            hsk.b(hmlVar, hxiVarN, fdatVar7);
            fdat fdatVar8 = jbb.f;
            if (hmlVar.H()) {
                i = iA2;
                fdaeVar = fdaeVar3;
            } else {
                i = iA2;
                fdaeVar = fdaeVar3;
                if (!fdbq.f(hmlVar.f(), Integer.valueOf(i))) {
                }
                fdat fdatVar9 = jbb.c;
                hsk.b(hmlVar, icsVarB, fdatVar9);
                if (fdatVar2 != null) {
                    hmlVar.v(346092326);
                } else {
                    hmlVar.v(346092327);
                    hnj.a(gea.a.c(new ije(j)), hxe.d(-1128150638, new fxs(fdatVar2), hmlVar), hmlVar, 56);
                }
                hmlVar.o();
                if (fdatVar3 != null) {
                    hmlVar.v(346396498);
                    hmlVar.o();
                    fdatVar = fdatVar9;
                    fdaeVar2 = fdaeVar;
                } else {
                    hmlVar.v(346396499);
                    fdatVar = fdatVar9;
                    fdaeVar2 = fdaeVar;
                    hjt.a(j2, hct.a(9, hmlVar), hxe.d(71284337, new fxt(fdatVar2, fdatVar3), hmlVar), hmlVar, 384);
                    hmlVar.o();
                }
                if (fdatVar4 != null) {
                    hmlVar.v(347172986);
                } else {
                    hmlVar.v(347172987);
                    hjt.a(j3, hct.a(2, hmlVar), hxe.d(705583346, new fxu(fdatVar4), hmlVar), hmlVar, 384);
                }
                hmlVar.o();
                ics icsVarA = edp.a(icoVar, ibw.l);
                ixm ixmVarA2 = ecz.a(ibw.a, false);
                iA = hmg.a(hmlVar);
                hxi hxiVarN2 = hmlVar.N();
                ics icsVarB2 = icj.b(hmlVar, icsVarA);
                hmlVar.M();
                hmlVar.x();
                if (hmlVar.H()) {
                    hmlVar.z();
                } else {
                    hmlVar.j(fdaeVar2);
                }
                hsk.b(hmlVar, ixmVarA2, fdatVar6);
                hsk.b(hmlVar, hxiVarN2, fdatVar7);
                if (!hmlVar.H() || !fdbq.f(hmlVar.f(), Integer.valueOf(iA))) {
                    Integer numValueOf = Integer.valueOf(iA);
                    hmlVar.y(numValueOf);
                    hmlVar.h(numValueOf, fdatVar8);
                }
                hsk.b(hmlVar, icsVarB2, fdatVar);
                hjt.a(j4, hct.a(10, hmlVar), fdatVar5, hmlVar, 0);
                hmlVar.n();
                hmlVar.n();
            }
            Integer numValueOf2 = Integer.valueOf(i);
            hmlVar.y(numValueOf2);
            hmlVar.h(numValueOf2, fdatVar8);
            fdat fdatVar92 = jbb.c;
            hsk.b(hmlVar, icsVarB, fdatVar92);
            if (fdatVar2 != null) {
            }
            hmlVar.o();
            if (fdatVar3 != null) {
            }
            if (fdatVar4 != null) {
            }
            hmlVar.o();
            ics icsVarA2 = edp.a(icoVar, ibw.l);
            ixm ixmVarA22 = ecz.a(ibw.a, false);
            iA = hmg.a(hmlVar);
            hxi hxiVarN22 = hmlVar.N();
            ics icsVarB22 = icj.b(hmlVar, icsVarA2);
            hmlVar.M();
            hmlVar.x();
            if (hmlVar.H()) {
            }
            hsk.b(hmlVar, ixmVarA22, fdatVar6);
            hsk.b(hmlVar, hxiVarN22, fdatVar7);
            if (!hmlVar.H()) {
                Integer numValueOf3 = Integer.valueOf(iA);
                hmlVar.y(numValueOf3);
                hmlVar.h(numValueOf3, fdatVar8);
                hsk.b(hmlVar, icsVarB22, fdatVar);
                hjt.a(j4, hct.a(10, hmlVar), fdatVar5, hmlVar, 0);
                hmlVar.n();
                hmlVar.n();
            }
        } else {
            hmlVar.s();
        }
        return fctx.a;
    }
}
