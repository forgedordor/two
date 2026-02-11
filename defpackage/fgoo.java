package defpackage;

import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes6.dex */
public abstract class fgoo extends fgms {
    public final fgmu g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected fgoo(fgmu fgmuVar) {
        if (fgmuVar == null) {
            throw new IllegalArgumentException("The type must not be null");
        }
        this.g = fgmuVar;
    }

    @Override // defpackage.fgms
    public abstract int a(long j);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgms
    public int b(Locale locale) {
        int iC = c();
        if (iC >= 0) {
            if (iC < 10) {
                return 1;
            }
            if (iC < 100) {
                return 2;
            }
            if (iC < 1000) {
                return 3;
            }
        }
        return Integer.toString(iC).length();
    }

    @Override // defpackage.fgms
    public abstract int c();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgms
    public long e(long j, int i) {
        return q().a(j, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgms
    public long f(long j) {
        return j - g(j);
    }

    @Override // defpackage.fgms
    public abstract long g(long j);

    @Override // defpackage.fgms
    public abstract long h(long j, int i);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgms
    public long i(long j, String str, Locale locale) {
        return h(j, y(str, locale));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgms
    public String k(int i, Locale locale) {
        return m(i, locale);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgms
    public String l(long j, Locale locale) {
        return k(a(j), locale);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgms
    public String m(int i, Locale locale) {
        return Integer.toString(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgms
    public String n(long j, Locale locale) {
        return m(a(j), locale);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgms
    public final String o() {
        return this.g.y;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgms
    public final fgmu p() {
        return this.g;
    }

    @Override // defpackage.fgms
    public abstract fgna q();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgms
    public fgna r() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgms
    public boolean t(long j) {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "DateTimeField[" + o() + "]";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgms
    public final boolean u() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int w(long j) {
        return c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected int y(String str, Locale locale) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            throw new fgnd(this.g, str);
        }
    }
}
