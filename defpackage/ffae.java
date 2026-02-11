package defpackage;

import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ffae {
    public final ffaj a;
    public final ffaf b;
    public final ffax c;
    public boolean d;
    public final ffam e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ffae(ffaj ffajVar, ffaf ffafVar, ffax ffaxVar) {
        this.a = ffajVar;
        this.b = ffafVar;
        this.c = ffaxVar;
        this.e = ffaxVar.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fezg a(boolean z) throws IOException {
        try {
            fezg fezgVarB = this.c.b(z);
            if (fezgVarB != null) {
                fezgVarB.l = this;
            }
            return fezgVarB;
        } catch (IOException e) {
            d(e);
            throw e;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        this.c.c().e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        this.a.d(this, true, false, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(IOException iOException) {
        this.d = true;
        this.b.a(iOException);
        this.c.c().g(this.a, iOException);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final IOException e(boolean z, boolean z2, IOException iOException) {
        if (iOException != null) {
            d(iOException);
        }
        return this.a.d(this, z2, z, iOException);
    }
}
