package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public abstract class fdkw extends fdjq {
    private long a;
    public fcuq b;
    private boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final long hF(boolean z) {
        return z ? 4294967296L : 1L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdjq
    public final fdjq i(int i) {
        fdys.a(1);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void l() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public long m() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void n(boolean z) {
        long jHF = this.a - hF(z);
        this.a = jHF;
        if (jHF > 0) {
            return;
        }
        boolean z2 = fdkb.a;
        if (this.c) {
            l();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void o(fdkn fdknVar) {
        fcuq fcuqVar = this.b;
        if (fcuqVar == null) {
            fcuqVar = new fcuq();
            this.b = fcuqVar;
        }
        fcuqVar.addLast(fdknVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void p(boolean z) {
        this.a += hF(z);
        if (z) {
            return;
        }
        this.c = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean q() {
        return this.a >= hF(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean r() {
        fcuq fcuqVar = this.b;
        if (fcuqVar != null) {
            return fcuqVar.isEmpty();
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean s() {
        fdkn fdknVar;
        fcuq fcuqVar = this.b;
        if (fcuqVar == null || (fdknVar = (fdkn) fcuqVar.g()) == null) {
            return false;
        }
        fdknVar.run();
        return true;
    }
}
