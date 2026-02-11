package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class lbn {
    private static final byte[] e = new byte[1792];
    public final CharSequence a;
    public final int b;
    public int c;
    public char d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        for (int i = 0; i < 1792; i++) {
            e[i] = Character.getDirectionality(i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lbn(CharSequence charSequence) {
        this.a = charSequence;
        this.b = charSequence.length();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static byte b(char c) {
        return c < 1792 ? e[c] : Character.getDirectionality(c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final byte a() {
        int i = this.c - 1;
        CharSequence charSequence = this.a;
        char cCharAt = charSequence.charAt(i);
        this.d = cCharAt;
        if (!Character.isLowSurrogate(cCharAt)) {
            this.c--;
            return b(this.d);
        }
        int iCodePointBefore = Character.codePointBefore(charSequence, this.c);
        this.c -= Character.charCount(iCodePointBefore);
        return Character.getDirectionality(iCodePointBefore);
    }
}
