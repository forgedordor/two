package defpackage;

import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fhca implements fhbk {
    final Executor a;
    final fhbk b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fhca(Executor executor, fhbk fhbkVar) {
        this.a = executor;
        this.b = fhbkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fhbk
    public final fezb a() {
        return this.b.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: clone()Ljava/lang/Object; */
    @Override // defpackage.fhbk
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final fhbk clone() {
        return new fhca(this.a, this.b.clone());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fhbk
    public final void c() {
        this.b.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fhbk
    public final void d(fhbn fhbnVar) {
        this.b.d(new fhbz(this, fhbnVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fhbk
    public final boolean e() {
        return this.b.e();
    }
}
