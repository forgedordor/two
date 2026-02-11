package defpackage;

import com.google.android.libraries.messaging.lighter.ui.messagecell.MessageCellStatusView;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxby implements Runnable {
    final /* synthetic */ MessageCellStatusView a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxby(MessageCellStatusView messageCellStatusView) {
        this.a = messageCellStatusView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        MessageCellStatusView messageCellStatusView = this.a;
        messageCellStatusView.b(null);
        messageCellStatusView.postDelayed(this, MessageCellStatusView.a);
    }
}
