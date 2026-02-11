package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctot {
    public final boolean a;
    public final fdae b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctot() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ctot)) {
            return false;
        }
        ctot ctotVar = (ctot) obj;
        return this.a == ctotVar.a && fdbq.f(this.b, ctotVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((true != this.a ? 1237 : 1231) * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ChatbotDirectoryUiData(shouldDisplay=" + this.a + ", onMessageToBusinessButtonClicked=" + this.b + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ctot(boolean z, fdae fdaeVar) {
        this.a = z;
        this.b = fdaeVar;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0006: CONSTRUCTOR false, (wrap:fdae:0x0002: CONSTRUCTOR  A[MD:():void (m), WRAPPED] (LINE:3) call: ctos.<init>():void type: CONSTRUCTOR) A[MD:(boolean, fdae):void (m)] (LINE:3) call: ctot.<init>(boolean, fdae):void type: THIS */
    public /* synthetic */ ctot(byte[] bArr) {
        this(false, new fdae() { // from class: ctos
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return fctx.a;
            }
        });
    }
}
