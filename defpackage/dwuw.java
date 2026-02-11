package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dwuw extends dwvy {
    private ekgb a;
    private ejwi b = ejud.a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwvy
    public final dwvz a() {
        if (this.a != null) {
            return new dwux(this.a, this.b);
        }
        throw new IllegalStateException("Missing required properties: components");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwvy
    public final void b(ekgb ekgbVar) {
        if (ekgbVar == null) {
            throw new NullPointerException("Null components");
        }
        this.a = ekgbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwvy
    public final void c(int i) {
        this.b = ejwi.j(Integer.valueOf(i));
    }
}
