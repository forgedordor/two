package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class eycx extends Exception {
    public final eycw a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eycx(eycw eycwVar, String str) {
        this(eycwVar, str, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean a() {
        return this.a.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public eycx(eycw eycwVar, String str, Throwable th) {
        super(str, th);
        this.a = eycwVar;
    }

    public eycx(eycw eycwVar, Throwable th) {
        this(eycwVar, null, th);
    }
}
