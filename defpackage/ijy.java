package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ijy extends ijz {
    public final ihw a;
    public final ikd b;

    /* JADX DEBUG: Class process forced to load method for inline: ikc.d(ikd, ihw):void */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ijy(ihw ihwVar) {
        this.a = ihwVar;
        iik iikVar = null;
        if (!ihx.c(ihwVar)) {
            iik iikVar2 = new iik((byte[]) null);
            iikVar2.t(ihwVar);
            iikVar = iikVar2;
        }
        this.b = iikVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ijz
    public final ihu a() {
        ihw ihwVar = this.a;
        return new ihu(ihwVar.a, ihwVar.b, ihwVar.c, ihwVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ijy) && fdbq.f(this.a, ((ijy) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }
}
