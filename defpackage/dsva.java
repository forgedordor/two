package defpackage;

import j$.util.Objects;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dsva {
    public final evrp a;
    public final Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dsva(evrp evrpVar, Object obj) {
        boolean z = false;
        if (evrpVar.a() >= 200000000 && evrpVar.a() < 300000000) {
            z = true;
        }
        ejwl.a(z);
        this.a = evrpVar;
        this.b = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof dsva) {
            dsva dsvaVar = (dsva) obj;
            if (this.a.equals(dsvaVar.a) && this.b.equals(dsvaVar.b)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
