package defpackage;

import java.util.regex.Matcher;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdgm {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final fdgd a(Matcher matcher, int i, CharSequence charSequence) {
        if (matcher.find(i)) {
            return new fdgg(matcher, charSequence);
        }
        return null;
    }
}
