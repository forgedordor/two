package defpackage;

import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Message;
import android.view.ViewGroup;
import com.google.android.material.snackbar.BaseTransientBottomBar;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eetz implements Handler.Callback {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006c  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i != 0) {
            if (i != 1) {
                return false;
            }
            BaseTransientBottomBar baseTransientBottomBar = (BaseTransientBottomBar) message.obj;
            int i2 = message.arg1;
            if (baseTransientBottomBar.l()) {
                eeul eeulVar = baseTransientBottomBar.j;
                if (eeulVar.getVisibility() != 0) {
                    baseTransientBottomBar.o();
                } else if (eeulVar.c == 1) {
                    ValueAnimator valueAnimatorC = baseTransientBottomBar.c(1.0f, 0.0f);
                    valueAnimatorC.setDuration(baseTransientBottomBar.d);
                    valueAnimatorC.addListener(new eets(baseTransientBottomBar));
                    valueAnimatorC.start();
                } else {
                    ValueAnimator valueAnimator = new ValueAnimator();
                    valueAnimator.setIntValues(0, baseTransientBottomBar.b());
                    valueAnimator.setInterpolator(baseTransientBottomBar.f);
                    valueAnimator.setDuration(baseTransientBottomBar.e);
                    valueAnimator.addListener(new eetx(baseTransientBottomBar));
                    valueAnimator.addUpdateListener(new eety(baseTransientBottomBar));
                    valueAnimator.start();
                }
            }
            return true;
        }
        BaseTransientBottomBar baseTransientBottomBar2 = (BaseTransientBottomBar) message.obj;
        eeul eeulVar2 = baseTransientBottomBar2.j;
        if (eeulVar2.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = eeulVar2.getLayoutParams();
            if (layoutParams instanceof kub) {
                kub kubVar = (kub) layoutParams;
                BaseTransientBottomBar.Behavior behavior = new BaseTransientBottomBar.Behavior();
                behavior.g.a = baseTransientBottomBar2.t;
                behavior.f = new eeuf(baseTransientBottomBar2);
                kubVar.b(behavior);
                if (baseTransientBottomBar2.d() == null) {
                    kubVar.g = 80;
                }
            }
            ViewGroup viewGroup = baseTransientBottomBar2.h;
            eeulVar2.g = true;
            viewGroup.addView(eeulVar2);
            eeulVar2.g = false;
            baseTransientBottomBar2.h();
            eeulVar2.setVisibility(4);
        }
        if (eeulVar2.isLaidOut()) {
            baseTransientBottomBar2.j();
        } else {
            baseTransientBottomBar2.r = true;
        }
        return true;
    }
}
