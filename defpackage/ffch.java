package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ffch extends fezu {
    final /* synthetic */ ffcl d;
    final /* synthetic */ int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ffch(String str, ffcl ffclVar, int i) {
        super(str);
        this.d = ffclVar;
        this.e = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fezu
    public final long a() {
        ffcl ffclVar = this.d;
        int i = this.e;
        synchronized (ffclVar) {
            ffclVar.w.remove(Integer.valueOf(i));
        }
        return -1L;
    }
}
