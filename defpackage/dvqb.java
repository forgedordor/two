package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dvqb extends dvqo {
    public ejwi a = ejud.a;
    public int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dvqo
    public final dvqp a() {
        int i = this.b;
        if (i != 0) {
            return new dvqc(i, this.a);
        }
        throw new IllegalStateException("Missing required properties: status");
    }
}
