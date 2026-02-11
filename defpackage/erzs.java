package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class erzs extends Exception {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    protected erzs() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public erzs(String str) {
        super(str);
        dclh.l(str, "Detail message must not be empty");
    }
}
