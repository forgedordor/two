package defpackage;

import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class eagl {
    private final eagk a = new eagk();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Pattern a(String str) {
        eagk eagkVar = this.a;
        Pattern pattern = (Pattern) eagkVar.a(str);
        if (pattern != null) {
            return pattern;
        }
        Pattern patternCompile = Pattern.compile(str);
        eagkVar.b(str, patternCompile);
        return patternCompile;
    }
}
