package defpackage;

import java.util.Set;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dnjq extends dnjs {
    public final CharSequence a;
    public final Set b;
    private final fctc e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dnjq(CharSequence charSequence, Set set) {
        set.getClass();
        this.a = charSequence;
        this.b = set;
        this.e = fctd.a(new fdae() { // from class: dnjp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                dnjq dnjqVar = this.a;
                Set set2 = dnjqVar.b;
                if (set2.isEmpty()) {
                    return dnjqVar.a;
                }
                dnmm dnmmVar = dnmn.a;
                StringBuilder sb = dnmn.a.get();
                sb.append(((dnjw) fcva.M(set2)).f.a());
                sb.append(dnkf.c.a());
                sb.append(dnjqVar.a);
                sb.append(dnkf.d.a());
                return sb.toString();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnkf
    public final CharSequence a() {
        return (CharSequence) this.e.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dnjq)) {
            return false;
        }
        dnjq dnjqVar = (dnjq) obj;
        return fdbq.f(this.a, dnjqVar.a) && fdbq.f(this.b, dnjqVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "PersonComposed(plainLiteral=" + ((Object) this.a) + ", supportedGenders=" + this.b + ")";
    }
}
