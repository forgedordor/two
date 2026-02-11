package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final /* synthetic */ class oxi implements fdap {
    public final /* synthetic */ fdap a;
    public final /* synthetic */ oxm b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ oxi(fdap fdapVar, oxm oxmVar) {
        this.a = fdapVar;
        this.b = oxmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final Object invoke(Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        Object objG = this.b.g(iIntValue);
        return objG == null ? new oxt(iIntValue) : this.a.invoke(objG);
    }
}
