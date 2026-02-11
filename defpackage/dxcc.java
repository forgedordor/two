package defpackage;

import com.google.android.libraries.messaging.lighter.ui.messagecell.TimestampHeaderView;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxcc implements Runnable {
    final /* synthetic */ TimestampHeaderView a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxcc(TimestampHeaderView timestampHeaderView) {
        this.a = timestampHeaderView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        TimestampHeaderView timestampHeaderView = this.a;
        timestampHeaderView.b.setText(dxcb.a(timestampHeaderView.c, timestampHeaderView.getContext()));
        timestampHeaderView.postDelayed(this, TimestampHeaderView.a);
    }
}
