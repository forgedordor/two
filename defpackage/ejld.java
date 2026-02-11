package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ejld extends ejlw {
    private final ekgp a;
    private final ekgp b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejld(ekgp ekgpVar, ekgp ekgpVar2) {
        this.a = ekgpVar;
        this.b = ekgpVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejlw
    public final ekgp a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejlw
    public final ekgp b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ejlw) {
            ejlw ejlwVar = (ejlw) obj;
            if (this.a.equals(ejlwVar.a()) && this.b.equals(ejlwVar.b())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        ekgp ekgpVar = this.b;
        return "StickerProviderMaps{emotionToStickerNameMap=" + this.a.toString() + ", stickerNameToStickerMap=" + ekgpVar.toString() + "}";
    }
}
