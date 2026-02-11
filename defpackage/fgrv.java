package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fgrv extends fgrs {
    public final fgte a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgrv(fgsl fgslVar, fgrh fgrhVar) {
        super(fgslVar, null, fgrhVar);
        this.a = new fgte();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: c()Lfgry; */
    /* JADX DEBUG: Method merged with bridge method: clone()Ljava/lang/Object; */
    /* JADX DEBUG: Method merged with bridge method: i()Lfgrs; */
    @Override // defpackage.fgrs
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final fgrv d() {
        return (fgrv) super.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgry
    public final void hT(fgry fgryVar) {
        super.hT(fgryVar);
        this.a.remove(fgryVar);
    }
}
