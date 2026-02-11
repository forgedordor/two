package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aaam implements dktt {
    public final fdat a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aaam(fdat fdatVar) {
        this.a = fdatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof aaam) && fdbq.f(this.a, ((aaam) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ReactionBottomSheetPickerUiLoader(content=" + this.a + ")";
    }
}
