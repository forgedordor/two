package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class aa extends ab {
    private static final long serialVersionUID = 7766999779862263523L;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aa(ac acVar, ac acVar2) {
        super(acVar, acVar2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ac
    public final boolean a(ae aeVar) {
        return this.a.a(aeVar) && this.b.a(aeVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        ac acVar = this.b;
        return this.a.toString() + " and " + acVar.toString();
    }
}
