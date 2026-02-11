package defpackage;

import android.view.View;
import com.google.android.apps.messaging.cloudstore.media.CmsBrokenMediaAttachmentView;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class tyb implements eyif {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static CmsBrokenMediaAttachmentView a(View view) {
        if (!(view instanceof CmsBrokenMediaAttachmentView)) {
            throw new IllegalStateException(a.L(view, txy.class, "Attempt to inject a View wrapper of type "));
        }
        CmsBrokenMediaAttachmentView cmsBrokenMediaAttachmentView = (CmsBrokenMediaAttachmentView) view;
        cmsBrokenMediaAttachmentView.getClass();
        return cmsBrokenMediaAttachmentView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsu
    public final /* bridge */ /* synthetic */ Object b() {
        throw null;
    }
}
