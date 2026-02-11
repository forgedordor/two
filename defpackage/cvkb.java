package defpackage;

import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.ui.conversation.AudioButtonView;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cvkb implements crmf {
    final /* synthetic */ AudioButtonView a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cvkb(AudioButtonView audioButtonView) {
        this.a = audioButtonView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crmf
    public final void a() {
        this.a.r.i(R.string.microphone_permission_denied_text);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crmf
    public final void b() {
        this.a.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crmf
    public final /* synthetic */ boolean c() {
        return true;
    }
}
