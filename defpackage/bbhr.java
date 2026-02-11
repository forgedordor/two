package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bbhr implements bbhl {
    private final fcsu a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bbhr(fcsu fcsuVar) {
        this.a = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bbhl
    public final void a(dqsy dqsyVar) {
        if (((dqom) ((bwzy) dqsyVar).e).b.equals("$primary")) {
            fcsu fcsuVar = this.a;
            ((cmqf) fcsuVar.b()).n();
            ((cmqf) fcsuVar.b()).k(enqq.DATABASE_CREATED);
        }
    }
}
