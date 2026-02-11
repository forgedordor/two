package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.google.android.libraries.onegoogle.accountmenu.SelectedAccountDisc;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dycs extends GestureDetector.SimpleOnGestureListener {
    final /* synthetic */ dycv a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dycs(dycv dycvVar) {
        this.a = dycvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        this.a.c = false;
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v3, resolved type: android.animation.ObjectAnimator */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006f, code lost:
    
        if (((defpackage.dyii) r0.e).p != false) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        AnimatorSet animatorSetB;
        final dyhu dyhuVarA;
        final dycv dycvVar = this.a;
        if (dycvVar.c) {
            return false;
        }
        final int i = Math.abs(f2) < Math.abs(f) ? f < 0.0f ? 4 : 5 : Math.abs(f2) > Math.abs(f) ? f2 < 0.0f ? 3 : 2 : 1;
        if (i == 1) {
            return false;
        }
        dydh dydhVar = dycvVar.a;
        dydm dydmVar = (dydm) dydhVar;
        dydi dydiVar = dydmVar.b;
        final Object objA = dydiVar.a();
        if (dycv.f(i)) {
            ekgb ekgbVarB = dydiVar.b();
            ejwi ejwiVar = dydmVar.h;
            if (ekgbVarB.isEmpty() || objA == null) {
                return false;
            }
        }
        if (dycv.e(i)) {
            if (!dydiVar.b().isEmpty()) {
                ejwi ejwiVar2 = dydmVar.h;
            }
            return false;
        }
        SelectedAccountDisc selectedAccountDisc = dycvVar.b;
        selectedAccountDisc.setEnabled(false);
        if (motionEvent != null) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.setAction(1);
            selectedAccountDisc.dispatchTouchEvent(motionEventObtain);
        }
        dycvVar.c = true;
        dycr dycrVar = new dycr(this);
        if (!dycv.f(i)) {
            animatorSetB = (!dycv.e(i) || (dyhuVarA = dydt.a(dydhVar, selectedAccountDisc.getContext())) == null) ? null : dycvVar.b(i, dycrVar, new Runnable() { // from class: dycq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    dycv dycvVar2 = dycvVar;
                    dycvVar2.d(i);
                    ((dyhx) dyhuVarA).f.onClick(dycvVar2.b);
                }
            });
        } else if (dycvVar.a(dycv.c(dydiVar.b(), objA, i, ((dyii) dydmVar.e).a), objA)) {
            ObjectAnimator objectAnimatorG = dycv.g(selectedAccountDisc.c, i);
            objectAnimatorG.setRepeatMode(2);
            objectAnimatorG.setRepeatCount(1);
            objectAnimatorG.setDuration(100L);
            objectAnimatorG.addListener(dycrVar);
            animatorSetB = objectAnimatorG;
        } else {
            animatorSetB = dycvVar.b(i, dycrVar, new Runnable() { // from class: dycp
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    dycv dycvVar2 = dycvVar;
                    dydm dydmVar2 = (dydm) dycvVar2.a;
                    dydi dydiVar2 = dydmVar2.b;
                    ekgb ekgbVarB2 = dydiVar2.b();
                    ejwi ejwiVar3 = ((dyii) dydmVar2.e).a;
                    Object obj = objA;
                    int i2 = i;
                    Object objC = dycv.c(ekgbVarB2, obj, i2, ejwiVar3);
                    if (dycvVar2.a(objC, obj)) {
                        return;
                    }
                    dycvVar2.d(i2);
                    dywb dywbVar = dydmVar2.f;
                    int i3 = i2 == 3 ? 40 : 39;
                    exbf exbfVar = (exbf) exbg.a.createBuilder();
                    exbfVar.copyOnWrite();
                    exbg exbgVar = (exbg) exbfVar.instance;
                    exbgVar.d = 8;
                    exbgVar.b |= 2;
                    exbfVar.copyOnWrite();
                    exbg exbgVar2 = (exbg) exbfVar.instance;
                    exbgVar2.f = 10;
                    exbgVar2.b |= 32;
                    exbfVar.copyOnWrite();
                    exbg exbgVar3 = (exbg) exbfVar.instance;
                    exbgVar3.e = 3;
                    exbgVar3.b |= 8;
                    exbfVar.copyOnWrite();
                    exbg exbgVar4 = (exbg) exbfVar.instance;
                    exbgVar4.c = i3 - 1;
                    exbgVar4.b |= 1;
                    dywbVar.a(obj, (exbg) exbfVar.build());
                    dydiVar2.h(objC);
                }
            });
        }
        if (animatorSetB != null) {
            animatorSetB.start();
        } else {
            selectedAccountDisc.setEnabled(true);
        }
        return true;
    }
}
