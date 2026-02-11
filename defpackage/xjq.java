package defpackage;

import android.view.View;
import com.google.android.apps.messaging.R;
import j$.util.Optional;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xjq implements xhr {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/location/LocationShortcutHandler");
    private final Optional c;
    private final xjc d;
    private final arjw e;
    private final dowz f;
    private final List g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xjq(Optional optional, xjc xjcVar, arjw arjwVar, xhj xhjVar) {
        optional.getClass();
        this.c = optional;
        this.d = xjcVar;
        this.e = arjwVar;
        ((ekrd) b.g().h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/location/LocationShortcutHandler", "<init>", 47, "LocationShortcutHandler.kt")).q("Checking to recover location picker result");
        xjo xjoVar = (xjo) xjcVar;
        auvw.k(xjoVar.b, null, null, new xjh(xjoVar, null), 3);
        this.f = new dowz(R.drawable.quantum_gm_ic_place_vd_theme_24, new dowy(xhjVar.a(R.color.location_shortcut_background), new dpxb(R.color.location_shortcut_icon_tint)));
        this.g = fcva.b(dngy.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.xhr
    public final int a() {
        return R.string.location_shortcut_title;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.xhr
    public final dowz b() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.xhr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(View view, fcxy fcxyVar) throws Throwable {
        xjp xjpVar;
        Object objB;
        if (fcxyVar instanceof xjp) {
            xjpVar = (xjp) fcxyVar;
            int i = xjpVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                xjpVar.c = i - Integer.MIN_VALUE;
            } else {
                xjpVar = new xjp(this, fcxyVar);
            }
        }
        Object obj = xjpVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xjpVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            xjc xjcVar = this.d;
            kun kunVarA = view != null ? xhs.a(view) : null;
            xjpVar.c = 1;
            xjo xjoVar = (xjo) xjcVar;
            if (((aqtu) xjoVar.i.b()).a() || !((cljh) xjoVar.h.h().c()).a()) {
                objB = xjoVar.b("Location", kunVarA, xjpVar);
            } else {
                xjoVar.c();
                objB = xix.a;
            }
            obj = objB;
            if (obj == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        xjb xjbVar = (xjb) obj;
        if (fdbq.f(xjbVar, xiz.a) || fdbq.f(xjbVar, xix.a)) {
            return new xhp(null);
        }
        if (xjbVar instanceof xja) {
            return new xho((byte[]) null);
        }
        if (xjbVar instanceof xiy) {
            return new xhn(((xiy) xjbVar).a);
        }
        throw new fctg();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.xhr
    public final List e() {
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.xhr
    public final boolean f() {
        return !this.e.a() && this.c.isPresent();
    }
}
