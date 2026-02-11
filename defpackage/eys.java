package defpackage;

import androidx.car.app.model.Alert;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class eys implements ixm {
    final /* synthetic */ faj a;
    final /* synthetic */ fdap b;
    final /* synthetic */ kew c;
    final /* synthetic */ kel d;
    final /* synthetic */ kio e;
    final /* synthetic */ int f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eys(faj fajVar, fdap fdapVar, kew kewVar, kel kelVar, kio kioVar, int i) {
        this.a = fajVar;
        this.b = fdapVar;
        this.c = kewVar;
        this.d = kelVar;
        this.e = kioVar;
        this.f = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ixm
    public final /* synthetic */ int a(ivu ivuVar, List list, int i) {
        return ixl.a(this, ivuVar, list, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ixm
    public final int b(ivu ivuVar, List list, int i) {
        faj fajVar = this.a;
        fajVar.a.c(ivuVar.q());
        return fajVar.a.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ixm
    public final /* synthetic */ int c(ivu ivuVar, List list, int i) {
        return ixl.c(this, ivuVar, list, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ixm
    public final /* synthetic */ int d(ivu ivuVar, List list, int i) {
        return ixl.d(this, ivuVar, list, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0236  */
    @Override // defpackage.ixm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ixn e(ixp ixpVar, List list, long j) {
        long j2;
        fda fdaVar;
        faj fajVar;
        int i;
        int i2;
        int i3;
        fbf fbfVar;
        jyi jyiVar;
        jyi jyiVar2;
        jyi jyiVar3;
        eys eysVar;
        faj fajVar2;
        int i4;
        boolean z;
        kji kjiVar;
        faj fajVar3 = this.a;
        hzg hzgVarA = hzf.a();
        fdap fdapVarK = hzgVarA != null ? hzgVarA.k() : null;
        hzg hzgVarB = hzf.b(hzgVarA);
        try {
            fda fdaVarD = fajVar3.d();
            jyi jyiVar4 = fdaVarD != null ? fdaVarD.a : null;
            faj fajVar4 = this.a;
            fbf fbfVar2 = fajVar4.a;
            kji kjiVarQ = ixpVar.q();
            if (jyiVar4 != null) {
                juo juoVar = fbfVar2.a;
                jyq jyqVar = fbfVar2.b;
                List list2 = fbfVar2.g;
                boolean z2 = fbfVar2.c;
                int i5 = fbfVar2.d;
                kio kioVar = fbfVar2.e;
                kbi kbiVar = fbfVar2.f;
                if (!jyiVar4.b.a.c()) {
                    jyh jyhVar = jyiVar4.a;
                    juo juoVar2 = jyhVar.a;
                    if (fdbq.f(juoVar2, juoVar) && jyhVar.b.x(jyqVar)) {
                        List list3 = jyhVar.c;
                        if (fdbq.f(list3, list2) && jyhVar.d == Integer.MAX_VALUE && (z = jyhVar.e) == z2) {
                            i = Integer.MAX_VALUE;
                            int i6 = jyhVar.f;
                            if (khx.a(i6, 1)) {
                                kio kioVar2 = jyhVar.g;
                                if (fdbq.f(kioVar2, kioVar) && (kjiVar = jyhVar.h) == kjiVarQ) {
                                    kbi kbiVar2 = jyhVar.i;
                                    if (fdbq.f(kbiVar2, kbiVar)) {
                                        int iD = kil.d(j);
                                        long j3 = jyhVar.j;
                                        if (iD != kil.d(j3)) {
                                            j2 = j;
                                            fdaVar = fdaVarD;
                                            fajVar = fajVar4;
                                            i2 = 1;
                                        } else if ((z2 || khx.a(1, 2)) && !(kil.b(j) == kil.b(j3) && kil.a(j) == kil.a(j3))) {
                                            j2 = j;
                                            fdaVar = fdaVarD;
                                            fajVar = fajVar4;
                                            i2 = 1;
                                        } else {
                                            fdaVar = fdaVarD;
                                            fajVar = fajVar4;
                                            jyiVar2 = jyiVar4.p(new jyh(juoVar2, jyqVar, list3, Alert.DURATION_SHOW_INDEFINITELY, z, i6, kioVar2, kjiVar, kbiVar2, j), kim.e(j, (fbg.a(r14.e) & 4294967295L) | (fbg.a(r14.d) << 32)));
                                            jyiVar = jyiVar4;
                                        }
                                        i3 = 2;
                                        fbfVar = fbfVar2;
                                    }
                                }
                            }
                            j2 = j;
                            fdaVar = fdaVarD;
                            fajVar = fajVar4;
                        }
                        i2 = 1;
                        i3 = 2;
                        fbfVar = fbfVar2;
                    } else {
                        j2 = j;
                        fdaVar = fdaVarD;
                        fajVar = fajVar4;
                        i = Integer.MAX_VALUE;
                        i2 = 1;
                        i3 = 2;
                        fbfVar = fbfVar2;
                    }
                    long j4 = jyiVar2.c;
                    fcto fctoVar = new fcto(Integer.valueOf((int) (j4 >> 32)), Integer.valueOf((int) (j4 & 4294967295L)), jyiVar2);
                    int iIntValue = ((Number) fctoVar.a).intValue();
                    int iIntValue2 = ((Number) fctoVar.b).intValue();
                    jyiVar3 = (jyi) fctoVar.c;
                    if (fdbq.f(jyiVar, jyiVar3)) {
                        fajVar2 = fajVar;
                        fajVar2.g.b(new fda(jyiVar3, fdaVar != null ? fdaVar.c : null));
                        i4 = 0;
                        fajVar2.l = false;
                        eysVar = this;
                        eysVar.b.invoke(jyiVar3);
                        ezh.e(fajVar2, eysVar.c, eysVar.d);
                    } else {
                        eysVar = this;
                        fajVar2 = fajVar;
                        i4 = 0;
                    }
                    fajVar2.e.b(new kir(eysVar.e.el(eysVar.f != 1 ? fbg.a(jyiVar3.b(i4)) : 0)));
                    return ixpVar.ej(iIntValue, iIntValue2, fcwa.g(new fcti(iuc.a, Integer.valueOf(Math.round(jyiVar3.d))), new fcti(iuc.b, Integer.valueOf(Math.round(jyiVar3.e)))), new fdap() { // from class: eyr
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            return fctx.a;
                        }
                    });
                }
                j2 = j;
                fdaVar = fdaVarD;
                fajVar = fajVar4;
                fbfVar = fbfVar2;
                i = Integer.MAX_VALUE;
                i2 = 1;
                i3 = 2;
            } else {
                j2 = j;
                fdaVar = fdaVarD;
                fajVar = fajVar4;
                i = Integer.MAX_VALUE;
                i2 = 1;
                i3 = 2;
                fbfVar = fbfVar2;
            }
            fbfVar.c(kjiVarQ);
            int iD2 = kil.d(j2);
            boolean z3 = fbfVar.c;
            if (!z3) {
                int i7 = fbfVar.d;
                if (khx.a(i2, i3)) {
                    int iB = kil.i(j2) ? kil.b(j2) : i;
                    if (!z3) {
                        int i8 = fbfVar.d;
                        int i9 = khx.a(i2, i3) ? i2 : i;
                        if (iD2 != iB) {
                            iB = fddu.i(fbfVar.a(), iD2, iB);
                        }
                        jvf jvfVarB = fbfVar.b();
                        long jB = kik.b(0, iB, 0, kil.a(j2));
                        int i10 = fbfVar.d;
                        jyiVar = jyiVar4;
                        jyiVar2 = new jyi(new jyh(fbfVar.a, fbfVar.b, fbfVar.g, Alert.DURATION_SHOW_INDEFINITELY, z3, 1, fbfVar.e, kjiVarQ, fbfVar.f, j2), new jvc(jvfVarB, jB, i9, 1), kim.e(j2, (fbg.a(r27.e) & 4294967295L) | (fbg.a(r27.d) << 32)));
                    }
                }
            }
            long j42 = jyiVar2.c;
            fcto fctoVar2 = new fcto(Integer.valueOf((int) (j42 >> 32)), Integer.valueOf((int) (j42 & 4294967295L)), jyiVar2);
            int iIntValue3 = ((Number) fctoVar2.a).intValue();
            int iIntValue22 = ((Number) fctoVar2.b).intValue();
            jyiVar3 = (jyi) fctoVar2.c;
            if (fdbq.f(jyiVar, jyiVar3)) {
            }
            fajVar2.e.b(new kir(eysVar.e.el(eysVar.f != 1 ? fbg.a(jyiVar3.b(i4)) : 0)));
            return ixpVar.ej(iIntValue3, iIntValue22, fcwa.g(new fcti(iuc.a, Integer.valueOf(Math.round(jyiVar3.d))), new fcti(iuc.b, Integer.valueOf(Math.round(jyiVar3.e)))), new fdap() { // from class: eyr
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    return fctx.a;
                }
            });
        } finally {
            hzf.e(hzgVarA, hzgVarB, fdapVarK);
        }
    }
}
