package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class krp extends krf {
    public String aA;
    public int aB;
    private kru aC;
    public int ao;
    public int ap;
    public int aq;
    public int ar;
    public int as;
    public int at;
    public int au;
    public float av;
    public float aw;
    public String ax;
    public String ay;
    public String az;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public krp(krj krjVar, int i) {
        super(krjVar, i);
        this.ao = 0;
        this.ap = 0;
        this.aq = 0;
        this.ar = 0;
        if (i == 10) {
            this.at = 1;
        } else if (i == 11) {
            this.au = 1;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0012  */
    @Override // defpackage.krf, defpackage.kqx, defpackage.krg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e() {
        x();
        kru kruVar = this.aC;
        int i = this.as;
        if (i == 0) {
            if (kruVar.i != i) {
                kruVar.i = i;
            }
        } else if (i == 1) {
            i = 1;
            if (kruVar.i != i) {
            }
        }
        int i2 = this.at;
        if (i2 != 0) {
            kruVar.d(i2);
        }
        int i3 = this.au;
        if (i3 != 0) {
            this.aC.c(i3);
        }
        float f = this.av;
        if (f != 0.0f) {
            kru kruVar2 = this.aC;
            if (f >= 0.0f && kruVar2.c != f) {
                kruVar2.c = f;
            }
        }
        float f2 = this.aw;
        if (f2 != 0.0f) {
            kru kruVar3 = this.aC;
            if (f2 >= 0.0f && kruVar3.d != f2) {
                kruVar3.d = f2;
            }
        }
        String str = this.ax;
        if (str != null && !str.isEmpty()) {
            kru kruVar4 = this.aC;
            String str2 = this.ax;
            String str3 = kruVar4.e;
            if (str3 == null || !str3.equals(str2)) {
                kruVar4.e = str2;
            }
        }
        String str4 = this.ay;
        if (str4 != null && !str4.isEmpty()) {
            kru kruVar5 = this.aC;
            String str5 = this.ay;
            String str6 = kruVar5.f;
            if (str6 == null || !str6.equals(str5)) {
                kruVar5.f = str5;
            }
        }
        String str7 = this.az;
        if (str7 != null && !str7.isEmpty()) {
            kru kruVar6 = this.aC;
            String str8 = this.az;
            String str9 = kruVar6.g;
            if (str9 == null || !str9.equals(str8.toString())) {
                kruVar6.b = false;
                kruVar6.g = str8.toString();
            }
        }
        String str10 = this.aA;
        if (str10 != null && !str10.isEmpty()) {
            kru kruVar7 = this.aC;
            String str11 = this.aA;
            String str12 = kruVar7.h;
            if (str12 == null || !str12.equals(str11)) {
                kruVar7.b = false;
                kruVar7.h = str11;
            }
        }
        kru kruVar8 = this.aC;
        kruVar8.k = this.aB;
        kruVar8.aj(this.ao);
        kru kruVar9 = this.aC;
        kruVar9.aQ = this.ap;
        kruVar9.aN = this.aq;
        kruVar9.aO = this.ar;
        y();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.krf
    public final kse x() {
        if (this.aC == null) {
            this.aC = new kru();
        }
        return this.aC;
    }
}
