package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ugm implements ufz {
    final /* synthetic */ anpj a;
    private cquc b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ugm(anpj anpjVar) {
        this.a = anpjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ufz
    public final void a(final fdae fdaeVar) {
        this.b = this.a.a(new anpi() { // from class: ugl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.anpi
            public final eiju a() {
                fdaeVar.invoke();
                return eijx.e(null);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ufz
    public final void b() {
        cquc cqucVar = this.b;
        if (cqucVar == null) {
            fdbq.c("subscriptionToken");
            cqucVar = null;
        }
        cqucVar.a();
    }
}
