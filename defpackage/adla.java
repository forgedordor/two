package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final /* synthetic */ class adla extends fdbo implements fdap {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public adla(Object obj) {
        super(1, obj, adlf.class, "toggleJoinViaLinkToggleState", "toggleJoinViaLinkToggleState(Z)V", 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        adlf adlfVar = (adlf) this.g;
        auvw.k(adlfVar.c, null, null, new adle(adlfVar, zBooleanValue, null), 3);
        return fctx.a;
    }
}
