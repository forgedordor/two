package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eleo extends eles {
    final /* synthetic */ eles a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eleo(eles elesVar) {
        this.a = elesVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eles
    public final eler a(String str) {
        eler elerVarA = this.a.a(str);
        if (elerVarA == null) {
            return null;
        }
        return new eler(str, 0, elerVarA.b, elerVarA.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "before(" + this.a.toString() + ")";
    }
}
