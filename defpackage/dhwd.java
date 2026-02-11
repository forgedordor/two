package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhwd extends dhvz {
    public final List a;
    public final List b;
    public final evqs c;
    public final List d;
    private final fdap e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhwd() {
        fcvo fcvoVar = fcvo.a;
        evqs evqsVar = evqs.b;
        evqsVar.getClass();
        this.e = null;
        this.a = fcvoVar;
        this.b = fcvoVar;
        this.c = evqsVar;
        this.d = fcvoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhvz
    public final evqs a() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dhwd)) {
            return false;
        }
        dhwd dhwdVar = (dhwd) obj;
        fdap fdapVar = dhwdVar.e;
        return fdbq.f(null, null) && fdbq.f(this.a, dhwdVar.a) && fdbq.f(this.b, dhwdVar.b) && fdbq.f(this.c, dhwdVar.c) && fdbq.f(this.d, dhwdVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((this.c.hashCode() + 992) * 31) + 1;
    }
}
