package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class dao extends day {
    public dhk a;
    public dhc b;
    public dhc c;
    public dhc d;
    public dap e;
    public dar f;
    public fdae g;
    public iby h;
    public czf i;
    private long j = -9223372034707292160L;
    private final fdap k;
    private final fdap l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dao(dhk dhkVar, dhc dhcVar, dhc dhcVar2, dhc dhcVar3, dap dapVar, dar darVar, fdae fdaeVar, czf czfVar) {
        this.a = dhkVar;
        this.b = dhcVar;
        this.c = dhcVar2;
        this.d = dhcVar3;
        this.e = dapVar;
        this.f = darVar;
        this.g = fdaeVar;
        this.i = czfVar;
        kim.k(0, 0, 0, 15);
        this.k = new dam(this);
        this.l = new dan(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final iby a() {
        cyo cyoVar;
        iby ibyVar;
        iby ibyVar2;
        if (this.a.d().d(cze.a, cze.b)) {
            cyo cyoVar2 = this.e.b().c;
            if (cyoVar2 != null && (ibyVar2 = cyoVar2.a) != null) {
                return ibyVar2;
            }
            cyoVar = this.f.b().c;
            if (cyoVar == null) {
                return null;
            }
        } else {
            cyo cyoVar3 = this.f.b().c;
            if (cyoVar3 != null && (ibyVar = cyoVar3.a) != null) {
                return ibyVar;
            }
            cyoVar = this.e.b().c;
            if (cyoVar == null) {
                return null;
            }
        }
        return cyoVar.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d9  */
    @Override // defpackage.jcd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ixn b(ixp ixpVar, ixk ixkVar, long j) {
        ikz ikzVar;
        char c;
        long j2;
        if (this.a.e() == this.a.f()) {
            this.h = null;
        } else if (this.h == null) {
            iby ibyVarA = a();
            if (ibyVarA == null) {
                ibyVarA = ibw.a;
            }
            this.h = ibyVarA;
        }
        if (ixpVar.ev()) {
            iyl iylVarE = ixkVar.e(j);
            long j3 = (iylVarE.a << 32) | (iylVarE.b & 4294967295L);
            this.j = j3;
            return ixpVar.ej((int) (j3 >> 32), (int) (4294967295L & j3), fcvp.a, new daf(iylVarE));
        }
        if (!((Boolean) this.g.invoke()).booleanValue()) {
            iyl iylVarE2 = ixkVar.e(j);
            return ixpVar.ej(iylVarE2.a, iylVarE2.b, fcvp.a, new dah(iylVarE2));
        }
        czf czfVar = this.i;
        dhc dhcVar = czfVar.a;
        dhc dhcVar2 = czfVar.b;
        dhk dhkVar = czfVar.c;
        dap dapVar = czfVar.d;
        dar darVar = czfVar.e;
        dhc dhcVar3 = czfVar.f;
        dgi dgiVar = dae.a;
        hsf hsfVarB = dhcVar != null ? dhcVar.b(new czi(dapVar, darVar), new czj(dapVar, darVar)) : null;
        hsf hsfVarB2 = dhcVar2 != null ? dhcVar2.b(new czl(dapVar, darVar), new czm(dapVar, darVar)) : null;
        if (dhkVar.e() == cze.a) {
            daz dazVar = dapVar.b().d;
            if (dazVar != null) {
                ikzVar = new ikz(dazVar.b);
            } else {
                daz dazVar2 = darVar.b().d;
                ikzVar = dazVar2 != null ? new ikz(dazVar2.b) : null;
            }
        } else {
            daz dazVar3 = darVar.b().d;
            if (dazVar3 != null) {
                ikzVar = new ikz(dazVar3.b);
            } else {
                daz dazVar4 = dapVar.b().d;
                if (dazVar4 != null) {
                    ikzVar = new ikz(dazVar4.b);
                }
            }
        }
        czk czkVar = new czk(hsfVarB, hsfVarB2, dhcVar3 != null ? dhcVar3.b(czn.a, new czo(ikzVar, dapVar, darVar)) : null);
        iyl iylVarE3 = ixkVar.e(j);
        long j4 = this.j;
        long j5 = (iylVarE3.a << 32) | (iylVarE3.b & 4294967295L);
        if (true != cyi.a(j4)) {
            j4 = j5;
        }
        dhc dhcVar4 = this.b;
        hsf hsfVarB3 = dhcVar4 != null ? dhcVar4.b(this.k, new dai(this, j4)) : null;
        if (hsfVarB3 != null) {
            j5 = ((kjg) hsfVarB3.a()).a;
        }
        long jE = kim.e(j, j5);
        dhc dhcVar5 = this.c;
        long j6 = dhcVar5 != null ? ((kjb) dhcVar5.b(daj.a, new dak(this, j4)).a()).a : 0L;
        dhc dhcVar6 = this.d;
        if (dhcVar6 != null) {
            c = ' ';
            j2 = ((kjb) dhcVar6.b(this.l, new dal(this, j4)).a()).a;
        } else {
            c = ' ';
            j2 = 0;
        }
        iby ibyVar = this.h;
        return ixpVar.ej((int) (jE >> c), (int) (jE & 4294967295L), fcvp.a, new dag(iylVarE3, kjb.d(ibyVar != null ? ibyVar.a(j4, jE, kji.a) : 0L, j2), j6, czkVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.icr
    public final void dU() {
        this.j = -9223372034707292160L;
    }
}
