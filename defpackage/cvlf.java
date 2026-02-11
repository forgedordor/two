package defpackage;

import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cvlf implements danz {
    final /* synthetic */ cvlg a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cvlf(cvlg cvlgVar) {
        this.a = cvlgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
    @Override // defpackage.danz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        boolean z;
        cvlg cvlgVar = this.a;
        cvmj cvmjVar = ((cvlk) cvlgVar.b).c;
        if (!TextUtils.isEmpty(cvmjVar.h()) || cvmjVar.y() || cvmjVar.w()) {
            z = true;
        } else {
            z = false;
            if (cvlgVar.a.b && cvmjVar.i.hasFocus()) {
            }
        }
        if (((Boolean) ccze.N.e()).booleanValue()) {
            Boolean bool = cvmjVar.E;
            if (bool == null || z != bool.booleanValue()) {
                ((GradientDrawable) ((LayerDrawable) cvmjVar.i.getBackground()).getDrawable(1)).setColor(cvmjVar.k.getColor(true != z ? R.color.compose_pill_inactive_background : R.color.compose_pill_active_background));
                cvmjVar.E = Boolean.valueOf(z);
            }
        }
    }
}
