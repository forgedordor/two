package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class efe extends icr implements jfs {
    public ibx a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public efe(ibx ibxVar) {
        this.a = ibxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfs
    public final /* bridge */ /* synthetic */ Object ec(Object obj) {
        egj egjVar = obj instanceof egj ? (egj) obj : null;
        if (egjVar == null) {
            egjVar = new egj(null);
        }
        int i = edx.b;
        egjVar.c = new edu(this.a);
        return egjVar;
    }
}
