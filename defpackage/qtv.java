package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qtv implements qto {
    public final String a;
    public final qtk b;
    public final qtk c;
    public final qsz d;
    public final boolean e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qtv(String str, qtk qtkVar, qtk qtkVar2, qsz qszVar, boolean z) {
        this.a = str;
        this.b = qtkVar;
        this.c = qtkVar2;
        this.d = qszVar;
        this.e = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qto
    public final qoy a(qof qofVar, qnm qnmVar, quh quhVar) {
        return new qpk(qofVar, quhVar, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        qtk qtkVar = this.c;
        return "RectangleShape{position=" + String.valueOf(this.b) + ", size=" + String.valueOf(qtkVar) + "}";
    }
}
