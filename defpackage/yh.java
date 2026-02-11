package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class yh extends wc {
    public yn a;
    public boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public yh(int i, int i2) {
        super(i, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int d() {
        yn ynVar = this.a;
        if (ynVar == null) {
            return -1;
        }
        return ynVar.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public yh(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public yh(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
    }

    public yh(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
    }
}
