package defpackage;

import android.view.MotionEvent;
import com.google.android.libraries.smartmessaging.expressivetext.impl.ExpressiveTextContext;

/* compiled from: PG */
/* loaded from: classes5.dex */
final /* synthetic */ class ebth extends fdbo implements fdat {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ebth(Object obj) {
        super(2, obj, ExpressiveTextContext.class, "onTouchUpdate", "onTouchUpdate(Landroid/view/MotionEvent;I)Z", 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        MotionEvent motionEvent = (MotionEvent) obj;
        int iIntValue = ((Number) obj2).intValue();
        motionEvent.getClass();
        return Boolean.valueOf(((ExpressiveTextContext) this.g).s(motionEvent, iIntValue));
    }
}
