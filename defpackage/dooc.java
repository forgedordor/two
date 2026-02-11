package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public class dooc extends Exception {
    public final String a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dooc(String str) {
        super(str);
        this.a = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.a;
    }
}
