package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dwix extends dwrk {
    private String a;
    private ejwi b;
    private ejwi c;
    private ejwi d;
    private ejwi e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dwix() {
        ejud ejudVar = ejud.a;
        this.b = ejudVar;
        this.c = ejudVar;
        this.d = ejudVar;
        this.e = ejudVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwrk
    public final dwrl a() {
        String str = this.a;
        if (str != null) {
            return new dwog(str, this.b, this.c, this.d, this.e);
        }
        throw new IllegalStateException("Missing required properties: rawText");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwrk
    public final void b(ekgb ekgbVar) {
        this.d = ejwi.j(ekgbVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwrk
    public final void c(ekgb ekgbVar) {
        this.c = ejwi.j(ekgbVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwrk
    public final void d(dwru dwruVar) {
        this.b = ejwi.j(dwruVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwrk
    public final void e(String str) {
        if (str == null) {
            throw new NullPointerException("Null rawText");
        }
        this.a = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwrk
    public final void f(boolean z) {
        this.e = ejwi.j(Boolean.valueOf(z));
    }
}
