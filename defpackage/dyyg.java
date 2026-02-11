package defpackage;

import android.view.View;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dyyg {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(dsvh dsvhVar, dsve dsveVar, View view) {
        dsvf dsvfVar = (dsvf) view.getTag(R.id.interaction_info_tag);
        if (dsvfVar != null) {
            dsveVar.b(dsvfVar);
            b(view, null);
        }
        dsvhVar.a(dsveVar.a(), view);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b(View view, dsvf dsvfVar) {
        view.setTag(R.id.interaction_info_tag, dsvfVar);
    }
}
