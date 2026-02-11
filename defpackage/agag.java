package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class agag implements agaj {
    public final int a;
    public fcxy b;
    private final afzx c;
    private final String d = "DispatchedWithResultState";

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public agag(int i, afzx afzxVar) {
        this.a = i;
        this.c = afzxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afzu
    public final int a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afzu
    public final /* synthetic */ afzy b() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.agaj
    public final String c() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.agaj
    public final void d(afzu afzuVar) {
        afzuVar.getClass();
        if (afzuVar instanceof agat) {
            agat agatVar = (agat) afzuVar;
            if (agatVar.a == this.a) {
                this.b = agatVar.b;
                return;
            }
        }
        throw new agai(afzuVar, this.d, this.c, this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof agag)) {
            return false;
        }
        agag agagVar = (agag) obj;
        return this.a == agagVar.a && fdbq.f(this.c, agagVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a * 31) + this.c.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "DispatchedWithResultState(requestId=" + this.a + ", target=" + this.c + ")";
    }
}
