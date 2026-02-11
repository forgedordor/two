package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fhdj extends fhdn {
    private final boolean a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fhdj(boolean z) {
        this.a = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fhdn
    public final void a(fhds fhdsVar, Object obj) {
        if (obj == null) {
            return;
        }
        fhdsVar.d(obj.toString(), null, this.a);
    }
}
