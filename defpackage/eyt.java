package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class eyt implements fdat {
    final /* synthetic */ fmx a;
    final /* synthetic */ faj b;
    final /* synthetic */ boolean c;
    final /* synthetic */ fdap d;
    final /* synthetic */ kew e;
    final /* synthetic */ kel f;
    final /* synthetic */ kio g;
    final /* synthetic */ int h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eyt(fmx fmxVar, faj fajVar, boolean z, fdap fdapVar, kew kewVar, kel kelVar, kio kioVar, int i) {
        this.a = fmxVar;
        this.b = fajVar;
        this.c = z;
        this.d = fdapVar;
        this.e = kewVar;
        this.f = kelVar;
        this.g = kioVar;
        this.h = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c4  */
    @Override // defpackage.fdat
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        int iIntValue = ((Number) obj2).intValue();
        boolean z = true;
        if (hmlVar.J((iIntValue & 3) != 2, iIntValue & 1)) {
            faj fajVar = this.b;
            eys eysVar = new eys(fajVar, this.d, this.e, this.f, this.g, this.h);
            ico icoVar = ics.e;
            long jB = hmg.b(hmlVar);
            long j = jB ^ (jB >>> 32);
            hxi hxiVarN = hmlVar.N();
            ics icsVarB = icj.b(hmlVar, icoVar);
            fdae fdaeVar = jbb.a;
            hmlVar.M();
            hmlVar.x();
            if (hmlVar.H()) {
                hmlVar.j(fdaeVar);
            } else {
                hmlVar.z();
            }
            int i = (int) j;
            hsk.b(hmlVar, eysVar, jbb.e);
            hsk.b(hmlVar, hxiVarN, jbb.d);
            fdat fdatVar = jbb.f;
            if (hmlVar.H() || !fdbq.f(hmlVar.f(), Integer.valueOf(i))) {
                Integer numValueOf = Integer.valueOf(i);
                hmlVar.y(numValueOf);
                hmlVar.h(numValueOf, fdatVar);
            }
            hsk.b(hmlVar, icsVarB, jbb.c);
            hmlVar.n();
            fmx fmxVar = this.a;
            if (fajVar.c() == ezm.a || fajVar.e() == null) {
                z = false;
                ezh.b(fmxVar, z, hmlVar, 0);
                if (fajVar.c() == ezm.c || !this.c) {
                    hmlVar.v(-714596262);
                    hmlVar.o();
                } else {
                    hmlVar.v(-714673142);
                    ezh.c(fmxVar, hmlVar, 0);
                    hmlVar.o();
                }
            } else {
                ivy ivyVarE = fajVar.e();
                ivyVarE.getClass();
                if (!ivyVarE.u() || !this.c) {
                }
                ezh.b(fmxVar, z, hmlVar, 0);
                if (fajVar.c() == ezm.c) {
                    hmlVar.v(-714596262);
                    hmlVar.o();
                }
            }
        } else {
            hmlVar.s();
        }
        return fctx.a;
    }
}
