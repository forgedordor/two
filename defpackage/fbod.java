package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fbod {
    private final String a;
    private final Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fbod(String str) {
        this(str, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object a() {
        return b(fbog.k());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object b(fbog fbogVar) {
        fbsf fbsfVar = fbogVar.f;
        Object objC = fbsfVar == null ? null : fbsfVar.c(this, hashCode(), 0);
        return objC == null ? this.b : objC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public fbod(String str, Object obj) {
        fbog fbogVar = fbog.d;
        this.a = str;
        this.b = obj;
    }
}
