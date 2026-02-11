package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dyvc {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Drawable a(Context context) {
        Drawable drawableA = ku.a(context, R.drawable.quantum_gm_ic_account_circle_vd_theme_24);
        dyqw.c(drawableA, dyqx.c(context) ? dypw.b(context, R.attr.colorPrimaryGoogle) : dyqv.e(context).d(dyqt.BLUE));
        return drawableA;
    }
}
