package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class efq extends icr implements jfs {
    public float a;
    public boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public efq(float f, boolean z) {
        this.a = f;
        this.b = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfs
    public final /* bridge */ /* synthetic */ Object ec(Object obj) {
        egj egjVar = obj instanceof egj ? (egj) obj : null;
        if (egjVar == null) {
            egjVar = new egj(null);
        }
        egjVar.a = this.a;
        egjVar.b = this.b;
        return egjVar;
    }
}
