package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class edri extends edna {
    public final lvx a;
    private final edln b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public edri(edln edlnVar) {
        lvx lvxVar = new lvx();
        this.a = lvxVar;
        this.b = edlnVar;
        lvxVar.p(edlnVar.a(), new lvz() { // from class: edrh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.lvz
            public final void a(Object obj) {
                this.a.a.j((edlw) obj);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.edna
    public final lvv a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.edna
    public final void b(int i) {
        this.b.b(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.edna
    public final void c() {
        this.b.c();
    }
}
