package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zzy implements divg {
    public final fdae a;
    public final fdae b;
    public final String c;
    public final aaab d;
    private final boolean e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zzy(fdae fdaeVar, fdae fdaeVar2, String str, aaab aaabVar) {
        aaabVar.getClass();
        this.a = fdaeVar;
        this.e = true;
        this.b = fdaeVar2;
        this.c = str;
        this.d = aaabVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.divg
    public final divg a(fdae fdaeVar) {
        return new zzy(fdaeVar, this.b, this.c, this.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.divg
    public final fdae b() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.divg
    public final boolean c() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzy)) {
            return false;
        }
        zzy zzyVar = (zzy) obj;
        if (!fdbq.f(this.a, zzyVar.a)) {
            return false;
        }
        boolean z = zzyVar.e;
        return fdbq.f(this.b, zzyVar.b) && fdbq.f(this.c, zzyVar.c) && this.d == zzyVar.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((((((this.a.hashCode() * 31) + 1231) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ComposeConfirmationUiData(onDismiss=" + this.a + ", includeScrim=true, onStartSetup=" + this.b + ", phoneNumber=" + this.c + ", composeType=" + this.d + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0005: CONSTRUCTOR 
      (wrap:fdae:0x0002: CONSTRUCTOR  A[MD:():void (m), WRAPPED] (LINE:2) call: zzx.<init>():void type: CONSTRUCTOR)
      (r2v0 fdae)
      (r3v0 java.lang.String)
      (r4v0 aaab)
     A[MD:(fdae, fdae, java.lang.String, aaab):void (m)] (LINE:2) call: zzy.<init>(fdae, fdae, java.lang.String, aaab):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ zzy(fdae fdaeVar, String str, aaab aaabVar) {
        this(new fdae() { // from class: zzx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return fctx.a;
            }
        }, fdaeVar, str, aaabVar);
    }
}
