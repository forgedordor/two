package defpackage;

import android.content.Context;
import android.support.v7.widget.AppCompatImageView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.apps.messaging.R;
import j$.util.Objects;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class acyj implements adaq {
    cpdw a;
    private final Context b;
    private final fcsu c;
    private final fcsu d;
    private final fcsu e;
    private final fcsu f;
    private final arpr g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public acyj(Context context, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, arpr arprVar) {
        this.b = context;
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
        this.f = fcsuVar4;
        this.g = arprVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.adaq
    public final void b(adao adaoVar, boolean z) {
        ViewGroup.LayoutParams layoutParams;
        adaoVar.ai();
        boolean z2 = this.g.a() && adaoVar.b() == 0;
        if (adaoVar.F() != null) {
            AppCompatImageView appCompatImageView = (AppCompatImageView) this.a.b();
            if (appCompatImageView != null) {
                this.a.g(0);
                appCompatImageView.setImageDrawable(this.b.getDrawable(R.drawable.message_status_error));
            }
            if (z2) {
                appCompatImageView.setAlpha(0.5f);
                return;
            } else {
                appCompatImageView.setAlpha(1.0f);
                return;
            }
        }
        if (adaoVar.x() == null) {
            this.a.g(8);
            return;
        }
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) this.a.b();
        if (appCompatImageView2 != null) {
            if (((apql) this.d.b()).a() && (layoutParams = appCompatImageView2.getLayoutParams()) != null) {
                layoutParams.width = -2;
                layoutParams.height = -2;
            }
            this.a.g(0);
            Context context = this.b;
            Integer numX = adaoVar.x();
            numX.getClass();
            appCompatImageView2.setImageDrawable(context.getDrawable(numX.intValue()));
            if (z2) {
                appCompatImageView2.setAlpha(0.5f);
            } else {
                appCompatImageView2.setAlpha(1.0f);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.adaq
    public final void c(View view) {
        new cpdw(view, R.id.conversation_status, R.id.conversation_status);
        this.a = new cpdw(view, R.id.conversation_status_icon, R.id.conversation_status_icon);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0112  */
    @Override // defpackage.adaq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(adan adanVar, acyx acyxVar) {
        int i;
        int i2;
        Integer numValueOf = null;
        if (!acyxVar.ai()) {
            ((adaj) adanVar).d = Integer.valueOf(R.attr.colorOnSurface);
            int i3 = acyxVar.i();
            akbl akblVarT = acyxVar.t();
            boolean zG = ((cpch) this.c.b()).g();
            boolean zA = ((apql) this.d.b()).a();
            long jLongValue = ((Long) this.e.b()).longValue();
            boolean zA2 = ((ashz) this.f.b()).a();
            int iD = acyxVar.d();
            ekhx ekhxVar = acxs.a;
            if (akblVarT == akbl.c) {
                numValueOf = Integer.valueOf(R.drawable.unapproved_conversation_icon);
            } else if (iD == 3 || !arfu.a()) {
                if (baui.l(i3)) {
                    if (zA2) {
                        i2 = zG ? R.drawable.home_screen_read_icon_v3_dark_mode : R.drawable.home_screen_read_icon_v3_light_mode;
                    } else if (jLongValue == 2) {
                        i2 = zG ? R.drawable.home_screen_read_icon_v2_dark_mode : R.drawable.home_screen_read_icon_v2_light_mode;
                    } else {
                        i2 = R.drawable.home_screen_read_icon;
                        if (!zA && jLongValue != 1) {
                            i2 = R.drawable.double_check_filled_scalable_v2;
                        }
                    }
                    numValueOf = Integer.valueOf(i2);
                } else if (baui.j(i3)) {
                    if (zA2) {
                        i = zG ? R.drawable.home_screen_delivered_icon_v3_dark_mode : R.drawable.home_screen_delivered_icon_v3_light_mode;
                    } else if (jLongValue == 2) {
                        i = zG ? R.drawable.home_screen_delivered_icon_v2_dark_mode : R.drawable.home_screen_delivered_icon_v2_light_mode;
                    } else {
                        i = R.drawable.home_screen_delivered_icon;
                        if (!zA && jLongValue != 1) {
                            i = R.drawable.double_check_outlined_scalable_v2;
                        }
                    }
                    numValueOf = Integer.valueOf(i);
                } else if (arfu.a() && baui.n(i3)) {
                    numValueOf = Integer.valueOf(zA ? zG ? R.drawable.home_screen_sending_icon_v3_dark_mode : R.drawable.home_screen_sending_icon_v3_light_mode : R.drawable.home_screen_sending_icon);
                } else if (arfu.a() && baui.o(i3)) {
                    numValueOf = Integer.valueOf(zA ? zG ? R.drawable.home_screen_sent_icon_v3_dark_mode : R.drawable.home_screen_sent_icon_v3_light_mode : R.drawable.home_screen_sent_icon);
                } else if (acxs.a.contains(Integer.valueOf(i3))) {
                    numValueOf = Integer.valueOf(R.drawable.message_status_error);
                }
            }
        }
        ((adaj) adanVar).G = numValueOf;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.adaq
    public final boolean e(adao adaoVar, adao adaoVar2) {
        akbl akblVarT = adaoVar.k().t();
        akbl akblVarT2 = adaoVar2.k().t();
        boolean zAi = adaoVar.k().ai();
        boolean zAi2 = adaoVar2.k().ai();
        boolean z = this.g.a() && adaoVar.b() != adaoVar2.b();
        adaoVar2.ai();
        adaoVar.ai();
        return (TextUtils.equals(null, null) && Objects.equals(adaoVar.x(), adaoVar2.x()) && akblVarT == akblVarT2 && zAi == zAi2 && Objects.equals(adaoVar2.F(), adaoVar.F()) && !z) ? false : true;
    }

    @Override // defpackage.adaq
    public final /* synthetic */ adao a(adao adaoVar) {
        return adaoVar;
    }
}
