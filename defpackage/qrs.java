package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qrs implements hsf {
    public final hsf a;
    private final fdjc b = new fdjd();
    private final hox c;
    private final hox d;
    private final hsf e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qrs() {
        hsi hsiVar = hsi.a;
        this.c = new hpl(null, hsiVar);
        this.d = new hpl(null, hsiVar);
        fdae fdaeVar = new fdae() { // from class: qro
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                qrs qrsVar = this.a;
                boolean z = false;
                if (qrsVar.a() == null && qrsVar.c() == null) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        };
        hxn hxnVar = hrp.a;
        new hnt(fdaeVar, null);
        this.e = new hnt(new fdae() { // from class: qrp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                qrs qrsVar = this.a;
                boolean z = true;
                if (qrsVar.a() == null && qrsVar.c() == null) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }, null);
        new hnt(new fdae() { // from class: qrq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return Boolean.valueOf(this.a.c() != null);
            }
        }, null);
        this.a = new hnt(new fdae() { // from class: qrr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return Boolean.valueOf(this.a.a() != null);
            }
        }, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: a()Ljava/lang/Object; */
    @Override // defpackage.hsf
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final qnm a() {
        return (qnm) this.c.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Throwable c() {
        return (Throwable) this.d.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void d(qnm qnmVar) {
        qnmVar.getClass();
        if (f()) {
            return;
        }
        this.c.b(qnmVar);
        ((fdme) this.b).R(qnmVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void e(Throwable th) {
        if (f()) {
            return;
        }
        this.d.b(th);
        this.b.a(th);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean f() {
        return ((Boolean) this.e.a()).booleanValue();
    }
}
