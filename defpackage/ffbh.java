package defpackage;

import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes6.dex */
abstract class ffbh implements ffgb {
    public boolean a;
    final /* synthetic */ ffbn b;
    private final fffg c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ffbh(ffbn ffbnVar) {
        this.b = ffbnVar;
        this.c = new fffg(ffbnVar.c.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ffgb
    public final ffgd a() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ffgb
    public long b(ffez ffezVar, long j) throws IOException {
        try {
            return this.b.c.b(ffezVar, j);
        } catch (IOException e) {
            this.b.b.e();
            c();
            throw e;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        ffbn ffbnVar = this.b;
        int i = ffbnVar.e;
        if (i == 6) {
            return;
        }
        if (i != 5) {
            throw new IllegalStateException(a.g(i, "state: "));
        }
        ffbn.l(this.c);
        ffbnVar.e = 6;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void d() {
        this.a = true;
    }
}
