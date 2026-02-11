package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ehb extends icr implements jfs {
    public icc a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ehb(icc iccVar) {
        this.a = iccVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfs
    public final /* bridge */ /* synthetic */ Object ec(Object obj) {
        egj egjVar = obj instanceof egj ? (egj) obj : null;
        if (egjVar == null) {
            egjVar = new egj(null);
        }
        int i = edx.b;
        egjVar.c = new edw(this.a);
        return egjVar;
    }
}
