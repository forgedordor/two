package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes4.dex */
public abstract class dffa implements dfif {
    protected final Context a;
    protected final dfes b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dffa(Context context, dfes dfesVar) {
        this.a = context;
        this.b = dfesVar;
    }

    protected abstract String a();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfif
    public void c(dfek dfekVar) {
        String strA = a();
        dhja.c("HTTP file transfer failed for pendingTransferKey %s, fileTransferError %s", strA, dfekVar);
        dfer dferVar = (dfer) this.b;
        dferVar.f.remove(strA);
        if (dfek.f.equals(dfekVar)) {
            dferVar.i.a.onReconfigurationRequested();
        }
    }
}
