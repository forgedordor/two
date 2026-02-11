package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dipp implements fdap {
    final /* synthetic */ dipk a;
    final /* synthetic */ long b;
    final /* synthetic */ long c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dipp(dipk dipkVar, long j, long j2) {
        this.a = dipkVar;
        this.b = j;
        this.c = j2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* synthetic */ Object invoke(Object obj) {
        return new ije(((Number) obj).floatValue() <= this.a.a ? this.b : this.c);
    }
}
