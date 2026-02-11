package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class edtl extends edna {
    private final lvx a;
    private final edlv b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public edtl(edlv edlvVar) {
        final lvx lvxVar = new lvx();
        this.a = lvxVar;
        this.b = edlvVar;
        lvxVar.p(edlvVar.a(), new lvz() { // from class: edtk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.lvz
            public final void a(Object obj) {
                lvxVar.j((edlw) obj);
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
