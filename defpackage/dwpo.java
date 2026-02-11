package defpackage;

import android.graphics.Bitmap;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
public abstract class dwpo {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dwpn r() {
        dwmz dwmzVar = new dwmz();
        dwmzVar.k(false);
        dwmzVar.d(ekgb.r(Integer.valueOf(BasePaymentResult.ERROR_REQUEST_FAILED)));
        dwmzVar.n(-1L);
        dwmzVar.l(0L);
        dwmzVar.b(new HashMap());
        dwmzVar.o(0L);
        dwmzVar.e(evqs.b);
        dwmzVar.g(0L);
        dwmzVar.m(0L);
        return dwmzVar;
    }

    public abstract long a();

    public abstract long b();

    public abstract long c();

    public abstract long d();

    public abstract long e();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof dwpo) {
            final dwpo dwpoVar = (dwpo) obj;
            if (h().equals(dwpoVar.h()) && l().equals(dwpoVar.l()) && j().equals(dwpoVar.j()) && i().g() == dwpoVar.i().g()) {
                if (i().g() && dwpoVar.i().g()) {
                    if (((Bitmap) i().c()).sameAs((Bitmap) dwpoVar.i().c())) {
                    }
                } else if (q() == dwpoVar.q() && b() == dwpoVar.b() && p() == dwpoVar.p() && o().keySet().equals(dwpoVar.o().keySet()) && k().equals(dwpoVar.k())) {
                    ekeh ekehVarD = ekeh.d(o().keySet());
                    if (ekis.p(ekehVarD.h(), new ejwm() { // from class: dwpm
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejwm
                        public final boolean a(Object obj2) {
                            String str = (String) obj2;
                            return Arrays.equals((byte[]) this.a.o().get(str), (byte[]) dwpoVar.o().get(str));
                        }
                    }) && ekjz.h(m(), dwpoVar.m()) && e() == dwpoVar.e() && f() == dwpoVar.f() && n().equals(dwpoVar.n()) && a() == dwpoVar.a()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public abstract long f();

    public abstract dwpn g();

    public abstract dwpx h();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = ((((h().hashCode() + 527) * 31) + l().hashCode()) * 31) + j().hashCode();
        int i = true != i().g() ? 1237 : 1231;
        int i2 = true != q() ? 1237 : 1231;
        int iA = (((((((((((iHashCode * 31) + i) * 31) + i2) * 31) + dwpl.a(b())) * 31) + (true == p() ? 1231 : 1237)) * 31) + o().keySet().hashCode()) * 31) + k().hashCode();
        Iterator it = o().values().iterator();
        while (true) {
            int i3 = iA * 31;
            if (!it.hasNext()) {
                return ((((((((((i3 + m().hashCode()) * 31) + dwpl.a(e())) * 31) + dwpl.a(f())) * 31) + n().hashCode()) * 31) + dwpl.a(a())) * 31) + dwpl.a(d());
            }
            iA = i3 + Arrays.hashCode((byte[]) it.next());
        }
    }

    public abstract ejwi i();

    public abstract ejwi j();

    public abstract ejwi k();

    public abstract ejwi l();

    public abstract ekgb m();

    public abstract evqs n();

    public abstract Map o();

    public abstract boolean p();

    public abstract boolean q();
}
