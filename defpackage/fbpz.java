package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fbpz extends fbqg {
    private final fbqc a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fbpz(fbqc fbqcVar) {
        fbqcVar.getClass();
        this.a = fbqcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbqg
    public final fbqc a(fbqd fbqdVar) {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof fbpz) {
            return this.a.equals(((fbpz) obj).a);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "FixedResultPicker(" + this.a.toString() + ")";
    }
}
