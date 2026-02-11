package defpackage;

import android.view.View;
import com.google.android.apps.messaging.helpandfeedback.advancedfeedback.ui.ProblematicMessageDataView;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class acnk implements eyif {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ProblematicMessageDataView a(View view) {
        if (!(view instanceof ProblematicMessageDataView)) {
            throw new IllegalStateException(a.L(view, acnh.class, "Attempt to inject a View wrapper of type "));
        }
        ProblematicMessageDataView problematicMessageDataView = (ProblematicMessageDataView) view;
        problematicMessageDataView.getClass();
        return problematicMessageDataView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsu
    public final /* bridge */ /* synthetic */ Object b() {
        throw null;
    }
}
