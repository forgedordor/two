package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ebss extends ebsz {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebsz
    protected final int a(Context context, ebsy ebsyVar, boolean z) {
        return (ebsyVar.a.getAuthority().lastIndexOf(64) < 0 || kya.b(context, "android.permission.INTERACT_ACROSS_USERS") != 0) ? 3 : 2;
    }
}
