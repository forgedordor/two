package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class cyw extends fdbr implements fdap {
    final /* synthetic */ dhk a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cyw(dhk dhkVar) {
        super(1);
        this.a = dhkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return Boolean.valueOf(!fdbq.f(obj, this.a.f()));
    }
}
