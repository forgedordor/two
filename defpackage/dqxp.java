package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dqxp {
    public final dqtm a;
    public int b;
    public dqwv c;
    public final boolean d;
    public final boolean e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dqxp(dqtm dqtmVar, dqwv dqwvVar, boolean z) {
        this.b = 0;
        this.a = dqtmVar;
        this.c = dqwvVar;
        this.d = z;
        this.e = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dqxp b() {
        return new dqxp(null, dqwv.B().a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dqwj a() {
        return ((dqoy) this.c).v != null ? new dqwj() { // from class: dqxo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return ((dqoy) this.a.c).v;
            }
        } : dqtm.a(this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        this.b++;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dqxp(dqtm dqtmVar, dqwv dqwvVar, boolean z, byte[] bArr) {
        this.b = 0;
        this.a = dqtmVar;
        this.c = dqwvVar;
        this.d = false;
        this.e = z;
    }

    public dqxp(dqtm dqtmVar, dqwv dqwvVar) {
        this(dqtmVar, dqwvVar, false, null);
    }
}
