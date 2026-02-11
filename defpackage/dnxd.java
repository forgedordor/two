package defpackage;

import android.content.Context;
import com.google.android.libraries.compose.ui.views.RoundedImageView;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dnxd implements rti {
    final /* synthetic */ dnxe a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dnxd(dnxe dnxeVar) {
        this.a = dnxeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rti
    public final boolean a(rhs rhsVar, Object obj, rua ruaVar, boolean z) {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rti
    public final boolean b(Object obj, Object obj2, rua ruaVar, reb rebVar, boolean z) {
        RoundedImageView roundedImageView = this.a.v;
        Context context = roundedImageView.getContext();
        context.getClass();
        if (dpgx.e(context)) {
            return false;
        }
        roundedImageView.a();
        return false;
    }
}
