package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dswa implements dswz {
    final /* synthetic */ boolean a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dswa(boolean z) {
        this.a = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b(Ljava/lang/Object;)V */
    @Override // defpackage.dswz
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void b(dsvd dsvdVar) {
        dsxa dsxaVar = dsvdVar.f;
        dsxaVar.n(this);
        boolean z = false;
        if (this.a && dsxaVar.o()) {
            z = true;
        }
        if (z) {
            dsxaVar.i();
        }
        dsvdVar.g();
        if (z) {
            dsxaVar.h();
        }
    }
}
