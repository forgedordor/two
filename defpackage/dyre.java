package defpackage;

import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.material.chip.Chip;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dyre {
    private final TextView a;
    private ejwi b = ejud.a;
    private Iterable c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dyre(TextView textView) {
        int i = ekgb.d;
        this.c = ekoe.a;
        this.a = textView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c(final float f) {
        Iterable iterable = this.c;
        Object objF = null;
        if (!(iterable instanceof Collection)) {
            Iterator it = iterable.iterator();
            if (it.hasNext()) {
                objF = ekjc.f(it);
            }
        } else if (!((Collection) iterable).isEmpty()) {
            if (iterable instanceof List) {
                objF = ekis.k((List) iterable);
            }
        }
        String str = (String) objF;
        if (f > 0.0f && ekis.b(this.c) > 1) {
            final TextPaint paint = this.a.getPaint();
            str = (String) ekis.c(this.c, new ejwm() { // from class: dyrd
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejwm
                public final boolean a(Object obj) {
                    return paint.measureText((String) obj) <= f;
                }
            }).a(ejwi.i(str)).f();
        }
        if (str == null || !str.contentEquals(this.a.getText())) {
            this.a.setText(str);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(ekgb ekgbVar) {
        this.c = ekis.d(ekgbVar, new ejwm() { // from class: dyrc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejwm
            public final boolean a(Object obj) {
                return !TextUtils.isEmpty((String) obj);
            }
        });
        if (this.b.g()) {
            c(((Float) this.b.c()).floatValue());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(int i) {
        TextView textView = this.a;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
        View view = (View) textView.getParent();
        float paddingLeft = view.getPaddingLeft() + view.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + textView.getPaddingLeft() + textView.getPaddingRight();
        if (textView instanceof Chip) {
            eegx eegxVar = ((Chip) textView).e;
            paddingLeft += (eegxVar != null ? eegxVar.j : 0.0f) + (eegxVar != null ? eegxVar.k : 0.0f);
        }
        float f = i - paddingLeft;
        if (this.b.g() && f == ((Float) this.b.c()).floatValue()) {
            return;
        }
        this.b = ejwi.j(Float.valueOf(f));
        c(f);
    }
}
