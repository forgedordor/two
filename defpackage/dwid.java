package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dwid extends dwij {
    private ejwi a;
    private ejwi b;
    private ejwi c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dwid() {
        ejud ejudVar = ejud.a;
        this.a = ejudVar;
        this.b = ejudVar;
        this.c = ejudVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwij
    public final dwik a() {
        return new dwie(this.a, this.b, this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwij
    public final void b(int i) {
        this.b = ejwi.j(Integer.valueOf(i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwij
    public final void c(int i) {
        this.c = ejwi.j(Integer.valueOf(i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwij
    public final void d(int i) {
        this.a = ejwi.j(Integer.valueOf(i));
    }
}
