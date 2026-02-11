package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class add extends adj {
    private final acm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public add(acm acmVar) {
        this.a = acmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.adj
    public final void a(Object obj, kun kunVar) {
        adj adjVar = this.a.a;
        if (adjVar == null) {
            throw new IllegalStateException("Launcher has not been initialized");
        }
        adjVar.a(obj, kunVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.adj
    @fcsv
    public final void b() {
        throw new UnsupportedOperationException("Registration is automatically handled by rememberLauncherForActivityResult");
    }
}
