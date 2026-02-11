package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public class cav {
    public final bxk c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cav(bxk bxkVar) {
        lcg.i(bxkVar);
        this.c = bxkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static caq b(bxk bxkVar, int i, Throwable th) {
        lcg.b(i != 0, "An error type is required.");
        return new caq(bxkVar, i, th);
    }
}
