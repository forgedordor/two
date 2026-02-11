package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eipw extends eipy {
    public Object a;
    public byte b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eipy
    public final eipz a() {
        if (this.b == 1) {
            return new eipx(this.a);
        }
        throw new IllegalStateException("Missing required properties: startDictation");
    }
}
