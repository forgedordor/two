package defpackage;

import android.content.Intent;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afiy {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void a(Intent intent) {
        intent.removeExtra("draft_data");
        if (craf.b) {
            intent.removeExtra("android.remoteInputDraft");
        }
    }
}
