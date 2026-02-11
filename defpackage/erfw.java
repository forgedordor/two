package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class erfw implements erga {
    public final erwn a;
    public final ermh b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private erfw(ermh ermhVar, erwn erwnVar) {
        this.b = ermhVar;
        this.a = erwnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static erfw a(ermh ermhVar) {
        return new erfw(ermhVar, ergh.a(ermhVar.b));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static erfw b(ermh ermhVar) {
        return new erfw(ermhVar, ergh.b(ermhVar.b));
    }
}
