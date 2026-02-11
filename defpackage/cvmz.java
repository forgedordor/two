package defpackage;

import android.app.Activity;
import android.os.Bundle;
import com.google.android.apps.messaging.ui.conversation.LaunchConversationShimActivity;

/* compiled from: PG */
/* loaded from: classes3.dex */
public class cvmz extends Activity implements eyhy {
    private volatile eyhb a;
    private final Object b = new Object();
    private boolean c = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: ba()Leyhx; */
    @Override // defpackage.eyhy
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final eyhb ba() {
        if (this.a == null) {
            synchronized (this.b) {
                if (this.a == null) {
                    this.a = new eyhb(this);
                }
            }
        }
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eyhx
    public final Object bb() {
        return ba().bb();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        if (!this.c) {
            this.c = true;
            LaunchConversationShimActivity launchConversationShimActivity = (LaunchConversationShimActivity) this;
            ahhk ahhkVar = (ahhk) bb();
            launchConversationShimActivity.a = (avmp) ahhkVar.b.a.Jm.b();
            launchConversationShimActivity.b = ahhkVar.c.aF;
        }
        super.onCreate(bundle);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        return ba().b.bb();
    }
}
