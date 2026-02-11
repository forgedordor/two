package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dtpe extends dtpf {
    private final evqs a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dtpe(evqs evqsVar) {
        this.a = evqsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dtpf, defpackage.dtpg
    public final evqs a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof dtpg) {
            dtpg dtpgVar = (dtpg) obj;
            dtpgVar.b();
            if (this.a.equals(dtpgVar.a())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.dtpg
    public final void b() {
    }
}
