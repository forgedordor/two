/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.graphics.drawable.Drawable
 *  android.text.SpannableString
 *  android.text.Spanned
 *  android.widget.MultiAutoCompleteTextView$Tokenizer
 */
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.Spanned;
import android.widget.MultiAutoCompleteTextView;
import com.google.android.apps.messaging.ui.generic.spannedautocomplete.SpannedMultiAutoCompleteTextView;

public final class cyug
implements MultiAutoCompleteTextView.Tokenizer {
    final SpannedMultiAutoCompleteTextView a;

    public cyug(SpannedMultiAutoCompleteTextView spannedMultiAutoCompleteTextView) {
        this.a = spannedMultiAutoCompleteTextView;
    }

    public final int findTokenEnd(CharSequence charSequence, int n) {
        int n2 = 0;
        if (charSequence != null && charSequence.length() != 0) {
            int n3;
            Spanned spanned = (Spanned)charSequence;
            cyuh[] cyuhArray = (cyuh[])spanned.getSpans(n, charSequence.length(), cyuh.class);
            n = n3 = charSequence.length();
            if (cyuhArray != null) {
                int n4 = cyuhArray.length;
                n = n3;
                if (n4 > 0) {
                    while (true) {
                        n = n3;
                        if (n2 >= n4) break;
                        n3 = Math.min(spanned.getSpanStart((Object)cyuhArray[n2]) - 1, n3);
                        ++n2;
                    }
                }
            }
            while (n < charSequence.length() && n >= 0 && charSequence.charAt(n) == ' ') {
                --n;
            }
            return n;
        }
        return 0;
    }

    public final int findTokenStart(CharSequence charSequence, int n) {
        int n2;
        Spanned spanned;
        cyuh[] cyuhArray;
        int n3 = 0;
        if (n != 0 && charSequence != null && charSequence.length() != 0 && (cyuhArray = (cyuh[])(spanned = (Spanned)charSequence).getSpans(0, n, cyuh.class)) != null && (n2 = cyuhArray.length) != 0) {
            int n4;
            n = 0;
            while (true) {
                if (n3 >= n2) break;
                n = Math.max(n, spanned.getSpanEnd((Object)cyuhArray[n3]));
                ++n3;
            }
            for (n4 = n; n4 < charSequence.length() && charSequence.charAt(n4) == ' '; ++n4) {
            }
            return n4;
        }
        return 0;
    }

    public final CharSequence terminateToken(CharSequence charSequence) {
        int n;
        SpannedMultiAutoCompleteTextView spannedMultiAutoCompleteTextView = this.a;
        cqaz.l(spannedMultiAutoCompleteTextView.b);
        int n2 = charSequence.length();
        while (n2 > 0 && charSequence.charAt(n = n2 - 1) == ' ') {
            n2 = n;
        }
        if (n2 == 0) {
            return charSequence;
        }
        n = n2;
        CharSequence charSequence2 = charSequence;
        if (n2 == charSequence.length()) {
            charSequence2 = String.valueOf(String.valueOf(charSequence)).concat(" ");
            n = n2 + 1;
        }
        if (!spannedMultiAutoCompleteTextView.c.d(spannedMultiAutoCompleteTextView.b)) {
            return charSequence2;
        }
        charSequence2 = new SpannableString(charSequence2);
        charSequence = spannedMultiAutoCompleteTextView.c.a(spannedMultiAutoCompleteTextView.b);
        charSequence2.setSpan((Object)new cyuh(spannedMultiAutoCompleteTextView.b, (Drawable)charSequence), 0, n, 33);
        return charSequence2;
    }
}
