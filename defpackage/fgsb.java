package defpackage;

import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes6.dex */
public class fgsb extends fgrw {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgsb(String str) {
        this.a = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static boolean p(StringBuilder sb) {
        return sb.length() != 0 && sb.charAt(sb.length() + (-1)) == ' ';
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgry
    public String a() {
        return "#text";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: c()Lfgry; */
    /* JADX DEBUG: Method merged with bridge method: clone()Ljava/lang/Object; */
    @Override // defpackage.fgry
    /* renamed from: d, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public fgsb d() {
        return (fgsb) super.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    @Override // defpackage.fgry
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void e(Appendable appendable, int i, fgrl fgrlVar) throws IOException {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4 = fgrlVar.c;
        fgry fgryVar = this.k;
        fgrs fgrsVar = fgryVar instanceof fgrs ? (fgrs) fgryVar : null;
        boolean zI = fgrs.I(fgryVar);
        boolean z5 = !zI;
        if (fgrsVar != null) {
            fgsl fgslVar = fgrsVar.e;
            z = fgslVar.d || fgslVar.e;
        }
        if (zI) {
            z2 = false;
            z3 = false;
        } else {
            boolean z6 = (z && this.l == 0) || (this.k instanceof fgrm);
            boolean z7 = z && P() == null;
            fgry fgryVarP = P();
            fgry fgryVarQ = Q();
            boolean zH = h();
            if ((((fgryVarP instanceof fgrs) && ((fgrs) fgryVarP).J(fgrlVar)) || (((fgryVarP instanceof fgsb) && ((fgsb) fgryVarP).h()) || ((fgryVarQ instanceof fgrs) && (((fgrs) fgryVarQ).H() || fgryVarQ.Z())))) && zH) {
                return;
            }
            int i2 = this.l;
            if (i2 != 0 ? !(i2 <= 0 || fgryVarQ == null || !fgryVarQ.n().equals("br")) : !(fgrsVar == null || !fgrsVar.e.e || zH)) {
                Y(appendable, i, fgrlVar);
            }
            z2 = z6;
            z3 = z7;
        }
        fgru.a(appendable, m(), fgrlVar, false, z5, z2, z3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Possible override for method fgrw.h()V */
    public final boolean h() {
        return fgre.h(m());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgrw, defpackage.fgry
    public final /* bridge */ /* synthetic */ int hP() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgry
    public final String toString() {
        return hQ();
    }

    @Override // defpackage.fgrw, defpackage.fgry
    public final /* bridge */ /* synthetic */ void g() {
    }

    @Override // defpackage.fgry
    public void f(Appendable appendable, int i, fgrl fgrlVar) {
    }
}
