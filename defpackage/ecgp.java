package defpackage;

import java.util.List;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ecgp {
    public static final Pattern a = Pattern.compile("(\\w+).*");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String a(List list) {
        if (list.isEmpty()) {
            return null;
        }
        return "transform=".concat(new ejwc("+").b(list));
    }
}
