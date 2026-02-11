package defpackage;

import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlfz {
    public static final kfp a = new dlfy();
    public static final Pattern b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        Pattern patternCompile = Pattern.compile("(\\+[1-9]*)?[ \\.\\-]*\\(?[0-9]*\\)?[0-9 \\.\\-]*");
        patternCompile.getClass();
        b = patternCompile;
    }
}
