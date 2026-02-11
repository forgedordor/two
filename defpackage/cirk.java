package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cirk extends cirx {
    public final ekgb a;
    public final ekgb b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cirk(ekgb ekgbVar, ekgb ekgbVar2) {
        if (ekgbVar == null) {
            throw new NullPointerException("Null usersWhoLeft");
        }
        this.a = ekgbVar;
        if (ekgbVar2 == null) {
            throw new NullPointerException("Null usersWhoJoined");
        }
        this.b = ekgbVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cirx
    public final ekgb a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cirx
    public final ekgb b() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cirx) {
            cirx cirxVar = (cirx) obj;
            if (ekjz.h(this.a, cirxVar.b()) && ekjz.h(this.b, cirxVar.a())) {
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
        ekgb ekgbVar = this.b;
        return "UsersToUpdate{usersWhoLeft=" + this.a.toString() + ", usersWhoJoined=" + ekgbVar.toString() + "}";
    }
}
