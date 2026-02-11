package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fevu extends feou {
    private static final long serialVersionUID = -1765522613173314831L;
    private int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fevu() {
        super("REPEAT");
        fera feraVar = fera.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fenc
    public final String a() {
        return String.valueOf(this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.feou
    public final void c(String str) {
        this.c = Integer.parseInt(str);
    }
}
