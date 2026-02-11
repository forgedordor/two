package defpackage;

import android.view.View;
import com.google.android.apps.messaging.R;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xiw implements xhr {
    private final fcsu b;
    private final dowz c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xiw(fcsu fcsuVar, xhj xhjVar) {
        this.b = fcsuVar;
        this.c = new dowz(R.drawable.gifs_shortcut_icon, new dowy(xhjVar.a(R.color.gifs_shortcut_background), new dpxb(R.color.gifs_shortcut_icon_tint)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.xhr
    public final int a() {
        return R.string.gifs_shortcut_title;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.xhr
    public final dowz b() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.xhr
    public final Object c(View view, fcxy fcxyVar) {
        ((vwg) this.b.b()).c(new vwb(vvy.b, 2));
        return new xhp(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.xhr
    public final /* synthetic */ List e() {
        return fcvo.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.xhr
    public final boolean f() {
        return ((Boolean) ujw.c.e()).booleanValue() && ujw.b();
    }
}
