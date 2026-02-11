package defpackage;

import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class drrr extends vx {
    private static final ekrg a = ekrg.c("com/google/android/libraries/inputmethod/emoji/picker/HorizontalSpacingItemDecoration");
    private final int b;
    private final boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public drrr(drrl drrlVar) {
        if (drrlVar.b() == -1 || drrlVar.b() < 0) {
            this.b = -1;
        } else {
            this.b = drrlVar.b();
        }
        this.c = drrlVar.j();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b4  */
    @Override // defpackage.vx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Rect rect, View view, RecyclerView recyclerView, ws wsVar) {
        int i;
        int i2;
        int iA = wsVar.a();
        if (iA == 0) {
            ((ekrd) ((ekrd) a.i()).h("com/google/android/libraries/inputmethod/emoji/picker/HorizontalSpacingItemDecoration", "getItemOffsets", 60, "HorizontalSpacingItemDecoration.java")).q("Item count is zero");
            rect.setEmpty();
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams.width == -1 || marginLayoutParams.width == -2) {
            ((ekrd) ((ekrd) a.j()).h("com/google/android/libraries/inputmethod/emoji/picker/HorizontalSpacingItemDecoration", "getItemOffsets", 68, "HorizontalSpacingItemDecoration.java")).q("Layout param width of child element cannot be MATCH_PARENT or WRAP_CONTENT");
            rect.setEmpty();
            return;
        }
        int iC = recyclerView.c(view);
        int width = (recyclerView.getWidth() - recyclerView.getPaddingLeft()) - recyclerView.getPaddingRight();
        if (this.b != -1) {
            width = Math.max(width, 0);
        }
        int paddingLeft = width - (((((marginLayoutParams.width + view.getPaddingLeft()) + view.getPaddingRight()) + marginLayoutParams.leftMargin) + marginLayoutParams.rightMargin) * iA);
        if (paddingLeft >= 0) {
            int i3 = (paddingLeft / iA) / 2;
            if (iC != 0 || this.c) {
                i2 = i3;
            } else if (recyclerView.getLayoutDirection() == 0) {
                i2 = i3;
                i3 = 0;
            } else {
                i2 = 0;
            }
            rect.set(i3, 0, i2, 0);
            return;
        }
        ((ekrd) ((ekrd) a.j()).h("com/google/android/libraries/inputmethod/emoji/picker/HorizontalSpacingItemDecoration", "getItemOffsets", 91, "HorizontalSpacingItemDecoration.java")).q("Child views will not fit in the view. Prepare the jankinator.");
        if (iA <= 1) {
            rect.setEmpty();
            return;
        }
        int i4 = iA - 1;
        int iFloor = (int) Math.floor((paddingLeft / i4) / 2.0d);
        if (iC == 0) {
            if (recyclerView.getLayoutDirection() == 0) {
                i = iFloor;
                iFloor = 0;
            } else {
                i = 0;
            }
        } else if (iC != i4) {
            i = iFloor;
        } else if (recyclerView.getLayoutDirection() == 0) {
        }
        rect.set(iFloor, 0, i, 0);
    }
}
