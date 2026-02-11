package defpackage;

import android.view.View;
import com.google.android.apps.messaging.ui.attachment.video.VideoAttachmentView;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cviu implements eyif {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static VideoAttachmentView a(View view) {
        if (!(view instanceof VideoAttachmentView)) {
            throw new IllegalStateException(a.L(view, cvir.class, "Attempt to inject a View wrapper of type "));
        }
        VideoAttachmentView videoAttachmentView = (VideoAttachmentView) view;
        videoAttachmentView.getClass();
        return videoAttachmentView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsu
    public final /* bridge */ /* synthetic */ Object b() {
        throw null;
    }
}
