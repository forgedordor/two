package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fgir extends fgmf {
    private final fgkv a = new fgkv();
    private final fglz b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgir(fglz fglzVar) {
        this.b = fglzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean i(CharSequence charSequence, int i, char c) {
        return fgmp.c(charSequence, fgmp.b(c, charSequence, i, charSequence.length()), charSequence.length()) >= charSequence.length();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgmi
    public final fgkk b() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgmi
    public final fgmh c(fgml fgmlVar) {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgmf, defpackage.fgmi
    public final void e(fglr fglrVar) {
        fglrVar.a(this.b, this.a);
    }
}
