package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dzdi extends dzdo {
    public final dzdu a;
    public final dzdh b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dzdi(dzdu dzduVar, dzdh dzdhVar) {
        this.a = dzduVar;
        this.b = dzdhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzdo
    public final dzdh a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzdo
    public final dzdu b() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dzdo) {
            dzdo dzdoVar = (dzdo) obj;
            if (this.a.equals(dzdoVar.b()) && this.b.equals(dzdoVar.a())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        dzdh dzdhVar = this.b;
        return "Configuration{tooltipModel=" + this.a.toString() + ", anchorViewProvider=" + dzdhVar.toString() + "}";
    }
}
