package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public abstract class dalh {
    private final Class a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dalh(Class cls) {
        this.a = cls;
    }

    public abstract lxo a(dalg dalgVar);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final lxd b(fcsu fcsuVar) {
        return a(new dalg(fcsuVar)).a(this.a);
    }
}
