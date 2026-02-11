package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class bqp implements koi {
    final /* synthetic */ bqs a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bqp(bqs bqsVar) {
        this.a = bqsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.koi
    public final Object a(kog kogVar) {
        bqs bqsVar = this.a;
        lcg.d(bqsVar.c == null, "The result can only set once!");
        bqsVar.c = kogVar;
        return a.h(this, "ListFuture[", "]");
    }
}
