package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class ryu extends ryt {
    public float a = 0.0f;
    final /* synthetic */ ryv b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ryu(ryv ryvVar) {
        this.b = ryvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ryt
    public final void a(String str) {
        this.a += this.b.d.d.measureText(str);
    }
}
