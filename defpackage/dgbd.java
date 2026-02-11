package defpackage;

import android.os.Message;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dgbd extends dgbb {
    final /* synthetic */ dgbn b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dgbd(dgbn dgbnVar) {
        super(dgbnVar);
        this.b = dgbnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfna, defpackage.dfmy
    public final String a() {
        return "DeregisteringState";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgbb, defpackage.dfna, defpackage.dfmy
    public final void b() {
        super.b();
        dgbn dgbnVar = this.b;
        dfzi dfziVar = dgbnVar.v;
        if (dfziVar != null) {
            dfziVar.i(dezf.DISABLED);
        }
        dgbnVar.w(dgbnVar.t);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgbb, defpackage.dfna, defpackage.dfmy
    public final boolean e(Message message) {
        return true;
    }
}
