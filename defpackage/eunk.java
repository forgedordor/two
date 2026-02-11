package defpackage;

import android.text.style.BackgroundColorSpan;
import android.text.style.CharacterStyle;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eunk extends BackgroundColorSpan {
    private static final CharacterStyle a = new eunj();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eunk(int i) {
        super(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.text.style.CharacterStyle
    public final CharacterStyle getUnderlying() {
        return a;
    }
}
