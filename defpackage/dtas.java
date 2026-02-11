package defpackage;

import android.content.DialogInterface;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final /* synthetic */ class dtas implements DialogInterface.OnShowListener {
    public final /* synthetic */ dn a;
    public final /* synthetic */ DialogInterface.OnShowListener b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ dtas(dn dnVar, DialogInterface.OnShowListener onShowListener) {
        this.a = dnVar;
        this.b = onShowListener;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        if (dialogInterface == null || this.a.d == null) {
            return;
        }
        this.b.onShow(dialogInterface);
    }
}
