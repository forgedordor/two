package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dtyy extends dtzg {
    public ejwi a = ejud.a;
    private String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dtzg
    public final dtzh a() {
        String str = this.b;
        if (str != null) {
            return new dtyz(str, this.a);
        }
        throw new IllegalStateException("Missing required properties: url");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dtzg
    public final void b(String str) {
        if (str == null) {
            throw new NullPointerException("Null url");
        }
        this.b = str;
    }
}
