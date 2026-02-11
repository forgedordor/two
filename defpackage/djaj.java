package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class djaj {
    public final boolean a;
    public final fdae b;
    public final fdae c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public djaj() {
        this(true, new fdae() { // from class: djai
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return fctx.a;
            }
        }, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof djaj)) {
            return false;
        }
        djaj djajVar = (djaj) obj;
        return this.a == djajVar.a && fdbq.f(this.b, djajVar.b) && fdbq.f(this.c, djajVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = ((true != this.a ? 1237 : 1231) * 31) + this.b.hashCode();
        fdae fdaeVar = this.c;
        return (iHashCode * 31) + (fdaeVar == null ? 0 : fdaeVar.hashCode());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "CameraGalleryInputUiData(isEnabled=" + this.a + ", onLongPress=" + this.b + ", onShowCameraGalleryButton=" + this.c + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public djaj(boolean z, fdae fdaeVar, fdae fdaeVar2) {
        fdaeVar.getClass();
        this.a = z;
        this.b = fdaeVar;
        this.c = fdaeVar2;
    }
}
