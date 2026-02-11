package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final /* synthetic */ class ctsv extends fdbo implements fdap {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctsv(Object obj) {
        super(1, obj, ctsy.class, "onTextChange", "onTextChange(Ljava/lang/String;)V", 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        ctsy ctsyVar = (ctsy) this.g;
        ctsyVar.u.f(str);
        ctsyVar.w.f(null);
        return fctx.a;
    }
}
