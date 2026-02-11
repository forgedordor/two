package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fhcz extends fhdn {
    private final String a;
    private final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fhcz(String str, boolean z) {
        str.getClass();
        this.a = str;
        this.b = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fhdn
    public final void a(fhds fhdsVar, Object obj) {
        String string;
        if (obj == null || (string = obj.toString()) == null) {
            return;
        }
        fhdsVar.a(this.a, string, this.b);
    }
}
