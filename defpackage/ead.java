package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ead implements eat {
    final /* synthetic */ ejy a;
    final /* synthetic */ eaw b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ead(ejy ejyVar, eaw eawVar) {
        this.a = ejyVar;
        this.b = eawVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final eja c() {
        return this.a.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eat
    public final float a(float f, float f2) {
        float fAbs = Math.abs(f2);
        eja ejaVarC = c();
        int i = 0;
        if (!ejaVarC.i().isEmpty()) {
            int size = ejaVarC.i().size();
            Iterator it = ejaVarC.i().iterator();
            while (it.hasNext()) {
                i += ((eji) it.next()).h;
            }
            i /= size;
        }
        return fddu.c(fAbs - i, 0.0f) * Math.signum(f2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ac  */
    @Override // defpackage.eat
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float b(float f) {
        List listI = c().i();
        int size = listI.size();
        float f2 = Float.NEGATIVE_INFINITY;
        float f3 = Float.POSITIVE_INFINITY;
        for (int i = 0; i < size; i++) {
            eji ejiVar = (eji) listI.get(i);
            eji ejiVar2 = true != (ejiVar instanceof eou) ? null : ejiVar;
            if (ejiVar2 == null || !ejiVar2.k) {
                float fA = eax.a(eae.b(c()), c().b(), c().a(), ejiVar.h, ejiVar.g, ejiVar.a, this.b, c().d());
                if (fA <= 0.0f && fA > f2) {
                    f2 = fA;
                }
                if (fA >= 0.0f && fA < f3) {
                    f3 = fA;
                }
            }
        }
        int iA = eae.a(this.a.f(), f);
        if (eab.a(iA, 0)) {
            if (Math.abs(f3) > Math.abs(f2)) {
                f3 = f2;
            }
        } else if (!eab.a(iA, 1)) {
            if (!eab.a(iA, 2)) {
                f3 = 0.0f;
            }
        }
        if (f3 == Float.POSITIVE_INFINITY || f3 == Float.NEGATIVE_INFINITY) {
            return 0.0f;
        }
        return f3;
    }
}
