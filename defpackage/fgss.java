package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fgss extends fgst {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgss() {
        this.h = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgst, defpackage.fgsu
    public final /* bridge */ /* synthetic */ void a() {
        a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void b(fgrh fgrhVar) {
        this.a = "input";
        this.g = fgrhVar;
        this.b = fgsj.a(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgst
    /* renamed from: c */
    public final void a() {
        super.a();
        this.g = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        if (p()) {
            fgrh fgrhVar = this.g;
            if (fgrhVar.a > 0) {
                return "<" + e() + " " + fgrhVar.f() + ">";
            }
        }
        return "<" + e() + ">";
    }
}
