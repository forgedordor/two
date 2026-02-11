package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fhdb extends fhdn {
    private final String a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fhdb(String str) {
        str.getClass();
        this.a = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fhdn
    public final void a(fhds fhdsVar, Object obj) {
        String string;
        if (obj == null || (string = obj.toString()) == null) {
            return;
        }
        fhdsVar.b(this.a, string);
    }
}
