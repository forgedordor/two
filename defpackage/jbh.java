package defpackage;

import android.view.View;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class jbh {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final View a(jbf jbfVar) {
        if (!jbfVar.D().C) {
            itw.d("Cannot get View because the Modifier node is not currently attached.");
        }
        return (View) jcv.a(jbg.d(jbfVar));
    }
}
