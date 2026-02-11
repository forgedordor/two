package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public class dqwr {
    private final dqpo a;
    private final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected dqwr(dqpo dqpoVar, boolean z) {
        this.a = dqpoVar;
        this.b = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String a() {
        return this.a.toString().concat(true != this.b ? " DESC" : " ASC");
    }
}
