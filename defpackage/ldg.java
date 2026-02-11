package defpackage;

import android.content.res.ColorStateList;
import android.view.MenuItem;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ldg {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof kzw) {
            ((kzw) menuItem).b(charSequence);
        } else {
            menuItem.setContentDescription(charSequence);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b(MenuItem menuItem, ColorStateList colorStateList) {
        if (menuItem instanceof kzw) {
            ((kzw) menuItem).setIconTintList(colorStateList);
        } else {
            menuItem.setIconTintList(colorStateList);
        }
    }
}
