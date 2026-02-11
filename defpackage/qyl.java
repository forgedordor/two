package defpackage;

import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qyl {
    public static final Pattern a = Pattern.compile("(data[:])?(.*?)[;](base64)[,](.*)");
    public final String b;
    public final byte[] c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qyl(String str, byte[] bArr) {
        this.b = str;
        this.c = bArr;
    }
}
