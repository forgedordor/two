package defpackage;

import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.platform.AndroidComposeView;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ihb {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ihc a(FocusTargetNode focusTargetNode) {
        return ((FocusOwnerImpl) ((AndroidComposeView) jbg.f(focusTargetNode)).i).e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(FocusTargetNode focusTargetNode) {
        jcr jcrVar;
        jfh jfhVar;
        jer jerVar = focusTargetNode.s.y;
        if (jerVar == null || (jcrVar = jerVar.t) == null || (jfhVar = jcrVar.k) == null) {
            return;
        }
        ige igeVar = ((AndroidComposeView) jfhVar).i;
    }
}
