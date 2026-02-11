package defpackage;

import android.view.View;
import com.google.android.apps.messaging.cloudstore.media.CmsMediaAttachmentView;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class tyg implements eyif {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static CmsMediaAttachmentView a(View view) {
        if (!(view instanceof CmsMediaAttachmentView)) {
            throw new IllegalStateException(a.L(view, tyd.class, "Attempt to inject a View wrapper of type "));
        }
        CmsMediaAttachmentView cmsMediaAttachmentView = (CmsMediaAttachmentView) view;
        cmsMediaAttachmentView.getClass();
        return cmsMediaAttachmentView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsu
    public final /* bridge */ /* synthetic */ Object b() {
        throw null;
    }
}
