package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qub implements qto {
    public final qtf a;
    public final boolean b;
    private final String c;
    private final int d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qub(String str, int i, qtf qtfVar, boolean z) {
        this.c = str;
        this.d = i;
        this.a = qtfVar;
        this.b = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qto
    public final qoy a(qof qofVar, qnm qnmVar, quh quhVar) {
        return new qpn(qofVar, quhVar, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ShapePath{name=" + this.c + ", index=" + this.d + "}";
    }
}
