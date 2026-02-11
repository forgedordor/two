package defpackage;

import android.view.View;
import com.google.android.apps.messaging.helpandfeedback.advancedfeedback.ui.ProblematicConversationDataView;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class acnd implements eyif {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ProblematicConversationDataView a(View view) {
        if (!(view instanceof ProblematicConversationDataView)) {
            throw new IllegalStateException(a.L(view, acna.class, "Attempt to inject a View wrapper of type "));
        }
        ProblematicConversationDataView problematicConversationDataView = (ProblematicConversationDataView) view;
        problematicConversationDataView.getClass();
        return problematicConversationDataView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsu
    public final /* bridge */ /* synthetic */ Object b() {
        throw null;
    }
}
