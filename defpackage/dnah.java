package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final /* synthetic */ class dnah extends fdbo implements fdap {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dnah(Object obj) {
        super(1, obj, dnau.class, "onCameraVisibilityChanged", "onCameraVisibilityChanged(Z)V", 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        dnau dnauVar = (dnau) this.g;
        ekrg ekrgVar = dnau.a;
        dnauVar.ak = zBooleanValue;
        dnauVar.bk();
        return fctx.a;
    }
}
