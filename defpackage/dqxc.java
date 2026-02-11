package defpackage;

import java.util.Arrays;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public abstract class dqxc {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dqxc c(String str, String[] strArr) {
        return new dqoz(str, strArr == null ? Arrays.asList(new String[0]) : Arrays.asList(strArr));
    }

    public abstract String a();

    public abstract List b();
}
